package com.moloco.sdk.internal.unity_bridge.internal;

import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ MolocoUnityLoadCallback o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ HISPj7KHQ7(MolocoUnityLoadCallback molocoUnityLoadCallback, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = molocoUnityLoadCallback;
        this.o0000OOO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                MolocoUnityLoadCallback molocoUnityLoadCallback = this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityLoadCallback, "$unityLoadCallback");
                String str = this.o0000OOO;
                C8255OooO0o0.OooOOO0(str, "$adUnitId");
                molocoUnityLoadCallback.onAdLoadSuccess(str);
                return;
            default:
                MolocoUnityLoadCallback molocoUnityLoadCallback2 = this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityLoadCallback2, "$unityLoadCallback");
                String str2 = this.o0000OOO;
                C8255OooO0o0.OooOOO0(str2, "$adUnitId");
                molocoUnityLoadCallback2.onAdLoadSuccess(str2);
                return;
        }
    }
}
