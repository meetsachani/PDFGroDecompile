package oOOO0O0O.OooOooo;

import android.view.View;

/* renamed from: oOOO0O0O.OooOooo.Ooooo0o  reason: case insensitive filesystem */
public final class C0551Ooooo0o implements o0ooOOo {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C0554OooooOo Wja3o2vx62;

    public /* synthetic */ C0551Ooooo0o(C0554OooooOo oooooOo, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooooOo;
    }

    public final int BsUTWEAMAI(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.getDecoratedRight(view) + ((C0556Oooooo0) view.getLayoutParams()).rightMargin;
            default:
                return this.Wja3o2vx62.getDecoratedBottom(view) + ((C0556Oooooo0) view.getLayoutParams()).bottomMargin;
        }
    }

    public final View DxDJysLV5r(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.getChildAt(i);
            default:
                return this.Wja3o2vx62.getChildAt(i);
        }
    }

    public final int HISPj7KHQ7(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.getDecoratedLeft(view) - ((C0556Oooooo0) view.getLayoutParams()).leftMargin;
            default:
                return this.Wja3o2vx62.getDecoratedTop(view) - ((C0556Oooooo0) view.getLayoutParams()).topMargin;
        }
    }

    public final int Wja3o2vx62() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.getPaddingLeft();
            default:
                return this.Wja3o2vx62.getPaddingTop();
        }
    }

    public final int eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                C0554OooooOo oooooOo = this.Wja3o2vx62;
                return oooooOo.getWidth() - oooooOo.getPaddingRight();
            default:
                C0554OooooOo oooooOo2 = this.Wja3o2vx62;
                return oooooOo2.getHeight() - oooooOo2.getPaddingBottom();
        }
    }
}
