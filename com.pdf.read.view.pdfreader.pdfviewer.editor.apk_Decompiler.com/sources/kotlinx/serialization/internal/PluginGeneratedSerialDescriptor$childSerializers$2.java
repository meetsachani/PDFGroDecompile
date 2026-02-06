package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;

final class PluginGeneratedSerialDescriptor$childSerializers$2 extends Lambda implements Function0<KSerializer[]> {
    final /* synthetic */ PluginGeneratedSerialDescriptor this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PluginGeneratedSerialDescriptor$childSerializers$2(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        super(0);
        this.this$0 = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r0.childSerializers();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlinx.serialization.KSerializer[] invoke() {
        /*
            r1 = this;
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r0 = r1.this$0
            oOOO0O0O.oO0ooO00.OooOo r0 = r0.generatedSerializer
            if (r0 == 0) goto L_0x000e
            kotlinx.serialization.KSerializer[] r0 = r0.childSerializers()
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            kotlinx.serialization.KSerializer[] r0 = oOOO0O0O.oO0ooO00.C8691OoooOoO.HISPj7KHQ7
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$childSerializers$2.invoke():kotlinx.serialization.KSerializer[]");
    }
}
