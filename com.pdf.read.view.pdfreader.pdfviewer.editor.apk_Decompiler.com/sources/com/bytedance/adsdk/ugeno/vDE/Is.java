package com.bytedance.adsdk.ugeno.vDE;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.bTR.Da;
import java.util.ArrayList;
import java.util.List;

public class Is<E extends ViewGroup> extends Eq {
    protected List<Eq<View>> Is;

    public Is(Context context) {
        this(context, (Is) null);
    }

    public Eq Eq(String str) {
        Eq rJU;
        if (!TextUtils.isEmpty(str) && nO(str) != null) {
            return this;
        }
        for (Eq next : this.Is) {
            if (next != null && (rJU = next.rJU(str)) != null) {
                return rJU;
            }
        }
        return null;
    }

    public void Is(Eq eq) {
        if (eq != null) {
            this.Is.add(eq);
            View PLq = eq.PLq();
            if (PLq != null) {
                ((ViewGroup) this.eV).addView(PLq);
            }
        }
    }

    public List<Eq<View>> VH() {
        return this.Is;
    }

    public C0040Is nO() {
        return new C0040Is(this);
    }

    public void vDE() {
        super.vDE();
    }

    public Is(Context context, Is is) {
        super(context, is);
        this.Is = new ArrayList();
    }

    public Eq vDE(String str) {
        Eq eV;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.eAq)) {
            return this;
        }
        for (Eq next : this.Is) {
            if (next != null && (eV = next.eV(str)) != null) {
                return eV;
            }
        }
        return null;
    }

    public void Is(Eq eq, ViewGroup.LayoutParams layoutParams) {
        if (eq != null) {
            this.Is.add(eq);
            View PLq = eq.PLq();
            if (PLq != null) {
                ((ViewGroup) this.eV).addView(PLq, layoutParams);
            }
        }
    }

    public Eq Is(String str) {
        Eq EM;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.PLq)) {
            return this;
        }
        for (Eq next : this.Is) {
            if (next != null && (EM = next.EM(str)) != null) {
                return EM;
            }
        }
        return null;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.vDE.Is$Is  reason: collision with other inner class name */
    public static class C0040Is {
        protected float Bm;
        protected float Da;
        protected Is DaZ;
        protected boolean Dv;
        protected float EM = 0.0f;
        protected float Eq = 0.0f;
        protected boolean HO;
        protected boolean ID;
        protected float Is = -2.0f;
        protected float PLq;
        protected float VH;
        protected ViewGroup.LayoutParams Xfp;
        protected boolean YWK;
        protected float bTR;
        protected float eAq;
        protected float eV;
        protected boolean feP;
        protected boolean iEF;
        protected float nO;
        protected float rJU;
        protected boolean sWS;
        protected boolean uQ;
        protected float vDE = -2.0f;
        protected float vZ;
        protected boolean ySz;

        public C0040Is(Is is) {
            this.DaZ = is;
        }

        public void Is(Context context, String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case -1501175880:
                        if (str.equals("paddingLeft")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1375815020:
                        if (str.equals("minWidth")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1221029593:
                        if (str.equals("height")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1081309778:
                        if (str.equals("margin")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -1044792121:
                        if (str.equals("marginTop")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -806339567:
                        if (str.equals("padding")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -289173127:
                        if (str.equals("marginBottom")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -133587431:
                        if (str.equals("minHeight")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 90130308:
                        if (str.equals("paddingTop")) {
                            c = 8;
                            break;
                        }
                        break;
                    case 113126854:
                        if (str.equals("width")) {
                            c = 9;
                            break;
                        }
                        break;
                    case 202355100:
                        if (str.equals("paddingBottom")) {
                            c = 10;
                            break;
                        }
                        break;
                    case 713848971:
                        if (str.equals("paddingRight")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 975087886:
                        if (str.equals("marginRight")) {
                            c = 12;
                            break;
                        }
                        break;
                    case 1970934485:
                        if (str.equals("marginLeft")) {
                            c = 13;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        this.PLq = Da.Is(context, str2);
                        this.YWK = true;
                        return;
                    case 1:
                        this.Eq = Da.Is(context, str2);
                        return;
                    case 2:
                        if (TextUtils.equals(str2, "match_parent")) {
                            this.vDE = -1.0f;
                            return;
                        } else if (TextUtils.equals(str2, "wrap_content")) {
                            this.vDE = -2.0f;
                            return;
                        } else {
                            this.vDE = Da.Is(context, str2);
                            return;
                        }
                    case 3:
                        this.eV = Da.Is(context, str2);
                        return;
                    case 4:
                        this.Da = Da.Is(context, str2);
                        this.HO = true;
                        return;
                    case 5:
                        this.nO = Da.Is(context, str2);
                        this.sWS = true;
                        return;
                    case 6:
                        this.VH = Da.Is(context, str2);
                        this.iEF = true;
                        return;
                    case 7:
                        this.EM = Da.Is(context, str2);
                        return;
                    case 8:
                        this.eAq = Da.Is(context, str2);
                        this.ID = true;
                        return;
                    case 9:
                        if (TextUtils.equals(str2, "match_parent")) {
                            this.Is = -1.0f;
                            return;
                        } else if (TextUtils.equals(str2, "wrap_content")) {
                            this.Is = -2.0f;
                            return;
                        } else {
                            this.Is = Da.Is(context, str2);
                            return;
                        }
                    case 10:
                        this.Bm = Da.Is(context, str2);
                        this.Dv = true;
                        return;
                    case 11:
                        this.vZ = Da.Is(context, str2);
                        this.uQ = true;
                        return;
                    case 12:
                        this.bTR = Da.Is(context, str2);
                        this.feP = true;
                        return;
                    case 13:
                        this.rJU = Da.Is(context, str2);
                        this.ySz = true;
                        return;
                    default:
                        return;
                }
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.Is + ", mHeight=" + this.vDE + ", mMargin=" + this.eV + ", mMarginLeft=" + this.rJU + ", mMarginRight=" + this.bTR + ", mMarginTop=" + this.Da + ", mMarginBottom=" + this.VH + ", mParams=" + this.Xfp + '}';
        }

        public ViewGroup.LayoutParams Is() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.Is, (int) this.vDE);
            marginLayoutParams.leftMargin = (int) (this.ySz ? this.rJU : this.eV);
            marginLayoutParams.rightMargin = (int) (this.feP ? this.bTR : this.eV);
            marginLayoutParams.topMargin = (int) (this.HO ? this.Da : this.eV);
            marginLayoutParams.bottomMargin = (int) (this.iEF ? this.VH : this.eV);
            return marginLayoutParams;
        }
    }
}
