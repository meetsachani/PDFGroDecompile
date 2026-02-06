package androidx.compose.ui.text;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1485OooO0O0;
import oOOO0O0O.o000Ooo.C1486OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$TextUnitSaver$2 extends Lambda implements Function1<Object, C1484OooO00o> {
    public static final SaversKt$TextUnitSaver$2 INSTANCE = new SaversKt$TextUnitSaver$2();

    public SaversKt$TextUnitSaver$2() {
        super(1);
    }

    /* renamed from: invoke-XNhUCwk  reason: not valid java name */
    public final C1484OooO00o invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C1486OooO0OO oooO0OO = null;
        Float f = obj2 != null ? (Float) obj2 : null;
        C8255OooO0o0.OooOO0(f);
        float floatValue = f.floatValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            oooO0OO = (C1486OooO0OO) obj3;
        }
        C8255OooO0o0.OooOO0(oooO0OO);
        return new C1484OooO00o(C1485OooO0O0.BsUTWEAMAI(oooO0OO.R7N8DF4OVS(), floatValue));
    }
}
