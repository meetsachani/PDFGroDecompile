package com.bytedance.adsdk.Is.vDE.Eq.Is;

import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.Is.HO;
import com.bytedance.adsdk.Is.vDE.vDE.Is.bTR;
import java.util.Deque;

public class Eq extends rJU {
    public int Is(String str, int i, Deque<Is> deque, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        char Is = Is(i, str);
        if (com.bytedance.adsdk.Is.vDE.eV.Is.vDE(Is) || Is == '$') {
            return Is(str, i, deque);
        }
        return is.Is(str, i, deque);
    }

    private int Is(String str, int i, Deque<Is> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char Is = Is(i2, str);
            if (!com.bytedance.adsdk.Is.vDE.eV.Is.vDE(Is) && !com.bytedance.adsdk.Is.vDE.eV.Is.Eq(Is) && '.' != Is && '[' != Is && ']' != Is && '_' != Is && '-' != Is && '$' != Is) {
                break;
            }
            i3++;
        }
        String substring = str.substring(i, i2);
        if (com.bytedance.adsdk.Is.vDE.EM.Is.Is(substring) != null) {
            deque.push(new bTR(substring));
        } else {
            deque.push(new HO(substring));
        }
        return i2;
    }
}
