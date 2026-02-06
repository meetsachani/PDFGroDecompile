package androidx.compose.ui;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CombinedModifier$toString$1 extends Lambda implements Function2<String, OooO00o, String> {
    public static final CombinedModifier$toString$1 INSTANCE = new CombinedModifier$toString$1();

    public CombinedModifier$toString$1() {
        super(2);
    }

    public final String invoke(String str, OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(str, "acc");
        C8255OooO0o0.OooOOO0(oooO00o, "element");
        if (str.length() == 0) {
            return oooO00o.toString();
        }
        return str + ", " + oooO00o;
    }
}
