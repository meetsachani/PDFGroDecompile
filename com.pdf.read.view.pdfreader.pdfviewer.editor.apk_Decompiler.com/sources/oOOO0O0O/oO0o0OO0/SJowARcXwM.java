package oOOO0O0O.oO0O0oo0;

import io.ktor.utils.io.HISPj7KHQ7;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8350OooO0o;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM implements C8395OoooOoO {
    @NotNull
    private final C7736Wja3o2vx62 channel;
    @NotNull
    private final C8395OoooOoO delegate;

    public SJowARcXwM(o0ooOOo o0ooooo, HISPj7KHQ7 hISPj7KHQ7) {
        this.delegate = o0ooooo;
        this.channel = hISPj7KHQ7;
    }

    public final C7736Wja3o2vx62 HISPj7KHQ7() {
        return this.channel;
    }

    public final C8378Oooo000 OooOOOo(boolean z, boolean z2, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "handler");
        return this.delegate.OooOOOo(z, z2, function1);
    }

    public final CancellationException OooOOoo() {
        return this.delegate.OooOOoo();
    }

    public final C8350OooO0o OooOo0o(OyIbF7L6XB oyIbF7L6XB) {
        return this.delegate.OooOo0o(oyIbF7L6XB);
    }

    public final C8378Oooo000 Oooo000(Function1 function1) {
        return this.delegate.Oooo000(function1);
    }

    public final Object OoooOoO(C9872eyd3OXAZgV eyd3oxazgv) {
        return this.delegate.OoooOoO(eyd3oxazgv);
    }

    public final void Wja3o2vx62(CancellationException cancellationException) {
        this.delegate.Wja3o2vx62(cancellationException);
    }

    public final C7736Wja3o2vx62 eyd3OXAZgV() {
        return this.channel;
    }

    public final Object fold(Object obj, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return this.delegate.fold(obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return this.delegate.get(cwbn6pumkk);
    }

    public final C9871cWbN6pumKk getKey() {
        return this.delegate.getKey();
    }

    public final C8395OoooOoO getParent() {
        return this.delegate.getParent();
    }

    public final boolean isActive() {
        return this.delegate.isActive();
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return this.delegate.minusKey(cwbn6pumkk);
    }

    public final boolean o00000o0() {
        return this.delegate.o00000o0();
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return this.delegate.plus(sJowARcXwM);
    }

    public final boolean start() {
        return this.delegate.start();
    }

    public final String toString() {
        return "ChannelJob[" + this.delegate + ']';
    }
}
