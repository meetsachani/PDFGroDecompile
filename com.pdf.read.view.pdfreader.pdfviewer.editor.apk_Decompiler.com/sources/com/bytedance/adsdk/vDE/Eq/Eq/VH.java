package com.bytedance.adsdk.vDE.Eq.Eq;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.vDE.Eq.EM;
import com.bytedance.adsdk.vDE.Eq.Eq;
import com.bytedance.adsdk.vDE.Eq.Is.PLq;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.vDE.YWK;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.sWS;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VH extends Is {
    private final List<Is> Bm = new ArrayList();
    private final RectF Da = new RectF();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> DaZ;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> Dv;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> HO;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> ID;
    private final Paint PLq = new Paint(1) {
        {
            setStyle(Paint.Style.STROKE);
        }
    };
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> SSI;
    private final Matrix VH = new Matrix();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> Xfp;
    private final com.bytedance.adsdk.vDE.VH YWK;
    private final StringBuilder bTR = new StringBuilder(2);
    private final Map<EM, List<com.bytedance.adsdk.vDE.Is.Is.EM>> eAq = new HashMap();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> feP;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Typeface, Typeface> hi;
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> iEF;
    private final Paint nO = new Paint(1) {
        {
            setStyle(Paint.Style.FILL);
        }
    };
    private final sWS sWS;
    private final bTR uQ;
    private final LongSparseArray<String> vZ = new LongSparseArray<>();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> ySz;

    /* renamed from: com.bytedance.adsdk.vDE.Eq.Eq.VH$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.vDE$Is[] r0 = com.bytedance.adsdk.vDE.Eq.vDE.Is.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.vDE.Eq.vDE$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.Is.LEFT_ALIGN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.vDE$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.Is.RIGHT_ALIGN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.adsdk.vDE.Eq.vDE$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.Is.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.VH.AnonymousClass3.<clinit>():void");
        }
    }

    public static class Is {
        /* access modifiers changed from: private */
        public String Is;
        /* access modifiers changed from: private */
        public float vDE;

        private Is() {
            this.Is = "";
            this.vDE = 0.0f;
        }

        public void Is(String str, float f) {
            this.Is = str;
            this.vDE = f;
        }
    }

    public VH(com.bytedance.adsdk.vDE.VH vh, eV eVVar) {
        super(vh, eVVar);
        vDE vde;
        vDE vde2;
        com.bytedance.adsdk.vDE.Eq.Is.Is is;
        com.bytedance.adsdk.vDE.Eq.Is.Is is2;
        this.YWK = vh;
        this.uQ = eVVar.Is();
        sWS EM = eVVar.Dv().Is();
        this.sWS = EM;
        EM.Is((Is.C0043Is) this);
        Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) EM);
        PLq ySz2 = eVVar.ySz();
        if (!(ySz2 == null || (is2 = ySz2.Is) == null)) {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> Is2 = is2.Is();
            this.ID = Is2;
            Is2.Is((Is.C0043Is) this);
            Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.ID);
        }
        if (!(ySz2 == null || (is = ySz2.vDE) == null)) {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> Is3 = is.Is();
            this.ySz = Is3;
            Is3.Is((Is.C0043Is) this);
            Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.ySz);
        }
        if (!(ySz2 == null || (vde2 = ySz2.Eq) == null)) {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> Is4 = vde2.Is();
            this.HO = Is4;
            Is4.Is((Is.C0043Is) this);
            Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.HO);
        }
        if (ySz2 != null && (vde = ySz2.EM) != null) {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> Is5 = vde.Is();
            this.Xfp = Is5;
            Is5.Is((Is.C0043Is) this);
            Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.Xfp);
        }
    }

    private boolean Eq(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        super.Is(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, (float) this.uQ.EM().width(), (float) this.uQ.EM().height());
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        super.vDE(canvas, matrix, i);
        com.bytedance.adsdk.vDE.Eq.vDE vde = (com.bytedance.adsdk.vDE.Eq.vDE) this.sWS.bTR();
        Eq eq = this.uQ.sWS().get(vde.vDE);
        if (eq != null) {
            canvas.save();
            canvas.concat(matrix);
            Is(vde, matrix);
            if (this.YWK.DaZ()) {
                Is(vde, matrix, eq, canvas);
            } else {
                Is(vde, eq, canvas);
            }
            canvas.restore();
        }
    }

    private void Is(com.bytedance.adsdk.vDE.Eq.vDE vde, Matrix matrix) {
        com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is = this.Dv;
        if (is != null) {
            this.nO.setColor(is.bTR().intValue());
        } else {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is2 = this.ID;
            if (is2 != null) {
                this.nO.setColor(is2.bTR().intValue());
            } else {
                this.nO.setColor(vde.Da);
            }
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is3 = this.feP;
        if (is3 != null) {
            this.PLq.setColor(is3.bTR().intValue());
        } else {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Integer, Integer> is4 = this.ySz;
            if (is4 != null) {
                this.PLq.setColor(is4.bTR().intValue());
            } else {
                this.PLq.setColor(vde.VH);
            }
        }
        int intValue = ((this.EM.Is() == null ? 100 : this.EM.Is().bTR().intValue()) * 255) / 100;
        this.nO.setAlpha(intValue);
        this.PLq.setAlpha(intValue);
        com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> is5 = this.iEF;
        if (is5 != null) {
            this.PLq.setStrokeWidth(is5.bTR().floatValue());
            return;
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> is6 = this.HO;
        if (is6 != null) {
            this.PLq.setStrokeWidth(is6.bTR().floatValue());
        } else {
            this.PLq.setStrokeWidth(rJU.Is() * vde.nO);
        }
    }

    private Is vDE(int i) {
        for (int size = this.Bm.size(); size < i; size++) {
            this.Bm.add(new Is());
        }
        return this.Bm.get(i - 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(com.bytedance.adsdk.vDE.Eq.vDE r21, android.graphics.Matrix r22, com.bytedance.adsdk.vDE.Eq.Eq r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r0 = r8.SSI
            if (r0 == 0) goto L_0x0013
            java.lang.Object r0 = r0.bTR()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0015
        L_0x0013:
            float r0 = r9.Eq
        L_0x0015:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.bytedance.adsdk.vDE.rJU.rJU.Is((android.graphics.Matrix) r22)
            java.lang.String r0 = r9.Is
            java.util.List r12 = r8.Is((java.lang.String) r0)
            int r13 = r12.size()
            int r0 = r9.eV
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r1 = r8.DaZ
            if (r1 == 0) goto L_0x003e
            java.lang.Object r1 = r1.bTR()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L_0x003b:
            float r0 = r0 + r1
        L_0x003c:
            r14 = r0
            goto L_0x004d
        L_0x003e:
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r1 = r8.Xfp
            if (r1 == 0) goto L_0x003c
            java.lang.Object r1 = r1.bTR()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L_0x003b
        L_0x004d:
            r15 = 0
            r0 = -1
            r7 = r0
            r6 = r15
        L_0x0051:
            if (r6 >= r13) goto L_0x00b2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.vZ
            if (r0 != 0) goto L_0x0061
            r0 = 0
        L_0x005f:
            r2 = r0
            goto L_0x0064
        L_0x0061:
            float r0 = r0.x
            goto L_0x005f
        L_0x0064:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.Is(r1, r2, r3, r4, r5, r6)
            r5 = r15
        L_0x0075:
            int r0 = r6.size()
            if (r5 >= r0) goto L_0x00af
            java.lang.Object r0 = r6.get(r5)
            com.bytedance.adsdk.vDE.Eq.Eq.VH$Is r0 = (com.bytedance.adsdk.vDE.Eq.Eq.VH.Is) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = r0.vDE
            r4 = r24
            r8.Is((android.graphics.Canvas) r4, (com.bytedance.adsdk.vDE.Eq.vDE) r9, (int) r7, (float) r1)
            java.lang.String r1 = r0.Is
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.Is(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L_0x0075
        L_0x00af:
            int r6 = r17 + 1
            goto L_0x0051
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.VH.Is(com.bytedance.adsdk.vDE.Eq.vDE, android.graphics.Matrix, com.bytedance.adsdk.vDE.Eq.Eq, android.graphics.Canvas):void");
    }

    private void Is(String str, com.bytedance.adsdk.vDE.Eq.vDE vde, Eq eq, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            EM em = this.uQ.Bm().get(EM.Is(str.charAt(i), eq.Is(), eq.Eq()));
            if (em != null) {
                Is(em, f2, vde, canvas);
                canvas.translate((rJU.Is() * ((float) em.vDE()) * f2) + f3, 0.0f);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(com.bytedance.adsdk.vDE.Eq.vDE r19, com.bytedance.adsdk.vDE.Eq.Eq r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.Is((com.bytedance.adsdk.vDE.Eq.Eq) r9)
            if (r0 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.String r1 = r8.Is
            com.bytedance.adsdk.vDE.VH r2 = r7.YWK
            com.bytedance.adsdk.vDE.ySz r2 = r2.Xfp()
            if (r2 == 0) goto L_0x0021
            java.lang.String r3 = r18.VH()
            java.lang.String r1 = r2.vDE(r3, r1)
        L_0x0021:
            android.graphics.Paint r2 = r7.nO
            r2.setTypeface(r0)
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r0 = r7.SSI
            if (r0 == 0) goto L_0x0035
            java.lang.Object r0 = r0.bTR()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0037
        L_0x0035:
            float r0 = r8.Eq
        L_0x0037:
            android.graphics.Paint r2 = r7.nO
            float r3 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.PLq
            android.graphics.Paint r3 = r7.nO
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.PLq
            android.graphics.Paint r3 = r7.nO
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.eV
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r3 = r7.DaZ
            if (r3 == 0) goto L_0x006d
            java.lang.Object r3 = r3.bTR()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L_0x006b:
            float r2 = r2 + r3
            goto L_0x007c
        L_0x006d:
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r3 = r7.Xfp
            if (r3 == 0) goto L_0x007c
            java.lang.Object r3 = r3.bTR()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L_0x006b
        L_0x007c:
            float r3 = com.bytedance.adsdk.vDE.rJU.rJU.Is()
            float r3 = r3 * r2
            float r3 = r3 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r3 / r0
            java.util.List r12 = r7.Is((java.lang.String) r1)
            int r13 = r12.size()
            r14 = 0
            r0 = -1
            r15 = r0
            r6 = r14
        L_0x0092:
            if (r6 >= r13) goto L_0x00de
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.vZ
            if (r0 != 0) goto L_0x00a2
            r0 = 0
        L_0x00a0:
            r2 = r0
            goto L_0x00a5
        L_0x00a2:
            float r0 = r0.x
            goto L_0x00a0
        L_0x00a5:
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.Is(r1, r2, r3, r4, r5, r6)
            r1 = r14
        L_0x00b6:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x00db
            java.lang.Object r2 = r0.get(r1)
            com.bytedance.adsdk.vDE.Eq.Eq.VH$Is r2 = (com.bytedance.adsdk.vDE.Eq.Eq.VH.Is) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = r2.vDE
            r7.Is((android.graphics.Canvas) r10, (com.bytedance.adsdk.vDE.Eq.vDE) r8, (int) r15, (float) r3)
            java.lang.String r2 = r2.Is
            r7.Is((java.lang.String) r2, (com.bytedance.adsdk.vDE.Eq.vDE) r8, (android.graphics.Canvas) r10, (float) r11)
            r21.restore()
            int r1 = r1 + 1
            goto L_0x00b6
        L_0x00db:
            int r6 = r17 + 1
            goto L_0x0092
        L_0x00de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.VH.Is(com.bytedance.adsdk.vDE.Eq.vDE, com.bytedance.adsdk.vDE.Eq.Eq, android.graphics.Canvas):void");
    }

    private void Is(Canvas canvas, com.bytedance.adsdk.vDE.Eq.vDE vde, int i, float f) {
        float f2;
        float f3;
        PointF pointF = vde.eAq;
        PointF pointF2 = vde.vZ;
        float Is2 = rJU.Is();
        float f4 = 0.0f;
        if (pointF == null) {
            f2 = 0.0f;
        } else {
            f2 = (vde.rJU * 0.6f * Is2) + pointF.y;
        }
        float f5 = (((float) i) * vde.rJU * Is2) + f2;
        if (pointF == null) {
            f3 = 0.0f;
        } else {
            f3 = pointF.x;
        }
        if (pointF2 != null) {
            f4 = pointF2.x;
        }
        int i2 = AnonymousClass3.Is[vde.EM.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f5);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f5);
        } else if (i2 == 3) {
            canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f5);
        }
    }

    private Typeface Is(Eq eq) {
        Typeface bTR2;
        com.bytedance.adsdk.vDE.Is.vDE.Is<Typeface, Typeface> is = this.hi;
        if (is != null && (bTR2 = is.bTR()) != null) {
            return bTR2;
        }
        Typeface Is2 = this.YWK.Is(eq);
        if (Is2 != null) {
            return Is2;
        }
        return eq.EM();
    }

    private List<String> Is(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void Is(String str, com.bytedance.adsdk.vDE.Eq.vDE vde, Canvas canvas, float f) {
        int i = 0;
        while (i < str.length()) {
            String Is2 = Is(str, i);
            i += Is2.length();
            Is(Is2, vde, canvas);
            canvas.translate(this.nO.measureText(Is2) + f, 0.0f);
        }
    }

    private List<Is> Is(String str, float f, Eq eq, float f2, float f3, boolean z) {
        float f4;
        String str2 = str;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str2.charAt(i4);
            if (z) {
                EM em = this.uQ.Bm().get(EM.Is(charAt, eq.Is(), eq.Eq()));
                if (em != null) {
                    f4 = (rJU.Is() * ((float) em.vDE()) * f2) + f3;
                }
            } else {
                f4 = this.nO.measureText(str2.substring(i4, i4 + 1)) + f3;
            }
            if (charAt == ' ') {
                z2 = true;
                f7 = f4;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f6 = f4;
            } else {
                f6 += f4;
            }
            f5 += f4;
            if (f > 0.0f && f5 >= f && charAt != ' ') {
                i++;
                Is vDE = vDE(i);
                if (i3 == i2) {
                    String substring = str2.substring(i2, i4);
                    String trim = substring.trim();
                    vDE.Is(trim, (f5 - f4) - (((float) (trim.length() - substring.length())) * f7));
                    i2 = i4;
                    i3 = i2;
                    f5 = f4;
                    f6 = f5;
                } else {
                    String substring2 = str2.substring(i2, i3 - 1);
                    String trim2 = substring2.trim();
                    vDE.Is(trim2, ((f5 - f6) - (((float) (substring2.length() - trim2.length())) * f7)) - f7);
                    f5 = f6;
                    i2 = i3;
                }
            }
        }
        if (f5 > 0.0f) {
            i++;
            vDE(i).Is(str2.substring(i2), f5);
        }
        return this.Bm.subList(0, i);
    }

    private void Is(EM em, float f, com.bytedance.adsdk.vDE.Eq.vDE vde, Canvas canvas) {
        List<com.bytedance.adsdk.vDE.Is.Is.EM> Is2 = Is(em);
        for (int i = 0; i < Is2.size(); i++) {
            Path EM = Is2.get(i).EM();
            EM.computeBounds(this.Da, false);
            this.VH.reset();
            this.VH.preTranslate(0.0f, rJU.Is() * (-vde.bTR));
            this.VH.preScale(f, f);
            EM.transform(this.VH);
            if (vde.PLq) {
                Is(EM, this.nO, canvas);
                Is(EM, this.PLq, canvas);
            } else {
                Is(EM, this.PLq, canvas);
                Is(EM, this.nO, canvas);
            }
        }
    }

    private void Is(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    private void Is(String str, com.bytedance.adsdk.vDE.Eq.vDE vde, Canvas canvas) {
        if (vde.PLq) {
            Is(str, this.nO, canvas);
            Is(str, this.PLq, canvas);
            return;
        }
        Is(str, this.PLq, canvas);
        Is(str, this.nO, canvas);
    }

    private void Is(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    private List<com.bytedance.adsdk.vDE.Is.Is.EM> Is(EM em) {
        if (this.eAq.containsKey(em)) {
            return this.eAq.get(em);
        }
        List<YWK> Is2 = em.Is();
        int size = Is2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.vDE.Is.Is.EM(this.YWK, this, Is2.get(i), this.uQ));
        }
        this.eAq.put(em, arrayList);
        return arrayList;
    }

    private String Is(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!Eq(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = (long) codePointAt;
        if (this.vZ.indexOfKey(j) >= 0) {
            return this.vZ.get(j);
        }
        this.bTR.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.bTR.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.bTR.toString();
        this.vZ.put(j, sb);
        return sb;
    }
}
