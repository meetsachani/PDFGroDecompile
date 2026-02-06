package oOOO0O0O.o0Oo0OoO;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.ExoPlaybackException;
import oOOO0O0O.o0OOoo0O.OooO0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0OoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C4700SJowARcXwM implements Handler.Callback {
    private static final int HANDLE_FRAME_RENDERED = 0;
    private final Handler handler;
    public final /* synthetic */ C4698OyIbF7L6XB o0000OO0;

    public C4700SJowARcXwM(C4698OyIbF7L6XB oyIbF7L6XB, OooO0OO oooO0OO) {
        this.o0000OO0 = oyIbF7L6XB;
        Handler OooO0Oo = C4650Oooo0o0.OooO0Oo(this);
        this.handler = OooO0Oo;
        oooO0OO.R7N8DF4OVS(this, OooO0Oo);
    }

    public final void HISPj7KHQ7(long j) {
        if (C4650Oooo0o0.HISPj7KHQ7 < 30) {
            this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j >> 32), (int) j));
            return;
        }
        C4698OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (this == oyIbF7L6XB.o0000OO) {
            if (j == Long.MAX_VALUE) {
                oyIbF7L6XB.o00oO0O();
                return;
            }
            try {
                oyIbF7L6XB.oo0o0Oo(j);
                oyIbF7L6XB.o00000O0();
                oyIbF7L6XB.o0000OO0.BsUTWEAMAI++;
                oyIbF7L6XB.o00000();
                oyIbF7L6XB.Oooooo(j);
            } catch (ExoPlaybackException e) {
                oyIbF7L6XB.o0ooOO0(e);
            }
        }
    }

    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        long j = ((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2));
        C4698OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (this == oyIbF7L6XB.o0000OO) {
            if (j == Long.MAX_VALUE) {
                oyIbF7L6XB.o00oO0O();
            } else {
                try {
                    oyIbF7L6XB.oo0o0Oo(j);
                    oyIbF7L6XB.o00000O0();
                    oyIbF7L6XB.o0000OO0.BsUTWEAMAI++;
                    oyIbF7L6XB.o00000();
                    oyIbF7L6XB.Oooooo(j);
                } catch (ExoPlaybackException e) {
                    oyIbF7L6XB.o0ooOO0(e);
                }
            }
        }
        return true;
    }
}
