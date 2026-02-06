package com.bytedance.sdk.component.eV.EM.vDE;

import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.Eq.Eq;
import com.bytedance.sdk.component.eV.EM.Eq.Is;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class eV implements rJU {
    public boolean Is(Eq eq, Dv dv, Is is) {
        List list;
        String ySz = eq.ySz();
        Map<String, List<Eq>> VH = eq.uQ().VH();
        eq.eAq();
        eq.Is();
        synchronized (VH) {
            try {
                list = VH.get(ySz);
                if (list == null) {
                    list = new CopyOnWriteArrayList();
                    VH.put(ySz, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (list) {
            list.add(eq);
            if (list.size() <= 1) {
                return true;
            }
            eq.eAq();
            eq.Is();
            return false;
        }
    }

    public String Is() {
        return "check_duplicate";
    }
}
