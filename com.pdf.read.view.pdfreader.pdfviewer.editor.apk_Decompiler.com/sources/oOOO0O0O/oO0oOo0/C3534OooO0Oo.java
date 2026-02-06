package oOOO0O0O.oo0oOO0;

import android.os.Handler;
import android.os.Message;
import androidx.media3.exoplayer.ExoPlaybackException;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0O00.C2066OooO0Oo;

/* renamed from: oOOO0O0O.oo0oOO0.OooO0Oo  reason: case insensitive filesystem */
public final class C3534OooO0Oo implements Handler.Callback {
    private static final int HANDLE_FRAME_RENDERED = 0;
    private final Handler handler;
    public final /* synthetic */ C3535OooO0o0 o0000OO0;

    public C3534OooO0Oo(C3535OooO0o0 oooO0o0, C2066OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0o0;
        Handler OooO0Oo = C1919OooOo0o.OooO0Oo(this);
        this.handler = OooO0Oo;
        oooO0Oo.OooO0OO(this, OooO0Oo);
    }

    public final void HISPj7KHQ7(long j) {
        C3535OooO0o0 oooO0o0 = this.o0000OO0;
        if (this == oooO0o0.o0000OO && oooO0o0.OoooOoo() != null) {
            if (j == Long.MAX_VALUE) {
                oooO0o0.o00000oo();
                return;
            }
            try {
                oooO0o0.o0000o0(j);
            } catch (ExoPlaybackException e) {
                oooO0o0.o0000(e);
            }
        }
    }

    public final void Wja3o2vx62(long j) {
        if (C1919OooOo0o.HISPj7KHQ7 < 30) {
            this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j >> 32), (int) j));
            return;
        }
        HISPj7KHQ7(j);
    }

    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        HISPj7KHQ7(((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2)));
        return true;
    }
}
