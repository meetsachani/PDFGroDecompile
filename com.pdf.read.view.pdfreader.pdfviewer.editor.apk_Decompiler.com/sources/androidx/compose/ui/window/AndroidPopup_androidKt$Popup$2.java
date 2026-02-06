package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.OooO0OO;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidPopup_androidKt$Popup$2 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ SJowARcXwM $popupLayout;
    final /* synthetic */ OooO0OO $properties;
    final /* synthetic */ String $testTag;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$2(SJowARcXwM sJowARcXwM, Function0<Unit> function0, OooO0OO oooO0OO, String str, LayoutDirection layoutDirection) {
        super(1);
        this.$popupLayout = sJowARcXwM;
        this.$onDismissRequest = function0;
        this.$properties = oooO0OO;
        this.$testTag = str;
        this.$layoutDirection = layoutDirection;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        this.$popupLayout.OooO0o0();
        this.$popupLayout.OooO0o(this.$onDismissRequest, this.$properties, this.$testTag, this.$layoutDirection);
        return new HISPj7KHQ7(this.$popupLayout, 11);
    }
}
