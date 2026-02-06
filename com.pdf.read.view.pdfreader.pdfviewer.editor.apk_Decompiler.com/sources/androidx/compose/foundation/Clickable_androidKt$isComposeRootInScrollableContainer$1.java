package androidx.compose.foundation;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class Clickable_androidKt$isComposeRootInScrollableContainer$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ View $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Clickable_androidKt$isComposeRootInScrollableContainer$1(View view) {
        super(0);
        this.$view = view;
    }

    public final Boolean invoke() {
        boolean z;
        View view = this.$view;
        int i = DxDJysLV5r.HISPj7KHQ7;
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null || !(parent instanceof ViewGroup)) {
                z = false;
            } else {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
