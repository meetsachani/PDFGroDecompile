package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.internal.hub.global.c;
import com.five_corp.ad.internal.hub.global.d;
import com.five_corp.ad.internal.hub.global.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0ooo.C4011SJowARcXwM;
import oOOO0O0O.o0OOOOOO.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OO0o00.OooO0oO  reason: case insensitive filesystem */
public final class C3983OooO0oO implements d, c, e {
    public static final /* synthetic */ int OyIbF7L6XB = 0;
    public final Wja3o2vx62 BsUTWEAMAI;
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 DxDJysLV5r;
    public final OooO0o HISPj7KHQ7;
    public final Object R7N8DF4OVS = new Object();
    public HISPj7KHQ7 SJowARcXwM;
    public final SJowARcXwM Wja3o2vx62;
    public Set cWbN6pumKk;
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 eyd3OXAZgV;

    static {
        C3983OooO0oO.class.toString();
    }

    public C3983OooO0oO(OooO0o oooO0o, SJowARcXwM sJowARcXwM, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622, Wja3o2vx62 wja3o2vx623) {
        this.HISPj7KHQ7 = oooO0o;
        this.Wja3o2vx62 = sJowARcXwM;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = wja3o2vx622;
        this.cWbN6pumKk = Collections.emptySet();
        this.BsUTWEAMAI = wja3o2vx623;
    }

    public final void a(C4011SJowARcXwM sJowARcXwM) {
        synchronized (this.R7N8DF4OVS) {
            HashSet hashSet = new HashSet();
            this.cWbN6pumKk = hashSet;
            hashSet.addAll(sJowARcXwM.HISPj7KHQ7.R7N8DF4OVS);
        }
    }

    public final void a(HISPj7KHQ7 hISPj7KHQ7) {
        synchronized (this.R7N8DF4OVS) {
            this.SJowARcXwM = hISPj7KHQ7;
        }
    }
}
