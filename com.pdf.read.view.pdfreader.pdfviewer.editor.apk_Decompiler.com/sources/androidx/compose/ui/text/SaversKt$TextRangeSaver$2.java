package androidx.compose.ui.text;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class SaversKt$TextRangeSaver$2 extends Lambda implements Function1<Object, OooOOO0> {
    public static final SaversKt$TextRangeSaver$2 INSTANCE = new SaversKt$TextRangeSaver$2();

    public SaversKt$TextRangeSaver$2() {
        super(1);
    }

    /* renamed from: invoke-VqIyPBM  reason: not valid java name */
    public final OooOOO0 invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Integer num = null;
        Integer num2 = obj2 != null ? (Integer) obj2 : null;
        C8255OooO0o0.OooOO0(num2);
        int intValue = num2.intValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            num = (Integer) obj3;
        }
        C8255OooO0o0.OooOO0(num);
        return new OooOOO0(C8368OooOo0o.OooO0o0(intValue, num.intValue()));
    }
}
