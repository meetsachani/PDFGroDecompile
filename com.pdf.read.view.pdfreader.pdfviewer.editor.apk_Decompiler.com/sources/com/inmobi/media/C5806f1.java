package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f1  reason: case insensitive filesystem */
public final class C5806f1 extends Handler {
    public boolean a = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5806f1(Looper looper) {
        super(looper);
        C8255OooO0o0.OooOOO0(looper, "looper");
    }

    public final void handleMessage(Message message) {
        C8255OooO0o0.OooOOO0(message, "msg");
        if (!C5851i1.c) {
            int i = message.what;
            if (i == 1001 && this.a) {
                this.a = false;
                C5851i1.a(C5851i1.a, false);
                C8255OooO0o0.OooOO0o(C5851i1.b(), "access$getTAG$p(...)");
            } else if (i == 1002 && !this.a) {
                this.a = true;
                C5851i1.a(C5851i1.a, true);
                C8255OooO0o0.OooOO0o(C5851i1.b(), "access$getTAG$p(...)");
            }
        }
    }
}
