package com.bytedance.adsdk.ugeno.EM.Is;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class vDE implements Eq {
    private List<EM> Is = new CopyOnWriteArrayList();

    public void Is(EM em) {
        this.Is.add(em);
    }

    public void Is(String str) {
        if (!this.Is.isEmpty()) {
            for (EM Is2 : this.Is) {
                Is2.Is(str);
            }
        }
    }
}
