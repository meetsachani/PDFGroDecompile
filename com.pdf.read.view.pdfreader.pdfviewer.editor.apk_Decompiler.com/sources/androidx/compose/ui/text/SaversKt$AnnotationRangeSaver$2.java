package androidx.compose.ui.text;

import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000o0O.C1304OooOOOo;
import oOOO0O0O.o0000o0O.OooO0O0;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$AnnotationRangeSaver$2 extends Lambda implements Function1<Object, eyd3OXAZgV> {
    public static final SaversKt$AnnotationRangeSaver$2 INSTANCE = new SaversKt$AnnotationRangeSaver$2();

    public SaversKt$AnnotationRangeSaver$2() {
        super(1);
    }

    public final eyd3OXAZgV invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = null;
        AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
        C8255OooO0o0.OooOO0(annotationType);
        Object obj4 = list.get(2);
        Integer num = obj4 != null ? (Integer) obj4 : null;
        C8255OooO0o0.OooOO0(num);
        int intValue = num.intValue();
        Object obj5 = list.get(3);
        Integer num2 = obj5 != null ? (Integer) obj5 : null;
        C8255OooO0o0.OooOO0(num2);
        int intValue2 = num2.intValue();
        Object obj6 = list.get(4);
        String str = obj6 != null ? (String) obj6 : null;
        C8255OooO0o0.OooOO0(str);
        int i = eyd3OXAZgV.HISPj7KHQ7[annotationType.ordinal()];
        if (i == 1) {
            Object obj7 = list.get(1);
            C1439BsUTWEAMAI BsUTWEAMAI = DxDJysLV5r.BsUTWEAMAI();
            if (!C8255OooO0o0.OooO0o(obj7, Boolean.FALSE) && obj7 != null) {
                obj3 = (OooO0O0) ((Function1) ((Wja3o2vx62) BsUTWEAMAI).o0000OOO).invoke(obj7);
            }
            C8255OooO0o0.OooOO0(obj3);
            return new eyd3OXAZgV(str, intValue, intValue2, obj3);
        } else if (i == 2) {
            Object obj8 = list.get(1);
            C1439BsUTWEAMAI OooO = DxDJysLV5r.OooO();
            if (!C8255OooO0o0.OooO0o(obj8, Boolean.FALSE) && obj8 != null) {
                obj3 = (C1302OooO0oo) ((Function1) ((Wja3o2vx62) OooO).o0000OOO).invoke(obj8);
            }
            C8255OooO0o0.OooOO0(obj3);
            return new eyd3OXAZgV(str, intValue, intValue2, obj3);
        } else if (i == 3) {
            Object obj9 = list.get(1);
            C1439BsUTWEAMAI eyd3OXAZgV = DxDJysLV5r.VerbatimTtsAnnotationSaver;
            if (!C8255OooO0o0.OooO0o(obj9, Boolean.FALSE) && obj9 != null) {
                obj3 = (C1304OooOOOo) ((Function1) ((Wja3o2vx62) eyd3OXAZgV).o0000OOO).invoke(obj9);
            }
            C8255OooO0o0.OooOO0(obj3);
            return new eyd3OXAZgV(str, intValue, intValue2, obj3);
        } else if (i == 4) {
            Object obj10 = list.get(1);
            if (obj10 != null) {
                obj3 = (String) obj10;
            }
            C8255OooO0o0.OooOO0(obj3);
            return new eyd3OXAZgV(str, intValue, intValue2, obj3);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
