package kotlin.coroutines.jvm.internal;

import oOOO0O0O.oO0oOO0O.C8251OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements C8251OooO0O0 {
    private final int arity;

    public RestrictedSuspendLambda(int i, @Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.arity = i;
    }

    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String OooO0OO = C8256OooO0oO.OooO0OO(this);
        C8255OooO0o0.OooOO0o(OooO0OO, "renderLambdaToString(...)");
        return OooO0OO;
    }

    public RestrictedSuspendLambda(int i) {
        this(i, (C9872eyd3OXAZgV<Object>) null);
    }
}
