package com.mbridge.msdk.tracker.network.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.tracker.network.b;
import com.mbridge.msdk.tracker.network.f;
import com.mbridge.msdk.tracker.network.m;
import com.mbridge.msdk.tracker.network.u;
import com.mbridge.msdk.tracker.network.w;

public class o {
    public static u a(m mVar, w wVar, int i, b bVar) {
        if (mVar == null) {
            mVar = new b(new h());
        }
        if (wVar == null) {
            wVar = new f(new Handler(Looper.getMainLooper()));
        }
        if (i <= 0) {
            i = 4;
        }
        if (bVar == null) {
            bVar = new l();
        }
        return new u(mVar, wVar, i, bVar);
    }
}
