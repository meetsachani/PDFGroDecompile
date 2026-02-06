package com.bytedance.adsdk.ugeno.VH.eV;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.vDE.Eq;

public class vDE extends Eq<Is> {
    private static final int eC = Color.parseColor("#e3e3e4");
    private static final int ob = Color.parseColor("#FFC642");
    private int Is = ob;
    private int YOp = eC;
    private float Zs;
    private float qd = 4.0f;
    private float rQ = 20.0f;

    public vDE(Context context) {
        super(context);
    }

    /* renamed from: Eq */
    public Is Is() {
        Is is = new Is(this.vDE);
        is.Is(this);
        return is;
    }

    public void vDE() {
        super.vDE();
        if (vW()) {
            ((Is) this.eV).Is((double) this.qd, this.Is, this.YOp, this.rQ, (int) this.Zs);
        } else {
            ((Is) this.eV).Is((double) this.qd, this.Is, this.YOp, this.rQ, 5);
        }
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1810866385:
                if (str.equals("highLightColor")) {
                    c = 0;
                    break;
                }
                break;
            case -1804390815:
                if (str.equals("lowLightColor")) {
                    c = 1;
                    break;
                }
                break;
            case 102102:
                if (str.equals("gap")) {
                    c = 2;
                    break;
                }
                break;
            case 3530753:
                if (str.equals("size")) {
                    c = 3;
                    break;
                }
                break;
            case 109264530:
                if (str.equals("score")) {
                    c = 4;
                    break;
                }
                break;
            case 490636047:
                if (str.equals("highlightColor")) {
                    c = 5;
                    break;
                }
                break;
            case 497111617:
                if (str.equals("lowlightColor")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
                this.Is = Is.Is(str2);
                return;
            case 1:
            case 6:
                this.YOp = Is.Is(str2, eC);
                return;
            case 2:
                this.Zs = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                return;
            case 3:
                this.rQ = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 20.0f);
                return;
            case 4:
                this.qd = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 4.0f);
                return;
            default:
                return;
        }
    }
}
