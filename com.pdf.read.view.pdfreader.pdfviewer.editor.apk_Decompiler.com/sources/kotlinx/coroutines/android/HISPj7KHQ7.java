package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import oOOO0O0O.o000o0OO.C1615OooO0oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8371OooOoOO;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8413o00o0O;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends o00O0O implements C8371OooOoOO {
    /* access modifiers changed from: private */
    @NotNull
    public final Handler handler;
    @NotNull
    private final HISPj7KHQ7 immediate;
    private final boolean invokeImmediately;
    @Nullable
    private final String name;

    public HISPj7KHQ7(Handler handler2, String str, boolean z) {
        HISPj7KHQ7 hISPj7KHQ7;
        this.handler = handler2;
        this.name = str;
        this.invokeImmediately = z;
        if (z) {
            hISPj7KHQ7 = this;
        } else {
            hISPj7KHQ7 = new HISPj7KHQ7(handler2, str, true);
        }
        this.immediate = hISPj7KHQ7;
    }

    public static void OooOoOO(HISPj7KHQ7 hISPj7KHQ7, Runnable runnable) {
        hISPj7KHQ7.handler.removeCallbacks(runnable);
    }

    public final C8378Oooo000 DxDJysLV5r(long j, Runnable runnable, C9869SJowARcXwM sJowARcXwM) {
        if (this.handler.postDelayed(runnable, C6676OooO0o.Oooo0oO(j, 4611686018427387903L))) {
            return new C1615OooO0oo(1, this, runnable);
        }
        OoooO00(sJowARcXwM, runnable);
        return C8413o00o0O.o0000OO0;
    }

    public final o00O0O OooO0O0() {
        return this.immediate;
    }

    public final void OoooO00(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        C8395OoooOoO ooooOoO = (C8395OoooOoO) sJowARcXwM.get(C8362OooOOo0.o0000OO);
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62(cancellationException);
        }
        C8374OooOooO.Wja3o2vx62().dispatch(sJowARcXwM, runnable);
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        if (!this.handler.post(runnable)) {
            OoooO00(sJowARcXwM, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof HISPj7KHQ7) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
            return hISPj7KHQ7.handler == this.handler && hISPj7KHQ7.invokeImmediately == this.invokeImmediately;
        }
    }

    public final void eyd3OXAZgV(long j, C8347OooO0O0 oooO0O0) {
        C4815DxDJysLV5r dxDJysLV5r = new C4815DxDJysLV5r(oooO0O0, 9, this, false);
        if (this.handler.postDelayed(dxDJysLV5r, C6676OooO0o.Oooo0oO(j, 4611686018427387903L))) {
            oooO0O0.cWbN6pumKk(new HandlerContext$scheduleResumeAfterDelay$1(this, dxDJysLV5r));
        } else {
            OoooO00(oooO0O0.getContext(), dxDJysLV5r);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.handler) ^ (this.invokeImmediately ? 1231 : 1237);
    }

    public final boolean isDispatchNeeded(C9869SJowARcXwM sJowARcXwM) {
        return !this.invokeImmediately || !C8255OooO0o0.OooO0o(Looper.myLooper(), this.handler.getLooper());
    }

    public final HISPj7KHQ7 o000oOoO() {
        return this.immediate;
    }

    public final String toString() {
        String str;
        o00O0O o00o0o;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O o00o0o2 = C8562OooO0oo.HISPj7KHQ7;
        if (this == o00o0o2) {
            str = "Dispatchers.Main";
        } else {
            try {
                o00o0o = o00o0o2.OooO0O0();
            } catch (UnsupportedOperationException unused) {
                o00o0o = null;
            }
            str = this == o00o0o ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.name;
        if (str2 == null) {
            str2 = this.handler.toString();
        }
        return this.invokeImmediately ? C2371HISPj7KHQ7.OyIbF7L6XB(str2, ".immediate") : str2;
    }

    public HISPj7KHQ7(Handler handler2) {
        this(handler2, (String) null, false);
    }
}
