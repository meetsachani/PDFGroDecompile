package oOOO0O0O.o0OoO;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;

/* renamed from: oOOO0O0O.o0OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5008Wja3o2vx62 extends C2432OooooO0 {
    private List<R7N8DF4OVS> keylines = Collections.unmodifiableList(new ArrayList());
    private final Paint linePaint;

    public C5008Wja3o2vx62() {
        Paint paint = new Paint();
        this.linePaint = paint;
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    public final void R7N8DF4OVS(List list) {
        this.keylines = Collections.unmodifiableList(list);
    }

    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        super.onDrawOver(canvas, recyclerView, o00o0o);
        this.linePaint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (R7N8DF4OVS next : this.keylines) {
            Paint paint = this.linePaint;
            next.getClass();
            int i = Wja3o2vx62.HISPj7KHQ7;
            float f = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((((float) Color.alpha(-16776961)) * 0.0f) + (((float) Color.alpha(-65281)) * f)), (int) ((((float) Color.red(-16776961)) * 0.0f) + (((float) Color.red(-65281)) * f)), (int) ((((float) Color.green(-16776961)) * 0.0f) + (((float) Color.green(-65281)) * f)), (int) ((((float) Color.blue(-16776961)) * 0.0f) + (((float) Color.blue(-65281)) * f))));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).OooO0oo()) {
                Paint paint2 = this.linePaint;
                next.getClass();
                next.getClass();
                canvas.drawLine(0.0f, (float) CarouselLayoutManager.BsUTWEAMAI((CarouselLayoutManager) recyclerView.getLayoutManager()), 0.0f, (float) CarouselLayoutManager.R7N8DF4OVS((CarouselLayoutManager) recyclerView.getLayoutManager()), paint2);
            } else {
                next.getClass();
                Paint paint3 = this.linePaint;
                next.getClass();
                canvas.drawLine((float) CarouselLayoutManager.cWbN6pumKk((CarouselLayoutManager) recyclerView.getLayoutManager()), 0.0f, (float) CarouselLayoutManager.SJowARcXwM((CarouselLayoutManager) recyclerView.getLayoutManager()), 0.0f, paint3);
            }
        }
    }
}
