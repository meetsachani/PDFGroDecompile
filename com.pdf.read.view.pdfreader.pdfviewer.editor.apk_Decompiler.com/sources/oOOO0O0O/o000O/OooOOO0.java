package oOOO0O0O.o000O;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import oOOO0O0O.o000O0o0.C1409OooO0o0;

public abstract class OooOOO0 extends eyd3OXAZgV {
    private boolean mApplyElevationOnAttach;
    private boolean mApplyVisibilityOnAttach;

    public abstract void OooO0OO(C1409OooO0o0 oooO0o0, int i, int i2);

    public final void R7N8DF4OVS(ConstraintLayout constraintLayout) {
        BsUTWEAMAI(constraintLayout);
    }

    public void SJowARcXwM(AttributeSet attributeSet) {
        super.SJowARcXwM(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.mApplyVisibilityOnAttach = true;
                } else if (index == 22) {
                    this.mApplyElevationOnAttach = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.o0000OO; i++) {
                    View view = (View) constraintLayout.o0000OO0.get(this.o0000OO0[i]);
                    if (view != null) {
                        if (this.mApplyVisibilityOnAttach) {
                            view.setVisibility(visibility);
                        }
                        if (this.mApplyElevationOnAttach && elevation > 0.0f) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        DxDJysLV5r();
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        DxDJysLV5r();
    }
}
