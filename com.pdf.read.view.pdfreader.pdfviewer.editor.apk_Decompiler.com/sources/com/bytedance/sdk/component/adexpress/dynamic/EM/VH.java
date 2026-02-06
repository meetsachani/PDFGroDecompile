package com.bytedance.sdk.component.adexpress.dynamic.EM;

import java.util.Arrays;

public class VH {
    public float Is;
    public float vDE;

    public VH(float f, float f2) {
        this.Is = f;
        this.vDE = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VH vh = (VH) obj;
            return Float.compare(vh.Is, this.Is) == 0 && Float.compare(vh.vDE, this.vDE) == 0;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.Is), Float.valueOf(this.vDE)});
    }
}
