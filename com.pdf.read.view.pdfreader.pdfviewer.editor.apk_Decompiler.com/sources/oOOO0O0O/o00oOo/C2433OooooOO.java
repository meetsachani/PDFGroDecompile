package oOOO0O0O.o00OoO;

import android.view.View;
import androidx.recyclerview.widget.C0369OooO0o0;

/* renamed from: oOOO0O0O.o00OoO.OooooOO  reason: case insensitive filesystem */
public final class C2433OooooOO implements o000000O {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C0369OooO0o0 Wja3o2vx62;

    public /* synthetic */ C2433OooooOO(C0369OooO0o0 oooO0o0, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooO0o0;
    }

    public final int BsUTWEAMAI(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62.getDecoratedRight(view) + ((C2435Oooooo) view.getLayoutParams()).rightMargin;
            default:
                return this.Wja3o2vx62.getDecoratedBottom(view) + ((C2435Oooooo) view.getLayoutParams()).bottomMargin;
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
                return this.Wja3o2vx62.getDecoratedLeft(view) - ((C2435Oooooo) view.getLayoutParams()).leftMargin;
            default:
                return this.Wja3o2vx62.getDecoratedTop(view) - ((C2435Oooooo) view.getLayoutParams()).topMargin;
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
                C0369OooO0o0 oooO0o0 = this.Wja3o2vx62;
                return oooO0o0.getWidth() - oooO0o0.getPaddingRight();
            default:
                C0369OooO0o0 oooO0o02 = this.Wja3o2vx62;
                return oooO0o02.getHeight() - oooO0o02.getPaddingBottom();
        }
    }
}
