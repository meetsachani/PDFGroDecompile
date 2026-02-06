package androidx.collection;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class ScatterSet$toString$1 extends Lambda implements Function1<Object, CharSequence> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScatterSet$toString$1(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.this$0 = wja3o2vx62;
    }

    public final CharSequence invoke(Object obj) {
        if (obj == this.this$0) {
            return "(this)";
        }
        return String.valueOf(obj);
    }
}
