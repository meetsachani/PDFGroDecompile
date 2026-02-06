package oOOO0O0O.o00OoO;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.C0369OooO0o0;

/* renamed from: oOOO0O0O.o00OoO.OoooO  reason: case insensitive filesystem */
public final class C2420OoooO extends C2424OoooOO0 {
    public final /* synthetic */ int eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2420OoooO(C0369OooO0o0 oooO0o0, int i) {
        super(oooO0o0);
        this.eyd3OXAZgV = i;
    }

    public final int BsUTWEAMAI(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getDecoratedLeft(view) - ((C2435Oooooo) view.getLayoutParams()).leftMargin;
            default:
                return this.HISPj7KHQ7.getDecoratedTop(view) - ((C2435Oooooo) view.getLayoutParams()).topMargin;
        }
    }

    public final int DxDJysLV5r(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredHeight(view) + oooooo.topMargin + oooooo.bottomMargin;
            default:
                C2435Oooooo oooooo2 = (C2435Oooooo) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredWidth(view) + oooooo2.leftMargin + oooooo2.rightMargin;
        }
    }

    public final int OooO00o() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getHeightMode();
            default:
                return this.HISPj7KHQ7.getWidthMode();
        }
    }

    public final int OooO0O0() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getPaddingLeft();
            default:
                return this.HISPj7KHQ7.getPaddingTop();
        }
    }

    public final int OooO0OO() {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0369OooO0o0 oooO0o0 = this.HISPj7KHQ7;
                return (oooO0o0.getWidth() - oooO0o0.getPaddingLeft()) - oooO0o0.getPaddingRight();
            default:
                C0369OooO0o0 oooO0o02 = this.HISPj7KHQ7;
                return (oooO0o02.getHeight() - oooO0o02.getPaddingTop()) - oooO0o02.getPaddingBottom();
        }
    }

    public final int OooO0o(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0369OooO0o0 oooO0o0 = this.HISPj7KHQ7;
                Rect rect = this.Wja3o2vx62;
                oooO0o0.getTransformedBoundingBox(view, true, rect);
                return rect.left;
            default:
                C0369OooO0o0 oooO0o02 = this.HISPj7KHQ7;
                Rect rect2 = this.Wja3o2vx62;
                oooO0o02.getTransformedBoundingBox(view, true, rect2);
                return rect2.top;
        }
    }

    public final int OooO0o0(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0369OooO0o0 oooO0o0 = this.HISPj7KHQ7;
                Rect rect = this.Wja3o2vx62;
                oooO0o0.getTransformedBoundingBox(view, true, rect);
                return rect.right;
            default:
                C0369OooO0o0 oooO0o02 = this.HISPj7KHQ7;
                Rect rect2 = this.Wja3o2vx62;
                oooO0o02.getTransformedBoundingBox(view, true, rect2);
                return rect2.bottom;
        }
    }

    public final void OooO0oO(int i) {
        switch (this.eyd3OXAZgV) {
            case 0:
                this.HISPj7KHQ7.offsetChildrenHorizontal(i);
                return;
            default:
                this.HISPj7KHQ7.offsetChildrenVertical(i);
                return;
        }
    }

    public final int OyIbF7L6XB() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getWidthMode();
            default:
                return this.HISPj7KHQ7.getHeightMode();
        }
    }

    public final int R7N8DF4OVS() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getWidth();
            default:
                return this.HISPj7KHQ7.getHeight();
        }
    }

    public final int SJowARcXwM() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getPaddingRight();
            default:
                return this.HISPj7KHQ7.getPaddingBottom();
        }
    }

    public final int Wja3o2vx62(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getDecoratedRight(view) + ((C2435Oooooo) view.getLayoutParams()).rightMargin;
            default:
                return this.HISPj7KHQ7.getDecoratedBottom(view) + ((C2435Oooooo) view.getLayoutParams()).bottomMargin;
        }
    }

    public final int cWbN6pumKk() {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0369OooO0o0 oooO0o0 = this.HISPj7KHQ7;
                return oooO0o0.getWidth() - oooO0o0.getPaddingRight();
            default:
                C0369OooO0o0 oooO0o02 = this.HISPj7KHQ7;
                return oooO0o02.getHeight() - oooO0o02.getPaddingBottom();
        }
    }

    public final int eyd3OXAZgV(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredWidth(view) + oooooo.leftMargin + oooooo.rightMargin;
            default:
                C2435Oooooo oooooo2 = (C2435Oooooo) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredHeight(view) + oooooo2.topMargin + oooooo2.bottomMargin;
        }
    }
}
