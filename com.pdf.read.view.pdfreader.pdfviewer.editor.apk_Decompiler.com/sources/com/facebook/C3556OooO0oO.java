package com.facebook;

import com.facebook.GraphRequest;

/* renamed from: com.facebook.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C3556OooO0oO implements Runnable {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ GraphRequest.Callback o0000OO0;
    public final /* synthetic */ long o0000OOO;

    public /* synthetic */ C3556OooO0oO(GraphRequest.OnProgressCallback onProgressCallback, long j, long j2) {
        this.o0000OO0 = onProgressCallback;
        this.o0000OO = j;
        this.o0000OOO = j2;
    }

    public final void run() {
        ((GraphRequest.OnProgressCallback) this.o0000OO0).onProgress(this.o0000OO, this.o0000OOO);
    }
}
