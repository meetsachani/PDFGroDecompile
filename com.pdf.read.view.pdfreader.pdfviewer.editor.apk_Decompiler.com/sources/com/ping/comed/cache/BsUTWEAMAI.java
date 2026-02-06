package com.ping.comed.cache;

import java.util.logging.Level;
import oOOO0O0O.oO00OOOo.C7297OooO0oO;
import oOOO0O0O.oO00OOoo.C7323OooO00o;

public final class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ LocalCache$Segment o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ C7323OooO00o o0000OOo;
    public final /* synthetic */ C7297OooO0oO o0000Oo0;

    public BsUTWEAMAI(LocalCache$Segment localCache$Segment, Object obj, int i, C7297OooO0oO oooO0oO, C7323OooO00o oooO00o) {
        this.o0000OO0 = localCache$Segment;
        this.o0000OOO = obj;
        this.o0000OO = i;
        this.o0000Oo0 = oooO0oO;
        this.o0000OOo = oooO00o;
    }

    public final void run() {
        C7297OooO0oO oooO0oO = this.o0000Oo0;
        try {
            this.o0000OO0.getAndRecordStats(this.o0000OOO, this.o0000OO, oooO0oO, this.o0000OOo);
        } catch (Throwable th) {
            R7N8DF4OVS.o000O00.log(Level.WARNING, "Exception thrown during refresh", th);
            oooO0oO.o0000OO0.eyd3OXAZgV(th);
        }
    }
}
