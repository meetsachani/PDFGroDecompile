package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class D8 extends Handler {
    public final WeakReference a;

    public D8(E8 e8) {
        C8255OooO0o0.OooOOO0(e8, "controller");
        this.a = new WeakReference(e8);
    }

    public final void handleMessage(Message message) {
        L8 l8;
        C8255OooO0o0.OooOOO0(message, "msg");
        if (message.what == 2) {
            E8 e8 = (E8) this.a.get();
            if (e8 != null) {
                L8 l82 = e8.d;
                if (l82 != null) {
                    int currentPosition = l82.getCurrentPosition();
                    int duration = l82.getDuration();
                    if (duration != 0) {
                        e8.h.setProgress((currentPosition * 100) / duration);
                    }
                }
                if (e8.e && (l8 = e8.d) != null && l8.isPlaying()) {
                    Message obtainMessage = obtainMessage(2);
                    C8255OooO0o0.OooOO0o(obtainMessage, "obtainMessage(...)");
                    sendMessageDelayed(obtainMessage, 200);
                    return;
                }
                return;
            }
            return;
        }
        super.handleMessage(message);
    }
}
