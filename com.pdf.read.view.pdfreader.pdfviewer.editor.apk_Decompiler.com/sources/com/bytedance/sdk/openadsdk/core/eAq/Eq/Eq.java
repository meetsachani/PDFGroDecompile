package com.bytedance.sdk.openadsdk.core.eAq.Eq;

import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.openadsdk.vDE.vDE;
import java.io.File;
import java.util.List;

public class Eq extends vDE {
    public Eq(int i, int i2) {
        super(i, i2);
    }

    public void Is(List<File> list) {
        int size = list.size();
        if (!Is(0, size)) {
            for (File next : list) {
                bTR.Eq(next);
                size--;
                if (Is(next, 0, size)) {
                    return;
                }
            }
        }
    }

    public Eq(int i, int i2, boolean z) {
        super(i, i2);
        this.Is = z;
    }
}
