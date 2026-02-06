package com.bytedance.adsdk.vDE.Eq.Is;

import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.Arrays;
import java.util.List;

abstract class Bm<V, O> implements vZ<V, O> {
    final List<Is<V>> Is;

    public Bm(List<Is<V>> list) {
        this.Is = list;
    }

    public List<Is<V>> Eq() {
        return this.Is;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.Is.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.Is.toArray()));
        }
        return sb.toString();
    }

    public boolean vDE() {
        return this.Is.isEmpty() || (this.Is.size() == 1 && this.Is.get(0).eV());
    }
}
