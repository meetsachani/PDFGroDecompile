package oOOO0O0O.o00O0OO0;

import com.facebook.gamingservices.Wja3o2vx62;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O0Oo0.C2151OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.C3520OooO0Oo;
import oOOO0O0O.oo00o.OooOOO0;

/* renamed from: oOOO0O0O.o00O0OO0.OoooOO0  reason: case insensitive filesystem */
public final class C2110OoooOO0 implements OooOo {
    private int continueLoadingCheckIntervalBytes = 1048576;
    private final BsUTWEAMAI dataSourceFactory;
    private OooOOO0 drmSessionManagerProvider;
    private C2152OooO0Oo loadErrorHandlingPolicy;
    private C2100Oooo0O0 progressiveMediaExtractorFactory;

    public C2110OoooOO0(BsUTWEAMAI bsUTWEAMAI, C2188OooOOoo oooOOoo) {
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(oooOOoo, 16);
        C3520OooO0Oo oooO0Oo = new C3520OooO0Oo();
        C2151OooO0OO oooO0OO = new C2151OooO0OO();
        this.dataSourceFactory = bsUTWEAMAI;
        this.progressiveMediaExtractorFactory = wja3o2vx62;
        this.drmSessionManagerProvider = oooO0Oo;
        this.loadErrorHandlingPolicy = oooO0OO;
    }

    public final OooOo BsUTWEAMAI(OooOOO0 oooOOO0) {
        C8253OooO0Oo.OooOO0O(oooOOO0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.drmSessionManagerProvider = oooOOO0;
        return this;
    }

    public final /* bridge */ /* synthetic */ OooOo DxDJysLV5r(C2152OooO0Oo oooO0Oo) {
        Wja3o2vx62(oooO0Oo);
        return this;
    }

    /* renamed from: HISPj7KHQ7 */
    public final o000oOoO R7N8DF4OVS(C1881OooOoo oooOoo) {
        oooOoo.Wja3o2vx62.getClass();
        return new o000oOoO(oooOoo, this.dataSourceFactory, this.progressiveMediaExtractorFactory, ((C3520OooO0Oo) this.drmSessionManagerProvider).Wja3o2vx62(oooOoo), this.loadErrorHandlingPolicy, this.continueLoadingCheckIntervalBytes);
    }

    public final void Wja3o2vx62(C2152OooO0Oo oooO0Oo) {
        C8253OooO0Oo.OooOO0O(oooO0Oo, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.loadErrorHandlingPolicy = oooO0Oo;
    }
}
