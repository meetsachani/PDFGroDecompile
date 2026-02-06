package oOOO0O0O.oO00o00o;

import java.util.Arrays;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;

/* renamed from: oOOO0O0O.oO00o00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7413HISPj7KHQ7 {
    private final Wja3o2vx62 colorSpace;
    private final float[] components;
    private final C9559OooO00o patternName = null;

    public C7413HISPj7KHQ7(float[] fArr, Wja3o2vx62 wja3o2vx62) {
        this.components = (float[]) fArr.clone();
        this.colorSpace = wja3o2vx62;
    }

    public final float[] HISPj7KHQ7() {
        Wja3o2vx62 wja3o2vx62 = this.colorSpace;
        return wja3o2vx62 == null ? (float[]) this.components.clone() : Arrays.copyOf(this.components, wja3o2vx62.Wja3o2vx62());
    }

    public final C9557HISPj7KHQ7 Wja3o2vx62() {
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        float[] fArr = this.components;
        hISPj7KHQ7.clear();
        for (float r7n8df4ovs : fArr) {
            hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(r7n8df4ovs));
        }
        C9559OooO00o oooO00o = this.patternName;
        if (oooO00o != null) {
            hISPj7KHQ7.OooOoOO(oooO00o);
        }
        return hISPj7KHQ7;
    }

    public final String toString() {
        return "PDColor{components=" + Arrays.toString(this.components) + ", patternName=" + this.patternName + "}";
    }
}
