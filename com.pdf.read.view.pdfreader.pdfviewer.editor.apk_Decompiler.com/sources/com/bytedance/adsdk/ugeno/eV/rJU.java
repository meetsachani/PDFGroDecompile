package com.bytedance.adsdk.ugeno.eV;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.eV.eV;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.adsdk.ugeno.vDE.Is;
import com.ironsource.m5;

public class rJU extends com.bytedance.adsdk.ugeno.vDE.Is<eV> {
    private int YOp;
    private int Zs;
    private int ob;
    private int qd;
    private int rQ;

    public static class Is extends Is.C0040Is {
        public int JB = 16777215;
        public int SSI = 1;
        public int Tf = -1;
        public int aW = -1;
        public int by = -1;
        public float hi = 0.0f;
        public int jT = 16777215;
        public float vW = -1.0f;
        public float zN = 0.0f;

        public Is(com.bytedance.adsdk.ugeno.vDE.Is is) {
            super(is);
        }

        private float EM(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private float Eq(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private int eV(java.lang.String r8) {
            /*
                r7 = this;
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                r4 = 0
                r8.getClass()
                r5 = -1
                int r6 = r8.hashCode()
                switch(r6) {
                    case -1881872635: goto L_0x003e;
                    case -1720785339: goto L_0x0033;
                    case -1364013995: goto L_0x0028;
                    case 1384876188: goto L_0x001d;
                    case 1744442261: goto L_0x0012;
                    default: goto L_0x0010;
                }
            L_0x0010:
                r8 = r5
                goto L_0x0048
            L_0x0012:
                java.lang.String r6 = "flex_end"
                boolean r8 = r8.equals(r6)
                if (r8 != 0) goto L_0x001b
                goto L_0x0010
            L_0x001b:
                r8 = r0
                goto L_0x0048
            L_0x001d:
                java.lang.String r6 = "flex_start"
                boolean r8 = r8.equals(r6)
                if (r8 != 0) goto L_0x0026
                goto L_0x0010
            L_0x0026:
                r8 = r1
                goto L_0x0048
            L_0x0028:
                java.lang.String r6 = "center"
                boolean r8 = r8.equals(r6)
                if (r8 != 0) goto L_0x0031
                goto L_0x0010
            L_0x0031:
                r8 = r2
                goto L_0x0048
            L_0x0033:
                java.lang.String r6 = "baseline"
                boolean r8 = r8.equals(r6)
                if (r8 != 0) goto L_0x003c
                goto L_0x0010
            L_0x003c:
                r8 = r3
                goto L_0x0048
            L_0x003e:
                java.lang.String r6 = "stretch"
                boolean r8 = r8.equals(r6)
                if (r8 != 0) goto L_0x0047
                goto L_0x0010
            L_0x0047:
                r8 = r4
            L_0x0048:
                switch(r8) {
                    case 0: goto L_0x0054;
                    case 1: goto L_0x0053;
                    case 2: goto L_0x0051;
                    case 3: goto L_0x004f;
                    case 4: goto L_0x004d;
                    default: goto L_0x004b;
                }
            L_0x004b:
                r0 = r5
                goto L_0x0054
            L_0x004d:
                r0 = r3
                goto L_0x0054
            L_0x004f:
                r0 = r4
                goto L_0x0054
            L_0x0051:
                r0 = r2
                goto L_0x0054
            L_0x0053:
                r0 = r1
            L_0x0054:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.rJU.Is.eV(java.lang.String):int");
        }

        private float vDE(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.Is + ", mHeight=" + this.vDE + ", mMargin=" + this.eV + ", mMarginLeft=" + this.rJU + ", mMarginRight=" + this.bTR + ", mMarginTop=" + this.Da + ", mMarginBottom=" + this.VH + ", mParams=" + this.Xfp + ", mOrder=" + this.SSI + ", mFlexGrow=" + this.hi + ", mFlexShrink=" + this.zN + ", mAlignSelf=" + this.aW + ", mFlexBasisPercent=" + this.vW + ", mMinWidth=" + this.by + ", mMinHeight=" + this.Tf + ", mMaxWidth=" + this.JB + ", mMaxHeight=" + this.jT + "} " + super.toString();
        }

        public void Is(Context context, String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                super.Is(context, str, str2);
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case -1962496832:
                        if (str.equals("flexBasisPercent")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 106006350:
                        if (str.equals(m5.u)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1031115618:
                        if (str.equals("flexShrink")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1743739820:
                        if (str.equals("flexGrow")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1767100401:
                        if (str.equals("alignSelf")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        this.vW = EM(str2);
                        return;
                    case 1:
                        this.SSI = Is(str2);
                        return;
                    case 2:
                        this.zN = Eq(str2);
                        return;
                    case 3:
                        this.hi = vDE(str2);
                        return;
                    case 4:
                        this.aW = eV(str2);
                        return;
                    default:
                        return;
                }
            }
        }

        /* renamed from: vDE */
        public eV.Is Is() {
            eV.Is is = new eV.Is((int) this.Is, (int) this.vDE);
            is.leftMargin = (int) this.rJU;
            is.rightMargin = (int) this.bTR;
            is.topMargin = (int) this.Da;
            is.bottomMargin = (int) this.VH;
            is.Eq(this.SSI);
            is.EM(this.aW);
            is.Is(this.hi);
            is.vDE(this.zN);
            is.Eq(this.vW);
            return is;
        }

        private int Is(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public rJU(Context context) {
        super(context);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int Bm(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            r1 = 4
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1881872635: goto L_0x0035;
                case -1720785339: goto L_0x002b;
                case -1364013995: goto L_0x0021;
                case 1384876188: goto L_0x0017;
                case 1744442261: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x003f
        L_0x000d:
            java.lang.String r0 = "flex_end"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x003f
            r7 = r5
            goto L_0x0040
        L_0x0017:
            java.lang.String r0 = "flex_start"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x003f
            r7 = r2
            goto L_0x0040
        L_0x0021:
            java.lang.String r0 = "center"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x003f
            r7 = r4
            goto L_0x0040
        L_0x002b:
            java.lang.String r0 = "baseline"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x003f
            r7 = r3
            goto L_0x0040
        L_0x0035:
            java.lang.String r0 = "stretch"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x003f
            r7 = r1
            goto L_0x0040
        L_0x003f:
            r7 = -1
        L_0x0040:
            if (r7 == 0) goto L_0x004c
            if (r7 == r5) goto L_0x004b
            if (r7 == r4) goto L_0x004a
            if (r7 == r3) goto L_0x0049
            return r1
        L_0x0049:
            return r3
        L_0x004a:
            return r4
        L_0x004b:
            return r5
        L_0x004c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.rJU.Bm(java.lang.String):int");
    }

    private int eAq(String str) {
        str.getClass();
        return !str.equals("wrap") ? 0 : 1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int sWS(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.hashCode()
            r1 = 5
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 4
            r6 = 1
            switch(r0) {
                case -1881872635: goto L_0x0040;
                case -1364013995: goto L_0x0036;
                case -932331738: goto L_0x002c;
                case 1384876188: goto L_0x0022;
                case 1682480591: goto L_0x0018;
                case 1744442261: goto L_0x000e;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x004a
        L_0x000e:
            java.lang.String r0 = "flex_end"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r6
            goto L_0x004b
        L_0x0018:
            java.lang.String r0 = "space_between"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r5
            goto L_0x004b
        L_0x0022:
            java.lang.String r0 = "flex_start"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r2
            goto L_0x004b
        L_0x002c:
            java.lang.String r0 = "space_around"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r4
            goto L_0x004b
        L_0x0036:
            java.lang.String r0 = "center"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r3
            goto L_0x004b
        L_0x0040:
            java.lang.String r0 = "stretch"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004a
            r8 = r1
            goto L_0x004b
        L_0x004a:
            r8 = -1
        L_0x004b:
            if (r8 == 0) goto L_0x005a
            if (r8 == r6) goto L_0x0059
            if (r8 == r3) goto L_0x0058
            if (r8 == r4) goto L_0x0057
            if (r8 == r5) goto L_0x0056
            return r1
        L_0x0056:
            return r4
        L_0x0057:
            return r5
        L_0x0058:
            return r3
        L_0x0059:
            return r6
        L_0x005a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.eV.rJU.sWS(java.lang.String):int");
    }

    private int vZ(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c = 1;
                    break;
                }
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c = 2;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 4;
            case 2:
                return 3;
            case 3:
                return 1;
            default:
                return 0;
        }
    }

    /* renamed from: Eq */
    public eV Is() {
        eV eVVar = new eV(this.vDE);
        eVVar.Is((Eq) this);
        return eVVar;
    }

    public int PLq(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c = 0;
                    break;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    public Is.C0040Is nO() {
        return new Is(this);
    }

    public void vDE() {
        super.vDE();
        ((eV) this.eV).setFlexDirection(this.YOp);
        ((eV) this.eV).setFlexWrap(this.qd);
        ((eV) this.eV).setJustifyContent(this.rQ);
        ((eV) this.eV).setAlignItems(this.Zs);
        ((eV) this.eV).setAlignContent(this.ob);
    }

    public void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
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
                    this.Zs = Bm(str2);
                    return;
                case 1:
                    this.YOp = PLq(str2);
                    return;
                case 2:
                    this.ob = sWS(str2);
                    return;
                case 3:
                    this.qd = eAq(str2);
                    return;
                case 4:
                    this.rQ = vZ(str2);
                    return;
                default:
                    return;
            }
        }
    }
}
