package com.bytedance.adsdk.Is.vDE.Eq.Is;

import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.Is.nO;
import java.util.Deque;

public class eV extends rJU {
    public int Is(String str, int i, Deque<Is> deque, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        char Is;
        int i2 = i;
        while (true) {
            Is = Is(i2, str);
            if (!com.bytedance.adsdk.Is.vDE.eV.Is.vDE(Is) && !com.bytedance.adsdk.Is.vDE.eV.Is.Eq(Is)) {
                break;
            }
            i2++;
        }
        if (Is != '(') {
            return is.Is(str, i, deque);
        }
        deque.push(new nO(str.substring(i, i2)));
        return i2 + 1;
    }
}
