package io.ktor.http;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class CodecsKt$encodeURLQueryComponent$1$1 extends Lambda implements Function1<Byte, Unit> {
    final /* synthetic */ boolean $encodeFull;
    final /* synthetic */ boolean $spaceToPlus;
    final /* synthetic */ StringBuilder $this_buildString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CodecsKt$encodeURLQueryComponent$1$1(boolean z, StringBuilder sb, boolean z2) {
        super(1);
        this.$spaceToPlus = z;
        this.$this_buildString = sb;
        this.$encodeFull = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).byteValue());
        return Unit.INSTANCE;
    }

    public final void invoke(byte b2) {
        if (b2 == 32) {
            if (this.$spaceToPlus) {
                this.$this_buildString.append('+');
            } else {
                this.$this_buildString.append("%20");
            }
        } else if (HISPj7KHQ7.URL_ALPHABET.contains(Byte.valueOf(b2)) || (!this.$encodeFull && HISPj7KHQ7.URL_PROTOCOL_PART.contains(Byte.valueOf(b2)))) {
            this.$this_buildString.append((char) b2);
        } else {
            this.$this_buildString.append(HISPj7KHQ7.DxDJysLV5r(b2));
        }
    }
}
