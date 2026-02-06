package oOOO0O0O.o0Oo0;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4281OooOO0;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4663OooOOo0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.C4667OooOo0o;
import oOOO0O0O.o0Oo0Oo0.C4668OooOoO;
import oOOO0O0O.o0Oo0Oo0.C4670OooOoOO;
import oOOO0O0O.o0Oo0Oo0.C4671OooOoo;
import oOOO0O0O.o0Oo0Oo0.C4675Oooo00O;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo0.OooOo;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0Oo0.Oooo0oo  reason: case insensitive filesystem */
public final class C4533Oooo0oo implements C4513OooOOo0, C4319OooO0oo, C4667OooOo0o, C4670OooOoOO, C4539OoooOOO {
    private static final long DEFAULT_LAST_SAMPLE_DURATION_US = 10000;
    /* access modifiers changed from: private */
    public static final Oooo000 ICY_FORMAT;
    /* access modifiers changed from: private */
    public static final Map<String, String> ICY_METADATA_HEADERS;
    private final C4678Wja3o2vx62 allocator;
    @Nullable
    private C4511OooOOOo callback;
    /* access modifiers changed from: private */
    public final long continueLoadingCheckIntervalBytes;
    /* access modifiers changed from: private */
    @Nullable
    public final String customCacheKey;
    private final C4656OooO0Oo dataSource;
    private int dataType;
    private final C4277OooO0o drmEventDispatcher;
    private final C4281OooOO0 drmSessionManager;
    private long durationUs;
    private int enabledTrackCount;
    private int extractedSamplesCountAtStartOfLoad;
    /* access modifiers changed from: private */
    public final Handler handler;
    private boolean haveAudioVideoTracks;
    /* access modifiers changed from: private */
    @Nullable
    public IcyHeaders icyHeaders;
    /* access modifiers changed from: private */
    public boolean isLengthKnown;
    private boolean isLive;
    private long lastSeekPositionUs;
    private final C4529Oooo0OO listener;
    private final R7N8DF4OVS loadCondition;
    private final C4666OooOo0O loadErrorHandlingPolicy;
    private final C4671OooOoo loader = new C4671OooOoo("ProgressiveMediaPeriod");
    private boolean loadingFinished;
    private final Runnable maybeFinishPrepareRunnable;
    private final C4519OooOoO0 mediaSourceEventDispatcher;
    private boolean notifyDiscontinuity;
    /* access modifiers changed from: private */
    public final Runnable onContinueLoadingRequestedRunnable;
    private boolean pendingDeferredRetry;
    private long pendingResetPositionUs;
    private boolean prepared;
    private final C4527Oooo00o progressiveMediaExtractor;
    private boolean released;
    private C4530Oooo0o[] sampleQueueTrackIds;
    private C4540OoooOOo[] sampleQueues;
    private boolean sampleQueuesBuilt;
    private C4333OooOo0O seekMap;
    private boolean seenFirstTrackSelection;
    private C4532Oooo0oO trackState;
    private final Uri uri;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        ICY_METADATA_HEADERS = Collections.unmodifiableMap(hashMap);
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.Oooo0("icy");
        oooOooo.OoooOO0("application/x-icy");
        ICY_FORMAT = new Oooo000(oooOooo);
    }

    public C4533Oooo0oo(Uri uri2, C4656OooO0Oo oooO0Oo, Wja3o2vx62 wja3o2vx62, C4281OooOO0 oooOO0, C4277OooO0o oooO0o, C4666OooOo0O oooOo0O, C4519OooOoO0 oooOoO0, C4529Oooo0OO oooo0OO, C4678Wja3o2vx62 wja3o2vx622, String str, int i) {
        this.uri = uri2;
        this.dataSource = oooO0Oo;
        this.drmSessionManager = oooOO0;
        this.drmEventDispatcher = oooO0o;
        this.loadErrorHandlingPolicy = oooOo0O;
        this.mediaSourceEventDispatcher = oooOoO0;
        this.listener = oooo0OO;
        this.allocator = wja3o2vx622;
        this.customCacheKey = str;
        this.continueLoadingCheckIntervalBytes = (long) i;
        this.progressiveMediaExtractor = wja3o2vx62;
        this.loadCondition = new R7N8DF4OVS(0);
        this.maybeFinishPrepareRunnable = new Oooo0(this, 0);
        this.onContinueLoadingRequestedRunnable = new Oooo0(this, 1);
        this.handler = C4650Oooo0o0.OooO0Oo((Handler.Callback) null);
        this.sampleQueueTrackIds = new C4530Oooo0o[0];
        this.sampleQueues = new C4540OoooOOo[0];
        this.pendingResetPositionUs = C.TIME_UNSET;
        this.durationUs = C.TIME_UNSET;
        this.dataType = 1;
    }

    public static void OooO00o(C4533Oooo0oo oooo0oo) {
        if (!oooo0oo.released) {
            C4511OooOOOo oooOOOo = oooo0oo.callback;
            oooOOOo.getClass();
            oooOOOo.HISPj7KHQ7(oooo0oo);
        }
    }

    public static void OooO0o(C4533Oooo0oo oooo0oo) {
        oooo0oo.handler.post(new Oooo0(oooo0oo, 2));
    }

    public static void OyIbF7L6XB(C4533Oooo0oo oooo0oo, C4333OooOo0O oooOo0O) {
        oooo0oo.seekMap = oooo0oo.icyHeaders == null ? oooOo0O : new C4331OooOo0(C.TIME_UNSET);
        oooo0oo.durationUs = oooOo0O.getDurationUs();
        int i = 1;
        boolean z = !oooo0oo.isLengthKnown && oooOo0O.getDurationUs() == C.TIME_UNSET;
        oooo0oo.isLive = z;
        if (z) {
            i = 7;
        }
        oooo0oo.dataType = i;
        ((C4535OoooO0) oooo0oo.listener).OooOOo0(oooo0oo.durationUs, oooOo0O.isSeekable(), oooo0oo.isLive);
        if (!oooo0oo.prepared) {
            oooo0oo.OooOOOo();
        }
    }

    public final void BsUTWEAMAI(C4333OooOo0O oooOo0O) {
        this.handler.post(new C4504eyd3OXAZgV(1, this, oooOo0O));
    }

    public final void DxDJysLV5r(C4511OooOOOo oooOOOo, long j) {
        this.callback = oooOOOo;
        this.loadCondition.BsUTWEAMAI();
        OooOoO();
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final OooOo HISPj7KHQ7(C4668OooOoO oooOoO, IOException iOException, int i) {
        OooOo oooOo;
        C4333OooOo0O oooOo0O;
        IOException iOException2 = iOException;
        C4528Oooo0O0 oooo0O0 = (C4528Oooo0O0) oooOoO;
        C4675Oooo00O HISPj7KHQ7 = oooo0O0.dataSource;
        long unused = oooo0O0.loadTaskId;
        C4658OooO0oO unused2 = oooo0O0.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        long unused3 = oooo0O0.seekTimeUs;
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        ((C4663OooOOo0) this.loadErrorHandlingPolicy).getClass();
        long min = ((iOException2 instanceof ParserException) || (iOException2 instanceof FileNotFoundException) || (iOException2 instanceof HttpDataSource$CleartextNotPermittedException) || (iOException2 instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : (long) Math.min((i - 1) * 1000, 5000);
        if (min == C.TIME_UNSET) {
            oooOo = C4671OooOoo.Wja3o2vx62;
        } else {
            int OooOO0o = OooOO0o();
            int i3 = OooOO0o > this.extractedSamplesCountAtStartOfLoad ? 1 : 0;
            if (this.isLengthKnown || !((oooOo0O = this.seekMap) == null || oooOo0O.getDurationUs() == C.TIME_UNSET)) {
                this.extractedSamplesCountAtStartOfLoad = OooOO0o;
            } else if (!this.prepared || OooOoOO()) {
                this.notifyDiscontinuity = this.prepared;
                this.lastSeekPositionUs = 0;
                this.extractedSamplesCountAtStartOfLoad = 0;
                for (C4540OoooOOo OooOOOO : this.sampleQueues) {
                    OooOOOO.OooOOOO(false);
                }
                C4528Oooo0O0.BsUTWEAMAI(oooo0O0, 0, 0);
            } else {
                this.pendingDeferredRetry = true;
                oooOo = C4671OooOoo.HISPj7KHQ7;
            }
            oooOo = new OooOo(i3, min);
        }
        boolean eyd3OXAZgV = true ^ oooOo.eyd3OXAZgV();
        C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
        long DxDJysLV5r = oooo0O0.seekTimeUs;
        long j = this.durationUs;
        long Wja3o2vx62 = oooOoO0.Wja3o2vx62(DxDJysLV5r);
        long Wja3o2vx622 = oooOoO0.Wja3o2vx62(j);
        C2087OooOo0 oooOo0 = r11;
        C2087OooOo0 oooOo02 = new C2087OooOo0((Object) null, Wja3o2vx62, Wja3o2vx622, 1, -1);
        oooOoO0.R7N8DF4OVS(obj, oooOo0, iOException2, eyd3OXAZgV);
        if (eyd3OXAZgV) {
            C4666OooOo0O oooOo0O2 = this.loadErrorHandlingPolicy;
            long unused4 = oooo0O0.loadTaskId;
            oooOo0O2.getClass();
        }
        return oooOo;
    }

    public final void OooOO0O() {
        C3607eyd3OXAZgV.OooO0Oo(this.prepared);
        this.trackState.getClass();
        this.seekMap.getClass();
    }

    public final int OooOO0o() {
        int i = 0;
        for (C4540OoooOOo OooO0oO : this.sampleQueues) {
            i += OooO0oO.OooO0oO();
        }
        return i;
    }

    public final boolean OooOOO() {
        return this.pendingResetPositionUs != C.TIME_UNSET;
    }

    public final long OooOOO0(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.sampleQueues.length; i++) {
            if (!z) {
                C4532Oooo0oO oooo0oO = this.trackState;
                oooo0oO.getClass();
                if (!oooo0oO.eyd3OXAZgV[i]) {
                }
            }
            j = Math.max(j, this.sampleQueues[i].OooO00o());
        }
        return j;
    }

    public final boolean OooOOOO(int i) {
        return !OooOoOO() && this.sampleQueues[i].OooO(this.loadingFinished);
    }

    public final void OooOOOo() {
        int i;
        if (!this.released && !this.prepared && this.sampleQueuesBuilt && this.seekMap != null) {
            C4540OoooOOo[] ooooOOoArr = this.sampleQueues;
            int length = ooooOOoArr.length;
            int i2 = 0;
            while (i2 < length) {
                if (ooooOOoArr[i2].OooO0o() != null) {
                    i2++;
                } else {
                    return;
                }
            }
            this.loadCondition.eyd3OXAZgV();
            int length2 = this.sampleQueues.length;
            C4552Ooooooo[] oooooooArr = new C4552Ooooooo[length2];
            boolean[] zArr = new boolean[length2];
            for (int i3 = 0; i3 < length2; i3++) {
                Oooo000 OooO0o = this.sampleQueues[i3].OooO0o();
                OooO0o.getClass();
                String str = OooO0o.o0000oO0;
                boolean cWbN6pumKk = OooOo00.cWbN6pumKk(str);
                boolean z = cWbN6pumKk || OooOo00.OyIbF7L6XB(str);
                zArr[i3] = z;
                this.haveAudioVideoTracks = z | this.haveAudioVideoTracks;
                IcyHeaders icyHeaders2 = this.icyHeaders;
                if (icyHeaders2 != null) {
                    if (cWbN6pumKk || this.sampleQueueTrackIds[i3].Wja3o2vx62) {
                        Metadata metadata = OooO0o.o0000o0o;
                        Metadata metadata2 = metadata == null ? new Metadata(icyHeaders2) : metadata.HISPj7KHQ7(icyHeaders2);
                        C4166OooOooo oooOooo = new C4166OooOooo(OooO0o);
                        oooOooo.Oooo0oO(metadata2);
                        OooO0o = new Oooo000(oooOooo);
                    }
                    if (cWbN6pumKk && OooO0o.o0000Oo == -1 && OooO0o.o0000OoO == -1 && (i = icyHeaders2.o0000OO0) != -1) {
                        C4166OooOooo oooOooo2 = new C4166OooOooo(OooO0o);
                        oooOooo2.OooOo0o(i);
                        OooO0o = new Oooo000(oooOooo2);
                    }
                }
                int DxDJysLV5r = this.drmSessionManager.DxDJysLV5r(OooO0o);
                C4166OooOooo oooOooo3 = new C4166OooOooo(OooO0o);
                oooOooo3.OooOoo0(DxDJysLV5r);
                oooooooArr[i3] = new C4552Ooooooo(Integer.toString(i3), new Oooo000(oooOooo3));
            }
            this.trackState = new C4532Oooo0oO(new o0OoOo0(oooooooArr), zArr);
            this.prepared = true;
            C4511OooOOOo oooOOOo = this.callback;
            oooOOOo.getClass();
            oooOOOo.Wja3o2vx62(this);
        }
    }

    public final void OooOOo(int i) {
        OooOO0O();
        boolean[] zArr = this.trackState.Wja3o2vx62;
        if (this.pendingDeferredRetry && zArr[i] && !this.sampleQueues[i].OooO(false)) {
            this.pendingResetPositionUs = 0;
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = true;
            this.lastSeekPositionUs = 0;
            this.extractedSamplesCountAtStartOfLoad = 0;
            for (C4540OoooOOo OooOOOO : this.sampleQueues) {
                OooOOOO.OooOOOO(false);
            }
            C4511OooOOOo oooOOOo = this.callback;
            oooOOOo.getClass();
            oooOOOo.HISPj7KHQ7(this);
        }
    }

    public final void OooOOo0(int i) {
        OooOO0O();
        C4532Oooo0oO oooo0oO = this.trackState;
        boolean[] zArr = oooo0oO.DxDJysLV5r;
        if (!zArr[i]) {
            Oooo000 Wja3o2vx62 = oooo0oO.HISPj7KHQ7.HISPj7KHQ7(i).Wja3o2vx62(0);
            C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
            oooOoO0.eyd3OXAZgV(new C2087OooOo0(Wja3o2vx62, oooOoO0.Wja3o2vx62(this.lastSeekPositionUs), C.TIME_UNSET, 1, OooOo00.R7N8DF4OVS(Wja3o2vx62.o0000oO0)));
            zArr[i] = true;
        }
    }

    public final void OooOOoo(int i) {
        this.sampleQueues[i].OooOO0O();
        this.loader.OyIbF7L6XB(((C4663OooOOo0) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
    }

    public final void OooOo() {
        if (this.prepared) {
            for (C4540OoooOOo ooooOOo : this.sampleQueues) {
                ooooOOo.cWbN6pumKk();
                ooooOOo.OooOOO();
            }
        }
        this.loader.OooO00o(this);
        this.handler.removeCallbacksAndMessages((Object) null);
        this.callback = null;
        this.released = true;
    }

    public final void OooOo0() {
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final void OooOo00() {
        for (C4540OoooOOo ooooOOo : this.sampleQueues) {
            ooooOOo.OooOOOO(true);
            ooooOOo.OooOOO();
        }
        ((Wja3o2vx62) this.progressiveMediaExtractor).BsUTWEAMAI();
    }

    public final C4540OoooOOo OooOo0O(C4530Oooo0o oooo0o) {
        int length = this.sampleQueues.length;
        for (int i = 0; i < length; i++) {
            if (oooo0o.equals(this.sampleQueueTrackIds[i])) {
                return this.sampleQueues[i];
            }
        }
        C4678Wja3o2vx62 wja3o2vx62 = this.allocator;
        C4281OooOO0 oooOO0 = this.drmSessionManager;
        C4277OooO0o oooO0o = this.drmEventDispatcher;
        oooOO0.getClass();
        oooO0o.getClass();
        C4540OoooOOo ooooOOo = new C4540OoooOOo(wja3o2vx62, oooOO0, oooO0o);
        ooooOOo.OooOOo(this);
        int i2 = length + 1;
        C4530Oooo0o[] oooo0oArr = (C4530Oooo0o[]) Arrays.copyOf(this.sampleQueueTrackIds, i2);
        oooo0oArr[length] = oooo0o;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        this.sampleQueueTrackIds = oooo0oArr;
        C4540OoooOOo[] ooooOOoArr = (C4540OoooOOo[]) Arrays.copyOf(this.sampleQueues, i2);
        ooooOOoArr[length] = ooooOOo;
        this.sampleQueues = ooooOOoArr;
        return ooooOOo;
    }

    public final int OooOo0o(int i, C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i2) {
        if (OooOoOO()) {
            return -3;
        }
        OooOOo0(i);
        int OooOOO0 = this.sampleQueues[i].OooOOO0(oooo00O, cwbn6pumkk, i2, this.loadingFinished);
        if (OooOOO0 == -3) {
            OooOOo(i);
        }
        return OooOOO0;
    }

    public final void OooOoO() {
        C4528Oooo0O0 oooo0O0 = new C4528Oooo0O0(this, this.uri, this.dataSource, this.progressiveMediaExtractor, this, this.loadCondition);
        if (this.prepared) {
            C3607eyd3OXAZgV.OooO0Oo(OooOOO());
            long j = this.durationUs;
            if (j == C.TIME_UNSET || this.pendingResetPositionUs <= j) {
                C4333OooOo0O oooOo0O = this.seekMap;
                oooOo0O.getClass();
                C4528Oooo0O0.BsUTWEAMAI(oooo0O0, oooOo0O.getSeekPoints(this.pendingResetPositionUs).HISPj7KHQ7.Wja3o2vx62, this.pendingResetPositionUs);
                for (C4540OoooOOo OooOOo0 : this.sampleQueues) {
                    OooOOo0.OooOOo0(this.pendingResetPositionUs);
                }
                this.pendingResetPositionUs = C.TIME_UNSET;
            } else {
                this.loadingFinished = true;
                this.pendingResetPositionUs = C.TIME_UNSET;
                return;
            }
        }
        this.extractedSamplesCountAtStartOfLoad = OooOO0o();
        this.loader.OooO0O0(oooo0O0, this, ((C4663OooOOo0) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
        C4658OooO0oO eyd3OXAZgV = oooo0O0.dataSpec;
        C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
        long unused = oooo0O0.loadTaskId;
        oooOoO0.cWbN6pumKk(new OooOO0(eyd3OXAZgV), new C2087OooOo0((Object) null, oooOoO0.Wja3o2vx62(oooo0O0.seekTimeUs), oooOoO0.Wja3o2vx62(this.durationUs), 1, -1));
    }

    public final int OooOoO0(int i, long j) {
        if (OooOoOO()) {
            return 0;
        }
        OooOOo0(i);
        C4540OoooOOo ooooOOo = this.sampleQueues[i];
        int OooO0o0 = ooooOOo.OooO0o0(j, this.loadingFinished);
        ooooOOo.OooOOoo(OooO0o0);
        if (OooO0o0 == 0) {
            OooOOo(i);
        }
        return OooO0o0;
    }

    public final boolean OooOoOO() {
        return this.notifyDiscontinuity || OooOOO();
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final void R7N8DF4OVS(C4668OooOoO oooOoO) {
        C4333OooOo0O oooOo0O;
        C4528Oooo0O0 oooo0O0 = (C4528Oooo0O0) oooOoO;
        if (this.durationUs == C.TIME_UNSET && (oooOo0O = this.seekMap) != null) {
            boolean isSeekable = oooOo0O.isSeekable();
            long OooOOO0 = OooOOO0(true);
            long j = OooOOO0 == Long.MIN_VALUE ? 0 : OooOOO0 + DEFAULT_LAST_SAMPLE_DURATION_US;
            this.durationUs = j;
            ((C4535OoooO0) this.listener).OooOOo0(j, isSeekable, this.isLive);
        }
        C4675Oooo00O HISPj7KHQ7 = oooo0O0.dataSource;
        long unused = oooo0O0.loadTaskId;
        C4658OooO0oO unused2 = oooo0O0.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        C4666OooOo0O oooOo0O2 = this.loadErrorHandlingPolicy;
        long unused3 = oooo0O0.loadTaskId;
        oooOo0O2.getClass();
        C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
        oooOoO0.BsUTWEAMAI(obj, new C2087OooOo0((Object) null, oooOoO0.Wja3o2vx62(oooo0O0.seekTimeUs), oooOoO0.Wja3o2vx62(this.durationUs), 1, -1));
        this.loadingFinished = true;
        C4511OooOOOo oooOOOo = this.callback;
        oooOOOo.getClass();
        oooOOOo.HISPj7KHQ7(this);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final void Wja3o2vx62(C4668OooOoO oooOoO, boolean z) {
        C4528Oooo0O0 oooo0O0 = (C4528Oooo0O0) oooOoO;
        C4675Oooo00O HISPj7KHQ7 = oooo0O0.dataSource;
        long unused = oooo0O0.loadTaskId;
        C4658OooO0oO unused2 = oooo0O0.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        C4666OooOo0O oooOo0O = this.loadErrorHandlingPolicy;
        long unused3 = oooo0O0.loadTaskId;
        oooOo0O.getClass();
        C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
        oooOoO0.DxDJysLV5r(obj, new C2087OooOo0((Object) null, oooOoO0.Wja3o2vx62(oooo0O0.seekTimeUs), oooOoO0.Wja3o2vx62(this.durationUs), 1, -1));
        if (!z) {
            for (C4540OoooOOo OooOOOO : this.sampleQueues) {
                OooOOOO.OooOOOO(false);
            }
            if (this.enabledTrackCount > 0) {
                C4511OooOOOo oooOOOo = this.callback;
                oooOOOo.getClass();
                oooOOOo.HISPj7KHQ7(this);
            }
        }
    }

    public final long cWbN6pumKk(long j, o000000O o000000o) {
        long j2 = j;
        o000000O o000000o2 = o000000o;
        OooOO0O();
        if (!this.seekMap.isSeekable()) {
            return 0;
        }
        C4332OooOo00 seekPoints = this.seekMap.getSeekPoints(j2);
        long j3 = seekPoints.HISPj7KHQ7.HISPj7KHQ7;
        long j4 = seekPoints.Wja3o2vx62.HISPj7KHQ7;
        long j5 = o000000o2.HISPj7KHQ7;
        int i = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        long j6 = o000000o2.Wja3o2vx62;
        if (i == 0 && j6 == 0) {
            return j2;
        }
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        long j7 = j2 - j5;
        if (((j5 ^ j2) & (j2 ^ j7)) < 0) {
            j7 = Long.MIN_VALUE;
        }
        long j8 = j2 + j6;
        if (((j6 ^ j8) & (j2 ^ j8)) < 0) {
            j8 = Long.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j7 <= j3 && j3 <= j8;
        if (j7 <= j4 && j4 <= j8) {
            z = true;
        }
        if (!z2 || !z) {
            if (z2) {
                return j3;
            }
            if (!z) {
                return j7;
            }
        } else if (Math.abs(j3 - j2) <= Math.abs(j4 - j2)) {
            return j3;
        }
        return j4;
    }

    public final boolean continueLoading(long j) {
        if (this.loadingFinished || this.loader.cWbN6pumKk() || this.pendingDeferredRetry) {
            return false;
        }
        if (this.prepared && this.enabledTrackCount == 0) {
            return false;
        }
        boolean BsUTWEAMAI = this.loadCondition.BsUTWEAMAI();
        if (this.loader.SJowARcXwM()) {
            return BsUTWEAMAI;
        }
        OooOoO();
        return true;
    }

    public final void discardBuffer(long j, boolean z) {
        OooOO0O();
        if (!OooOOO()) {
            boolean[] zArr = this.trackState.eyd3OXAZgV;
            int length = this.sampleQueues.length;
            for (int i = 0; i < length; i++) {
                this.sampleQueues[i].R7N8DF4OVS(j, z, zArr[i]);
            }
        }
    }

    public final void endTracks() {
        this.sampleQueuesBuilt = true;
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final long eyd3OXAZgV(OooO[] oooOArr, boolean[] zArr, C4541OoooOo0[] ooooOo0Arr, boolean[] zArr2, long j) {
        boolean[] zArr3;
        OooO oooO;
        OooOO0O();
        C4532Oooo0oO oooo0oO = this.trackState;
        o0OoOo0 o0oooo0 = oooo0oO.HISPj7KHQ7;
        int i = this.enabledTrackCount;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = oooOArr.length;
            zArr3 = oooo0oO.eyd3OXAZgV;
            if (i3 >= length) {
                break;
            }
            C4531Oooo0o0 oooo0o0 = ooooOo0Arr[i3];
            if (oooo0o0 != null && (oooOArr[i3] == null || !zArr[i3])) {
                int HISPj7KHQ7 = oooo0o0.track;
                C3607eyd3OXAZgV.OooO0Oo(zArr3[HISPj7KHQ7]);
                this.enabledTrackCount--;
                zArr3[HISPj7KHQ7] = false;
                ooooOo0Arr[i3] = null;
            }
            i3++;
        }
        boolean z = !this.seenFirstTrackSelection ? j != 0 : i == 0;
        for (int i4 = 0; i4 < oooOArr.length; i4++) {
            if (ooooOo0Arr[i4] == null && (oooO = oooOArr[i4]) != null) {
                C3607eyd3OXAZgV.OooO0Oo(oooO.length() == 1);
                C3607eyd3OXAZgV.OooO0Oo(oooO.getIndexInTrackGroup(0) == 0);
                int Wja3o2vx62 = o0oooo0.Wja3o2vx62(oooO.getTrackGroup());
                C3607eyd3OXAZgV.OooO0Oo(!zArr3[Wja3o2vx62]);
                this.enabledTrackCount++;
                zArr3[Wja3o2vx62] = true;
                ooooOo0Arr[i4] = new C4531Oooo0o0(this, Wja3o2vx62);
                zArr2[i4] = true;
                if (!z) {
                    C4540OoooOOo ooooOOo = this.sampleQueues[Wja3o2vx62];
                    z = !ooooOOo.OooOOOo(j, true) && ooooOOo.OooO0OO() != 0;
                }
            }
        }
        if (this.enabledTrackCount == 0) {
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = false;
            if (this.loader.SJowARcXwM()) {
                C4540OoooOOo[] ooooOOoArr = this.sampleQueues;
                int length2 = ooooOOoArr.length;
                while (i2 < length2) {
                    ooooOOoArr[i2].cWbN6pumKk();
                    i2++;
                }
                this.loader.BsUTWEAMAI();
            } else {
                for (C4540OoooOOo OooOOOO : this.sampleQueues) {
                    OooOOOO.OooOOOO(false);
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < ooooOo0Arr.length) {
                if (ooooOo0Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.seenFirstTrackSelection = true;
        return j;
    }

    public final long getBufferedPositionUs() {
        long j;
        OooOO0O();
        if (this.loadingFinished || this.enabledTrackCount == 0) {
            return Long.MIN_VALUE;
        }
        if (OooOOO()) {
            return this.pendingResetPositionUs;
        }
        if (this.haveAudioVideoTracks) {
            int length = this.sampleQueues.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                C4532Oooo0oO oooo0oO = this.trackState;
                if (oooo0oO.Wja3o2vx62[i] && oooo0oO.eyd3OXAZgV[i] && !this.sampleQueues[i].OooO0oo()) {
                    j = Math.min(j, this.sampleQueues[i].OooO00o());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = OooOOO0(false);
        }
        return j == Long.MIN_VALUE ? this.lastSeekPositionUs : j;
    }

    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    public final o0OoOo0 getTrackGroups() {
        OooOO0O();
        return this.trackState.HISPj7KHQ7;
    }

    public final boolean isLoading() {
        return this.loader.SJowARcXwM() && this.loadCondition.DxDJysLV5r();
    }

    public final void maybeThrowPrepareError() {
        this.loader.OyIbF7L6XB(((C4663OooOOo0) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
        if (this.loadingFinished && !this.prepared) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", (Throwable) null);
        }
    }

    public final long readDiscontinuity() {
        if (!this.notifyDiscontinuity) {
            return C.TIME_UNSET;
        }
        if (!this.loadingFinished && OooOO0o() <= this.extractedSamplesCountAtStartOfLoad) {
            return C.TIME_UNSET;
        }
        this.notifyDiscontinuity = false;
        return this.lastSeekPositionUs;
    }

    public final void reevaluateBuffer(long j) {
    }

    public final long seekToUs(long j) {
        OooOO0O();
        boolean[] zArr = this.trackState.Wja3o2vx62;
        if (!this.seekMap.isSeekable()) {
            j = 0;
        }
        this.notifyDiscontinuity = false;
        this.lastSeekPositionUs = j;
        if (OooOOO()) {
            this.pendingResetPositionUs = j;
            return j;
        }
        if (this.dataType != 7) {
            int length = this.sampleQueues.length;
            int i = 0;
            while (i < length) {
                if (this.sampleQueues[i].OooOOOo(j, false) || (!zArr[i] && this.haveAudioVideoTracks)) {
                    i++;
                }
            }
            return j;
        }
        this.pendingDeferredRetry = false;
        this.pendingResetPositionUs = j;
        this.loadingFinished = false;
        if (this.loader.SJowARcXwM()) {
            for (C4540OoooOOo cWbN6pumKk : this.sampleQueues) {
                cWbN6pumKk.cWbN6pumKk();
            }
            this.loader.BsUTWEAMAI();
        } else {
            this.loader.R7N8DF4OVS();
            for (C4540OoooOOo OooOOOO : this.sampleQueues) {
                OooOOOO.OooOOOO(false);
            }
        }
        return j;
    }

    public final C4336OooOoO0 track(int i, int i2) {
        return OooOo0O(new C4530Oooo0o(i, false));
    }
}
