package oOOO0O0O.o00OoOO0;

import android.os.CancellationSignal;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;

/* renamed from: oOOO0O0O.o00OoOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2493Wja3o2vx62 implements Function1 {
    public final /* synthetic */ C8395OoooOoO o0000OO;
    public final /* synthetic */ CancellationSignal o0000OO0;

    public C2493Wja3o2vx62(CancellationSignal cancellationSignal, o0ooOOo o0ooooo) {
        this.o0000OO0 = cancellationSignal;
        this.o0000OO = o0ooooo;
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        CancellationSignal cancellationSignal = this.o0000OO0;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        this.o0000OO.Wja3o2vx62((CancellationException) null);
        return Unit.INSTANCE;
    }
}
