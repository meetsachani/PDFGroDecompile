package oOOO0O0O.oO0Ooooo;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: oOOO0O0O.oO0Ooooo.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C8066cWbN6pumKk implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Window o0000OO;
    public final /* synthetic */ View o0000OO0;

    public /* synthetic */ C8066cWbN6pumKk(View view, Window window) {
        this.o0000OO0 = view;
        this.o0000OO = window;
    }

    public final void onGlobalLayout() {
        WindowManager.LayoutParams attributes;
        Rect rect = new Rect();
        View view = this.o0000OO0;
        view.getWindowVisibleDisplayFrame(rect);
        int height = view.getHeight();
        int i = (((double) (height - rect.bottom)) > (((double) height) * 0.15d) ? 1 : (((double) (height - rect.bottom)) == (((double) height) * 0.15d) ? 0 : -1));
        Window window = this.o0000OO;
        if (i <= 0) {
            if (window != null) {
                window.setGravity(80);
            }
            if (!(window == null || (attributes = window.getAttributes()) == null)) {
                attributes.y = 0;
            }
        } else if (window != null) {
            window.setGravity(48);
        }
        if (window != null) {
            window.setAttributes(window.getAttributes());
        }
    }
}
