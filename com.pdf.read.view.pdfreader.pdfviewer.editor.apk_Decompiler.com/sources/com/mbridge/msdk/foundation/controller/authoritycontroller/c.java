package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class c extends b {
    private static volatile c j;

    private c() {
        h();
    }

    public static void c(boolean z) {
    }

    public static boolean l() {
        return true;
    }

    public static c m() {
        if (j == null) {
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public int a(g gVar, String str) {
        if (gVar == null) {
            gVar = h.b().a();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return gVar.t0();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return gVar.s0();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
            return gVar.u0();
        }
        return -1;
    }

    public boolean c(String str) {
        boolean z;
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
            z = true;
        } else {
            z = false;
        }
        int h0 = DxDJysLV5r.h0();
        boolean z2 = h0 != 0 ? h0 == 1 && a(DxDJysLV5r, str) == 1 : a(str) == 1 && a(DxDJysLV5r, str) == 1;
        if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
            z2 = a(str) == 1;
        }
        if (!str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) || m().e() != 2) {
            return z2;
        }
        if (!DxDJysLV5r.E0() && !z && a(str) == 1) {
            return true;
        }
        return false;
    }
}
