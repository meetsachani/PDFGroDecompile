package com.inmobi.media;

import android.os.Debug;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a  reason: case insensitive filesystem */
public final class C5729a implements Runnable {
    public final /* synthetic */ C5744b a;

    public C5729a(C5744b bVar) {
        this.a = bVar;
    }

    public final void run() {
        if (this.a.d.get()) {
            if (this.a.f.hasMessages(2023)) {
                this.a.f.removeMessages(2023);
                this.a.getClass();
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.a.e.get()) {
                    StackTraceElement[] a2 = C5744b.a(this.a);
                    A3 a3 = this.a.a;
                    C8255OooO0o0.OooOO0(a2);
                    a3.a(new zd(a2));
                }
            }
            this.a.e.getAndSet(true);
            this.a.f.sendEmptyMessage(2023);
        }
    }
}
