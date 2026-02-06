package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.sdk.component.utils.iEF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class eAq extends View {
    private LinearGradient Bm;
    private int Da;
    private int EM;
    private int Eq;
    Rect Is;
    private Paint PLq;
    private int[] VH;
    private int bTR;
    private Xfermode eAq;
    private int eV;
    private Bitmap nO;
    private int rJU;
    private final List<Is> sWS = new ArrayList();
    Rect vDE;
    private PorterDuff.Mode vZ = PorterDuff.Mode.DST_IN;

    public static class Is {
        private final int Is;
        /* access modifiers changed from: private */
        public int vDE = 0;

        public Is(int i) {
            this.Is = i;
        }

        public void Is() {
            this.vDE += this.Is;
        }
    }

    public eAq(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        this.Eq = iEF.EM(getContext(), "tt_splash_unlock_image_arrow");
        this.EM = Color.parseColor("#00ffffff");
        this.eV = Color.parseColor("#ffffffff");
        int parseColor = Color.parseColor("#00ffffff");
        this.rJU = parseColor;
        this.bTR = 10;
        this.Da = 40;
        this.VH = new int[]{this.EM, this.eV, parseColor};
        setLayerType(1, (Paint) null);
        this.PLq = new Paint(1);
        this.nO = BitmapFactory.decodeResource(getResources(), this.Eq);
        this.eAq = new PorterDuffXfermode(this.vZ);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.nO, this.Is, this.vDE, this.PLq);
        canvas.save();
        Iterator<Is> it2 = this.sWS.iterator();
        while (it2.hasNext()) {
            Is next = it2.next();
            this.Bm = new LinearGradient((float) next.vDE, 0.0f, (float) (next.vDE + this.Da), (float) this.bTR, this.VH, (float[]) null, Shader.TileMode.CLAMP);
            this.PLq.setColor(-1);
            this.PLq.setShader(this.Bm);
            canvas.drawRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.PLq);
            this.PLq.setShader((Shader) null);
            next.Is();
            if (next.vDE > getWidth()) {
                it2.remove();
            }
        }
        this.PLq.setXfermode(this.eAq);
        canvas.drawBitmap(this.nO, this.Is, this.vDE, this.PLq);
        this.PLq.setXfermode((Xfermode) null);
        canvas.restore();
        invalidate();
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.nO != null) {
            this.Is = new Rect(0, 0, this.nO.getWidth(), this.nO.getHeight());
            this.vDE = new Rect(0, 0, getWidth(), getHeight());
        }
    }

    public void Is(int i) {
        this.sWS.add(new Is(i));
        postInvalidate();
    }
}
