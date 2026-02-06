package androidx.compose.ui.text;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$OffsetSaver$2 extends Lambda implements Function1<Object, eyd3OXAZgV> {
    public static final SaversKt$OffsetSaver$2 INSTANCE = new SaversKt$OffsetSaver$2();

    public SaversKt$OffsetSaver$2() {
        super(1);
    }

    /* renamed from: invoke-x-9fifI  reason: not valid java name */
    public final eyd3OXAZgV invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        if (obj.equals(Boolean.FALSE)) {
            int i = eyd3OXAZgV.HISPj7KHQ7;
            return new eyd3OXAZgV(eyd3OXAZgV.Unspecified);
        }
        List list = (List) obj;
        Object obj2 = list.get(0);
        Float f = null;
        Float f2 = obj2 != null ? (Float) obj2 : null;
        C8255OooO0o0.OooOO0(f2);
        float floatValue = f2.floatValue();
        Object obj3 = list.get(1);
        if (obj3 != null) {
            f = (Float) obj3;
        }
        C8255OooO0o0.OooOO0(f);
        return new eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(floatValue, f.floatValue()));
    }
}
