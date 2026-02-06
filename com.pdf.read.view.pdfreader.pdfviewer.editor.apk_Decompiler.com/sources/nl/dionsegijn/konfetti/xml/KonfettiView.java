package nl.dionsegijn.konfetti.xml;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nl.dionsegijn.konfetti.core.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO.C8616HISPj7KHQ7;
import oOOO0O0O.oO0ooO.C8617Wja3o2vx62;
import oOOO0O0O.oO0ooOO.C8755HISPj7KHQ7;
import oOOO0O0O.oO0ooOO.C8756Wja3o2vx62;
import oOOO0O0O.oO0ooOO.C8757eyd3OXAZgV;
import oOOO0O0O.oO0oooO0.C8764HISPj7KHQ7;
import oOOO0O0O.oOo00o0O.C9882HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class KonfettiView extends View {
    @NotNull
    private Rect drawArea = new Rect();
    @Nullable
    private C8764HISPj7KHQ7 onParticleSystemUpdateListener;
    @NotNull
    private final Paint paint = new Paint();
    @NotNull
    private final List<HISPj7KHQ7> systems = new ArrayList();
    @NotNull
    private C9882HISPj7KHQ7 timer = new C9882HISPj7KHQ7();

    public KonfettiView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void HISPj7KHQ7(C8617Wja3o2vx62 wja3o2vx62) {
        this.systems.add(new HISPj7KHQ7(wja3o2vx62));
        invalidate();
    }

    @NotNull
    public final List<HISPj7KHQ7> getActiveSystems() {
        return this.systems;
    }

    @Nullable
    public final C8764HISPj7KHQ7 getOnParticleSystemUpdateListener() {
        return null;
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        super.onDraw(canvas);
        float HISPj7KHQ7 = this.timer.HISPj7KHQ7();
        int size = this.systems.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            HISPj7KHQ7 hISPj7KHQ7 = this.systems.get(size);
            C9882HISPj7KHQ7 hISPj7KHQ72 = this.timer;
            long HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7();
            hISPj7KHQ72.getClass();
            if (System.currentTimeMillis() - HISPj7KHQ72 >= ((long) hISPj7KHQ7.Wja3o2vx62().DxDJysLV5r())) {
                Iterator it2 = hISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7, this.drawArea).iterator();
                while (it2.hasNext()) {
                    C8616HISPj7KHQ7 hISPj7KHQ73 = (C8616HISPj7KHQ7) it2.next();
                    this.paint.setColor(hISPj7KHQ73.HISPj7KHQ7());
                    float f = (float) 2;
                    float BsUTWEAMAI = (hISPj7KHQ73.BsUTWEAMAI() * hISPj7KHQ73.eyd3OXAZgV()) / f;
                    int save = canvas.save();
                    canvas.translate(hISPj7KHQ73.R7N8DF4OVS() - BsUTWEAMAI, hISPj7KHQ73.cWbN6pumKk());
                    canvas.rotate(hISPj7KHQ73.Wja3o2vx62(), BsUTWEAMAI, hISPj7KHQ73.BsUTWEAMAI() / f);
                    canvas.scale(hISPj7KHQ73.eyd3OXAZgV(), 1.0f);
                    C8757eyd3OXAZgV DxDJysLV5r = hISPj7KHQ73.DxDJysLV5r();
                    Paint paint2 = this.paint;
                    float BsUTWEAMAI2 = hISPj7KHQ73.BsUTWEAMAI();
                    C8255OooO0o0.OooOOO0(DxDJysLV5r, "<this>");
                    C8255OooO0o0.OooOOO0(paint2, "paint");
                    if (DxDJysLV5r.equals(C8756Wja3o2vx62.HISPj7KHQ7)) {
                        canvas.drawRect(0.0f, 0.0f, BsUTWEAMAI2, BsUTWEAMAI2, paint2);
                    } else if (DxDJysLV5r.equals(C8755HISPj7KHQ7.HISPj7KHQ7)) {
                        C8755HISPj7KHQ7.HISPj7KHQ7().set(0.0f, 0.0f, BsUTWEAMAI2, BsUTWEAMAI2);
                        canvas.drawOval(C8755HISPj7KHQ7.HISPj7KHQ7(), paint2);
                    }
                    canvas.restoreToCount(save);
                }
            }
            if (hISPj7KHQ7.eyd3OXAZgV()) {
                this.systems.remove(size);
            }
        }
        if (this.systems.size() != 0) {
            invalidate();
        } else {
            this.timer.Wja3o2vx62();
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.drawArea = new Rect(0, 0, i, i2);
    }

    public final void onVisibilityChanged(View view, int i) {
        C8255OooO0o0.OooOOO0(view, "changedView");
        super.onVisibilityChanged(view, i);
        this.timer.Wja3o2vx62();
    }

    public final void setOnParticleSystemUpdateListener(@Nullable C8764HISPj7KHQ7 hISPj7KHQ7) {
    }
}
