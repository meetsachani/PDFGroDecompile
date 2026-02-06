package com.bytedance.adsdk.Is.vDE.Eq.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.Is.YWK;
import java.util.Deque;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Da extends rJU {
    public int Is(String str, int i, Deque<Is> deque, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        if (!com.bytedance.adsdk.Is.vDE.eV.Is.EM(Is(i, str))) {
            return is.Is(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{Is(i, str), Is(i2, str)});
        if (Eq.Is(str2) != null) {
            deque.push(new YWK(Eq.Is(str2)));
            return i + 2;
        }
        String valueOf = String.valueOf(Is(i, str));
        if (Eq.Is(valueOf) != null) {
            deque.push(new YWK(Eq.Is(valueOf)));
            return i2;
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Unrecognized:", valueOf, "examine:");
        OooOOO0.append(str.substring(0, i));
        throw new IllegalArgumentException(OooOOO0.toString());
    }
}
