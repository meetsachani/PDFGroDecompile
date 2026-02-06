package oOOO0O0O.o00O0OO0;

import android.os.Looper;
import com.facebook.gamingservices.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1877OooOo0o;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.oo00o.C3524OooOO0o;

public final class o000oOoO extends HISPj7KHQ7 implements C2105Oooo0oo {
    private final int continueLoadingCheckIntervalBytes;
    private final BsUTWEAMAI dataSourceFactory;
    private final C3524OooOO0o drmSessionManager;
    private final C2152OooO0Oo loadableLoadErrorHandlingPolicy;
    private C1881OooOoo mediaItem;
    private final C2100Oooo0O0 progressiveMediaExtractorFactory;
    private long timelineDurationUs = C.TIME_UNSET;
    private boolean timelineIsLive;
    private boolean timelineIsPlaceholder = true;
    private boolean timelineIsSeekable;
    private OooOOO0 transferListener;

    public o000oOoO(C1881OooOoo oooOoo, BsUTWEAMAI bsUTWEAMAI, C2100Oooo0O0 oooo0O0, C3524OooOO0o oooOO0o, C2152OooO0Oo oooO0Oo, int i) {
        this.mediaItem = oooOoo;
        this.dataSourceFactory = bsUTWEAMAI;
        this.progressiveMediaExtractorFactory = oooo0O0;
        this.drmSessionManager = oooOO0o;
        this.loadableLoadErrorHandlingPolicy = oooO0Oo;
        this.continueLoadingCheckIntervalBytes = i;
    }

    public final C2089OooOo0o BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        R7N8DF4OVS createDataSource = this.dataSourceFactory.createDataSource();
        OooOOO0 oooOOO0 = this.transferListener;
        if (oooOOO0 != null) {
            createDataSource.Wja3o2vx62(oooOOO0);
        }
        C1877OooOo0o oooOo0o = HISPj7KHQ7().Wja3o2vx62;
        oooOo0o.getClass();
        C2100Oooo0O0 oooo0O0 = this.progressiveMediaExtractorFactory;
        OooO0oo();
        return new C2109OoooO0O(oooOo0o.HISPj7KHQ7, createDataSource, new Wja3o2vx62((C2188OooOOoo) ((Wja3o2vx62) oooo0O0).o0000OO), this.drmSessionManager, OooO00o(oooOoO0), this.loadableLoadErrorHandlingPolicy, OooO0OO(oooOoO0), this, wja3o2vx62, oooOo0o.BsUTWEAMAI, this.continueLoadingCheckIntervalBytes, C1919OooOo0o.OooOo0O(oooOo0o.SJowARcXwM));
    }

    public final void DxDJysLV5r(C2089OooOo0o oooOo0o) {
        ((C2109OoooO0O) oooOo0o).OooOoO();
    }

    public final synchronized C1881OooOoo HISPj7KHQ7() {
        return this.mediaItem;
    }

    public final void OooOO0O(OooOOO0 oooOOO0) {
        this.transferListener = oooOOO0;
        C3524OooOO0o oooOO0o = this.drmSessionManager;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        oooOO0o.Wja3o2vx62(myLooper, OooO0oo());
        this.drmSessionManager.HISPj7KHQ7();
        OooOOo0();
    }

    public final void OooOOO() {
        this.drmSessionManager.release();
    }

    public final void OooOOo(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.timelineDurationUs;
        }
        if (this.timelineIsPlaceholder || this.timelineDurationUs != j || this.timelineIsSeekable != z || this.timelineIsLive != z2) {
            this.timelineDurationUs = j;
            this.timelineIsSeekable = z;
            this.timelineIsLive = z2;
            this.timelineIsPlaceholder = false;
            OooOOo0();
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o00O0OO0.OooOO0o] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOo0() {
        /*
            r7 = this;
            oOOO0O0O.o00O0OO0.Oooooo0 r6 = new oOOO0O0O.o00O0OO0.Oooooo0
            long r1 = r7.timelineDurationUs
            boolean r3 = r7.timelineIsSeekable
            boolean r4 = r7.timelineIsLive
            oOOO0O0O.o00O000.OooOoo r5 = r7.HISPj7KHQ7()
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            boolean r0 = r7.timelineIsPlaceholder
            if (r0 == 0) goto L_0x001a
            oOOO0O0O.o00O0OO0.OoooO r0 = new oOOO0O0O.o00O0OO0.OoooO
            r0.<init>(r6)
            r6 = r0
        L_0x001a:
            r7.OooOO0o(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.o000oOoO.OooOOo0():void");
    }

    public final synchronized void R7N8DF4OVS(C1881OooOoo oooOoo) {
        this.mediaItem = oooOoo;
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
