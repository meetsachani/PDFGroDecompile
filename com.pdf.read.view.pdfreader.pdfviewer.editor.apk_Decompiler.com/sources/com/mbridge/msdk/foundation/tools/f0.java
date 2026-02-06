package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;
import com.mbridge.msdk.foundation.controller.c;

public class f0 {
    private static ConnectivityManager a;

    public static synchronized ConnectivityManager a() {
        ConnectivityManager connectivityManager;
        synchronized (f0.class) {
            try {
                if (a == null && c.m().d() != null) {
                    a = (ConnectivityManager) c.m().d().getSystemService("connectivity");
                }
            } catch (Exception e) {
                o0.b("NetManager", e.getMessage());
            }
            connectivityManager = a;
        }
        return connectivityManager;
    }
}
