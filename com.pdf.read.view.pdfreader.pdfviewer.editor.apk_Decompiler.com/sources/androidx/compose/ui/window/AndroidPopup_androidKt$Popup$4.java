package androidx.compose.ui.window;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidPopup_androidKt$Popup$4 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ SJowARcXwM $popupLayout;
    final /* synthetic */ OooO0O0 $popupPositionProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$4(SJowARcXwM sJowARcXwM, OooO0O0 oooO0O0) {
        super(1);
        this.$popupLayout = sJowARcXwM;
        this.$popupPositionProvider = oooO0O0;
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.o00oO0o.OooOo00, java.lang.Object] */
    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        this.$popupLayout.setPositionProvider(this.$popupPositionProvider);
        this.$popupLayout.OooO();
        return new Object();
    }
}
