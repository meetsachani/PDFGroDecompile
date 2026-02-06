package oOOO0O0O.oO0oOooo;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8344HISPj7KHQ7;
import oOOO0O0O.oO0oo0O0.C8584DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOooo.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C8529R7N8DF4OVS extends C8344HISPj7KHQ7 implements C8515BsUTWEAMAI {
    @NotNull
    private final C8515BsUTWEAMAI _channel;

    public C8529R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, HISPj7KHQ7 hISPj7KHQ7) {
        super(sJowARcXwM, true);
        this._channel = hISPj7KHQ7;
    }

    public final boolean BsUTWEAMAI(Throwable th) {
        return this._channel.BsUTWEAMAI(th);
    }

    public final void HISPj7KHQ7(Function1 function1) {
        this._channel.HISPj7KHQ7(function1);
    }

    public final Object OooO() {
        return this._channel.OooO();
    }

    public final Object OooO0Oo(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        return this._channel.OooO0Oo(obj, eyd3oxazgv);
    }

    public final C8584DxDJysLV5r OooO0o() {
        return this._channel.OooO0o();
    }

    public final C8584DxDJysLV5r OooO0o0() {
        return this._channel.OooO0o0();
    }

    public final Object OooO0oO(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0oO = this._channel.OooO0oO(eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO0oO;
    }

    public final boolean OooOO0() {
        return this._channel.OooOO0();
    }

    public final void OooOo00(CancellationException cancellationException) {
        this._channel.Wja3o2vx62(cancellationException);
        OooOOo(cancellationException);
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        return this._channel.R7N8DF4OVS(eyd3oxazgv);
    }

    public final Object SJowARcXwM(Object obj) {
        return this._channel.SJowARcXwM(obj);
    }

    public final void Wja3o2vx62(CancellationException cancellationException) {
        if (!o00000o0()) {
            if (cancellationException == null) {
                cancellationException = new JobCancellationException(OooOo0O(), (Throwable) null, this);
            }
            OooOo00(cancellationException);
        }
    }

    public final C8531Wja3o2vx62 iterator() {
        return this._channel.iterator();
    }

    public final C8515BsUTWEAMAI ooOO() {
        return this._channel;
    }
}
