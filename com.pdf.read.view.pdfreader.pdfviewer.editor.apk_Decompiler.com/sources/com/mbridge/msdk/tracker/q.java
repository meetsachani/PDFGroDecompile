package com.mbridge.msdk.tracker;

import android.util.Log;

class q implements l {
    private final g a;

    public q(g gVar) {
        this.a = gVar;
    }

    public void a(e eVar) {
        if (!y.b((Object) this.a)) {
            this.a.a(eVar);
        }
    }

    public void b(e eVar) {
        if (!y.b((Object) this.a)) {
            try {
                h e = eVar.e();
                if (y.a((Object) e)) {
                    eVar.a(e.a(eVar));
                }
                this.a.b(eVar);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "process event error", e2);
                }
            }
        }
    }

    public long[] a() {
        if (y.b((Object) this.a)) {
            return new long[]{0, 0};
        }
        return this.a.a();
    }
}
