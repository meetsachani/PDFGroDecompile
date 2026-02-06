package com.bytedance.adsdk.ugeno.yoga.vDE;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.vDE.Is;
import com.bytedance.adsdk.ugeno.yoga.Bm;
import com.bytedance.adsdk.ugeno.yoga.EM;
import com.bytedance.adsdk.ugeno.yoga.eV;
import com.bytedance.adsdk.ugeno.yoga.nO;
import com.bytedance.adsdk.ugeno.yoga.rJU;
import com.bytedance.adsdk.ugeno.yoga.vDE.Eq;
import com.bytedance.adsdk.ugeno.yoga.vZ;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.ironsource.d9;
import com.ironsource.m5;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is extends com.bytedance.adsdk.ugeno.vDE.Is<Eq> {
    private eV YOp = eV.ROW;
    private com.bytedance.adsdk.ugeno.yoga.Is Zs;
    private nO eC;
    private com.bytedance.adsdk.ugeno.yoga.Is ob;
    private Bm qd = Bm.NO_WRAP;
    private rJU rQ = rJU.FLEX_START;

    /* renamed from: com.bytedance.adsdk.ugeno.yoga.vDE.Is$Is  reason: collision with other inner class name */
    public static class C0041Is extends Is.C0040Is {
        private boolean Ayh;
        public int JB;
        private boolean Ki;
        private boolean OD;
        public int SSI = 1;
        public int Tf;
        private boolean Vf;
        public int Zgl;
        public int aW = com.bytedance.adsdk.ugeno.yoga.Is.AUTO.Is();
        public int by = vZ.RELATIVE.Is();
        public float hi = 0.0f;
        public int jT;
        private boolean oGK;
        private boolean qE;
        public float sp;
        public float vW = -1.0f;
        public float zN = 1.0f;

        public C0041Is(com.bytedance.adsdk.ugeno.vDE.Is is) {
            super(is);
        }

        private void EM() {
            com.bytedance.adsdk.ugeno.vDE.Is is = this.DaZ;
            if (is instanceof Is) {
                if (((Is) is).SFV() == eV.ROW && this.DaZ.jT() == -2 && this.Is == -1.0f && !this.DaZ.qE()) {
                    this.Is = -2.0f;
                    this.zN = 1.0f;
                    this.hi = 1.0f;
                    this.Ayh = true;
                    this.vW = -1.0f;
                }
                if (((Is) this.DaZ).SFV() == eV.COLUMN && this.DaZ.Zgl() == -2 && this.vDE == -1.0f && !this.DaZ.qE()) {
                    this.vDE = -2.0f;
                    this.zN = 1.0f;
                    this.hi = 1.0f;
                    this.Ayh = true;
                    this.vW = -1.0f;
                }
            }
        }

        public boolean Eq() {
            float f = this.Is;
            if (f == -1.0f && this.vDE == -1.0f) {
                return false;
            }
            return f == -2.0f || this.vDE == -2.0f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LayoutParams{mOrder=");
            sb.append(this.SSI);
            sb.append(", mFlexGrow=");
            sb.append(this.hi);
            sb.append(", mFlexShrink=");
            sb.append(this.zN);
            sb.append(", mAlignSelf=");
            sb.append(this.aW);
            sb.append(", mFlexBasis=");
            sb.append(this.vW);
            sb.append(", mPosition=");
            sb.append(this.by);
            sb.append(", mTop=");
            sb.append(this.Tf);
            sb.append(", mBottom=");
            sb.append(this.JB);
            sb.append(", mLeft=");
            sb.append(this.jT);
            sb.append(", mRight=");
            return C2371HISPj7KHQ7.OooO0Oo(sb, this.Zgl, '}');
        }

        /* renamed from: vDE */
        public Eq.Is Is() {
            EM();
            Eq.Is is = new Eq.Is((int) this.Is, (int) this.vDE);
            is.eAq((float) ((int) (this.ySz ? this.rJU : this.eV)));
            is.Bm((float) ((int) (this.feP ? this.bTR : this.eV)));
            is.PLq((float) ((int) (this.HO ? this.Da : this.eV)));
            is.vZ((float) ((int) (this.iEF ? this.VH : this.eV)));
            is.Is((float) this.SSI);
            is.eV((float) this.aW);
            is.vDE(this.hi);
            is.Eq(this.zN);
            is.YWK(this.Eq);
            is.uQ(this.EM);
            if (this.Ayh) {
                is.EM(this.vW);
            }
            is.rJU((float) this.by);
            if (this.Vf) {
                is.bTR((float) this.Tf);
            }
            if (this.Ki) {
                is.VH((float) this.JB);
            }
            if (this.oGK) {
                is.Da((float) this.jT);
            }
            if (this.qE) {
                is.nO((float) this.Zgl);
            }
            if (this.OD && Eq()) {
                float f = this.sp;
                if (f > 0.0f) {
                    is.sWS(f);
                    is.Eq(0.0f);
                    is.vDE(0.0f);
                }
            }
            return is;
        }

        public void Is(Context context, String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                super.Is(context, str, str2);
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case -1783760955:
                        if (str.equals("flexBasis")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1383228885:
                        if (str.equals("bottom")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 115029:
                        if (str.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 106006350:
                        if (str.equals(m5.u)) {
                            c = 4;
                            break;
                        }
                        break;
                    case 108285963:
                        if (str.equals("ratio")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 108511772:
                        if (str.equals(TtmlNode.RIGHT)) {
                            c = 6;
                            break;
                        }
                        break;
                    case 747804969:
                        if (str.equals(d9.h.L)) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1031115618:
                        if (str.equals("flexShrink")) {
                            c = 8;
                            break;
                        }
                        break;
                    case 1743739820:
                        if (str.equals("flexGrow")) {
                            c = 9;
                            break;
                        }
                        break;
                    case 1767100401:
                        if (str.equals("alignSelf")) {
                            c = 10;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        this.Ayh = true;
                        float Is = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, -1.0f);
                        this.vW = Is;
                        this.vW = Da.Is(context, Is);
                        return;
                    case 1:
                        this.Ki = true;
                        this.JB = (int) Da.Is(context, (float) com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0));
                        return;
                    case 2:
                        this.Vf = true;
                        this.Tf = (int) Da.Is(context, (float) com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0));
                        return;
                    case 3:
                        this.oGK = true;
                        this.jT = (int) Da.Is(context, (float) com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0));
                        return;
                    case 4:
                        this.SSI = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1);
                        return;
                    case 5:
                        this.OD = true;
                        this.sp = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                        return;
                    case 6:
                        this.qE = true;
                        this.Zgl = (int) Da.Is(context, (float) com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0));
                        return;
                    case 7:
                        this.by = vZ.Is(str2).Is();
                        return;
                    case 8:
                        this.zN = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                        return;
                    case 9:
                        this.hi = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                        return;
                    case 10:
                        this.aW = com.bytedance.adsdk.ugeno.yoga.Is.Is(str2).Is();
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public Is(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.yoga.Is is = com.bytedance.adsdk.ugeno.yoga.Is.STRETCH;
        this.Zs = is;
        this.ob = is;
    }

    public eV SFV() {
        return this.YOp;
    }

    public void hi() {
        ImageView.ScaleType scaleType;
        if (this.oGK) {
            com.bytedance.adsdk.ugeno.eV.Is().vDE().Is(this.VH, this.Ayh, new Is.C0035Is() {
                public void Is(Bitmap bitmap) {
                    if (bitmap != null) {
                        if (Is.this.uiI != null) {
                            com.bytedance.adsdk.ugeno.core.rJU unused = Is.this.uiI;
                            String unused2 = Is.this.Ayh;
                        }
                        final Bitmap Is2 = Da.Is(Is.this.vDE, bitmap, (int) Is.this.Ki);
                        if (Is2 != null) {
                            Da.Is(new Runnable() {
                                public void run() {
                                    Is.this.Is((Drawable) new BitmapDrawable(Is2));
                                }
                            });
                        }
                    } else if (Is.this.uiI != null) {
                        com.bytedance.adsdk.ugeno.core.rJU unused3 = Is.this.uiI;
                        String unused4 = Is.this.Ayh;
                    }
                }
            });
            return;
        }
        ImageView imageView = new ImageView(this.vDE);
        com.bytedance.adsdk.ugeno.eV.Is().vDE().Is(this.VH, this.Ayh, imageView, this.eV.getWidth(), this.eV.getHeight(), new Is.C0035Is() {
            public void Is(Bitmap bitmap) {
                if (bitmap == null) {
                    if (Is.this.uiI != null) {
                        com.bytedance.adsdk.ugeno.core.rJU unused = Is.this.uiI;
                        String unused2 = Is.this.Ayh;
                    }
                } else if (Is.this.uiI != null) {
                    com.bytedance.adsdk.ugeno.core.rJU unused3 = Is.this.uiI;
                    String unused4 = Is.this.Ayh;
                }
            }
        });
        if (!this.qE || (scaleType = this.Vf) == ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(scaleType);
        }
        Eq.Is is = new Eq.Is(-1, -1);
        is.rJU((float) vZ.ABSOLUTE.Is());
        T t = this.eV;
        if (t instanceof Eq) {
            ((Eq) t).addView(imageView, 0, is);
            Is(imageView);
        }
    }

    public void Bm() {
        if (this.by) {
            this.eC.vDE(EM.ALL, this.SSI);
        }
        if (this.Tf) {
            this.eC.vDE(EM.LEFT, this.hi);
        }
        if (this.JB) {
            this.eC.vDE(EM.RIGHT, this.zN);
        }
        if (this.jT) {
            this.eC.vDE(EM.TOP, this.aW);
        }
        if (this.Zgl) {
            this.eC.vDE(EM.BOTTOM, this.vW);
        }
    }

    /* renamed from: EM */
    public C0041Is nO() {
        return new C0041Is(this);
    }

    /* renamed from: Eq */
    public Eq Is() {
        Eq eq = new Eq(this.vDE);
        eq.Is((com.bytedance.adsdk.ugeno.vDE.Eq) this);
        this.eC = eq.getYogaNode();
        return eq;
    }

    public void vDE() {
        super.vDE();
        this.eC.Is(this.YOp);
        this.eC.Is(this.qd);
        this.eC.Is(this.rQ);
        this.eC.Is(this.Zs);
        this.eC.Eq(this.ob);
        this.eC.Is(true);
    }

    public void Is(Drawable drawable) {
        ImageView.ScaleType scaleType;
        ImageView imageView = new ImageView(this.vDE);
        imageView.setImageDrawable(drawable);
        if (!this.qE || (scaleType = this.Vf) == ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            imageView.setScaleType(scaleType);
        }
        Eq.Is is = new Eq.Is(-1, -1);
        is.rJU((float) vZ.ABSOLUTE.Is());
        T t = this.eV;
        if (t instanceof Eq) {
            ((Eq) t).addView(imageView, 0, is);
            Is(imageView);
        }
    }

    private void Is(final ImageView imageView) {
        this.eV.post(new Runnable() {
            public void run() {
                nO Is2;
                if (Is.this.eV != null && (Is2 = ((Eq) Is.this.eV).Is((View) imageView)) != null) {
                    Is2.EM((float) Is.this.eV.getWidth());
                    Is2.rJU((float) Is.this.eV.getHeight());
                    Is.this.eV.requestLayout();
                }
            }
        });
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq) {
        super.Is(eq);
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq, ViewGroup.LayoutParams layoutParams) {
        if (eq != null) {
            this.Is.add(eq);
            View PLq = eq.PLq();
            if (PLq != null) {
                ((Eq) this.eV).addView(PLq, layoutParams);
            }
        }
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1063257157:
                if (str.equals("alignItems")) {
                    c = 0;
                    break;
                }
                break;
            case -975171706:
                if (str.equals("flexDirection")) {
                    c = 1;
                    break;
                }
                break;
            case -752601676:
                if (str.equals("alignContent")) {
                    c = 2;
                    break;
                }
                break;
            case 1744216035:
                if (str.equals("flexWrap")) {
                    c = 3;
                    break;
                }
                break;
            case 1860657097:
                if (str.equals("justifyContent")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.Zs = com.bytedance.adsdk.ugeno.yoga.Is.Is(str2);
                return;
            case 1:
                this.YOp = eV.Is(str2);
                return;
            case 2:
                this.ob = com.bytedance.adsdk.ugeno.yoga.Is.Is(str2);
                return;
            case 3:
                this.qd = Bm.Is(str2);
                return;
            case 4:
                this.rQ = rJU.Is(str2);
                return;
            default:
                return;
        }
    }
}
