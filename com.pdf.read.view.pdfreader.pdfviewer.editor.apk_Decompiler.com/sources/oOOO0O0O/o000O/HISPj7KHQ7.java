package oOOO0O0O.o000O;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import oOOO0O0O.o000O0o0.C1407HISPj7KHQ7;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public final class HISPj7KHQ7 extends eyd3OXAZgV {
    private C1407HISPj7KHQ7 mBarrier;
    private int mIndicatedType;
    private int mResolvedType;

    public final void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs, boolean z) {
        int i = this.mIndicatedType;
        this.mResolvedType = i;
        if (z) {
            if (i == 5) {
                this.mResolvedType = 1;
            } else if (i == 6) {
                this.mResolvedType = 0;
            }
        } else if (i == 5) {
            this.mResolvedType = 0;
        } else if (i == 6) {
            this.mResolvedType = 1;
        }
        if (r7n8df4ovs instanceof C1407HISPj7KHQ7) {
            ((C1407HISPj7KHQ7) r7n8df4ovs).o00oO0O(this.mResolvedType);
        }
    }

    public final void SJowARcXwM(AttributeSet attributeSet) {
        super.SJowARcXwM(attributeSet);
        this.mBarrier = new C1407HISPj7KHQ7();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.Wja3o2vx62);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 26) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.mBarrier.o00oO0o(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == 27) {
                    this.mBarrier.o0ooOO0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.o0000OOo = this.mBarrier;
        OooO0O0();
    }

    public boolean getAllowsGoneWidget() {
        return this.mBarrier.o00Oo0();
    }

    public int getMargin() {
        return this.mBarrier.o00o0O();
    }

    public int getType() {
        return this.mIndicatedType;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.mBarrier.o00oO0o(z);
    }

    public void setDpMargin(int i) {
        C1407HISPj7KHQ7 hISPj7KHQ7 = this.mBarrier;
        hISPj7KHQ7.o0ooOO0((int) ((((float) i) * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.mBarrier.o0ooOO0(i);
    }

    public void setType(int i) {
        this.mIndicatedType = i;
    }
}
