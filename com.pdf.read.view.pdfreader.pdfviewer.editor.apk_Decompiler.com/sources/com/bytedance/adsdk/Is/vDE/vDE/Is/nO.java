package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.PLq;
import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.vDE;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import java.util.Map;
import org.json.JSONObject;

public class nO implements Is {
    private com.bytedance.adsdk.Is.vDE.Is.Is Eq;
    private Is[] Is;
    private String vDE;

    public nO(String str) {
        this.vDE = str;
    }

    public void Is(Is[] isArr) {
        this.Is = isArr;
    }

    public String vDE() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.vDE);
        sb.append("(");
        Is[] isArr = this.Is;
        if (isArr != null && isArr.length > 0) {
            int i = 0;
            while (true) {
                Is[] isArr2 = this.Is;
                if (i >= isArr2.length) {
                    break;
                }
                sb.append(isArr2[i].vDE());
                sb.append(",");
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public Object Is(Map<String, JSONObject> map) {
        com.bytedance.adsdk.Is.vDE.Is.Is is = new com.bytedance.adsdk.Is.vDE.Is.Is();
        this.Eq = is;
        is.Is(this.vDE);
        Object[] objArr = new Object[this.Is.length];
        int i = 0;
        while (true) {
            Is[] isArr = this.Is;
            if (i < isArr.length) {
                Is is2 = isArr[i];
                if (is2 != null) {
                    objArr[i] = is2.Is(map);
                }
                i++;
            } else {
                this.Eq.Is(objArr);
                return PLq.Is(this.vDE).Is(map.get("default_key"), objArr);
            }
        }
    }

    public eV Is() {
        return vDE.METHOD;
    }
}
