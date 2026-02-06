package com.bytedance.adsdk.ugeno.VH.rJU;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.vDE.Eq;

public class vDE extends Eq<Is> {
    protected String Is;
    private float JSb;
    private boolean Kc;
    private float Sau;
    protected int YOp = -16777216;
    private int Zs = Integer.MAX_VALUE;
    private int eC = 8388611;
    @Deprecated
    private float iM;
    private float ki;
    @Deprecated
    private float mZS;
    @Deprecated
    private TextUtils.TruncateAt nr;
    private int ob;
    private float qd = 12.0f;
    private int rQ;
    private float rU;
    private float rmy = -1.0f;
    private float sBS = 400.0f;
    private int tm;
    private TextUtils.TruncateAt wt = TextUtils.TruncateAt.END;
    private int zA;

    public vDE(Context context) {
        super(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int Bm(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = -1178781136(0xffffffffb9bd3a30, float:-3.6092242E-4)
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 == r1) goto L_0x002b
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L_0x0021
            r1 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r0 == r1) goto L_0x0017
            goto L_0x0035
        L_0x0017:
            java.lang.String r0 = "bold"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0035
            r6 = r3
            goto L_0x0036
        L_0x0021:
            java.lang.String r0 = "normal"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0035
            r6 = r2
            goto L_0x0036
        L_0x002b:
            java.lang.String r0 = "italic"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0035
            r6 = r4
            goto L_0x0036
        L_0x0035:
            r6 = -1
        L_0x0036:
            if (r6 == 0) goto L_0x003c
            if (r6 == r4) goto L_0x003d
            r2 = r3
            goto L_0x003d
        L_0x003c:
            r2 = r4
        L_0x003d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.VH.rJU.vDE.Bm(java.lang.String):int");
    }

    private void EM() {
        ((Is) this.eV).setLineSpacing(0.0f, this.rmy);
    }

    private void VH() {
        float f = this.rmy;
        if (f <= 3.0f) {
            ((Is) this.eV).setLineSpacing(0.0f, f);
            return;
        }
        int round = Math.round(Da.Is(this.vDE, (f - (this.qd * 1.2f)) / 2.0f));
        int paddingTop = ((Is) this.eV).getPaddingTop() + round;
        int paddingBottom = ((Is) this.eV).getPaddingBottom() + round;
        T t = this.eV;
        ((Is) t).setPadding(((Is) t).getPaddingLeft(), paddingTop, ((Is) this.eV).getPaddingRight(), paddingBottom);
        ((Is) this.eV).setLineHeight(Math.round(Da.Is(this.vDE, this.rmy)));
    }

    private int YWK(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1026963764:
                if (str.equals(TtmlNode.UNDERLINE)) {
                    c = 0;
                    break;
                }
                break;
            case -972521773:
                if (str.equals("strikethrough")) {
                    c = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 8;
            case 1:
                return 16;
            default:
                return Integer.MAX_VALUE;
        }
    }

    private TextUtils.TruncateAt eAq(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case 100571:
                if (str.equals(TtmlNode.END)) {
                    c = 1;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.nr = TextUtils.TruncateAt.MIDDLE;
                break;
            case 1:
                this.nr = TextUtils.TruncateAt.END;
                break;
            case 2:
                this.nr = TextUtils.TruncateAt.START;
                break;
            default:
                this.nr = null;
                break;
        }
        return this.nr;
    }

    private int sWS(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    c = 1;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 2;
                    break;
                }
                break;
            case 108511772:
                if (str.equals(TtmlNode.RIGHT)) {
                    c = 3;
                    break;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 3:
                return 5;
            case 4:
                return 1;
            default:
                return 3;
        }
    }

    private TextUtils.TruncateAt vZ(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    /* renamed from: Eq */
    public Is Is() {
        Is is = new Is(this.vDE);
        is.Is(this);
        return is;
    }

    public void PLq(String str) {
        this.Is = str;
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("null", str)) {
                this.Is = "";
            }
            ((Is) this.eV).setText(this.Is);
        }
    }

    public void vDE() {
        super.vDE();
        if (TextUtils.equals("null", this.Is)) {
            this.Is = "";
        }
        PLq(this.Is);
        boolean z = true;
        ((Is) this.eV).setTextSize(1, this.qd);
        ((Is) this.eV).setTextColor(this.YOp);
        ((Is) this.eV).setLines(this.ob);
        ((Is) this.eV).setMaxLines(this.Zs);
        ((Is) this.eV).setGravity(this.eC);
        ((Is) this.eV).setIncludeFontPadding(false);
        Is(this.tm);
        if (vW()) {
            Is(this.wt);
        } else {
            Is(this.nr);
        }
        if (this.rmy > 0.0f) {
            if (vW()) {
                VH();
            } else {
                EM();
            }
        }
        ((Is) this.eV).setBreakStrategy(0);
        if (!vW()) {
            ((Is) this.eV).setShadowLayer(this.rU, this.mZS, this.iM, this.zA);
        } else if (this.Kc) {
            if (this.rU <= 0.0f) {
                this.rU = 1.0E-5f;
            }
            ((Is) this.eV).setShadowLayer(this.rU, this.ki, this.Sau, this.zA);
        }
        int i = this.rQ;
        if (i == 1) {
            ((Is) this.eV).setTypeface(Typeface.DEFAULT, i);
        } else {
            Typeface typeface = Typeface.DEFAULT;
            int i2 = (int) this.sBS;
            if (i != 2) {
                z = false;
            }
            ((Is) this.eV).setTypeface(Typeface.create(typeface, i2, z));
        }
        if (Da.Is(this.vDE, this.qd) > 0.0f) {
            ((Is) this.eV).setLetterSpacing(this.JSb / Da.Is(this.vDE, this.qd));
        }
    }

    public void Is(int i) {
        this.tm = i;
        if (i != Integer.MAX_VALUE) {
            ((Is) this.eV).setPaintFlags(i);
        }
    }

    public void Is(TextUtils.TruncateAt truncateAt) {
        if (truncateAt != null) {
            ((Is) this.eV).setEllipsize(truncateAt);
        }
    }

    public void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            super.Is(str, str2);
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1621067310:
                    if (str.equals("shadowRadius")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1589741021:
                    if (str.equals("shadowColor")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1230714651:
                    if (str.equals("shadowOffsetX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1230714650:
                    if (str.equals("shadowOffsetY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1065511464:
                    if (str.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c = 4;
                        break;
                    }
                    break;
                case -1063571914:
                    if (str.equals("textColor")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1048634236:
                    if (str.equals("textStyle")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1021145689:
                    if (str.equals("shadowBlur")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1003668786:
                    if (str.equals("textSize")) {
                        c = 8;
                        break;
                    }
                    break;
                case -879295043:
                    if (str.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        c = 9;
                        break;
                    }
                    break;
                case -756368940:
                    if (str.equals("shadowDx")) {
                        c = 10;
                        break;
                    }
                    break;
                case -756368939:
                    if (str.equals("shadowDy")) {
                        c = 11;
                        break;
                    }
                    break;
                case -734428249:
                    if (str.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c = 12;
                        break;
                    }
                    break;
                case -515807685:
                    if (str.equals("lineHeight")) {
                        c = 13;
                        break;
                    }
                    break;
                case 3556653:
                    if (str.equals("text")) {
                        c = 14;
                        break;
                    }
                    break;
                case 102977279:
                    if (str.equals("lines")) {
                        c = 15;
                        break;
                    }
                    break;
                case 188702929:
                    if (str.equals("ellipsis")) {
                        c = 16;
                        break;
                    }
                    break;
                case 390232059:
                    if (str.equals("maxLines")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1554823821:
                    if (str.equals("ellipsize")) {
                        c = 18;
                        break;
                    }
                    break;
                case 2111078717:
                    if (str.equals("letterSpacing")) {
                        c = 19;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 7:
                    this.rU = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 1:
                    this.zA = Is.Is(str2);
                    this.Kc = true;
                    return;
                case 2:
                    this.ki = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 3:
                    this.Sau = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 4:
                    this.eC = sWS(str2);
                    return;
                case 5:
                    this.YOp = Is.Is(str2);
                    return;
                case 6:
                    this.rQ = Bm(str2);
                    return;
                case 8:
                    this.qd = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 9:
                    this.tm = YWK(str2);
                    return;
                case 10:
                    this.mZS = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 11:
                    this.iM = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 12:
                    float Is2 = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, -1.0f);
                    this.sBS = Is2;
                    if (Is2 < 1.0f || Is2 > 1000.0f) {
                        this.sBS = 400.0f;
                        return;
                    }
                    return;
                case 13:
                    this.rmy = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                    return;
                case 14:
                    this.Is = str2;
                    return;
                case 15:
                    this.ob = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0);
                    return;
                case 16:
                    this.wt = vZ(str2);
                    return;
                case 17:
                    int i = Integer.MAX_VALUE;
                    int Is3 = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, Integer.MAX_VALUE);
                    if (Is3 > 0) {
                        i = Is3;
                    }
                    this.Zs = i;
                    return;
                case 18:
                    this.nr = eAq(str2);
                    return;
                case 19:
                    this.JSb = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                default:
                    return;
            }
        }
    }
}
