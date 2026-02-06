package androidx.compose.ui.platform;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Oo0.C1241Oooo00o;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C1241Oooo00o $saveableStateRegistry;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2(C1241Oooo00o oooo00o) {
        super(1);
        this.$saveableStateRegistry = oooo00o;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new HISPj7KHQ7(this.$saveableStateRegistry, 9);
    }
}
