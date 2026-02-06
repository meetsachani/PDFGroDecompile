package oOOO0O0O.o00oOoo0;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oo0O.C3259SJowARcXwM;
import oOOO0O0O.o00oo0O.C3262eyd3OXAZgV;
import oOOO0O0O.o00oo0o.C3291cWbN6pumKk;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3320OooO0OO;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oOoo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3203cWbN6pumKk {
    private Rect bounds;
    private C0789OooOOoo characters;
    private float endFrame;
    private Map<String, C3262eyd3OXAZgV> fonts;
    private float frameRate;
    private boolean hasDashPattern;
    private Map<String, C3189OooOOO0> images;
    private float imagesDpScale;
    private C0795SJowARcXwM layerMap;
    private List<C3291cWbN6pumKk> layers;
    private List<C3259SJowARcXwM> markers;
    private int maskAndMatteCount = 0;
    private final C3196OooOo00 performanceTracker = new C3196OooOo00();
    private Map<String, List<C3291cWbN6pumKk>> precomps;
    private float startFrame;
    private int unscaledHeight;
    private int unscaledWidth;
    private final HashSet<String> warnings = new HashSet<>();

    public final float BsUTWEAMAI() {
        return this.endFrame - this.startFrame;
    }

    public final float DxDJysLV5r() {
        return (float) ((long) ((BsUTWEAMAI() / this.frameRate) * 1000.0f));
    }

    public final void HISPj7KHQ7(String str) {
        C3316DxDJysLV5r.eyd3OXAZgV(str);
        this.warnings.add(str);
    }

    public final void OooO(int i) {
        this.maskAndMatteCount += i;
    }

    public final Map OooO00o() {
        float eyd3OXAZgV = C3320OooO0OO.eyd3OXAZgV();
        if (eyd3OXAZgV != this.imagesDpScale) {
            for (Map.Entry next : this.images.entrySet()) {
                this.images.put((String) next.getKey(), ((C3189OooOOO0) next.getValue()).HISPj7KHQ7(this.imagesDpScale / eyd3OXAZgV));
            }
        }
        this.imagesDpScale = eyd3OXAZgV;
        return this.images;
    }

    public final List OooO0O0() {
        return this.layers;
    }

    public final C3259SJowARcXwM OooO0OO(String str) {
        int size = this.markers.size();
        for (int i = 0; i < size; i++) {
            C3259SJowARcXwM sJowARcXwM = this.markers.get(i);
            if (sJowARcXwM.HISPj7KHQ7(str)) {
                return sJowARcXwM;
            }
        }
        return null;
    }

    public final int OooO0Oo() {
        return this.maskAndMatteCount;
    }

    public final List OooO0o(String str) {
        return this.precomps.get(str);
    }

    public final C3196OooOo00 OooO0o0() {
        return this.performanceTracker;
    }

    public final float OooO0oO() {
        return this.startFrame;
    }

    public final boolean OooO0oo() {
        return this.hasDashPattern;
    }

    public final void OooOO0(Rect rect, float f, float f2, float f3, ArrayList arrayList, C0795SJowARcXwM sJowARcXwM, HashMap hashMap, HashMap hashMap2, float f4, C0789OooOOoo oooOOoo, HashMap hashMap3, ArrayList arrayList2, int i, int i2) {
        this.bounds = rect;
        this.startFrame = f;
        this.endFrame = f2;
        this.frameRate = f3;
        this.layers = arrayList;
        this.layerMap = sJowARcXwM;
        this.precomps = hashMap;
        this.images = hashMap2;
        this.imagesDpScale = f4;
        this.characters = oooOOoo;
        this.fonts = hashMap3;
        this.markers = arrayList2;
        this.unscaledWidth = i;
        this.unscaledHeight = i2;
    }

    public final C3291cWbN6pumKk OooOO0O(long j) {
        return (C3291cWbN6pumKk) this.layerMap.DxDJysLV5r(j);
    }

    public final void OooOO0o() {
        this.hasDashPattern = true;
    }

    public final void OooOOO0(boolean z) {
        this.performanceTracker.Wja3o2vx62(z);
    }

    public final float OyIbF7L6XB() {
        return this.frameRate;
    }

    public final float R7N8DF4OVS() {
        return this.endFrame;
    }

    public final float SJowARcXwM(float f) {
        return C3321OyIbF7L6XB.R7N8DF4OVS(this.startFrame, this.endFrame, f);
    }

    public final Rect Wja3o2vx62() {
        return this.bounds;
    }

    public final Map cWbN6pumKk() {
        return this.fonts;
    }

    public final C0789OooOOoo eyd3OXAZgV() {
        return this.characters;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (C3291cWbN6pumKk OooOOo0 : this.layers) {
            sb.append(OooOOo0.OooOOo0("\t"));
        }
        return sb.toString();
    }
}
