package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;

public class e {
    private Map<String, String> a = new HashMap();

    public void a(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                if (!(obj instanceof String)) {
                    Map<String, String> map = this.a;
                    map.put(str, obj + "");
                } else if (!TextUtils.isEmpty((String) obj)) {
                    this.a.put(str, (String) obj);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public Object b(String str) {
        return this.a.get(str);
    }

    public void c(String str) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            this.a.remove(str);
        }
    }

    public boolean a(String str) {
        return this.a.containsKey(str);
    }

    public Map<String, String> a() {
        return this.a;
    }

    public void a(e eVar) {
        Map<String, String> map;
        Map<String, String> map2;
        if (eVar != null && (map = eVar.a) != null && (map2 = this.a) != null) {
            map2.putAll(map);
        }
    }
}
