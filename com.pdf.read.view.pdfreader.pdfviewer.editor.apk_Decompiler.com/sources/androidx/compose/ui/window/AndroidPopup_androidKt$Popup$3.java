package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.OooO0OO;

final class AndroidPopup_androidKt$Popup$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ SJowARcXwM $popupLayout;
    final /* synthetic */ OooO0OO $properties;
    final /* synthetic */ String $testTag;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$3(SJowARcXwM sJowARcXwM, Function0<Unit> function0, OooO0OO oooO0OO, String str, LayoutDirection layoutDirection) {
        super(0);
        this.$popupLayout = sJowARcXwM;
        this.$onDismissRequest = function0;
        this.$properties = oooO0OO;
        this.$testTag = str;
        this.$layoutDirection = layoutDirection;
    }

    public final void invoke() {
        this.$popupLayout.OooO0o(this.$onDismissRequest, this.$properties, this.$testTag, this.$layoutDirection);
    }
}
