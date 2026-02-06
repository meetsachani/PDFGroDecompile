package com.bytedance.adsdk.Is.vDE.Eq.Is;

import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.Is.ySz;
import java.util.Deque;

public class vDE extends rJU {
    public int Is(String str, int i, Deque<Is> deque, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        if ('\'' != Is(i, str)) {
            return is.Is(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && Is(i3, str) != '\'') {
            i3++;
        }
        if (Is(i3, str) == '\'') {
            deque.push(new ySz(str.substring(i2, i3)));
            return i3 + 1;
        }
        throw new com.bytedance.adsdk.Is.Is.Is("String expression not surrounded by '", str.substring(i));
    }
}
