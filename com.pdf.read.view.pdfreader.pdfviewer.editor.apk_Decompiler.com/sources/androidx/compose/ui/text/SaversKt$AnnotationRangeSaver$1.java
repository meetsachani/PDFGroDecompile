package androidx.compose.ui.text;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000o0O.C1304OooOOOo;
import oOOO0O0O.o0000o0O.OooO0O0;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SaversKt$AnnotationRangeSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, eyd3OXAZgV, Object> {
    public static final SaversKt$AnnotationRangeSaver$1 INSTANCE = new SaversKt$AnnotationRangeSaver$1();

    public SaversKt$AnnotationRangeSaver$1() {
        super(2);
    }

    public final Object invoke(C1442R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv) {
        AnnotationType annotationType;
        Object obj;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "$this$Saver");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "it");
        Object BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI();
        if (BsUTWEAMAI instanceof OooO0O0) {
            annotationType = AnnotationType.Paragraph;
        } else if (BsUTWEAMAI instanceof C1302OooO0oo) {
            annotationType = AnnotationType.Span;
        } else if (BsUTWEAMAI instanceof C1304OooOOOo) {
            annotationType = AnnotationType.VerbatimTts;
        } else {
            annotationType = AnnotationType.String;
        }
        int i = Wja3o2vx62.HISPj7KHQ7[annotationType.ordinal()];
        if (i == 1) {
            obj = DxDJysLV5r.OooOO0((OooO0O0) eyd3oxazgv.BsUTWEAMAI(), DxDJysLV5r.BsUTWEAMAI(), r7n8df4ovs);
        } else if (i == 2) {
            obj = DxDJysLV5r.OooOO0((C1302OooO0oo) eyd3oxazgv.BsUTWEAMAI(), DxDJysLV5r.OooO(), r7n8df4ovs);
        } else if (i == 3) {
            obj = DxDJysLV5r.OooOO0((C1304OooOOOo) eyd3oxazgv.BsUTWEAMAI(), DxDJysLV5r.VerbatimTtsAnnotationSaver, r7n8df4ovs);
        } else if (i == 4) {
            obj = eyd3oxazgv.BsUTWEAMAI();
            int i2 = DxDJysLV5r.HISPj7KHQ7;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return OooOO0O.ooOO(annotationType, obj, Integer.valueOf(eyd3oxazgv.R7N8DF4OVS()), Integer.valueOf(eyd3oxazgv.DxDJysLV5r()), eyd3oxazgv.cWbN6pumKk());
    }
}
