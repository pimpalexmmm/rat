package main

import (
    "encoding/json"
    "log"
    "net/http"
    "os"

    "github.com/gin-gonic/gin"
    "github.com/gorilla/websocket"
)

var upgrader = websocket.Upgrader{CheckOrigin: func(r *http.Request) bool { return true }}
var deviceConnections = make(map[string]*websocket.Conn)

func handleWebSocket(c *gin.Context) {
    conn, err := upgrader.Upgrade(c.Writer, c.Request, nil)
    if err != nil { log.Println("WebSocket upgrade error:", err); return }
    defer conn.Close()

    deviceID := c.Query("deviceId")
    if deviceID == "" { return }
    log.Printf("Device %s connected", deviceID)
    deviceConnections[deviceID] = conn

    for {
        _, _, err := conn.ReadMessage()
        if err != nil { log.Printf("Device %s disconnected", deviceID); delete(deviceConnections, deviceID); break }
    }
}

func sendCommandToDevice(c *gin.Context) {
    deviceID := c.Param("deviceId")
    var command map[string]interface{}
    c.BindJSON(&command)
    conn, ok := deviceConnections[deviceID]
    if !ok { c.JSON(http.StatusNotFound, gin.H{"error": "Device not connected"}); return }
    conn.WriteJSON(command)
    c.JSON(http.StatusOK, gin.H{"status": "Command sent"})
}

func main() {
    r := gin.Default()
    r.GET("/ws", handleWebSocket)
    r.POST("/command/:deviceId", sendCommandToDevice)
    r.GET("/devices", func(c *gin.Context) { c.JSON(http.StatusOK, deviceConnections) })
    port := os.Getenv("PORT"); if port == "" { port = "8080" }
    log.Printf("C2 Server starting on port %s", port)
    r.Run(":" + port)
}