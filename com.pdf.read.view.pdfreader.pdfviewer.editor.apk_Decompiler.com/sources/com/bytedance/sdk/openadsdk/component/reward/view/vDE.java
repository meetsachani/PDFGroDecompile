package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.eV.Eq;

public class vDE extends Eq {
    private float EM;
    private Eq Eq;
    private final boolean Is;
    private boolean bTR;
    private float eV;
    private Da rJU;
    private final boolean vDE;

    public vDE(@NonNull Context context, boolean z, boolean z2, final int i) {
        super(context);
        this.Is = z;
        this.vDE = z2;
        if (!z) {
            this.Eq = new Eq(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            addView(this.Eq, layoutParams);
            this.Eq.setOutlineProvider(new ViewOutlineProvider() {
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) i);
                }
            });
            this.Eq.setClipToOutline(true);
            return;
        }
        setOutlineProvider(new ViewOutlineProvider() {
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) i);
            }
        });
        setClipToOutline(true);
    }

    public void Is(VH vh, FrameLayout.LayoutParams layoutParams) {
        Eq eq = this.Eq;
        if (eq != null) {
            eq.addView(vh, layoutParams);
        } else {
            addView(vh, layoutParams);
        }
    }

    public void onAttachedToWindow() {
        Da da;
        Is hi;
        super.onAttachedToWindow();
        if (!this.bTR && (da = this.rJU) != null && (hi = da.hi()) != null) {
            hi.zN.vDE(true);
            this.bTR = true;
        }
    }

    public void onDetachedFromWindow() {
        Da da;
        Is hi;
        super.onDetachedFromWindow();
        if (this.bTR && (da = this.rJU) != null && (hi = da.hi()) != null) {
            hi.zN.vDE(false);
            this.bTR = false;
        }
    }

    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.vDE) {
            float f = this.EM;
            if (f > 0.0f) {
                int max = Math.max(0, (size - ((int) (((float) size2) * f))) / 2);
                setPadding(max, 0, max, 0);
            } else {
                float f2 = this.eV;
                if (f2 > 0.0f) {
                    int max2 = Math.max(0, (size - ((int) (((float) size) * f2))) / 2);
                    setPadding(max2, 0, max2, 0);
                }
            }
        } else if (this.Is) {
            float f3 = this.EM;
            if (f3 > 0.0f) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (((float) size) / f3), 1073741824);
            } else {
                float f4 = this.eV;
                if (f4 > 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (((float) size2) * f4), 1073741824);
                }
            }
        } else {
            float f5 = this.EM;
            if (f5 > 0.0f) {
                int max3 = Math.max(0, (size - ((int) (((float) size2) * f5))) / 2);
                setPadding(max3, 0, max3, 0);
            } else {
                float f6 = this.eV;
                if (f6 > 0.0f) {
                    int max4 = Math.max(0, (size - ((int) (((float) size) * f6))) / 2);
                    setPadding(max4, 0, max4, 0);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void onWindowFocusChanged(boolean z) {
        Da da;
        Is hi;
        super.onWindowFocusChanged(z);
        if (this.bTR != z && (da = this.rJU) != null && (hi = da.hi()) != null) {
            hi.zN.vDE(z);
        }
    }

    public void setScene(Da da) {
        this.rJU = da;
    }

    public void setWidthAndHeightRatio(float f) {
        this.EM = f;
    }

    public void setWidthOrHeightInParentRatio(float f) {
        this.eV = f;
    }

    public void Is() {
        Eq eq = this.Eq;
        if (eq != null) {
            eq.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
