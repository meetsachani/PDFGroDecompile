package oOOO0O0O.o0Ooo000;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: oOOO0O0O.o0Ooo000.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5321HISPj7KHQ7 extends C5322Wja3o2vx62 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final SideSheetBehavior Wja3o2vx62;

    public /* synthetic */ C5321HISPj7KHQ7(SideSheetBehavior sideSheetBehavior, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = sideSheetBehavior;
    }

    public final int BsUTWEAMAI() {
        switch (this.HISPj7KHQ7) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.Wja3o2vx62;
                return (-sideSheetBehavior.OooOo0o()) - sideSheetBehavior.OooOoO();
            default:
                return this.Wja3o2vx62.OooOoo0();
        }
    }

    public final int DxDJysLV5r() {
        switch (this.HISPj7KHQ7) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.Wja3o2vx62;
                return Math.max(0, sideSheetBehavior.OooOoO() + sideSheetBehavior.OooOoOO());
            default:
                SideSheetBehavior sideSheetBehavior2 = this.Wja3o2vx62;
                return Math.max(0, (sideSheetBehavior2.OooOoo0() - sideSheetBehavior2.OooOo0o()) - sideSheetBehavior2.OooOoO());
        }
    }

    public final int HISPj7KHQ7(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final int OooO00o() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    public final boolean OooO0O0(float f) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return f > 0.0f;
            default:
                return f < 0.0f;
        }
    }

    public final boolean OooO0OO(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return view.getRight() < (DxDJysLV5r() - BsUTWEAMAI()) / 2;
            default:
                return view.getLeft() > (DxDJysLV5r() + this.Wja3o2vx62.OooOoo0()) / 2;
        }
    }

    public final boolean OooO0Oo(float f, float f2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (Math.abs(f) > Math.abs(f2)) {
                    float abs = Math.abs(f);
                    this.Wja3o2vx62.getClass();
                    if (abs > ((float) 500)) {
                        return true;
                    }
                }
                return false;
            default:
                if (Math.abs(f) > Math.abs(f2)) {
                    float abs2 = Math.abs(f);
                    this.Wja3o2vx62.getClass();
                    if (abs2 > ((float) 500)) {
                        return true;
                    }
                }
                return false;
        }
    }

    public final void OooO0o(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                marginLayoutParams.leftMargin = i;
                return;
            default:
                marginLayoutParams.rightMargin = i;
                return;
        }
    }

    public final boolean OooO0o0(View view, float f) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Math.abs((this.Wja3o2vx62.OooOoO0() * f) + ((float) view.getLeft())) > 0.5f;
            default:
                return Math.abs((this.Wja3o2vx62.OooOoO0() * f) + ((float) view.getRight())) > 0.5f;
        }
    }

    public final void OooO0oO(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (i <= this.Wja3o2vx62.OooOoo0()) {
                    marginLayoutParams.leftMargin = i2;
                    return;
                }
                return;
            default:
                int OooOoo0 = this.Wja3o2vx62.OooOoo0();
                if (i <= OooOoo0) {
                    marginLayoutParams.rightMargin = OooOoo0 - i;
                    return;
                }
                return;
        }
    }

    public final int OyIbF7L6XB(CoordinatorLayout coordinatorLayout) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    public final int R7N8DF4OVS() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.OooOoO();
            default:
                return this.Wja3o2vx62.OooOoo0();
        }
    }

    public final int SJowARcXwM(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.OooOoO() + view.getRight();
            default:
                return view.getLeft() - this.Wja3o2vx62.OooOoO();
        }
    }

    public final float Wja3o2vx62(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                float BsUTWEAMAI = (float) BsUTWEAMAI();
                return (((float) i) - BsUTWEAMAI) / (((float) DxDJysLV5r()) - BsUTWEAMAI);
            default:
                float OooOoo0 = (float) this.Wja3o2vx62.OooOoo0();
                return (OooOoo0 - ((float) i)) / (OooOoo0 - ((float) DxDJysLV5r()));
        }
    }

    public final int cWbN6pumKk() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return -this.Wja3o2vx62.OooOo0o();
            default:
                return DxDJysLV5r();
        }
    }

    public final int eyd3OXAZgV(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }
}
