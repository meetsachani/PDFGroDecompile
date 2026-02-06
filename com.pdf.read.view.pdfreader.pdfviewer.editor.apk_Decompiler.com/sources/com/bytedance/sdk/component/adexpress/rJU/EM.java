package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class EM extends View {
    private int Bm;
    private List<Integer> Da;
    private int EM;
    private float Eq;
    private int Is;
    private Paint PLq;
    private List<Integer> VH;
    private boolean bTR;
    private float eAq;
    private float eV;
    private Paint nO;
    private int rJU;
    private int vDE;
    private float vZ;

    public EM(Context context) {
        this(context, (AttributeSet) null);
    }

    private void Eq() {
        Paint paint = new Paint();
        this.nO = paint;
        paint.setAntiAlias(true);
        this.nO.setStrokeWidth((float) this.Bm);
        this.Da.add(255);
        this.VH.add(0);
        Paint paint2 = new Paint();
        this.PLq = paint2;
        paint2.setAntiAlias(true);
        this.PLq.setColor(Color.parseColor("#0FFFFFFF"));
        this.PLq.setStyle(Paint.Style.FILL);
    }

    public void Is() {
        this.bTR = true;
        invalidate();
    }

    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void onDraw(Canvas canvas) {
        this.nO.setShader(new LinearGradient(this.eAq, 0.0f, this.vZ, (float) getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= this.Da.size()) {
                break;
            }
            Integer num = this.Da.get(i);
            this.nO.setAlpha(num.intValue());
            Integer num2 = this.VH.get(i);
            if (this.Eq + ((float) num2.intValue()) < this.eV) {
                canvas.drawCircle(this.eAq, this.vZ, this.Eq + ((float) num2.intValue()), this.nO);
            }
            if (num.intValue() > 0 && ((float) num2.intValue()) < this.eV) {
                List<Integer> list = this.Da;
                if (num.intValue() - this.rJU > 0) {
                    i2 = num.intValue() - (this.rJU * 3);
                }
                list.set(i, Integer.valueOf(i2));
                this.VH.set(i, Integer.valueOf(num2.intValue() + this.rJU));
            }
            i++;
        }
        if (((float) ((Integer) C3038OoooO.OooO00o(1, this.VH)).intValue()) >= this.eV / ((float) this.EM)) {
            this.Da.add(255);
            this.VH.add(0);
        }
        if (this.VH.size() >= 3) {
            this.VH.remove(0);
            this.Da.remove(0);
        }
        this.nO.setAlpha(255);
        this.nO.setColor(this.vDE);
        canvas.drawCircle(this.eAq, this.vZ, this.Eq, this.PLq);
        if (this.bTR) {
            invalidate();
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = ((float) i) / 2.0f;
        this.eAq = f;
        this.vZ = ((float) i2) / 2.0f;
        float f2 = f - (((float) this.Bm) / 2.0f);
        this.eV = f2;
        this.Eq = f2 / 4.0f;
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }

    public void setColor(int i) {
        this.Is = i;
    }

    public void setCoreColor(int i) {
        this.vDE = i;
    }

    public void setCoreRadius(int i) {
        this.Eq = (float) i;
    }

    public void setDiffuseSpeed(int i) {
        this.rJU = i;
    }

    public void setDiffuseWidth(int i) {
        this.EM = i;
    }

    public void setMaxWidth(int i) {
        this.eV = (float) i;
    }

    public void vDE() {
        this.bTR = false;
        this.VH.clear();
        this.Da.clear();
        this.Da.add(255);
        this.VH.add(0);
        invalidate();
    }

    public EM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public EM(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Is = -1;
        this.vDE = -65536;
        this.Eq = 18.0f;
        this.EM = 3;
        this.eV = 50.0f;
        this.rJU = 2;
        this.bTR = false;
        this.Da = new ArrayList();
        this.VH = new ArrayList();
        this.Bm = 24;
        Eq();
    }
}
