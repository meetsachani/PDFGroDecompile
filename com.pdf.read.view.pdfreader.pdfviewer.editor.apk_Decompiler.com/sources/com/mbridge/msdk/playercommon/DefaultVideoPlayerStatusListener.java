package com.mbridge.msdk.playercommon;

import com.mbridge.msdk.foundation.tools.o0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class DefaultVideoPlayerStatusListener implements VideoPlayerStatusListener {
    protected static final String TAG = "DefaultVideoPlayerStatusListener";

    public void onBufferingEnd() {
        o0.a(TAG, "OnBufferingEnd");
    }

    public void onBufferingStart(String str) {
        C5436HISPj7KHQ7.OooO("OnBufferingStart:", str, TAG);
    }

    public void onBufferingTimeOut(String str) {
        C5436HISPj7KHQ7.OooO("onBufferingTimeOut:", str, TAG);
    }

    public void onPlayCompleted() {
        o0.a(TAG, "onPlayCompleted");
    }

    public void onPlayError(String str) {
        C5436HISPj7KHQ7.OooO("onPlayError:", str, TAG);
    }

    public void onPlayProgress(int i, int i2) {
        o0.a(TAG, "onPlayProgress:" + i + ",allDuration:" + i2);
    }

    public void onPlayProgressMS(int i, int i2) {
        o0.a(TAG, "onPlayProgressMS:");
    }

    public void onPlaySetDataSourceError(String str) {
        C5436HISPj7KHQ7.OooO("onPlaySetDataSourceError:", str, TAG);
    }

    public void onPlayStarted(int i) {
        o0.a(TAG, "onPlayStarted:" + i);
    }
}
