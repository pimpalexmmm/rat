#include <jni.h>
#include <sys/ptrace.h>

extern "C" JNIEXPORT jboolean JNICALL
Java_com_guardian_system_data_utils_AntiDebug_isDebuggerConnected(JNIEnv *env, jobject) {
    if (ptrace(PTRACE_TRACEME, 0, 1, 0) < 0) { return JNI_TRUE; }
    ptrace(PTRACE_DETACH, 0, 1, 0);
    return JNI_FALSE;
}