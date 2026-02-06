package kotlin.jvm.internal;

import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8251OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;

public abstract class Lambda<R> implements C8251OooO0O0, Serializable {
    private final int arity;

    public Lambda(int i) {
        this.arity = i;
    }

    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        String OooO0O0 = C8256OooO0oO.OooO0O0(this);
        C8255OooO0o0.OooOO0o(OooO0O0, "renderLambdaToString(...)");
        return OooO0O0;
    }
}
