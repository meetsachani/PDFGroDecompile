package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import org.jetbrains.annotations.NotNull;

final class EnumDescriptor$elementDescriptors$2 extends Lambda implements Function0<SerialDescriptor[]> {
    final /* synthetic */ int $elementsCount;
    final /* synthetic */ String $name;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnumDescriptor$elementDescriptors$2(int i, String str, HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.$elementsCount = i;
        this.$name = str;
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final SerialDescriptor[] invoke() {
        int i = this.$elementsCount;
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i];
        for (int i2 = 0; i2 < i; i2++) {
            serialDescriptorArr[i2] = Wja3o2vx62.eyd3OXAZgV(this.$name + '.' + this.this$0.BsUTWEAMAI(i2), OooO0OO.DxDJysLV5r, new SerialDescriptor[0], SerialDescriptorsKt$buildSerialDescriptor$1.INSTANCE);
        }
        return serialDescriptorArr;
    }
}
