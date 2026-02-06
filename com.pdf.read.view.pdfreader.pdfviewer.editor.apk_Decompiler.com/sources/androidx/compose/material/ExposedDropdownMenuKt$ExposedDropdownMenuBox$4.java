package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.OooO0o;

final class ExposedDropdownMenuKt$ExposedDropdownMenuBox$4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ OooO0o $focusRequester;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuKt$ExposedDropdownMenuBox$4(boolean z, OooO0o oooO0o) {
        super(0);
        this.$expanded = z;
        this.$focusRequester = oooO0o;
    }

    public final void invoke() {
        if (this.$expanded) {
            this.$focusRequester.eyd3OXAZgV();
        }
    }
}
