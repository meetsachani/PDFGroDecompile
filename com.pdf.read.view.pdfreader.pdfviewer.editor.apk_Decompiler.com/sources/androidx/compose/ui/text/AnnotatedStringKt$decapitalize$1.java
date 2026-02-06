package androidx.compose.ui.text;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooO;
import oOOO0O0O.o0000ooO.C1395DxDJysLV5r;
import oOOO0O0O.o0000ooO.C1397R7N8DF4OVS;
import oOOO0O0O.o0000ooO.C1398Wja3o2vx62;
import oOOO0O0O.o0000ooO.C1399eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AnnotatedStringKt$decapitalize$1 extends Lambda implements Function3<String, Integer, Integer, String> {
    final /* synthetic */ C1399eyd3OXAZgV $localeList;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnnotatedStringKt$decapitalize$1(C1399eyd3OXAZgV eyd3oxazgv) {
        super(3);
        this.$localeList = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    public final String invoke(String str, int i, int i2) {
        C1398Wja3o2vx62 HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "str");
        if (i == 0) {
            String substring = str.substring(i, i2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            C1399eyd3OXAZgV eyd3oxazgv = this.$localeList;
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "localeList");
            if (eyd3oxazgv.isEmpty()) {
                HISPj7KHQ7 = new C1398Wja3o2vx62((C1395DxDJysLV5r) C1397R7N8DF4OVS.HISPj7KHQ7().Wja3o2vx62().get(0));
            } else {
                HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            }
            return OooO.Wja3o2vx62(substring, HISPj7KHQ7);
        }
        String substring2 = str.substring(i, i2);
        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring2;
    }
}
