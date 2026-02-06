package androidx.compose.foundation.layout;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0851OooOOo0;
import oOOO0O0O.OooooOo.C0990OoooO00;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class WindowInsetsHolder$Companion$current$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C0990OoooO00 $insets;
    final /* synthetic */ View $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInsetsHolder$Companion$current$1(C0990OoooO00 ooooO00, View view) {
        super(1);
        this.$insets = ooooO00;
        this.$view = view;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        this.$insets.OooO0oO(this.$view);
        return new C0851OooOOo0(4, this.$insets, this.$view);
    }
}
