package com.bytedance.sdk.component.adexpress.dynamic.eV;

import com.bytedance.sdk.component.adexpress.dynamic.eV.vDE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class nO {
    public static float Is(float f) {
        return (float) Math.ceil((double) ((f * 16.0f) / 16.0f));
    }

    public static List<vDE.Is> Is(float f, List<vDE.Is> list) {
        ArrayList arrayList = new ArrayList();
        for (vDE.Is clone : list) {
            arrayList.add((vDE.Is) clone.clone());
        }
        Iterator it2 = arrayList.iterator();
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (it2.hasNext()) {
            vDE.Is is = (vDE.Is) it2.next();
            if (is.vDE) {
                i = (int) (((float) i) + is.Is);
            } else {
                i2 = (int) (((float) i2) + is.Is);
                z = false;
            }
        }
        if (z && f > ((float) i)) {
            return arrayList;
        }
        float f2 = (float) i;
        int i3 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
        float f3 = i3 < 0 ? f / f2 : 1.0f;
        int i4 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
        float f4 = i4 > 0 ? (f - f2) / ((float) i2) : 0.0f;
        if (f4 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            boolean z2 = false;
            while (it3.hasNext()) {
                vDE.Is is2 = (vDE.Is) it3.next();
                if (!is2.vDE) {
                    float f5 = is2.Eq;
                    if (f5 != 0.0f && is2.Is * f4 > f5) {
                        is2.Is = f5;
                        is2.vDE = true;
                        z2 = true;
                    }
                }
                arrayList2.add(is2);
            }
            if (z2) {
                return Is(f, arrayList2);
            }
        }
        Iterator it4 = arrayList.iterator();
        int i5 = 0;
        while (it4.hasNext()) {
            vDE.Is is3 = (vDE.Is) it4.next();
            if (is3.vDE) {
                is3.Is = Is(is3.Is * f3);
            } else {
                is3.Is = Is(is3.Is * f4);
            }
            i5 = (int) (((float) i5) + is3.Is);
        }
        float f6 = (float) i5;
        if (f6 < f) {
            float f7 = f - f6;
            for (int i6 = 0; i6 < arrayList.size() && f7 > 0.0f; i6 = (i6 + 1) % arrayList.size()) {
                vDE.Is is4 = (vDE.Is) arrayList.get(i6);
                if ((i3 < 0 && is4.vDE) || (i4 > 0 && !is4.vDE)) {
                    is4.Is += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
