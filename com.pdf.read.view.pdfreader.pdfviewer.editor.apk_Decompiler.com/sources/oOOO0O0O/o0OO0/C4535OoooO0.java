package oOOO0O0O.o0Oo0;

import android.net.Uri;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.C4176OoooO;
import oOOO0O0O.o0OOo0O.C4180OoooOO0;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0o.C4281OooOO0;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;

/* renamed from: oOOO0O0O.o0Oo0.OoooO0  reason: case insensitive filesystem */
public final class C4535OoooO0 extends C4505HISPj7KHQ7 implements C4529Oooo0OO {
    private final int continueLoadingCheckIntervalBytes;
    private final OooO0OO dataSourceFactory;
    private final C4281OooOO0 drmSessionManager;
    private final C4666OooOo0O loadableLoadErrorHandlingPolicy;
    private final C4176OoooO localConfiguration;
    private final C4184OoooOoO mediaItem;
    private final C4526Oooo00O progressiveMediaExtractorFactory;
    private long timelineDurationUs = C.TIME_UNSET;
    private boolean timelineIsLive;
    private boolean timelineIsPlaceholder = true;
    private boolean timelineIsSeekable;
    @Nullable
    private C4676Oooo00o transferListener;

    public C4535OoooO0(C4184OoooOoO ooooOoO, OooO0OO oooO0OO, C4526Oooo00O oooo00O, C4281OooOO0 oooOO0, C4666OooOo0O oooOo0O, int i) {
        C4180OoooOO0 ooooOO0 = ooooOoO.o0000OO;
        ooooOO0.getClass();
        this.localConfiguration = ooooOO0;
        this.mediaItem = ooooOoO;
        this.dataSourceFactory = oooO0OO;
        this.progressiveMediaExtractorFactory = oooo00O;
        this.drmSessionManager = oooOO0;
        this.loadableLoadErrorHandlingPolicy = oooOo0O;
        this.continueLoadingCheckIntervalBytes = i;
    }

    public final C4513OooOOo0 BsUTWEAMAI(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        C4656OooO0Oo createDataSource = this.dataSourceFactory.createDataSource();
        C4676Oooo00o oooo00o = this.transferListener;
        if (oooo00o != null) {
            createDataSource.Wja3o2vx62(oooo00o);
        }
        Uri uri = this.localConfiguration.HISPj7KHQ7;
        C4526Oooo00O oooo00O = this.progressiveMediaExtractorFactory;
        OooO0oO();
        return new C4533Oooo0oo(uri, createDataSource, new Wja3o2vx62((C4311OooO) ((R7N8DF4OVS) oooo00O).o0000OO), this.drmSessionManager, OyIbF7L6XB(oooOo00), this.loadableLoadErrorHandlingPolicy, OooO0O0(oooOo00), this, wja3o2vx62, this.localConfiguration.BsUTWEAMAI, this.continueLoadingCheckIntervalBytes);
    }

    public final void DxDJysLV5r(C4513OooOOo0 oooOOo0) {
        ((C4533Oooo0oo) oooOOo0).OooOo();
    }

    public final C4184OoooOoO HISPj7KHQ7() {
        return this.mediaItem;
    }

    public final void OooOO0(C4676Oooo00o oooo00o) {
        this.transferListener = oooo00o;
        this.drmSessionManager.HISPj7KHQ7();
        C4281OooOO0 oooOO0 = this.drmSessionManager;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        oooOO0.eyd3OXAZgV(myLooper, OooO0oO());
        OooOOOo();
    }

    public final void OooOOO0() {
        this.drmSessionManager.release();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0Oo0.OooO0oO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOo() {
        /*
            r7 = this;
            oOOO0O0O.o0Oo0.Ooooo0o r6 = new oOOO0O0O.o0Oo0.Ooooo0o
            long r1 = r7.timelineDurationUs
            boolean r3 = r7.timelineIsSeekable
            boolean r4 = r7.timelineIsLive
            oOOO0O0O.o0OOo0O.OoooOoO r5 = r7.mediaItem
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            boolean r0 = r7.timelineIsPlaceholder
            if (r0 == 0) goto L_0x0018
            oOOO0O0O.o0Oo0.Oooo r0 = new oOOO0O0O.o0Oo0.Oooo
            r0.<init>(r6)
            r6 = r0
        L_0x0018:
            r7.OooOO0O(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4535OoooO0.OooOOOo():void");
    }

    public final void OooOOo0(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.timelineDurationUs;
        }
        if (this.timelineIsPlaceholder || this.timelineDurationUs != j || this.timelineIsSeekable != z || this.timelineIsLive != z2) {
            this.timelineDurationUs = j;
            this.timelineIsSeekable = z;
            this.timelineIsLive = z2;
            this.timelineIsPlaceholder = false;
            OooOOOo();
        }
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
