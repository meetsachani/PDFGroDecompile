package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.Paint;
import com.bytedance.adsdk.vDE.Eq.Is.EM;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.ySz;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import java.util.List;

public class ID implements Eq {
    private final vDE Da;
    private final com.bytedance.adsdk.vDE.Eq.Is.Is EM;
    private final List<com.bytedance.adsdk.vDE.Eq.Is.vDE> Eq;
    private final String Is;
    private final float VH;
    private final Is bTR;
    private final EM eV;
    private final boolean nO;
    private final com.bytedance.adsdk.vDE.Eq.Is.vDE rJU;
    private final com.bytedance.adsdk.vDE.Eq.Is.vDE vDE;

    /* renamed from: com.bytedance.adsdk.vDE.Eq.vDE.ID$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;
        static final /* synthetic */ int[] vDE;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE[] r0 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vDE = r0
                r1 = 1
                com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE r2 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.BEVEL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = vDE     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE r3 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.MITER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = vDE     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE r4 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.ROUND     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.bytedance.adsdk.vDE.Eq.vDE.ID$Is[] r3 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                Is = r3
                com.bytedance.adsdk.vDE.Eq.vDE.ID$Is r4 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.BUTT     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = Is     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.bytedance.adsdk.vDE.Eq.vDE.ID$Is r3 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.ROUND     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x004d }
                com.bytedance.adsdk.vDE.Eq.vDE.ID$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.vDE.ID.AnonymousClass1.<clinit>():void");
        }
    }

    public enum Is {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap Is() {
            int i = AnonymousClass1.Is[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum vDE {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join Is() {
            int i = AnonymousClass1.vDE[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public ID(String str, com.bytedance.adsdk.vDE.Eq.Is.vDE vde, List<com.bytedance.adsdk.vDE.Eq.Is.vDE> list, com.bytedance.adsdk.vDE.Eq.Is.Is is, EM em, com.bytedance.adsdk.vDE.Eq.Is.vDE vde2, Is is2, vDE vde3, float f, boolean z) {
        this.Is = str;
        this.vDE = vde;
        this.Eq = list;
        this.EM = is;
        this.eV = em;
        this.rJU = vde2;
        this.bTR = is2;
        this.Da = vde3;
        this.VH = f;
        this.nO = z;
    }

    public vDE Da() {
        return this.Da;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.vDE EM() {
        return this.rJU;
    }

    public EM Eq() {
        return this.eV;
    }

    public Eq Is(VH vh, bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is) {
        return new ySz(vh, is, this);
    }

    public float VH() {
        return this.VH;
    }

    public Is bTR() {
        return this.bTR;
    }

    public List<com.bytedance.adsdk.vDE.Eq.Is.vDE> eV() {
        return this.Eq;
    }

    public boolean nO() {
        return this.nO;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.vDE rJU() {
        return this.vDE;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.Is vDE() {
        return this.EM;
    }

    public String Is() {
        return this.Is;
    }
}
