package com.bytedance.adsdk.vDE.Eq.Eq;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.Eq.eV;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import com.bytedance.adsdk.vDE.Eq.vDE.Da;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.eV;
import com.bytedance.adsdk.vDE.Is.vDE.Da;
import com.bytedance.adsdk.vDE.Is.vDE.EM;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.YWK;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.eV.nO;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Is implements eV, Is.C0043Is {
    private final Paint Bm;
    private final Matrix Da = new Matrix();
    private List<Is> DaZ;
    private final RectF Dv;
    final YWK EM;
    final eV Eq;
    /* access modifiers changed from: private */
    public EM HO;
    private final RectF ID;
    final Matrix Is;
    private final Paint PLq;
    private final List<com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>> SSI;
    private final Matrix VH = new Matrix();
    private Is Xfp;
    private final RectF YWK;
    private Paint aW;
    private final Path bTR = new Path();
    private float by;
    private final Paint eAq;
    float eV;
    private Da feP;
    private boolean hi;
    private Is iEF;
    private final Paint nO = new com.bytedance.adsdk.vDE.Is.Is(1);
    BlurMaskFilter rJU;
    private final RectF sWS;
    private final RectF uQ;
    final VH vDE;
    private final Matrix vW;
    private final Paint vZ;
    private final String ySz;
    private boolean zN;

    /* renamed from: com.bytedance.adsdk.vDE.Eq.Eq.Is$2  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] Is;
        static final /* synthetic */ int[] vDE;

        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.vDE.Da$Is[] r0 = com.bytedance.adsdk.vDE.Eq.vDE.Da.Is.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vDE = r0
                r1 = 1
                com.bytedance.adsdk.vDE.Eq.vDE.Da$Is r2 = com.bytedance.adsdk.vDE.Eq.vDE.Da.Is.MASK_MODE_NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = vDE     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.vDE.Da$Is r3 = com.bytedance.adsdk.vDE.Eq.vDE.Da.Is.MASK_MODE_SUBTRACT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = vDE     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.adsdk.vDE.Eq.vDE.Da$Is r4 = com.bytedance.adsdk.vDE.Eq.vDE.Da.Is.MASK_MODE_INTERSECT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = vDE     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bytedance.adsdk.vDE.Eq.vDE.Da$Is r5 = com.bytedance.adsdk.vDE.Eq.vDE.Da.Is.MASK_MODE_ADD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is[] r4 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                Is = r4
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r5 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.SHAPE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = Is     // Catch:{ NoSuchFieldError -> 0x004e }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r4 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.PRE_COMP     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.SOLID     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.IMAGE     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x006d }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.NULL     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.TEXT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0083 }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$Is r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.Is.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.Is.AnonymousClass2.<clinit>():void");
        }
    }

    public Is(VH vh, eV eVVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.PLq = new com.bytedance.adsdk.vDE.Is.Is(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.eAq = new com.bytedance.adsdk.vDE.Is.Is(1, mode2);
        com.bytedance.adsdk.vDE.Is.Is is = new com.bytedance.adsdk.vDE.Is.Is(1);
        this.vZ = is;
        this.Bm = new com.bytedance.adsdk.vDE.Is.Is(PorterDuff.Mode.CLEAR);
        this.sWS = new RectF();
        this.YWK = new RectF();
        this.uQ = new RectF();
        this.ID = new RectF();
        this.Dv = new RectF();
        this.Is = new Matrix();
        this.SSI = new ArrayList();
        this.hi = true;
        this.eV = 0.0f;
        this.vW = new Matrix();
        this.by = 1.0f;
        this.vDE = vh;
        this.Eq = eVVar;
        this.ySz = eVVar.rJU() + "#draw";
        if (eVVar.eAq() == eV.vDE.INVERT) {
            is.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            is.setXfermode(new PorterDuffXfermode(mode));
        }
        YWK nO2 = eVVar.sWS().nO();
        this.EM = nO2;
        nO2.Is((Is.C0043Is) this);
        if (eVVar.nO() != null && !eVVar.nO().isEmpty()) {
            Da da = new Da(eVVar.nO());
            this.feP = da;
            for (com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> Is2 : da.vDE()) {
                Is2.Is((Is.C0043Is) this);
            }
            for (com.bytedance.adsdk.vDE.Is.vDE.Is next : this.feP.Eq()) {
                Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) next);
                next.Is((Is.C0043Is) this);
            }
        }
        eAq();
    }

    private boolean Bm() {
        if (this.feP.vDE().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.feP.Is().size(); i++) {
            if (this.feP.Is().get(i).Is() != Da.Is.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void eAq() {
        boolean z = true;
        if (!this.Eq.EM().isEmpty()) {
            EM em = new EM(this.Eq.EM());
            this.HO = em;
            em.Is();
            this.HO.Is((Is.C0043Is) new Is.C0043Is() {
                public void Is() {
                    Is is = Is.this;
                    is.vDE(is.HO.VH() == 1.0f);
                }
            });
            if (((Float) this.HO.bTR()).floatValue() != 1.0f) {
                z = false;
            }
            vDE(z);
            Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.HO);
            return;
        }
        vDE(true);
    }

    private void sWS() {
        if (this.DaZ == null) {
            if (this.Xfp == null) {
                this.DaZ = Collections.emptyList();
                return;
            }
            this.DaZ = new ArrayList();
            for (Is is = this.Xfp; is != null; is = is.Xfp) {
                this.DaZ.add(is);
            }
        }
    }

    private void vZ() {
        this.vDE.invalidateSelf();
    }

    public boolean Da() {
        return this.hi;
    }

    public Matrix EM() {
        return this.vW;
    }

    public void Is(List<Eq> list, List<Eq> list2) {
    }

    public nO PLq() {
        return this.Eq.Xfp();
    }

    public String VH() {
        return this.Eq.rJU();
    }

    public boolean bTR() {
        com.bytedance.adsdk.vDE.Is.vDE.Da da = this.feP;
        return da != null && !da.vDE().isEmpty();
    }

    public String eV() {
        eV eVVar = this.Eq;
        if (eVVar != null) {
            return eVVar.bTR();
        }
        return null;
    }

    public com.bytedance.adsdk.vDE.Eq.vDE.Is nO() {
        return this.Eq.iEF();
    }

    public float rJU() {
        return this.by;
    }

    public eV vDE() {
        return this.Eq;
    }

    private void EM(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is, com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2) {
        rJU.Is(canvas, this.sWS, this.PLq);
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        this.nO.setAlpha((int) (((float) is2.bTR().intValue()) * 2.55f));
        canvas.drawPath(this.bTR, this.nO);
        canvas.restore();
    }

    public boolean Eq() {
        return this.iEF != null;
    }

    public void vDE(Is is) {
        this.Xfp = is;
    }

    private void Eq(float f) {
        this.vDE.SSI().Eq().Is(this.Eq.rJU(), f);
    }

    public static Is Is(vDE vde, eV eVVar, VH vh, bTR btr, Context context) {
        switch (AnonymousClass2.Is[eVVar.PLq().ordinal()]) {
            case 1:
                return new bTR(vh, eVVar, vde, btr);
            case 2:
                return new vDE(vh, eVVar, btr.vDE(eVVar.bTR()), btr, context);
            case 3:
                return new Da(vh, eVVar);
            case 4:
                if (Is(vh, eVVar, "text:")) {
                    return new Eq(vh, eVVar, context);
                }
                if (Is(vh, eVVar, "videoview:")) {
                    return new nO(vh, eVVar, context);
                }
                return new EM(vh, eVVar);
            case 5:
                return new rJU(vh, eVVar);
            case 6:
                return new VH(vh, eVVar);
            default:
                Objects.toString(eVVar.PLq());
                return null;
        }
    }

    private void eV(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is, com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2) {
        rJU.Is(canvas, this.sWS, this.PLq);
        canvas.drawRect(this.sWS, this.nO);
        this.eAq.setAlpha((int) (((float) is2.bTR().intValue()) * 2.55f));
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        canvas.drawPath(this.bTR, this.eAq);
        canvas.restore();
    }

    private void vDE(RectF rectF, Matrix matrix) {
        if (Eq() && this.Eq.eAq() != eV.vDE.INVERT) {
            this.ID.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.iEF.Is(this.ID, matrix, true);
            if (!rectF.intersect(this.ID)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    private void Eq(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is, com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2) {
        rJU.Is(canvas, this.sWS, this.eAq);
        canvas.drawRect(this.sWS, this.nO);
        this.eAq.setAlpha((int) (((float) is2.bTR().intValue()) * 2.55f));
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        canvas.drawPath(this.bTR, this.eAq);
        canvas.restore();
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        Is(i);
    }

    private void vDE(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is, com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2) {
        rJU.Is(canvas, this.sWS, this.nO);
        canvas.drawRect(this.sWS, this.nO);
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        this.nO.setAlpha((int) (((float) is2.bTR().intValue()) * 2.55f));
        canvas.drawPath(this.bTR, this.eAq);
        canvas.restore();
    }

    private static boolean Is(VH vh, eV eVVar, String str) {
        com.bytedance.adsdk.vDE.nO rJU2;
        if (vh == null || eVVar == null || str == null || (rJU2 = vh.rJU(eVVar.bTR())) == null) {
            return false;
        }
        return str.equals(rJU2.nO());
    }

    /* access modifiers changed from: private */
    public void vDE(boolean z) {
        if (z != this.hi) {
            this.hi = z;
            vZ();
        }
    }

    public void Is(boolean z) {
        if (z && this.aW == null) {
            this.aW = new com.bytedance.adsdk.vDE.Is.Is();
        }
        this.zN = z;
    }

    public void Is() {
        vZ();
    }

    public BlurMaskFilter vDE(float f) {
        if (this.eV == f) {
            return this.rJU;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.rJU = blurMaskFilter;
        this.eV = f;
        return blurMaskFilter;
    }

    public void Is(Is is) {
        this.iEF = is;
    }

    public void Is(com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?> is) {
        if (is != null) {
            this.SSI.add(is);
        }
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        this.sWS.set(0.0f, 0.0f, 0.0f, 0.0f);
        sWS();
        this.Is.set(matrix);
        if (z) {
            List<Is> list = this.DaZ;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.Is.preConcat(this.DaZ.get(size).EM.EM());
                }
            } else {
                Is is = this.Xfp;
                if (is != null) {
                    this.Is.preConcat(is.EM.EM());
                }
            }
        }
        this.Is.preConcat(this.EM.EM());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0055, code lost:
        r0 = r0.bTR();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.graphics.Canvas r7, android.graphics.Matrix r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = r6.ySz
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r0)
            boolean r0 = r6.hi
            if (r0 == 0) goto L_0x01bd
            com.bytedance.adsdk.vDE.Eq.Eq.eV r0 = r6.Eq
            boolean r0 = r0.HO()
            if (r0 == 0) goto L_0x0013
            goto L_0x01bd
        L_0x0013:
            r6.sWS()
            java.lang.String r0 = "Layer#parentMatrix"
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r0)
            android.graphics.Matrix r1 = r6.vW
            r1.set(r8)
            android.graphics.Matrix r1 = r6.Da
            r1.reset()
            android.graphics.Matrix r1 = r6.Da
            r1.set(r8)
            java.util.List<com.bytedance.adsdk.vDE.Eq.Eq.Is> r1 = r6.DaZ
            int r1 = r1.size()
            int r1 = r1 + -1
        L_0x0032:
            if (r1 < 0) goto L_0x004a
            android.graphics.Matrix r2 = r6.Da
            java.util.List<com.bytedance.adsdk.vDE.Eq.Eq.Is> r3 = r6.DaZ
            java.lang.Object r3 = r3.get(r1)
            com.bytedance.adsdk.vDE.Eq.Eq.Is r3 = (com.bytedance.adsdk.vDE.Eq.Eq.Is) r3
            com.bytedance.adsdk.vDE.Is.vDE.YWK r3 = r3.EM
            android.graphics.Matrix r3 = r3.EM()
            r2.preConcat(r3)
            int r1 = r1 + -1
            goto L_0x0032
        L_0x004a:
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r0)
            com.bytedance.adsdk.vDE.Is.vDE.YWK r0 = r6.EM
            com.bytedance.adsdk.vDE.Is.vDE.Is r0 = r0.Is()
            if (r0 == 0) goto L_0x0062
            java.lang.Object r0 = r0.bTR()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x0062
            int r0 = r0.intValue()
            goto L_0x0064
        L_0x0062:
            r0 = 100
        L_0x0064:
            float r9 = (float) r9
            r1 = 1132396544(0x437f0000, float:255.0)
            float r9 = r9 / r1
            float r0 = (float) r0
            float r9 = r9 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r9 = r9 / r0
            float r9 = r9 * r1
            int r9 = (int) r9
            boolean r0 = r6.Eq()
            java.lang.String r1 = "Layer#drawLayer"
            if (r0 != 0) goto L_0x009d
            boolean r0 = r6.bTR()
            if (r0 != 0) goto L_0x009d
            android.graphics.Matrix r8 = r6.Da
            com.bytedance.adsdk.vDE.Is.vDE.YWK r0 = r6.EM
            android.graphics.Matrix r0 = r0.EM()
            r8.preConcat(r0)
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r1)
            android.graphics.Matrix r8 = r6.Da
            r6.vDE(r7, r8, r9)
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r1)
            java.lang.String r7 = r6.ySz
            float r7 = com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r7)
            r6.Eq((float) r7)
            return
        L_0x009d:
            java.lang.String r0 = "Layer#computeBounds"
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r0)
            android.graphics.RectF r2 = r6.sWS
            android.graphics.Matrix r3 = r6.Da
            r4 = 0
            r6.Is((android.graphics.RectF) r2, (android.graphics.Matrix) r3, (boolean) r4)
            android.graphics.RectF r2 = r6.sWS
            r6.vDE(r2, r8)
            android.graphics.Matrix r2 = r6.Da
            com.bytedance.adsdk.vDE.Is.vDE.YWK r3 = r6.EM
            android.graphics.Matrix r3 = r3.EM()
            r2.preConcat(r3)
            android.graphics.RectF r2 = r6.sWS
            android.graphics.Matrix r3 = r6.Da
            r6.Is((android.graphics.RectF) r2, (android.graphics.Matrix) r3)
            android.graphics.RectF r2 = r6.YWK
            int r3 = r7.getWidth()
            float r3 = (float) r3
            int r4 = r7.getHeight()
            float r4 = (float) r4
            r5 = 0
            r2.set(r5, r5, r3, r4)
            android.graphics.Matrix r2 = r6.VH
            r7.getMatrix(r2)
            android.graphics.Matrix r2 = r6.VH
            boolean r2 = r2.isIdentity()
            if (r2 != 0) goto L_0x00ea
            android.graphics.Matrix r2 = r6.VH
            r2.invert(r2)
            android.graphics.Matrix r2 = r6.VH
            android.graphics.RectF r3 = r6.YWK
            r2.mapRect(r3)
        L_0x00ea:
            android.graphics.RectF r2 = r6.sWS
            android.graphics.RectF r3 = r6.YWK
            boolean r2 = r2.intersect(r3)
            if (r2 != 0) goto L_0x00f9
            android.graphics.RectF r2 = r6.sWS
            r2.set(r5, r5, r5, r5)
        L_0x00f9:
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r0)
            android.graphics.RectF r0 = r6.sWS
            float r0 = r0.width()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x017a
            android.graphics.RectF r0 = r6.sWS
            float r0 = r0.height()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x017a
            java.lang.String r0 = "Layer#saveLayer"
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r0)
            android.graphics.Paint r2 = r6.nO
            r3 = 255(0xff, float:3.57E-43)
            r2.setAlpha(r3)
            android.graphics.RectF r2 = r6.sWS
            android.graphics.Paint r3 = r6.nO
            com.bytedance.adsdk.vDE.rJU.rJU.Is((android.graphics.Canvas) r7, (android.graphics.RectF) r2, (android.graphics.Paint) r3)
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r0)
            r6.Is((android.graphics.Canvas) r7)
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r1)
            android.graphics.Matrix r2 = r6.Da
            r6.vDE(r7, r2, r9)
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r1)
            boolean r1 = r6.bTR()
            if (r1 == 0) goto L_0x0141
            android.graphics.Matrix r1 = r6.Da
            r6.Is((android.graphics.Canvas) r7, (android.graphics.Matrix) r1)
        L_0x0141:
            boolean r1 = r6.Eq()
            java.lang.String r2 = "Layer#restoreLayer"
            if (r1 == 0) goto L_0x0171
            java.lang.String r1 = "Layer#drawMatte"
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r1)
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r0)
            android.graphics.RectF r3 = r6.sWS
            android.graphics.Paint r4 = r6.vZ
            r5 = 19
            com.bytedance.adsdk.vDE.rJU.rJU.Is((android.graphics.Canvas) r7, (android.graphics.RectF) r3, (android.graphics.Paint) r4, (int) r5)
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r0)
            r6.Is((android.graphics.Canvas) r7)
            com.bytedance.adsdk.vDE.Eq.Eq.Is r0 = r6.iEF
            r0.Is((android.graphics.Canvas) r7, (android.graphics.Matrix) r8, (int) r9)
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r2)
            r7.restore()
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r2)
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r1)
        L_0x0171:
            com.bytedance.adsdk.vDE.eV.Is((java.lang.String) r2)
            r7.restore()
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r2)
        L_0x017a:
            boolean r8 = r6.zN
            if (r8 == 0) goto L_0x01b3
            android.graphics.Paint r8 = r6.aW
            if (r8 == 0) goto L_0x01b3
            android.graphics.Paint$Style r9 = android.graphics.Paint.Style.STROKE
            r8.setStyle(r9)
            android.graphics.Paint r8 = r6.aW
            r9 = -251901(0xfffffffffffc2803, float:NaN)
            r8.setColor(r9)
            android.graphics.Paint r8 = r6.aW
            r9 = 1082130432(0x40800000, float:4.0)
            r8.setStrokeWidth(r9)
            android.graphics.RectF r8 = r6.sWS
            android.graphics.Paint r9 = r6.aW
            r7.drawRect(r8, r9)
            android.graphics.Paint r8 = r6.aW
            android.graphics.Paint$Style r9 = android.graphics.Paint.Style.FILL
            r8.setStyle(r9)
            android.graphics.Paint r8 = r6.aW
            r9 = 1357638635(0x50ebebeb, float:3.1664855E10)
            r8.setColor(r9)
            android.graphics.RectF r8 = r6.sWS
            android.graphics.Paint r9 = r6.aW
            r7.drawRect(r8, r9)
        L_0x01b3:
            java.lang.String r7 = r6.ySz
            float r7 = com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r7)
            r6.Eq((float) r7)
            return
        L_0x01bd:
            java.lang.String r7 = r6.ySz
            com.bytedance.adsdk.vDE.eV.vDE((java.lang.String) r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.Is.Is(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    private void Is(Canvas canvas) {
        com.bytedance.adsdk.vDE.eV.Is("Layer#clearLayer");
        RectF rectF = this.sWS;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.Bm);
        com.bytedance.adsdk.vDE.eV.vDE("Layer#clearLayer");
    }

    private void Is(RectF rectF, Matrix matrix) {
        this.uQ.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (bTR()) {
            int size = this.feP.Is().size();
            for (int i = 0; i < size; i++) {
                com.bytedance.adsdk.vDE.Eq.vDE.Da da = this.feP.Is().get(i);
                Path path = (Path) this.feP.vDE().get(i).bTR();
                if (path != null) {
                    this.bTR.set(path);
                    this.bTR.transform(matrix);
                    int i2 = AnonymousClass2.vDE[da.Is().ordinal()];
                    if (i2 != 1 && i2 != 2) {
                        if ((i2 != 3 && i2 != 4) || !da.EM()) {
                            this.bTR.computeBounds(this.Dv, false);
                            if (i == 0) {
                                this.uQ.set(this.Dv);
                            } else {
                                RectF rectF2 = this.uQ;
                                rectF2.set(Math.min(rectF2.left, this.Dv.left), Math.min(this.uQ.top, this.Dv.top), Math.max(this.uQ.right, this.Dv.right), Math.max(this.uQ.bottom, this.Dv.bottom));
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (!rectF.intersect(this.uQ)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    public void Is(int i) {
        this.by = (((float) i) / 255.0f) * (((float) (this.EM.Is() != null ? this.EM.Is().bTR().intValue() : 100)) / 100.0f);
    }

    private void Is(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.vDE.eV.Is("Layer#saveLayer");
        rJU.Is(canvas, this.sWS, this.PLq, 19);
        com.bytedance.adsdk.vDE.eV.vDE("Layer#saveLayer");
        for (int i = 0; i < this.feP.Is().size(); i++) {
            com.bytedance.adsdk.vDE.Eq.vDE.Da da = this.feP.Is().get(i);
            com.bytedance.adsdk.vDE.Is.vDE.Is is = this.feP.vDE().get(i);
            com.bytedance.adsdk.vDE.Is.vDE.Is is2 = this.feP.Eq().get(i);
            int i2 = AnonymousClass2.vDE[da.Is().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.nO.setColor(-16777216);
                        this.nO.setAlpha(255);
                        canvas.drawRect(this.sWS, this.nO);
                    }
                    if (da.EM()) {
                        Eq(canvas, matrix, is, is2);
                    } else {
                        Is(canvas, matrix, (com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path>) is);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (da.EM()) {
                            vDE(canvas, matrix, is, is2);
                        } else {
                            Is(canvas, matrix, is, is2);
                        }
                    }
                } else if (da.EM()) {
                    eV(canvas, matrix, is, is2);
                } else {
                    EM(canvas, matrix, is, is2);
                }
            } else if (Bm()) {
                this.nO.setAlpha(255);
                canvas.drawRect(this.sWS, this.nO);
            }
        }
        com.bytedance.adsdk.vDE.eV.Is("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.vDE.eV.vDE("Layer#restoreLayer");
    }

    private void Is(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is, com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2) {
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        this.nO.setAlpha((int) (((float) is2.bTR().intValue()) * 2.55f));
        canvas.drawPath(this.bTR, this.nO);
    }

    private void Is(Canvas canvas, Matrix matrix, com.bytedance.adsdk.vDE.Is.vDE.Is<Bm, Path> is) {
        this.bTR.set(is.bTR());
        this.bTR.transform(matrix);
        canvas.drawPath(this.bTR, this.eAq);
    }

    public void Is(float f) {
        this.EM.Is(f);
        if (this.feP != null) {
            for (int i = 0; i < this.feP.vDE().size(); i++) {
                this.feP.vDE().get(i).Is(f);
            }
        }
        EM em = this.HO;
        if (em != null) {
            em.Is(f);
        }
        Is is = this.iEF;
        if (is != null) {
            is.Is(f);
        }
        for (int i2 = 0; i2 < this.SSI.size(); i2++) {
            this.SSI.get(i2).Is(f);
        }
    }
}
