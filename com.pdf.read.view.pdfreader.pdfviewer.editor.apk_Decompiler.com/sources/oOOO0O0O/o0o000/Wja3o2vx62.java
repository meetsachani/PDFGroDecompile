package oOOO0O0O.o0O000;

import android.widget.AdapterView;
import com.balysv.materialripple.MaterialRippleLayout;

public final class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ MaterialRippleLayout o0000OO0;

    public Wja3o2vx62(MaterialRippleLayout materialRippleLayout) {
        this.o0000OO0 = materialRippleLayout;
    }

    public final void run() {
        MaterialRippleLayout materialRippleLayout = this.o0000OO0;
        if (!materialRippleLayout.hasPerformedLongPress) {
            long j = 0;
            if (materialRippleLayout.getParent() instanceof AdapterView) {
                AdapterView adapterView = (AdapterView) materialRippleLayout.getParent();
                int positionForView = adapterView.getPositionForView(materialRippleLayout);
                if (adapterView.getAdapter() != null) {
                    j = adapterView.getAdapter().getItemId(positionForView);
                }
                if (positionForView != -1) {
                    adapterView.performItemClick(materialRippleLayout, positionForView, j);
                }
            } else if (materialRippleLayout.rippleInAdapter) {
                AdapterView OooO0o0 = materialRippleLayout.OooO0o0();
                int positionForView2 = OooO0o0.getPositionForView(materialRippleLayout);
                if (OooO0o0.getAdapter() != null) {
                    j = OooO0o0.getAdapter().getItemId(positionForView2);
                }
                if (positionForView2 != -1) {
                    OooO0o0.performItemClick(materialRippleLayout, positionForView2, j);
                }
            } else {
                materialRippleLayout.childView.performClick();
            }
        }
    }
}
