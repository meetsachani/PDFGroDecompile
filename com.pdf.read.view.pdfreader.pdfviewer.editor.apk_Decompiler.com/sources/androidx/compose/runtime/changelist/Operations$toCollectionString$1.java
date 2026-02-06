package androidx.compose.runtime.changelist;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class Operations$toCollectionString$1 extends Lambda implements Function1<Object, CharSequence> {
    final /* synthetic */ String $linePrefix;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Operations$toCollectionString$1(HISPj7KHQ7 hISPj7KHQ7, String str) {
        super(1);
        this.this$0 = hISPj7KHQ7;
        this.$linePrefix = str;
    }

    public final CharSequence invoke(Object obj) {
        return this.this$0.OooO0o(obj, this.$linePrefix);
    }
}
