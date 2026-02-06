package androidx.compose.ui.text.input;

import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldValue$Companion$Saver$2 extends Lambda implements Function1<Object, Wja3o2vx62> {
    public static final TextFieldValue$Companion$Saver$2 INSTANCE = new TextFieldValue$Companion$Saver$2();

    public TextFieldValue$Companion$Saver$2() {
        super(1);
    }

    public final Wja3o2vx62 invoke(Object obj) {
        DxDJysLV5r dxDJysLV5r;
        OooOOO0 oooOOO0;
        C8255OooO0o0.OooOOO0(obj, "it");
        List list = (List) obj;
        Object obj2 = list.get(0);
        C1439BsUTWEAMAI DxDJysLV5r = androidx.compose.ui.text.DxDJysLV5r.DxDJysLV5r();
        Boolean bool = Boolean.FALSE;
        if (!C8255OooO0o0.OooO0o(obj2, bool) && obj2 != null) {
            dxDJysLV5r = (DxDJysLV5r) ((Function1) ((Wja3o2vx62) DxDJysLV5r).o0000OOO).invoke(obj2);
        } else {
            dxDJysLV5r = null;
        }
        C8255OooO0o0.OooOO0(dxDJysLV5r);
        Object obj3 = list.get(1);
        int i = OooOOO0.HISPj7KHQ7;
        C1439BsUTWEAMAI OooO0Oo = androidx.compose.ui.text.DxDJysLV5r.OooO0Oo();
        if (!C8255OooO0o0.OooO0o(obj3, bool) && obj3 != null) {
            oooOOO0 = (OooOOO0) ((Function1) ((Wja3o2vx62) OooO0Oo).o0000OOO).invoke(obj3);
        } else {
            oooOOO0 = null;
        }
        C8255OooO0o0.OooOO0(oooOOO0);
        return new Wja3o2vx62(dxDJysLV5r, oooOOO0.SJowARcXwM(), (OooOOO0) null);
    }
}
