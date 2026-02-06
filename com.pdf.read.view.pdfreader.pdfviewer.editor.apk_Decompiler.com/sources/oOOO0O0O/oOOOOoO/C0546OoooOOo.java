package oOOO0O0O.OooOooo;

import android.graphics.Rect;
import android.view.View;

/* renamed from: oOOO0O0O.OooOooo.OoooOOo  reason: case insensitive filesystem */
public final class C0546OoooOOo extends C0547OoooOo0 {
    public final /* synthetic */ int eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0546OoooOOo(C0554OooooOo oooooOo, int i) {
        super(oooooOo);
        this.eyd3OXAZgV = i;
    }

    public final int BsUTWEAMAI() {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0554OooooOo oooooOo = this.HISPj7KHQ7;
                return oooooOo.getWidth() - oooooOo.getPaddingRight();
            default:
                C0554OooooOo oooooOo2 = this.HISPj7KHQ7;
                return oooooOo2.getHeight() - oooooOo2.getPaddingBottom();
        }
    }

    public final int DxDJysLV5r() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getWidth();
            default:
                return this.HISPj7KHQ7.getHeight();
        }
    }

    public final int HISPj7KHQ7(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getDecoratedRight(view) + ((C0556Oooooo0) view.getLayoutParams()).rightMargin;
            default:
                return this.HISPj7KHQ7.getDecoratedBottom(view) + ((C0556Oooooo0) view.getLayoutParams()).bottomMargin;
        }
    }

    public final int OooO00o(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0554OooooOo oooooOo = this.HISPj7KHQ7;
                Rect rect = this.Wja3o2vx62;
                oooooOo.getTransformedBoundingBox(view, true, rect);
                return rect.right;
            default:
                C0554OooooOo oooooOo2 = this.HISPj7KHQ7;
                Rect rect2 = this.Wja3o2vx62;
                oooooOo2.getTransformedBoundingBox(view, true, rect2);
                return rect2.bottom;
        }
    }

    public final int OooO0O0(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0554OooooOo oooooOo = this.HISPj7KHQ7;
                Rect rect = this.Wja3o2vx62;
                oooooOo.getTransformedBoundingBox(view, true, rect);
                return rect.left;
            default:
                C0554OooooOo oooooOo2 = this.HISPj7KHQ7;
                Rect rect2 = this.Wja3o2vx62;
                oooooOo2.getTransformedBoundingBox(view, true, rect2);
                return rect2.top;
        }
    }

    public final void OooO0OO(int i) {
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
                C0554OooooOo oooooOo = this.HISPj7KHQ7;
                return (oooooOo.getWidth() - oooooOo.getPaddingLeft()) - oooooOo.getPaddingRight();
            default:
                C0554OooooOo oooooOo2 = this.HISPj7KHQ7;
                return (oooooOo2.getHeight() - oooooOo2.getPaddingTop()) - oooooOo2.getPaddingBottom();
        }
    }

    public final int R7N8DF4OVS() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getPaddingRight();
            default:
                return this.HISPj7KHQ7.getPaddingBottom();
        }
    }

    public final int SJowARcXwM() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getPaddingLeft();
            default:
                return this.HISPj7KHQ7.getPaddingTop();
        }
    }

    public final int Wja3o2vx62(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                C0556Oooooo0 oooooo0 = (C0556Oooooo0) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredWidth(view) + oooooo0.leftMargin + oooooo0.rightMargin;
            default:
                C0556Oooooo0 oooooo02 = (C0556Oooooo0) view.getLayoutParams();
                return this.HISPj7KHQ7.getDecoratedMeasuredHeight(view) + oooooo02.topMargin + oooooo02.bottomMargin;
        }
    }

    public final int cWbN6pumKk() {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getWidthMode();
            default:
                return this.HISPj7KHQ7.getHeightMode();
        }
    }

    public final int eyd3OXAZgV(View view) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return this.HISPj7KHQ7.getDecoratedLeft(view) - ((C0556Oooooo0) view.getLayoutParams()).leftMargin;
            default:
                return this.HISPj7KHQ7.getDecoratedTop(view) - ((C0556Oooooo0) view.getLayoutParams()).topMargin;
        }
    }
}
