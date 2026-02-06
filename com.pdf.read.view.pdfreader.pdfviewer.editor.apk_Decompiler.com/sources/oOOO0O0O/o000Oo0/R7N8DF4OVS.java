package oOOO0O0O.o000oo0;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;

public final class R7N8DF4OVS extends C1604cWbN6pumKk {
    public final /* synthetic */ DrawerLayout HISPj7KHQ7;
    private final int mAbsGravity;
    private C1602SJowARcXwM mDragger;
    private final Runnable mPeekRunnable = new C0404OooO0Oo((Object) this, 13);

    public R7N8DF4OVS(DrawerLayout drawerLayout, int i) {
        this.HISPj7KHQ7 = drawerLayout;
        this.mAbsGravity = i;
    }

    public final void BsUTWEAMAI(int i, int i2) {
        int i3 = i & 1;
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        View R7N8DF4OVS = i3 == 1 ? drawerLayout.R7N8DF4OVS(3) : drawerLayout.R7N8DF4OVS(5);
        if (R7N8DF4OVS != null && drawerLayout.OyIbF7L6XB(R7N8DF4OVS) == 0) {
            this.mDragger.Wja3o2vx62(i2, R7N8DF4OVS);
        }
    }

    public final int HISPj7KHQ7(int i, View view) {
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        if (drawerLayout.eyd3OXAZgV(3, view)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    public final void OooO00o(View view, float f, float f2) {
        int i;
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        drawerLayout.getClass();
        float f3 = ((BsUTWEAMAI) view.getLayoutParams()).Wja3o2vx62;
        int width = view.getWidth();
        if (drawerLayout.eyd3OXAZgV(3, view)) {
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            i = (i2 > 0 || (i2 == 0 && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.mDragger.OooOOo(i, view.getTop());
        drawerLayout.invalidate();
    }

    public final boolean OooO0O0(int i, View view) {
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        drawerLayout.getClass();
        return DrawerLayout.OooO0o(view) && drawerLayout.eyd3OXAZgV(this.mAbsGravity, view) && drawerLayout.OyIbF7L6XB(view) == 0;
    }

    public final void OooO0OO() {
        View view;
        int i;
        int OooO0o0 = this.mDragger.OooO0o0();
        int i2 = 0;
        int i3 = 3;
        boolean z = this.mAbsGravity == 3;
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        if (z) {
            view = drawerLayout.R7N8DF4OVS(3);
            if (view != null) {
                i2 = -view.getWidth();
            }
            i = i2 + OooO0o0;
        } else {
            view = drawerLayout.R7N8DF4OVS(5);
            i = drawerLayout.getWidth() - OooO0o0;
        }
        if (view == null) {
            return;
        }
        if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && drawerLayout.OyIbF7L6XB(view) == 0) {
            this.mDragger.OooOo00(i, view, view.getTop());
            ((BsUTWEAMAI) view.getLayoutParams()).eyd3OXAZgV = true;
            drawerLayout.invalidate();
            if (this.mAbsGravity == 3) {
                i3 = 5;
            }
            View R7N8DF4OVS = drawerLayout.R7N8DF4OVS(i3);
            if (R7N8DF4OVS != null) {
                drawerLayout.DxDJysLV5r(R7N8DF4OVS, true);
            }
            drawerLayout.Wja3o2vx62();
        }
    }

    public final void OooO0Oo() {
        this.HISPj7KHQ7.removeCallbacks(this.mPeekRunnable);
    }

    public final void OooO0o0(C1602SJowARcXwM sJowARcXwM) {
        this.mDragger = sJowARcXwM;
    }

    public final void OyIbF7L6XB(int i, View view, int i2) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        float width2 = (drawerLayout.eyd3OXAZgV(3, view) ? (float) (i + width) : (float) (drawerLayout.getWidth() - i)) / ((float) width);
        drawerLayout.OooOO0O(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    public final void R7N8DF4OVS() {
        this.HISPj7KHQ7.postDelayed(this.mPeekRunnable, 160);
    }

    public final void SJowARcXwM(int i) {
        this.HISPj7KHQ7.OooOOO(i, this.mDragger.OooO0OO());
    }

    public final int Wja3o2vx62(int i, View view) {
        return view.getTop();
    }

    public final void cWbN6pumKk(int i, View view) {
        ((BsUTWEAMAI) view.getLayoutParams()).eyd3OXAZgV = false;
        int i2 = 3;
        if (this.mAbsGravity == 3) {
            i2 = 5;
        }
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        View R7N8DF4OVS = drawerLayout.R7N8DF4OVS(i2);
        if (R7N8DF4OVS != null) {
            drawerLayout.DxDJysLV5r(R7N8DF4OVS, true);
        }
    }

    public final int eyd3OXAZgV(View view) {
        this.HISPj7KHQ7.getClass();
        if (DrawerLayout.OooO0o(view)) {
            return view.getWidth();
        }
        return 0;
    }
}
