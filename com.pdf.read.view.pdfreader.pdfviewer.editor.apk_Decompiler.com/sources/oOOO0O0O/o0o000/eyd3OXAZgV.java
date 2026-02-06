package oOOO0O0O.o0O000;

import android.view.MotionEvent;
import com.balysv.materialripple.MaterialRippleLayout;

public final class eyd3OXAZgV implements Runnable {
    private final MotionEvent event;
    public final /* synthetic */ MaterialRippleLayout o0000OO0;

    public eyd3OXAZgV(MaterialRippleLayout materialRippleLayout, MotionEvent motionEvent) {
        this.o0000OO0 = materialRippleLayout;
        this.event = motionEvent;
    }

    public final void run() {
        MaterialRippleLayout materialRippleLayout = this.o0000OO0;
        materialRippleLayout.prepressed = false;
        materialRippleLayout.childView.setLongClickable(false);
        materialRippleLayout.childView.onTouchEvent(this.event);
        materialRippleLayout.childView.setPressed(true);
        if (materialRippleLayout.rippleHover) {
            MaterialRippleLayout.DxDJysLV5r(materialRippleLayout);
        }
    }
}
