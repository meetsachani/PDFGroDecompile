package com.bytedance.sdk.component.vDE.Is.Is.Is;

import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Da;
import com.bytedance.sdk.component.vDE.Is.eAq;
import java.io.IOException;
import java.util.List;

public class Eq implements Da.Is {
    int Eq = 0;
    List<Da> Is;
    eAq vDE;

    public Eq(List<Da> list, eAq eaq) {
        this.Is = list;
        this.vDE = eaq;
    }

    public eAq Is() {
        return this.vDE;
    }

    public Bm Is(eAq eaq) throws IOException {
        this.vDE = eaq;
        int i = this.Eq + 1;
        this.Eq = i;
        if (i >= this.Is.size()) {
            return null;
        }
        return this.Is.get(this.Eq).Is(this);
    }
}
