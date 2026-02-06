package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0ooO0.C8630OooO0oo;
import org.jetbrains.annotations.NotNull;

final class JsonNamesMapKt$serializationNamesIndices$1 extends Lambda implements Function0<String[]> {
    final /* synthetic */ C8630OooO0oo $strategy;
    final /* synthetic */ SerialDescriptor $this_serializationNamesIndices;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonNamesMapKt$serializationNamesIndices$1(SerialDescriptor serialDescriptor, C8630OooO0oo oooO0oo) {
        super(0);
        this.$this_serializationNamesIndices = serialDescriptor;
    }

    @NotNull
    public final String[] invoke() {
        int DxDJysLV5r = this.$this_serializationNamesIndices.DxDJysLV5r();
        String[] strArr = new String[DxDJysLV5r];
        if (DxDJysLV5r <= 0) {
            return strArr;
        }
        this.$this_serializationNamesIndices.BsUTWEAMAI(0);
        throw null;
    }
}
