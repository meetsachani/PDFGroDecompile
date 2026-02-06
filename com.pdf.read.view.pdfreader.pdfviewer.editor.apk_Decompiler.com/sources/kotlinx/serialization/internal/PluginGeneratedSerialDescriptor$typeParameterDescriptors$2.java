package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;

final class PluginGeneratedSerialDescriptor$typeParameterDescriptors$2 extends Lambda implements Function0<SerialDescriptor[]> {
    final /* synthetic */ PluginGeneratedSerialDescriptor this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PluginGeneratedSerialDescriptor$typeParameterDescriptors$2(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        super(0);
        this.this$0 = pluginGeneratedSerialDescriptor;
    }

    @NotNull
    public final SerialDescriptor[] invoke() {
        ArrayList arrayList;
        KSerializer[] typeParametersSerializers;
        OooOo OooO00o = this.this$0.generatedSerializer;
        if (OooO00o == null || (typeParametersSerializers = OooO00o.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(typeParametersSerializers.length);
            for (KSerializer descriptor : typeParametersSerializers) {
                arrayList.add(descriptor.getDescriptor());
            }
        }
        return C8690OoooOo0.Wja3o2vx62(arrayList);
    }
}
