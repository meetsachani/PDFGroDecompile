package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import java.util.ArrayList;
import java.util.List;

public class Da {
    private final List<com.bytedance.adsdk.vDE.Eq.vDE.Da> Eq;
    private final List<Is<Bm, Path>> Is;
    private final List<Is<Integer, Integer>> vDE;

    public Da(List<com.bytedance.adsdk.vDE.Eq.vDE.Da> list) {
        this.Eq = list;
        this.Is = new ArrayList(list.size());
        this.vDE = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.Is.add(list.get(i).vDE().Is());
            this.vDE.add(list.get(i).Eq().Is());
        }
    }

    public List<Is<Integer, Integer>> Eq() {
        return this.vDE;
    }

    public List<com.bytedance.adsdk.vDE.Eq.vDE.Da> Is() {
        return this.Eq;
    }

    public List<Is<Bm, Path>> vDE() {
        return this.Is;
    }
}
