package oOOO0O0O.oO0OOo0o;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OoOoO.C7979BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO0OOo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C7878eyd3OXAZgV extends C7877Wja3o2vx62 {
    public TextView o0000OOo;
    public ImageView o0000Oo;
    public ImageView o0000Oo0;
    public C3471R7N8DF4OVS o0000OoO;
    public boolean o0000o;
    public C7876HISPj7KHQ7 o0000o0;
    public C7875DxDJysLV5r o0000o0O;
    public boolean o0000o0o;
    public int o0000oO0;
    public int o0000oOO;
    public int o0000oOo;
    public int o0000oo0;
    public int o0000ooO;

    public final void HISPj7KHQ7(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        Wja3o2vx62(cwbn6pumkk, i, i2);
    }

    public final void R7N8DF4OVS(C3471R7N8DF4OVS r7n8df4ovs, int i, int i2) {
        this.o0000OoO = r7n8df4ovs;
        r7n8df4ovs.OooOOOo(this, this.o0000oO0);
    }

    public final void Wja3o2vx62(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        ImageView imageView = this.o0000Oo;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.o0000Oo.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.o0000Oo0;
        ImageView imageView2 = this.o0000Oo;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.o0000Oo.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        if (this.o0000ooO == 0) {
            this.o0000oOo = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.o0000oo0 = paddingBottom;
            if (this.o0000oOo == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.o0000oOo;
                if (i3 == 0) {
                    i3 = HISPj7KHQ7.eyd3OXAZgV(20.0f);
                }
                this.o0000oOo = i3;
                int i4 = this.o0000oo0;
                if (i4 == 0) {
                    i4 = HISPj7KHQ7.eyd3OXAZgV(20.0f);
                }
                this.o0000oo0 = i4;
                setPadding(paddingLeft, this.o0000oOo, paddingRight, i4);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.o0000ooO;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.o0000oOo, getPaddingRight(), this.o0000oo0);
        }
        super.onMeasure(i, i2);
        if (this.o0000ooO == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.o0000ooO < measuredHeight) {
                    this.o0000ooO = measuredHeight;
                }
            }
        }
    }

    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.o0000o) {
                int i = iArr[0];
                this.o0000o = true;
                this.o0000oO0 = i;
                C3471R7N8DF4OVS r7n8df4ovs = this.o0000OoO;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.OooOOOo(this, i);
                }
                this.o0000o = false;
            }
            if (!this.o0000o0o) {
                if (iArr.length > 1) {
                    ((C7979BsUTWEAMAI) this).OooO00o(iArr[1]);
                } else {
                    int i2 = -1;
                    if (iArr[0] == -1) {
                        i2 = -10066330;
                    }
                    ((C7979BsUTWEAMAI) this).OooO00o(i2);
                }
                this.o0000o0o = false;
            }
        }
    }
}
