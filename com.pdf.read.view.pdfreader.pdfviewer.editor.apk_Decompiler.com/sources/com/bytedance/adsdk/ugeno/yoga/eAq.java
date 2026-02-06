package com.bytedance.adsdk.ugeno.yoga;

public class eAq extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            vZ();
        } finally {
            super.finalize();
        }
    }

    public void vZ() {
        long j = this.Is;
        if (j != 0) {
            this.Is = 0;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
