package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0ooO0.C8629OooO0oO;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

final class JsonNamesMapKt$deserializationNamesMap$1 extends Lambda implements Function0<Map<String, ? extends Integer>> {
    final /* synthetic */ SerialDescriptor $descriptor;
    final /* synthetic */ C8639Wja3o2vx62 $this_deserializationNamesMap;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonNamesMapKt$deserializationNamesMap$1(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.$descriptor = serialDescriptor;
        this.$this_deserializationNamesMap = wja3o2vx62;
    }

    @NotNull
    public final Map<String, Integer> invoke() {
        String str;
        String[] names;
        SerialDescriptor serialDescriptor = this.$descriptor;
        C8639Wja3o2vx62 wja3o2vx62 = this.$this_deserializationNamesMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = wja3o2vx62.eyd3OXAZgV().cWbN6pumKk() && C8255OooO0o0.OooO0o(serialDescriptor.getKind(), C8606OooO00o.HISPj7KHQ7);
        eyd3OXAZgV.R7N8DF4OVS(serialDescriptor, wja3o2vx62);
        int DxDJysLV5r = serialDescriptor.DxDJysLV5r();
        for (int i = 0; i < DxDJysLV5r; i++) {
            ArrayList arrayList = new ArrayList();
            for (Object next : serialDescriptor.R7N8DF4OVS(i)) {
                if (next instanceof C8629OooO0oO) {
                    arrayList.add(next);
                }
            }
            C8629OooO0oO oooO0oO = (C8629OooO0oO) OooOO0.o0000o0(arrayList);
            if (!(oooO0oO == null || (names = oooO0oO.names()) == null)) {
                for (String str2 : names) {
                    if (z) {
                        str2 = str2.toLowerCase(Locale.ROOT);
                        C8255OooO0o0.OooOO0o(str2, "toLowerCase(...)");
                    }
                    eyd3OXAZgV.HISPj7KHQ7(linkedHashMap, serialDescriptor, str2, i);
                }
            }
            if (z) {
                str = serialDescriptor.BsUTWEAMAI(i).toLowerCase(Locale.ROOT);
                C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null) {
                eyd3OXAZgV.HISPj7KHQ7(linkedHashMap, serialDescriptor, str, i);
            }
        }
        return linkedHashMap.isEmpty() ? HISPj7KHQ7.BsUTWEAMAI() : linkedHashMap;
    }
}
