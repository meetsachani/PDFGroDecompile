package com.mbridge.msdk.timer;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class b {

    /* renamed from: com.mbridge.msdk.timer.b$b  reason: collision with other inner class name */
    public static class C0240b {
        static b a = new b();
    }

    public static b getInstance() {
        return C0240b.a;
    }

    public void addInterstitialList(String str, String str2) {
        try {
            a.a().a(str, str2);
        } catch (Exception e) {
            o0.b("TimerController", "addInterstitialList error:" + e.getMessage());
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            a.a().b(str, str2);
        } catch (Exception e) {
            o0.b("TimerController", "addRewardList error:" + e.getMessage());
        }
    }

    public void start() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
        }
        int h = DxDJysLV5r.h();
        if (h > 0) {
            a.a().b((long) (h * 1000));
        }
    }

    private b() {
    }
}
