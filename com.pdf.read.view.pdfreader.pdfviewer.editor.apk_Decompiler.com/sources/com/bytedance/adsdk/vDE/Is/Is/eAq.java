package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.Eq.vDE.VH;
import java.util.ArrayList;
import java.util.List;

public class eAq implements nO, vZ {
    private final String EM;
    private final Path Eq = new Path();
    private final Path Is = new Path();
    private final List<vZ> eV = new ArrayList();
    private final VH rJU;
    private final Path vDE = new Path();

    /* renamed from: com.bytedance.adsdk.vDE.Is.Is.eAq$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is[] r0 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.MERGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.ADD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.SUBTRACT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.INTERSECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x003e }
                com.bytedance.adsdk.vDE.Eq.vDE.VH$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.VH.Is.EXCLUDE_INTERSECTIONS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.Is.eAq.AnonymousClass1.<clinit>():void");
        }
    }

    public eAq(VH vh) {
        this.EM = vh.Is();
        this.rJU = vh;
    }

    public Path EM() {
        this.Eq.reset();
        if (this.rJU.Eq()) {
            return this.Eq;
        }
        int i = AnonymousClass1.Is[this.rJU.vDE().ordinal()];
        if (i == 1) {
            Is();
        } else if (i == 2) {
            Is(Path.Op.UNION);
        } else if (i == 3) {
            Is(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            Is(Path.Op.INTERSECT);
        } else if (i == 5) {
            Is(Path.Op.XOR);
        }
        return this.Eq;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.util.ListIterator<com.bytedance.adsdk.vDE.Is.Is.Eq> r3) {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x000c
            java.lang.Object r0 = r3.previous()
            if (r0 != r2) goto L_0x0000
        L_0x000c:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x0027
            java.lang.Object r0 = r3.previous()
            com.bytedance.adsdk.vDE.Is.Is.Eq r0 = (com.bytedance.adsdk.vDE.Is.Is.Eq) r0
            boolean r1 = r0 instanceof com.bytedance.adsdk.vDE.Is.Is.vZ
            if (r1 == 0) goto L_0x000c
            java.util.List<com.bytedance.adsdk.vDE.Is.Is.vZ> r1 = r2.eV
            com.bytedance.adsdk.vDE.Is.Is.vZ r0 = (com.bytedance.adsdk.vDE.Is.Is.vZ) r0
            r1.add(r0)
            r3.remove()
            goto L_0x000c
        L_0x0027:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.Is.eAq.Is(java.util.ListIterator):void");
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        for (int i = 0; i < this.eV.size(); i++) {
            this.eV.get(i).Is(list, list2);
        }
    }

    private void Is() {
        for (int i = 0; i < this.eV.size(); i++) {
            this.Eq.addPath(this.eV.get(i).EM());
        }
    }

    private void Is(Path.Op op) {
        this.vDE.reset();
        this.Is.reset();
        for (int size = this.eV.size() - 1; size > 0; size--) {
            vZ vZVar = this.eV.get(size);
            if (vZVar instanceof EM) {
                EM em = (EM) vZVar;
                List<vZ> vDE2 = em.vDE();
                for (int size2 = vDE2.size() - 1; size2 >= 0; size2--) {
                    Path EM2 = vDE2.get(size2).EM();
                    EM2.transform(em.Eq());
                    this.vDE.addPath(EM2);
                }
            } else {
                this.vDE.addPath(vZVar.EM());
            }
        }
        vZ vZVar2 = this.eV.get(0);
        if (vZVar2 instanceof EM) {
            EM em2 = (EM) vZVar2;
            List<vZ> vDE3 = em2.vDE();
            for (int i = 0; i < vDE3.size(); i++) {
                Path EM3 = vDE3.get(i).EM();
                EM3.transform(em2.Eq());
                this.Is.addPath(EM3);
            }
        } else {
            this.Is.set(vZVar2.EM());
        }
        this.Eq.op(this.Is, this.vDE, op);
    }
}
