package oOOO0O0O.o0Oo0Oo0;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Oooo000 {
    private static final Comparator<C4674OooOooo> INDEX_COMPARATOR = new C6937OooO0Oo(22);
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private static final Comparator<C4674OooOooo> VALUE_COMPARATOR = new C6937OooO0Oo(23);
    private int currentSortOrder = -1;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private final C4674OooOooo[] recycledSamples = new C4674OooOooo[5];
    private final ArrayList<C4674OooOooo> samples = new ArrayList<>();
    private int totalWeight;

    public Oooo000(int i) {
        this.maxWeight = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.o0Oo0Oo0.OooOooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: oOOO0O0O.o0Oo0Oo0.OooOooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: oOOO0O0O.o0Oo0Oo0.OooOooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.currentSortOrder
            r1 = 1
            if (r0 == r1) goto L_0x000e
            java.util.ArrayList<oOOO0O0O.o0Oo0Oo0.OooOooo> r0 = r3.samples
            java.util.Comparator<oOOO0O0O.o0Oo0Oo0.OooOooo> r2 = INDEX_COMPARATOR
            java.util.Collections.sort(r0, r2)
            r3.currentSortOrder = r1
        L_0x000e:
            int r0 = r3.recycledSampleCount
            if (r0 <= 0) goto L_0x001a
            oOOO0O0O.o0Oo0Oo0.OooOooo[] r2 = r3.recycledSamples
            int r0 = r0 - r1
            r3.recycledSampleCount = r0
            r0 = r2[r0]
            goto L_0x001f
        L_0x001a:
            oOOO0O0O.o0Oo0Oo0.OooOooo r0 = new oOOO0O0O.o0Oo0Oo0.OooOooo
            r0.<init>()
        L_0x001f:
            int r1 = r3.nextSampleIndex
            int r2 = r1 + 1
            r3.nextSampleIndex = r2
            r0.HISPj7KHQ7 = r1
            r0.Wja3o2vx62 = r4
            r0.eyd3OXAZgV = r5
            java.util.ArrayList<oOOO0O0O.o0Oo0Oo0.OooOooo> r5 = r3.samples
            r5.add(r0)
            int r5 = r3.totalWeight
            int r5 = r5 + r4
            r3.totalWeight = r5
        L_0x0035:
            int r4 = r3.totalWeight
            int r5 = r3.maxWeight
            if (r4 <= r5) goto L_0x006a
            int r4 = r4 - r5
            java.util.ArrayList<oOOO0O0O.o0Oo0Oo0.OooOooo> r5 = r3.samples
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            oOOO0O0O.o0Oo0Oo0.OooOooo r5 = (oOOO0O0O.o0Oo0Oo0.C4674OooOooo) r5
            int r1 = r5.Wja3o2vx62
            if (r1 > r4) goto L_0x0061
            int r4 = r3.totalWeight
            int r4 = r4 - r1
            r3.totalWeight = r4
            java.util.ArrayList<oOOO0O0O.o0Oo0Oo0.OooOooo> r4 = r3.samples
            r4.remove(r0)
            int r4 = r3.recycledSampleCount
            r0 = 5
            if (r4 >= r0) goto L_0x0035
            oOOO0O0O.o0Oo0Oo0.OooOooo[] r0 = r3.recycledSamples
            int r1 = r4 + 1
            r3.recycledSampleCount = r1
            r0[r4] = r5
            goto L_0x0035
        L_0x0061:
            int r1 = r1 - r4
            r5.Wja3o2vx62 = r1
            int r5 = r3.totalWeight
            int r5 = r5 - r4
            r3.totalWeight = r5
            goto L_0x0035
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo0.Oooo000.HISPj7KHQ7(int, float):void");
    }

    public final float Wja3o2vx62() {
        if (this.currentSortOrder != 0) {
            Collections.sort(this.samples, VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
        float f = 0.5f * ((float) this.totalWeight);
        int i = 0;
        for (int i2 = 0; i2 < this.samples.size(); i2++) {
            C4674OooOooo oooOooo = this.samples.get(i2);
            i += oooOooo.Wja3o2vx62;
            if (((float) i) >= f) {
                return oooOooo.eyd3OXAZgV;
            }
        }
        if (this.samples.isEmpty()) {
            return Float.NaN;
        }
        return ((C4674OooOooo) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.samples)).eyd3OXAZgV;
    }

    public final void eyd3OXAZgV() {
        this.samples.clear();
        this.currentSortOrder = -1;
        this.nextSampleIndex = 0;
        this.totalWeight = 0;
    }
}
