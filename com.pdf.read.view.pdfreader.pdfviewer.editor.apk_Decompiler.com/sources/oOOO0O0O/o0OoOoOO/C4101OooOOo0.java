package oOOO0O0O.o0OOOoOo;

import java.util.Set;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOOoOo.OooOOo0  reason: case insensitive filesystem */
public final class C4101OooOOo0 implements C4044OyIbF7L6XB {
    private final Set<C4049eyd3OXAZgV> supportedPayloadEncodings;
    private final C4099OooOOOo transportContext;
    private final C4102OooOOoo transportInternal;

    public C4101OooOOo0(Set set, C4095OooO0o0 oooO0o0, C4102OooOOoo oooOOoo) {
        this.supportedPayloadEncodings = set;
        this.transportContext = oooO0o0;
        this.transportInternal = oooOOoo;
    }

    public final C4100OooOOo HISPj7KHQ7(String str, C4049eyd3OXAZgV eyd3oxazgv, C4048cWbN6pumKk cwbn6pumkk) {
        if (this.supportedPayloadEncodings.contains(eyd3oxazgv)) {
            return new C4100OooOOo(this.transportContext, str, eyd3oxazgv, cwbn6pumkk, this.transportInternal);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{eyd3oxazgv, this.supportedPayloadEncodings}));
    }
}
