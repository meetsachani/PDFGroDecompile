package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import com.five_corp.ad.internal.layouter.k;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import java.util.Iterator;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.DxDJysLV5r;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOOOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C4033SJowARcXwM extends View implements k {
    public final Paint o0000OO;
    public final Paint o0000OO0;
    public final Paint o0000OOO;
    public float o0000OOo = 0.0f;
    public final C4017HISPj7KHQ7 o0000Oo;
    public RectF o0000Oo0 = new RectF(5.0f, 5.0f, ((float) getWidth()) - 5.0f, ((float) getHeight()) - 5.0f);

    public C4033SJowARcXwM(Context context, BsUTWEAMAI bsUTWEAMAI, C4017HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        this.o0000Oo = hISPj7KHQ7;
        Paint paint = new Paint();
        this.o0000OO0 = paint;
        paint.setColor(Wja3o2vx62.eyd3OXAZgV((String) bsUTWEAMAI.o0000OO));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.o0000OO = paint2;
        paint2.setColor(Wja3o2vx62.eyd3OXAZgV((String) bsUTWEAMAI.o0000OOo));
        paint2.setStyle(style);
        paint2.setStrokeWidth(5.0f);
        Paint paint3 = new Paint();
        this.o0000OOO = paint3;
        paint3.setColor(Wja3o2vx62.eyd3OXAZgV((String) bsUTWEAMAI.o0000OOO));
    }

    public final void a(DxDJysLV5r dxDJysLV5r) {
        this.o0000OOo = dxDJysLV5r.DxDJysLV5r;
        invalidate();
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawOval(this.o0000Oo0, this.o0000OOO);
        canvas.drawArc(this.o0000Oo0, 270.0f, -(360.0f - (this.o0000OOo * 360.0f)), false, this.o0000OO0);
        canvas.drawArc(this.o0000Oo0, -90.0f, this.o0000OOo * 360.0f, false, this.o0000OO);
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        try {
            this.o0000Oo0 = new RectF(5.0f, 5.0f, ((float) i) - 5.0f, ((float) i2) - 5.0f);
            invalidate();
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            Iterator it2 = this.o0000Oo.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
            }
        }
    }
}
