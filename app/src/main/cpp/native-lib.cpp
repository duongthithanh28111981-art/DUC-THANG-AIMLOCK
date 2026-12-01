#include <jni.h>
#include <android/log.h>
#define LOG_TAG "AimLockNative"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

extern "C" JNIEXPORT void JNICALL
Java_com_mr_1don_aimlock_MainActivity_startTouchOptimization(JNIEnv *env, jobject) {
    LOGI("AimLock: Touch Optimization Started (No Root)");
}
extern "C" JNIEXPORT void JNICALL
Java_com_mr_1don_aimlock_MainActivity_stopTouchOptimization(JNIEnv *env, jobject) {
    LOGI("AimLock: Touch Optimization Stopped");
}
