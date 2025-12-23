package com.guardian.system.data.utils

object AntiDebug {
    init { System.loadLibrary("guardian_native") }
    external fun isDebuggerConnected(): Boolean
}