package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0ooO0O.C8748eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

final class TaggedDecoder$decodeNullableSerializableElement$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ C8600HISPj7KHQ7 $deserializer;
    final /* synthetic */ Object $previousValue;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TaggedDecoder$decodeNullableSerializableElement$1(R7N8DF4OVS r7n8df4ovs, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        super(0);
        this.this$0 = r7n8df4ovs;
        this.$deserializer = hISPj7KHQ7;
        this.$previousValue = obj;
    }

    @Nullable
    public final Object invoke() {
        R7N8DF4OVS r7n8df4ovs = this.this$0;
        C8600HISPj7KHQ7 hISPj7KHQ7 = this.$deserializer;
        if (!hISPj7KHQ7.getDescriptor().Wja3o2vx62() && !r7n8df4ovs.OooOo00()) {
            return null;
        }
        r7n8df4ovs.getClass();
        return DxDJysLV5r.OooO0OO((C8748eyd3OXAZgV) r7n8df4ovs, hISPj7KHQ7);
    }
}
