package androidx.compose.ui.platform;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0851OooOOo0;
import oOOO0O0O.o0000Oo0.C1228OooOOoo;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidCompositionLocals_androidKt$obtainImageVectorCache$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C1228OooOOoo $callbacks;
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidCompositionLocals_androidKt$obtainImageVectorCache$1(Context context, C1228OooOOoo oooOOoo) {
        super(1);
        this.$context = context;
        this.$callbacks = oooOOoo;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        this.$context.getApplicationContext().registerComponentCallbacks(this.$callbacks);
        return new C0851OooOOo0(6, this.$context, this.$callbacks);
    }
}
