package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import oOOO0O0O.o000O.OooOO0O;
import oOOO0O0O.o000O.OooOOO0;
import oOOO0O0O.o000O0o0.C1409OooO0o0;
import oOOO0O0O.o000O0o0.OyIbF7L6XB;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public class Flow extends OooOOO0 {
    private static final String TAG = "Flow";
    private OyIbF7L6XB mFlow;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void OooO0OO(C1409OooO0o0 oooO0o0, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (oooO0o0 != null) {
            oooO0o0.o00oO0O(mode, size, mode2, size2);
            setMeasuredDimension(oooO0o0.o00Ooo(), oooO0o0.o00Oo0());
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public final void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs, boolean z) {
        this.mFlow.o00O0O(z);
    }

    public final void SJowARcXwM(AttributeSet attributeSet) {
        super.SJowARcXwM(attributeSet);
        this.mFlow = new OyIbF7L6XB();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.mFlow.o0000ooO(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 1) {
                    this.mFlow.o0Oo0oo(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 18) {
                    this.mFlow.o000000(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 19) {
                    this.mFlow.oo0o0Oo(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 2) {
                    this.mFlow.o0O0O00(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 3) {
                    this.mFlow.o000000O(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 4) {
                    this.mFlow.o000OOo(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 5) {
                    this.mFlow.o0OO00O(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 54) {
                    this.mFlow.o000Ooo(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 44) {
                    this.mFlow.o0000o0o(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 53) {
                    this.mFlow.o000O0o(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 38) {
                    this.mFlow.o0000OOo(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 46) {
                    this.mFlow.o0000oO0(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 40) {
                    this.mFlow.o0000Oo(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 48) {
                    this.mFlow.o0000oOo(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 42) {
                    this.mFlow.o0000o0(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 37) {
                    this.mFlow.o0000OOO(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 45) {
                    this.mFlow.o0000o(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 39) {
                    this.mFlow.o0000Oo0(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 47) {
                    this.mFlow.o0000oOO(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 51) {
                    this.mFlow.o000O000(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == 41) {
                    this.mFlow.o0000OoO(obtainStyledAttributes.getInt(index, 2));
                } else if (index == 50) {
                    this.mFlow.o000(obtainStyledAttributes.getInt(index, 2));
                } else if (index == 43) {
                    this.mFlow.o0000o0O(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 52) {
                    this.mFlow.o000OoO(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == 49) {
                    this.mFlow.o0000oo0(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.o0000OOo = this.mFlow;
        OooO0O0();
    }

    public final void onMeasure(int i, int i2) {
        OooO0OO(this.mFlow, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.mFlow.o0000OOO(f);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.mFlow.o0000OOo(i);
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.mFlow.o0000Oo0(f);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.mFlow.o0000Oo(i);
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.mFlow.o0000OoO(i);
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.mFlow.o0000o0(f);
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.mFlow.o0000o0O(i);
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.mFlow.o0000o0o(i);
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.mFlow.o0000o(f);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.mFlow.o0000oO0(i);
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.mFlow.o0000oOO(f);
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.mFlow.o0000oOo(i);
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.mFlow.o0000oo0(i);
        requestLayout();
    }

    public void setOrientation(int i) {
        this.mFlow.o0000ooO(i);
        requestLayout();
    }

    public void setPadding(int i) {
        this.mFlow.o0Oo0oo(i);
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.mFlow.o0OO00O(i);
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.mFlow.o0O0O00(i);
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.mFlow.o000OOo(i);
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.mFlow.o000000O(i);
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.mFlow.o000(i);
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.mFlow.o000O000(f);
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.mFlow.o000OoO(i);
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.mFlow.o000O0o(i);
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.mFlow.o000Ooo(i);
        requestLayout();
    }
}
