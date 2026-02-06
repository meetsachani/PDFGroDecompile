package oOOO0O0O.oO0O00o0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OyIbF7L6XB {
    private boolean expectSuccess = true;
    @NotNull
    private final List<Object> responseExceptionHandlers = new ArrayList();
    @NotNull
    private final List<Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object>> responseValidators = new ArrayList();

    public final void BsUTWEAMAI(Function2 function2) {
        this.responseValidators.add(function2);
    }

    public final void DxDJysLV5r(boolean z) {
        this.expectSuccess = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.expectSuccess;
    }

    public final List Wja3o2vx62() {
        return this.responseExceptionHandlers;
    }

    public final List eyd3OXAZgV() {
        return this.responseValidators;
    }
}
