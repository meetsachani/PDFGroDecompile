package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class bTR extends Is {
    public void Is(Eq eq) {
        List list;
        String HO = eq.HO();
        Map<String, List<Eq>> Da = eq.ID().Da();
        synchronized (Da) {
            try {
                list = Da.get(HO);
                if (list == null) {
                    list = new LinkedList();
                }
            } finally {
            }
        }
        synchronized (list) {
            try {
                list.add(eq);
                Da.put(HO, list);
                if (list.size() <= 1) {
                    eq.Is((VH) new EM());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String Is() {
        return "check_duplicate";
    }
}
