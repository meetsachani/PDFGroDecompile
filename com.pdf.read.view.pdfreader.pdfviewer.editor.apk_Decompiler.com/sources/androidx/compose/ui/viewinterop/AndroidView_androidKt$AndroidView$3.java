package androidx.compose.ui.viewinterop;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidView_androidKt$AndroidView$3 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ String $stateKey;
    final /* synthetic */ C1444eyd3OXAZgV $stateRegistry;
    final /* synthetic */ C1211OooOoO0 $viewFactoryHolderRef;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$3(C1444eyd3OXAZgV eyd3oxazgv, String str, C1211OooOoO0 oooOoO0) {
        super(1);
        this.$stateRegistry = eyd3oxazgv;
        this.$stateKey = str;
        this.$viewFactoryHolderRef = oooOoO0;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new HISPj7KHQ7(this.$stateRegistry.HISPj7KHQ7(this.$stateKey, new AndroidView_androidKt$AndroidView$3$valueProvider$1(this.$viewFactoryHolderRef)), 12);
    }
}
