package com.bytedance.adsdk.vDE;

import android.util.Pair;
import com.bytedance.adsdk.vDE.rJU.EM;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class ID {
    private final Comparator<Pair<String, Float>> EM = new Comparator<Pair<String, Float>>() {
        /* renamed from: Is */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = ((Float) pair.second).floatValue();
            float floatValue2 = ((Float) pair2.second).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    };
    private final Map<String, EM> Eq = new HashMap();
    private boolean Is = false;
    private final Set<Object> vDE = new Is();

    public void Is(boolean z) {
        this.Is = z;
    }

    public void Is(String str, float f) {
        if (this.Is) {
            EM em = this.Eq.get(str);
            if (em == null) {
                em = new EM();
                this.Eq.put(str, em);
            }
            em.Is(f);
            if (str.equals("__container")) {
                Iterator<Object> it2 = this.vDE.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }
}
