package oOOO0O0O.o0OoO;

import android.graphics.Rect;
import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import oOOO0O0O.o00OoO.C2435Oooooo;

/* renamed from: oOOO0O0O.o0OoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5009eyd3OXAZgV extends DxDJysLV5r {
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ CarouselLayoutManager eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5009eyd3OXAZgV(CarouselLayoutManager carouselLayoutManager, int i) {
        super(1);
        this.Wja3o2vx62 = i;
        switch (i) {
            case 1:
                this.eyd3OXAZgV = carouselLayoutManager;
                super(0);
                return;
            default:
                this.eyd3OXAZgV = carouselLayoutManager;
                return;
        }
    }

    public final int BsUTWEAMAI() {
        switch (this.Wja3o2vx62) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.eyd3OXAZgV;
                return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
            default:
                return this.eyd3OXAZgV.getWidth();
        }
    }

    public final int DxDJysLV5r() {
        switch (this.Wja3o2vx62) {
            case 0:
                return this.eyd3OXAZgV.getPaddingLeft();
            default:
                return 0;
        }
    }

    public final float HISPj7KHQ7(C2435Oooooo oooooo) {
        switch (this.Wja3o2vx62) {
            case 0:
                return (float) (oooooo.topMargin + oooooo.bottomMargin);
            default:
                return (float) (oooooo.rightMargin + oooooo.leftMargin);
        }
    }

    public final int R7N8DF4OVS() {
        switch (this.Wja3o2vx62) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.eyd3OXAZgV;
                if (carouselLayoutManager.OooO()) {
                    return carouselLayoutManager.getWidth();
                }
                return 0;
        }
    }

    public final void SJowARcXwM(View view, Rect rect, float f, float f2) {
        switch (this.Wja3o2vx62) {
            case 0:
                view.offsetTopAndBottom((int) (f2 - (((float) rect.top) + f)));
                return;
            default:
                view.offsetLeftAndRight((int) (f2 - (((float) rect.left) + f)));
                return;
        }
    }

    public final int Wja3o2vx62() {
        switch (this.Wja3o2vx62) {
            case 0:
                return this.eyd3OXAZgV.getHeight();
            default:
                CarouselLayoutManager carouselLayoutManager = this.eyd3OXAZgV;
                return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
        }
    }

    public final int cWbN6pumKk() {
        switch (this.Wja3o2vx62) {
            case 0:
                return 0;
            default:
                return this.eyd3OXAZgV.getPaddingTop();
        }
    }

    public final int eyd3OXAZgV() {
        switch (this.Wja3o2vx62) {
            case 0:
                return this.eyd3OXAZgV.getHeight();
            default:
                CarouselLayoutManager carouselLayoutManager = this.eyd3OXAZgV;
                if (carouselLayoutManager.OooO()) {
                    return 0;
                }
                return carouselLayoutManager.getWidth();
        }
    }
}
