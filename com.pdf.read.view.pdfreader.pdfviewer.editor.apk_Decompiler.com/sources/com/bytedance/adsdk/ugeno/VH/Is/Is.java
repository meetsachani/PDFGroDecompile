package com.bytedance.adsdk.ugeno.VH.Is;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.adsdk.ugeno.VH.rJU.vDE;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.bTR.EM;
import com.bytedance.adsdk.ugeno.bTR.Is;
import com.bytedance.adsdk.ugeno.eV;

public class Is extends vDE {
    private String Zs;
    private int eC;
    private int nr;
    private String ob;
    private String qd;
    private String rQ = "row";
    private boolean rmy;
    private Is.C0037Is tm;
    private boolean wt;

    public Is(Context context) {
        super(context);
    }

    private void EM() {
        if (!TextUtils.isEmpty(this.qd)) {
            ((com.bytedance.adsdk.ugeno.VH.rJU.Is) this.eV).setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            if (this.qd.startsWith("local://")) {
                try {
                    String replace = this.qd.replace("local://", "");
                    Context context = this.vDE;
                    vDE(Da.Is(context, EM.vDE(context, replace)));
                } catch (Throwable unused) {
                }
            } else {
                eV.Is().vDE().Is(this.VH, this.qd, new Is.C0035Is() {
                    public void Is(final Bitmap bitmap) {
                        if (bitmap != null) {
                            Da.Is(new Runnable() {
                                public void run() {
                                    Is.this.vDE(new BitmapDrawable(Is.this.vDE.getResources(), bitmap));
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public void Ki() {
        super.Ki();
        if (this.wt) {
            ((com.bytedance.adsdk.ugeno.VH.rJU.Is) this.eV).setTextColor(this.nr);
        }
        if (!this.rmy) {
            return;
        }
        if (this.RP) {
            Is(this.tm);
        } else {
            EM(this.eC);
        }
    }

    public void oGK() {
        super.oGK();
        if (this.wt) {
            ((com.bytedance.adsdk.ugeno.VH.rJU.Is) this.eV).setTextColor(this.YOp);
        }
        if (!this.rmy) {
            return;
        }
        if (this.RP) {
            Is(this.Gj);
        } else {
            EM(this.sp);
        }
    }

    public void vDE() {
        super.vDE();
        EM();
        ((com.bytedance.adsdk.ugeno.VH.rJU.Is) this.eV).setGravity(17);
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -962590849:
                if (str.equals("direction")) {
                    c = 0;
                    break;
                }
                break;
            case -808924190:
                if (str.equals("highlightTextColor")) {
                    c = 1;
                    break;
                }
                break;
            case -104120541:
                if (str.equals("highlightedTextColor")) {
                    c = 2;
                    break;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    c = 3;
                    break;
                }
                break;
            case 496106759:
                if (str.equals("highlightImage")) {
                    c = 4;
                    break;
                }
                break;
            case 1126933377:
                if (str.equals("highlightBackgroundColor")) {
                    c = 5;
                    break;
                }
                break;
            case 1132404089:
                if (str.equals("highlightBackgroundImage")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.rQ = str2;
                return;
            case 1:
            case 2:
                this.nr = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                this.wt = true;
                return;
            case 3:
                this.qd = str2;
                return;
            case 4:
                this.Zs = str2;
                return;
            case 5:
                if (com.bytedance.adsdk.ugeno.bTR.Is.Eq(str2)) {
                    this.RP = true;
                    this.tm = com.bytedance.adsdk.ugeno.bTR.Is.vDE(str2);
                } else {
                    this.eC = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                    this.RP = false;
                }
                this.rmy = true;
                return;
            case 6:
                this.ob = str2;
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r4.rQ
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1781065991: goto L_0x002d;
                case -1354837162: goto L_0x0023;
                case -207799939: goto L_0x0019;
                case 113114: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x0037
        L_0x000f:
            java.lang.String r1 = "row"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0037
            r0 = 3
            goto L_0x0038
        L_0x0019:
            java.lang.String r1 = "row_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0037
            r0 = 0
            goto L_0x0038
        L_0x0023:
            java.lang.String r1 = "column"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0037
            r0 = r3
            goto L_0x0038
        L_0x002d:
            java.lang.String r1 = "column_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0037
            r0 = r2
            goto L_0x0038
        L_0x0037:
            r0 = -1
        L_0x0038:
            r1 = 0
            if (r0 == 0) goto L_0x0057
            if (r0 == r3) goto L_0x004f
            if (r0 == r2) goto L_0x0047
            T r0 = r4.eV
            com.bytedance.adsdk.ugeno.VH.rJU.Is r0 = (com.bytedance.adsdk.ugeno.VH.rJU.Is) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r5, r1, r1, r1)
            return
        L_0x0047:
            T r0 = r4.eV
            com.bytedance.adsdk.ugeno.VH.rJU.Is r0 = (com.bytedance.adsdk.ugeno.VH.rJU.Is) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r1, r5)
            return
        L_0x004f:
            T r0 = r4.eV
            com.bytedance.adsdk.ugeno.VH.rJU.Is r0 = (com.bytedance.adsdk.ugeno.VH.rJU.Is) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r5, r1, r1)
            return
        L_0x0057:
            T r0 = r4.eV
            com.bytedance.adsdk.ugeno.VH.rJU.Is r0 = (com.bytedance.adsdk.ugeno.VH.rJU.Is) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.VH.Is.Is.vDE(android.graphics.drawable.Drawable):void");
    }
}
