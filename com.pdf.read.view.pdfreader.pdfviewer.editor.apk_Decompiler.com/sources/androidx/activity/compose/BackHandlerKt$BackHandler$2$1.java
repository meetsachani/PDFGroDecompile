package androidx.activity.compose;

import androidx.activity.DxDJysLV5r;
import androidx.lifecycle.LifecycleOwner;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo00O.C0604Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;

final class BackHandlerKt$BackHandler$2$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C0604Wja3o2vx62 $backCallback;
    final /* synthetic */ DxDJysLV5r $backDispatcher;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackHandlerKt$BackHandler$2$1(DxDJysLV5r dxDJysLV5r, LifecycleOwner lifecycleOwner, C0604Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$backDispatcher = dxDJysLV5r;
        this.$lifecycleOwner = lifecycleOwner;
        this.$backCallback = wja3o2vx62;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        this.$backDispatcher.R7N8DF4OVS(this.$lifecycleOwner, this.$backCallback);
        return new HISPj7KHQ7(this.$backCallback, 2);
    }
}
