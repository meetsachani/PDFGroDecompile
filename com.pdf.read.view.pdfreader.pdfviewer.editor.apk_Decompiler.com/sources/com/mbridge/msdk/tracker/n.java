package com.mbridge.msdk.tracker;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.c;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.concurrent.ConcurrentHashMap;

public class n implements f {
    private final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();

    public static final class a {
        private final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public boolean a() {
            return this.a;
        }
    }

    public boolean a(e eVar) throws Exception {
        a aVar;
        if (eVar != null && !TextUtils.isEmpty(eVar.b())) {
            try {
                String b2 = eVar.b();
                if (this.a.containsKey(b2)) {
                    aVar = this.a.get(b2);
                } else {
                    a aVar2 = new a(c.a(b2));
                    this.a.put(b2, aVar2);
                    aVar = aVar2;
                }
                return aVar != null && aVar.a();
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("TrackManager", "apply", e);
                }
            }
        }
        return false;
    }
}
