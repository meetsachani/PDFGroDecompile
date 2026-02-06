package androidx.compose.ui.text;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class JvmAnnotatedString_jvmKt$transform$1 extends Lambda implements Function1<List<? extends Integer>, Integer> {
    final /* synthetic */ Map<Integer, Integer> $offsetMap;
    final /* synthetic */ Ref$ObjectRef<String> $resultStr;
    final /* synthetic */ DxDJysLV5r $this_transform;
    final /* synthetic */ Function3<String, Integer, Integer, String> $transform;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JvmAnnotatedString_jvmKt$transform$1(Ref$ObjectRef<String> ref$ObjectRef, Function3<? super String, ? super Integer, ? super Integer, String> function3, DxDJysLV5r dxDJysLV5r, Map<Integer, Integer> map) {
        super(1);
        this.$resultStr = ref$ObjectRef;
        this.$transform = function3;
        this.$this_transform = dxDJysLV5r;
        this.$offsetMap = map;
    }

    public final Integer invoke(List<Integer> list) {
        C8255OooO0o0.OooOOO0(list, "<name for destructuring parameter 0>");
        int intValue = list.get(0).intValue();
        int intValue2 = list.get(1).intValue();
        Ref$ObjectRef<String> ref$ObjectRef = this.$resultStr;
        ref$ObjectRef.element = ((String) this.$resultStr.element) + this.$transform.invoke(this.$this_transform.BsUTWEAMAI(), Integer.valueOf(intValue), Integer.valueOf(intValue2));
        return this.$offsetMap.put(Integer.valueOf(intValue2), Integer.valueOf(((String) this.$resultStr.element).length()));
    }
}
