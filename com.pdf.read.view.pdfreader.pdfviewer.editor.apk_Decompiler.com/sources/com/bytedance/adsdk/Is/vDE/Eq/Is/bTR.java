package com.bytedance.adsdk.Is.vDE.Eq.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.Is.sWS;
import java.util.Deque;

public class bTR extends rJU {
    private boolean Is(String str, int i, Deque<Is> deque) {
        if ('-' != Is(i, str)) {
            return com.bytedance.adsdk.Is.vDE.eV.Is.Eq(Is(i, str));
        }
        if (deque.peek() != null && !Eq.Is(deque.peek().Is())) {
            return false;
        }
        if (com.bytedance.adsdk.Is.vDE.eV.Is.Eq(Is(i + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
    }

    public int Is(String str, int i, Deque<Is> deque, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        char Is;
        if (!Is(str, i, deque)) {
            return is.Is(str, i, deque);
        }
        int i2 = Is(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            Is = Is(i2, str);
            if (com.bytedance.adsdk.Is.vDE.eV.Is.Eq(Is) || (!z && Is == '.')) {
                i2++;
                if (Is == '.') {
                    z = true;
                }
            }
        }
        if (Is != '.') {
            deque.push(new sWS(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
