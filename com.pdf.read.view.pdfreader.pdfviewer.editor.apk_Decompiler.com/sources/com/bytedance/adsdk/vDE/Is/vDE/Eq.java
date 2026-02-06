package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.eV.nO;

public class Eq implements Is.C0043Is {
    private final Is<Float, Float> EM;
    private final Is<Float, Float> Eq;
    private final Is.C0043Is Is;
    private boolean bTR = true;
    private final Is<Float, Float> eV;
    private final Is<Float, Float> rJU;
    private final Is<Integer, Integer> vDE;

    public Eq(Is.C0043Is is, com.bytedance.adsdk.vDE.Eq.Eq.Is is2, nO nOVar) {
        this.Is = is;
        Is<Integer, Integer> Is2 = nOVar.Is().Is();
        this.vDE = Is2;
        Is2.Is((Is.C0043Is) this);
        is2.Is((Is<?, ?>) Is2);
        Is<Float, Float> Is3 = nOVar.vDE().Is();
        this.Eq = Is3;
        Is3.Is((Is.C0043Is) this);
        is2.Is((Is<?, ?>) Is3);
        Is<Float, Float> Is4 = nOVar.Eq().Is();
        this.EM = Is4;
        Is4.Is((Is.C0043Is) this);
        is2.Is((Is<?, ?>) Is4);
        Is<Float, Float> Is5 = nOVar.EM().Is();
        this.eV = Is5;
        Is5.Is((Is.C0043Is) this);
        is2.Is((Is<?, ?>) Is5);
        Is<Float, Float> Is6 = nOVar.eV().Is();
        this.rJU = Is6;
        Is6.Is((Is.C0043Is) this);
        is2.Is((Is<?, ?>) Is6);
    }

    public void Is() {
        this.bTR = true;
        this.Is.Is();
    }

    public void Is(Paint paint) {
        if (this.bTR) {
            this.bTR = false;
            double floatValue = ((double) this.EM.bTR().floatValue()) * 0.017453292519943295d;
            float floatValue2 = this.eV.bTR().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.vDE.bTR().intValue();
            paint.setShadowLayer(this.rJU.bTR().floatValue(), sin, cos, Color.argb(Math.round(this.Eq.bTR().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }
}
