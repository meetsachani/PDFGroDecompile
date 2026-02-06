package oOOO0O0O.oO0oOo00;

import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* renamed from: oOOO0O0O.oO0oOo00.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C8332OooO0oO implements Function0 {
    public final /* synthetic */ CharSequence o0000OO;
    public final /* synthetic */ Regex o0000OO0;
    public final /* synthetic */ int o0000OOO;

    public /* synthetic */ C8332OooO0oO(Regex regex, CharSequence charSequence, int i) {
        this.o0000OO0 = regex;
        this.o0000OO = charSequence;
        this.o0000OOO = i;
    }

    public final Object invoke() {
        return Regex.findAll$lambda$1(this.o0000OO0, this.o0000OO, this.o0000OOO);
    }
}
