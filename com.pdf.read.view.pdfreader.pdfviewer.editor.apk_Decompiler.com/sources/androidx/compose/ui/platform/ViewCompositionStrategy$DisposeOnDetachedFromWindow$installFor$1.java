package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Oo0.C1263Oooooo;

final class ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C1263Oooooo $listener;
    final /* synthetic */ HISPj7KHQ7 $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$1(HISPj7KHQ7 hISPj7KHQ7, C1263Oooooo oooooo) {
        super(0);
        this.$view = hISPj7KHQ7;
    }

    public final void invoke() {
        this.$view.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) null);
    }
}
