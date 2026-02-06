package oOOO0O0O.o0OoO;

import android.content.Context;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public abstract class BsUTWEAMAI {
    private float smallSizeMax;
    private float smallSizeMin;

    public final void HISPj7KHQ7(Context context) {
        float f = this.smallSizeMin;
        if (f <= 0.0f) {
            f = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        this.smallSizeMin = f;
        float f2 = this.smallSizeMax;
        if (f2 <= 0.0f) {
            f2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        this.smallSizeMax = f2;
    }

    public abstract boolean Wja3o2vx62(CarouselLayoutManager carouselLayoutManager, int i);
}
