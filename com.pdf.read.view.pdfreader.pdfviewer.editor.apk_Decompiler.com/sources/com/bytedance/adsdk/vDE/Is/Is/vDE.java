package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.List;

public class vDE {
    private final List<feP> Is = new ArrayList();

    public void Is(feP fep) {
        this.Is.add(fep);
    }

    public void Is(Path path) {
        for (int size = this.Is.size() - 1; size >= 0; size--) {
            rJU.Is(path, this.Is.get(size));
        }
    }
}
