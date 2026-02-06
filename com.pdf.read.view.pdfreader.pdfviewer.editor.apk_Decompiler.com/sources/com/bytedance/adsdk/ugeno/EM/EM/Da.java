package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;

public class Da extends Eq {
    private int PLq = -1;
    private int eAq = -1;
    private int vZ = -1;

    public Da(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int Is = Eq.Is(String.valueOf(objArr[0]), -1);
            int Is2 = Eq.Is(String.valueOf(objArr[1]), -1);
            int Is3 = Eq.Is(String.valueOf(objArr[2]), -1);
            Map<String, String> map = this.eV;
            if (map == null || map.isEmpty()) {
                HashMap hashMap = new HashMap();
                OooOOO0.OooOo00(Is, hashMap, "fromIndex", Is2, "toIndex");
                hashMap.put("type", Integer.valueOf(Is3));
                for (rJU.Is vDE : this.Eq.vDE()) {
                    vDE.vDE((Map<String, Object>) hashMap);
                }
                this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
            } else {
                this.PLq = Eq.Is(this.eV.get("fromIndex"), -1);
                this.eAq = Eq.Is(this.eV.get("toIndex"), -1);
                int Is4 = Eq.Is(this.eV.get("type"), -1);
                this.vZ = Is4;
                if (Is == this.PLq && Is2 == this.eAq && Is3 == Is4) {
                    this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
                }
            }
        }
        return false;
    }
}
