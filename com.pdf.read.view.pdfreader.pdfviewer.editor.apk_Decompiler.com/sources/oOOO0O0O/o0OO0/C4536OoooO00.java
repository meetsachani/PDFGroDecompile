package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4180OoooOO0;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0o.C4274OooO0O0;
import oOOO0O0O.o0OOo0o.C4282OooOO0O;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0Oo0Oo0.C4663OooOOo0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;

/* renamed from: oOOO0O0O.o0Oo0.OoooO00  reason: case insensitive filesystem */
public final class C4536OoooO00 implements C4514OooOOoo {
    private int continueLoadingCheckIntervalBytes = 1048576;
    @Nullable
    private String customCacheKey;
    private final OooO0OO dataSourceFactory;
    private C4282OooOO0O drmSessionManagerProvider;
    private C4666OooOo0O loadErrorHandlingPolicy;
    private C4526Oooo00O progressiveMediaExtractorFactory;
    @Nullable
    private Object tag;

    public C4536OoooO00(OooO0OO oooO0OO, C4311OooO oooO) {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO, 24);
        C4274OooO0O0 oooO0O0 = new C4274OooO0O0();
        C4663OooOOo0 oooOOo0 = new C4663OooOOo0();
        this.dataSourceFactory = oooO0OO;
        this.progressiveMediaExtractorFactory = r7n8df4ovs;
        this.drmSessionManagerProvider = oooO0O0;
        this.loadErrorHandlingPolicy = oooOOo0;
    }

    public final void BsUTWEAMAI(C4666OooOo0O oooOo0O) {
        if (oooOo0O != null) {
            this.loadErrorHandlingPolicy = oooOo0O;
            return;
        }
        throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
    }

    /* renamed from: DxDJysLV5r */
    public final C4535OoooO0 HISPj7KHQ7(C4184OoooOoO ooooOoO) {
        ooooOoO.o0000OO.getClass();
        C4180OoooOO0 ooooOO0 = ooooOoO.o0000OO;
        boolean z = false;
        boolean z2 = ooooOO0.cWbN6pumKk == null && this.tag != null;
        if (ooooOO0.BsUTWEAMAI == null && this.customCacheKey != null) {
            z = true;
        }
        if (z2 && z) {
            C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0(ooooOoO);
            oooo0o0.R7N8DF4OVS(this.tag);
            oooo0o0.Wja3o2vx62(this.customCacheKey);
            ooooOoO = oooo0o0.HISPj7KHQ7();
        } else if (z2) {
            C4173Oooo0o0 oooo0o02 = new C4173Oooo0o0(ooooOoO);
            oooo0o02.R7N8DF4OVS(this.tag);
            ooooOoO = oooo0o02.HISPj7KHQ7();
        } else if (z) {
            C4173Oooo0o0 oooo0o03 = new C4173Oooo0o0(ooooOoO);
            oooo0o03.Wja3o2vx62(this.customCacheKey);
            ooooOoO = oooo0o03.HISPj7KHQ7();
        }
        C4184OoooOoO ooooOoO2 = ooooOoO;
        return new C4535OoooO0(ooooOoO2, this.dataSourceFactory, this.progressiveMediaExtractorFactory, ((C4274OooO0O0) this.drmSessionManagerProvider).Wja3o2vx62(ooooOoO2), this.loadErrorHandlingPolicy, this.continueLoadingCheckIntervalBytes);
    }

    public final C4514OooOOoo Wja3o2vx62(C4282OooOO0O oooOO0O) {
        if (oooOO0O != null) {
            this.drmSessionManagerProvider = oooOO0O;
            return this;
        }
        throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
    }

    public final /* bridge */ /* synthetic */ C4514OooOOoo eyd3OXAZgV(C4666OooOo0O oooOo0O) {
        BsUTWEAMAI(oooOo0O);
        return this;
    }
}
