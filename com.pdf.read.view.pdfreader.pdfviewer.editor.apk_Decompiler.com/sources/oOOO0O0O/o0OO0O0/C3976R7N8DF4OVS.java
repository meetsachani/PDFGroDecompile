package oOOO0O0O.o0OO0o0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* renamed from: oOOO0O0O.o0OO0o0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3976R7N8DF4OVS extends AppCompatTextView {
    public final Paint o0000OO0;

    public C3976R7N8DF4OVS(Context context) {
        super(context, (AttributeSet) null);
        Paint paint = new Paint(getPaint());
        this.o0000OO0 = paint;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(4.0f);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void onDraw(Canvas canvas) {
        String charSequence = getText().toString();
        Paint paint = this.o0000OO0;
        canvas.drawText(charSequence, (((float) getWidth()) - paint.measureText(getText().toString())) / 2.0f, (float) getBaseline(), paint);
        super.onDraw(canvas);
    }
}
