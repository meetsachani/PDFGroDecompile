package oOOO0O0O.o00o0O00;

import androidx.window.core.VerificationMode;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0O00.OooO0o0  reason: case insensitive filesystem */
public final class C2790OooO0o0 extends C4651Wja3o2vx62 {
    private final C2786OooO00o logger;
    private final String tag;
    private final Object value;
    private final VerificationMode verificationMode;

    public C2790OooO0o0(Float f, String str, VerificationMode verificationMode2, C2786OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(verificationMode2, "verificationMode");
        this.value = f;
        this.tag = str;
        this.verificationMode = verificationMode2;
        this.logger = oooO00o;
    }

    public final Object OooOOO() {
        return this.value;
    }

    public final C4651Wja3o2vx62 OooooOo(Function1 function1) {
        return ((Boolean) function1.invoke(this.value)).booleanValue() ? this : new C2791OyIbF7L6XB(this.value, this.tag, this.logger, this.verificationMode);
    }
}
