package io.ktor.http;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class CodecsKt$encodeURLParameter$1$1 extends Lambda implements Function1<Byte, Unit> {
    final /* synthetic */ boolean $spaceToPlus;
    final /* synthetic */ StringBuilder $this_buildString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CodecsKt$encodeURLParameter$1$1(StringBuilder sb, boolean z) {
        super(1);
        this.$this_buildString = sb;
        this.$spaceToPlus = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).byteValue());
        return Unit.INSTANCE;
    }

    public final void invoke(byte b2) {
        if (HISPj7KHQ7.URL_ALPHABET.contains(Byte.valueOf(b2)) || HISPj7KHQ7.SPECIAL_SYMBOLS.contains(Byte.valueOf(b2))) {
            this.$this_buildString.append((char) b2);
        } else if (!this.$spaceToPlus || b2 != 32) {
            this.$this_buildString.append(HISPj7KHQ7.DxDJysLV5r(b2));
        } else {
            this.$this_buildString.append('+');
        }
    }
}
