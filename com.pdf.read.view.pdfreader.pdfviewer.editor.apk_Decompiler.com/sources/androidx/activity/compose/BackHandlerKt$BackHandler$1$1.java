package androidx.activity.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo00O.C0604Wja3o2vx62;

final class BackHandlerKt$BackHandler$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C0604Wja3o2vx62 $backCallback;
    final /* synthetic */ boolean $enabled;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackHandlerKt$BackHandler$1$1(C0604Wja3o2vx62 wja3o2vx62, boolean z) {
        super(0);
        this.$backCallback = wja3o2vx62;
        this.$enabled = z;
    }

    public final void invoke() {
        this.$backCallback.OooO00o(this.$enabled);
    }
}
