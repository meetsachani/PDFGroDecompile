package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

final class EnumSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    final /* synthetic */ String $serialName;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnumSerializer$descriptor$2(Wja3o2vx62 wja3o2vx62, String str) {
        super(0);
        this.this$0 = wja3o2vx62;
        this.$serialName = str;
    }

    @NotNull
    public final SerialDescriptor invoke() {
        SerialDescriptor Wja3o2vx62 = this.this$0.overriddenDescriptor;
        return Wja3o2vx62 == null ? Wja3o2vx62.HISPj7KHQ7(this.this$0, this.$serialName) : Wja3o2vx62;
    }
}
