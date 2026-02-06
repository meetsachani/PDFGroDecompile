package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.c;
import com.mbridge.msdk.tracker.network.t;

public class e implements c {
    public String a(t<?> tVar) {
        String t = tVar.t();
        int g = tVar.g();
        if (g == 0) {
            return t;
        }
        return Integer.toString(g) + '-' + t;
    }
}
