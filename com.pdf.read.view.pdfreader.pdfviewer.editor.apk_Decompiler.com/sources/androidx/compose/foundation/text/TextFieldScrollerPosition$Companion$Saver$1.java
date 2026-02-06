package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldScrollerPosition$Companion$Saver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, C0300OooO0o0, List<? extends Object>> {
    public static final TextFieldScrollerPosition$Companion$Saver$1 INSTANCE = new TextFieldScrollerPosition$Companion$Saver$1();

    public TextFieldScrollerPosition$Companion$Saver$1() {
        super(2);
    }

    public final List<Object> invoke(C1442R7N8DF4OVS r7n8df4ovs, C0300OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "$this$listSaver");
        C8255OooO0o0.OooOOO0(oooO0o0, "it");
        return OooOO0O.o00Ooo(Float.valueOf(oooO0o0.eyd3OXAZgV()), Boolean.valueOf(oooO0o0.BsUTWEAMAI() == Orientation.Vertical));
    }
}
