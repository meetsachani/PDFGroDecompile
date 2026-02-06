package oOOO0O0O.o00O0OO0;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.facebook.HISPj7KHQ7;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00OO.C1924OooOO0o;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0Oo0.C2148OooO;
import oOOO0O0O.o00O0Oo0.C2151OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0Oo0.C2153OooO0o;
import oOOO0O0O.o00O0Oo0.C2154OooO0o0;
import oOOO0O0O.o00O0Oo0.C2156OooO0oo;
import oOOO0O0O.o00O0Oo0.C2158OooOO0O;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o00O0OoO.C2181OooOO0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.C3524OooOO0o;

/* renamed from: oOOO0O0O.o00O0OO0.OoooO0O  reason: case insensitive filesystem */
public final class C2109OoooO0O implements C2089OooOo0o, C2186OooOOo, C2154OooO0o0, C2148OooO, C2115OoooOoo {
    private static final long DEFAULT_LAST_SAMPLE_DURATION_US = 10000;
    /* access modifiers changed from: private */
    public static final Wja3o2vx62 ICY_FORMAT;
    /* access modifiers changed from: private */
    public static final Map<String, String> ICY_METADATA_HEADERS;
    private static final String TAG = "ProgressiveMediaPeriod";
    private final C2164Wja3o2vx62 allocator;
    private C2088OooOo0O callback;
    /* access modifiers changed from: private */
    public final long continueLoadingCheckIntervalBytes;
    /* access modifiers changed from: private */
    public final String customCacheKey;
    private final R7N8DF4OVS dataSource;
    private int dataType;
    private final C3523OooO0oo drmEventDispatcher;
    private final C3524OooOO0o drmSessionManager;
    /* access modifiers changed from: private */
    public long durationUs;
    private int enabledTrackCount;
    private int extractedSamplesCountAtStartOfLoad;
    /* access modifiers changed from: private */
    public final Handler handler;
    private boolean haveAudioVideoTracks;
    /* access modifiers changed from: private */
    public IcyHeaders icyHeaders;
    /* access modifiers changed from: private */
    public boolean isLengthKnown;
    private boolean isLive;
    private boolean isSingleSample;
    private long lastSeekPositionUs;
    private final C2105Oooo0oo listener;
    private final BsUTWEAMAI loadCondition;
    private final C2152OooO0Oo loadErrorHandlingPolicy;
    private final C2158OooOO0O loader = new C2158OooOO0O(TAG);
    private boolean loadingFinished;
    private final Runnable maybeFinishPrepareRunnable;
    private final C2095OooOooO mediaSourceEventDispatcher;
    private boolean notifyDiscontinuity;
    /* access modifiers changed from: private */
    public final Runnable onContinueLoadingRequestedRunnable;
    private boolean pendingDeferredRetry;
    private long pendingResetPositionUs;
    private boolean prepared;
    private final C2101Oooo0OO progressiveMediaExtractor;
    private boolean released;
    private C2108OoooO00[] sampleQueueTrackIds;
    private C2116Ooooo00[] sampleQueues;
    private boolean sampleQueuesBuilt;
    private C2203Oooo0OO seekMap;
    private boolean seenFirstTrackSelection;
    private final long singleSampleDurationUs;
    private C2107OoooO0 trackState;
    private final Uri uri;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        ICY_METADATA_HEADERS = Collections.unmodifiableMap(hashMap);
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OoooO0("icy");
        oooOO0O.OooooOo("application/x-icy");
        ICY_FORMAT = new Wja3o2vx62(oooOO0O);
    }

    public C2109OoooO0O(Uri uri2, R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62, C3524OooOO0o oooOO0o, C3523OooO0oo oooO0oo, C2152OooO0Oo oooO0Oo, C2095OooOooO oooOooO, C2105Oooo0oo oooo0oo, C2164Wja3o2vx62 wja3o2vx622, String str, int i, long j) {
        this.uri = uri2;
        this.dataSource = r7n8df4ovs;
        this.drmSessionManager = oooOO0o;
        this.drmEventDispatcher = oooO0oo;
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.mediaSourceEventDispatcher = oooOooO;
        this.listener = oooo0oo;
        this.allocator = wja3o2vx622;
        this.customCacheKey = str;
        this.continueLoadingCheckIntervalBytes = (long) i;
        this.progressiveMediaExtractor = wja3o2vx62;
        this.singleSampleDurationUs = j;
        this.loadCondition = new BsUTWEAMAI(0);
        this.maybeFinishPrepareRunnable = new C2103Oooo0o0(this, 1);
        this.onContinueLoadingRequestedRunnable = new C2103Oooo0o0(this, 2);
        this.handler = C1919OooOo0o.OooO0Oo((Handler.Callback) null);
        this.sampleQueueTrackIds = new C2108OoooO00[0];
        this.sampleQueues = new C2116Ooooo00[0];
        this.pendingResetPositionUs = C.TIME_UNSET;
        this.dataType = 1;
    }

    public static void OooO(C2109OoooO0O ooooO0O) {
        ooooO0O.handler.post(new C2103Oooo0o0(ooooO0O, 0));
    }

    public static void OooO00o(C2109OoooO0O ooooO0O) {
        if (!ooooO0O.released) {
            C2088OooOo0O oooOo0O = ooooO0O.callback;
            oooOo0O.getClass();
            oooOo0O.DxDJysLV5r(ooooO0O);
        }
    }

    public static void OyIbF7L6XB(C2109OoooO0O ooooO0O, C2203Oooo0OO oooo0OO) {
        ooooO0O.seekMap = ooooO0O.icyHeaders == null ? oooo0OO : new C2202Oooo0O0(C.TIME_UNSET);
        ooooO0O.durationUs = oooo0OO.getDurationUs();
        int i = 1;
        boolean z = !ooooO0O.isLengthKnown && oooo0OO.getDurationUs() == C.TIME_UNSET;
        ooooO0O.isLive = z;
        if (z) {
            i = 7;
        }
        ooooO0O.dataType = i;
        if (ooooO0O.prepared) {
            ((o000oOoO) ooooO0O.listener).OooOOo(ooooO0O.durationUs, oooo0OO.isSeekable(), ooooO0O.isLive);
        } else {
            ooooO0O.OooOOo();
        }
    }

    public final long BsUTWEAMAI(C2135OooOO0o[] oooOO0oArr, boolean[] zArr, C2117Ooooo0o[] ooooo0oArr, boolean[] zArr2, long j) {
        boolean[] zArr3;
        C2135OooOO0o oooOO0o;
        OooOOO0();
        C2107OoooO0 ooooO0 = this.trackState;
        C2126o00ooo o00ooo = ooooO0.HISPj7KHQ7;
        int i = this.enabledTrackCount;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = oooOO0oArr.length;
            zArr3 = ooooO0.eyd3OXAZgV;
            if (i3 >= length) {
                break;
            }
            C2097Oooo oooo = ooooo0oArr[i3];
            if (oooo != null && (oooOO0oArr[i3] == null || !zArr[i3])) {
                int HISPj7KHQ7 = oooo.track;
                C8253OooO0Oo.OooOOO0(zArr3[HISPj7KHQ7]);
                this.enabledTrackCount--;
                zArr3[HISPj7KHQ7] = false;
                ooooo0oArr[i3] = null;
            }
            i3++;
        }
        boolean z = !this.seenFirstTrackSelection ? !(j == 0 || this.isSingleSample) : i == 0;
        for (int i4 = 0; i4 < oooOO0oArr.length; i4++) {
            if (ooooo0oArr[i4] == null && (oooOO0o = oooOO0oArr[i4]) != null) {
                C8253OooO0Oo.OooOOO0(oooOO0o.length() == 1);
                C8253OooO0Oo.OooOOO0(oooOO0o.getIndexInTrackGroup(0) == 0);
                int eyd3OXAZgV = o00ooo.eyd3OXAZgV(oooOO0o.getTrackGroup());
                C8253OooO0Oo.OooOOO0(!zArr3[eyd3OXAZgV]);
                this.enabledTrackCount++;
                zArr3[eyd3OXAZgV] = true;
                ooooo0oArr[i4] = new C2097Oooo(this, eyd3OXAZgV);
                zArr2[i4] = true;
                if (!z) {
                    C2116Ooooo00 ooooo00 = this.sampleQueues[eyd3OXAZgV];
                    z = ooooo00.OooO0Oo() != 0 && !ooooo00.OooOOo(j, true);
                }
            }
        }
        if (this.enabledTrackCount == 0) {
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = false;
            if (this.loader.SJowARcXwM()) {
                C2116Ooooo00[] ooooo00Arr = this.sampleQueues;
                int length2 = ooooo00Arr.length;
                while (i2 < length2) {
                    ooooo00Arr[i2].cWbN6pumKk();
                    i2++;
                }
                this.loader.BsUTWEAMAI();
            } else {
                this.loadingFinished = false;
                for (C2116Ooooo00 OooOOOo : this.sampleQueues) {
                    OooOOOo.OooOOOo(false);
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < ooooo0oArr.length) {
                if (ooooo0oArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.seenFirstTrackSelection = true;
        return j;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final void DxDJysLV5r(C2156OooO0oo oooO0oo, boolean z) {
        C2104Oooo0oO oooo0oO = (C2104Oooo0oO) oooO0oo;
        C1924OooOO0o HISPj7KHQ7 = oooo0oO.dataSource;
        long unused = oooo0oO.loadTaskId;
        OyIbF7L6XB unused2 = oooo0oO.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
        long unused3 = oooo0oO.loadTaskId;
        oooO0Oo.getClass();
        C2095OooOooO oooOooO = this.mediaSourceEventDispatcher;
        long DxDJysLV5r = oooo0oO.seekTimeUs;
        long j = this.durationUs;
        oooOooO.getClass();
        oooOooO.eyd3OXAZgV(obj, new C2087OooOo0((Object) null, C1919OooOo0o.Oooo000(DxDJysLV5r), C1919OooOo0o.Oooo000(j), 1, -1));
        if (!z) {
            for (C2116Ooooo00 OooOOOo : this.sampleQueues) {
                OooOOOo.OooOOOo(false);
            }
            if (this.enabledTrackCount > 0) {
                C2088OooOo0O oooOo0O = this.callback;
                oooOo0O.getClass();
                oooOo0O.DxDJysLV5r(this);
            }
        }
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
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
        OooOoo0();
        return true;
    }

    public final int OooOOO() {
        int i = 0;
        for (C2116Ooooo00 OooO0oo : this.sampleQueues) {
            i += OooO0oo.OooO0oo();
        }
        return i;
    }

    public final void OooOOO0() {
        C8253OooO0Oo.OooOOO0(this.prepared);
        this.trackState.getClass();
        this.seekMap.getClass();
    }

    public final long OooOOOO(boolean z) {
        long j = Long.MIN_VALUE;
        for (int i = 0; i < this.sampleQueues.length; i++) {
            if (!z) {
                C2107OoooO0 ooooO0 = this.trackState;
                ooooO0.getClass();
                if (!ooooO0.eyd3OXAZgV[i]) {
                }
            }
            j = Math.max(j, this.sampleQueues[i].OooO0O0());
        }
        return j;
    }

    public final boolean OooOOOo() {
        return this.pendingResetPositionUs != C.TIME_UNSET;
    }

    public final void OooOOo() {
        int i;
        if (!this.released && !this.prepared && this.sampleQueuesBuilt && this.seekMap != null) {
            C2116Ooooo00[] ooooo00Arr = this.sampleQueues;
            int length = ooooo00Arr.length;
            int i2 = 0;
            while (i2 < length) {
                if (ooooo00Arr[i2].OooO0oO() != null) {
                    i2++;
                } else {
                    return;
                }
            }
            this.loadCondition.eyd3OXAZgV();
            int length2 = this.sampleQueues.length;
            o000oOoO[] o000ooooArr = new o000oOoO[length2];
            boolean[] zArr = new boolean[length2];
            for (int i3 = 0; i3 < length2; i3++) {
                Wja3o2vx62 OooO0oO = this.sampleQueues[i3].OooO0oO();
                OooO0oO.getClass();
                String str = OooO0oO.OooO0o0;
                boolean equals = MimeTypes.BASE_TYPE_AUDIO.equals(C1886Oooo00O.DxDJysLV5r(str));
                boolean z = equals || C1886Oooo00O.SJowARcXwM(str);
                zArr[i3] = z;
                this.haveAudioVideoTracks = z | this.haveAudioVideoTracks;
                this.isSingleSample = this.singleSampleDurationUs != C.TIME_UNSET && length2 == 1 && C1886Oooo00O.R7N8DF4OVS(str);
                IcyHeaders icyHeaders2 = this.icyHeaders;
                if (icyHeaders2 != null) {
                    if (equals || this.sampleQueueTrackIds[i3].Wja3o2vx62) {
                        Metadata metadata = OooO0oO.OooO0O0;
                        Metadata metadata2 = metadata == null ? new Metadata(icyHeaders2) : metadata.HISPj7KHQ7(icyHeaders2);
                        OooOO0O oooOO0O = new OooOO0O(OooO0oO);
                        oooOO0O.OoooOo0(metadata2);
                        OooO0oO = new Wja3o2vx62(oooOO0O);
                    }
                    if (equals && OooO0oO.cWbN6pumKk == -1 && OooO0oO.SJowARcXwM == -1 && (i = icyHeaders2.o0000OO0) != -1) {
                        OooOO0O oooOO0O2 = new OooOO0O(OooO0oO);
                        oooOO0O2.OooOooO(i);
                        OooO0oO = new Wja3o2vx62(oooOO0O2);
                    }
                }
                int BsUTWEAMAI = this.drmSessionManager.BsUTWEAMAI(OooO0oO);
                OooOO0O oooOO0O3 = new OooOO0O(OooO0oO);
                oooOO0O3.Oooo0(BsUTWEAMAI);
                o000ooooArr[i3] = new o000oOoO(Integer.toString(i3), new Wja3o2vx62(oooOO0O3));
            }
            this.trackState = new C2107OoooO0(new C2126o00ooo(o000ooooArr), zArr);
            if (this.isSingleSample && this.durationUs == C.TIME_UNSET) {
                this.durationUs = this.singleSampleDurationUs;
                this.seekMap = new C2102Oooo0o(this, this.seekMap);
            }
            ((o000oOoO) this.listener).OooOOo(this.durationUs, this.seekMap.isSeekable(), this.isLive);
            this.prepared = true;
            C2088OooOo0O oooOo0O = this.callback;
            oooOo0O.getClass();
            oooOo0O.eyd3OXAZgV(this);
        }
    }

    public final boolean OooOOo0(int i) {
        return !OooOoo() && this.sampleQueues[i].OooOO0(this.loadingFinished);
    }

    public final void OooOOoo(int i) {
        OooOOO0();
        C2107OoooO0 ooooO0 = this.trackState;
        boolean[] zArr = ooooO0.DxDJysLV5r;
        if (!zArr[i]) {
            Wja3o2vx62 HISPj7KHQ7 = ooooO0.HISPj7KHQ7.HISPj7KHQ7(i).HISPj7KHQ7(0);
            C2095OooOooO oooOooO = this.mediaSourceEventDispatcher;
            int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(HISPj7KHQ7.OooO0o0);
            long j = this.lastSeekPositionUs;
            oooOooO.getClass();
            oooOooO.Wja3o2vx62(new C2087OooOo0(HISPj7KHQ7, C1919OooOo0o.Oooo000(j), C.TIME_UNSET, 1, BsUTWEAMAI));
            zArr[i] = true;
        }
    }

    public final C2210OoooO00 OooOo(C2108OoooO00 ooooO00) {
        int length = this.sampleQueues.length;
        for (int i = 0; i < length; i++) {
            if (ooooO00.equals(this.sampleQueueTrackIds[i])) {
                return this.sampleQueues[i];
            }
        }
        if (this.sampleQueuesBuilt) {
            OooO.R7N8DF4OVS(TAG, "Extractor added new track (id=" + ooooO00.HISPj7KHQ7 + ") after finishing tracks.");
            return new C2181OooOO0o();
        }
        C2164Wja3o2vx62 wja3o2vx62 = this.allocator;
        C3524OooOO0o oooOO0o = this.drmSessionManager;
        C3523OooO0oo oooO0oo = this.drmEventDispatcher;
        oooOO0o.getClass();
        oooO0oo.getClass();
        C2116Ooooo00 ooooo00 = new C2116Ooooo00(wja3o2vx62, oooOO0o, oooO0oo);
        ooooo00.OooOo00(this);
        int i2 = length + 1;
        C2108OoooO00[] ooooO00Arr = (C2108OoooO00[]) Arrays.copyOf(this.sampleQueueTrackIds, i2);
        ooooO00Arr[length] = ooooO00;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        this.sampleQueueTrackIds = ooooO00Arr;
        C2116Ooooo00[] ooooo00Arr = (C2116Ooooo00[]) Arrays.copyOf(this.sampleQueues, i2);
        ooooo00Arr[length] = ooooo00;
        this.sampleQueues = ooooo00Arr;
        return ooooo00;
    }

    public final void OooOo0(int i) {
        this.sampleQueues[i].OooOO0o();
        this.loader.OyIbF7L6XB(((C2151OooO0OO) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
    }

    public final void OooOo00(int i) {
        OooOOO0();
        boolean[] zArr = this.trackState.Wja3o2vx62;
        if (this.pendingDeferredRetry && zArr[i] && !this.sampleQueues[i].OooOO0(false)) {
            this.pendingResetPositionUs = 0;
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = true;
            this.lastSeekPositionUs = 0;
            this.extractedSamplesCountAtStartOfLoad = 0;
            for (C2116Ooooo00 OooOOOo : this.sampleQueues) {
                OooOOOo.OooOOOo(false);
            }
            C2088OooOo0O oooOo0O = this.callback;
            oooOo0O.getClass();
            oooOo0O.DxDJysLV5r(this);
        }
    }

    public final void OooOo0O() {
        for (C2116Ooooo00 ooooo00 : this.sampleQueues) {
            ooooo00.OooOOOo(true);
            ooooo00.OooOOOO();
        }
        ((Wja3o2vx62) this.progressiveMediaExtractor).BsUTWEAMAI();
    }

    public final void OooOo0o() {
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final void OooOoO() {
        if (this.prepared) {
            for (C2116Ooooo00 ooooo00 : this.sampleQueues) {
                ooooo00.cWbN6pumKk();
                ooooo00.OooOOOO();
            }
        }
        this.loader.OooO00o(this);
        this.handler.removeCallbacksAndMessages((Object) null);
        this.callback = null;
        this.released = true;
    }

    public final int OooOoO0(int i, Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i2) {
        if (OooOoo()) {
            return -3;
        }
        OooOOoo(i);
        int OooOOO = this.sampleQueues[i].OooOOO(oooo0, r7n8df4ovs, i2, this.loadingFinished);
        if (OooOOO == -3) {
            OooOo00(i);
        }
        return OooOOO;
    }

    public final int OooOoOO(int i, long j) {
        if (OooOoo()) {
            return 0;
        }
        OooOOoo(i);
        C2116Ooooo00 ooooo00 = this.sampleQueues[i];
        int OooO0o = ooooo00.OooO0o(j, this.loadingFinished);
        ooooo00.OooOo0(OooO0o);
        if (OooO0o == 0) {
            OooOo00(i);
        }
        return OooO0o;
    }

    public final boolean OooOoo() {
        return this.notifyDiscontinuity || OooOOOo();
    }

    public final void OooOoo0() {
        C2104Oooo0oO oooo0oO = new C2104Oooo0oO(this, this.uri, this.dataSource, this.progressiveMediaExtractor, this, this.loadCondition);
        if (this.prepared) {
            C8253OooO0Oo.OooOOO0(OooOOOo());
            long j = this.durationUs;
            if (j == C.TIME_UNSET || this.pendingResetPositionUs <= j) {
                C2203Oooo0OO oooo0OO = this.seekMap;
                oooo0OO.getClass();
                C2104Oooo0oO.BsUTWEAMAI(oooo0oO, oooo0OO.getSeekPoints(this.pendingResetPositionUs).HISPj7KHQ7.Wja3o2vx62, this.pendingResetPositionUs);
                for (C2116Ooooo00 OooOOoo : this.sampleQueues) {
                    OooOOoo.OooOOoo(this.pendingResetPositionUs);
                }
                this.pendingResetPositionUs = C.TIME_UNSET;
            } else {
                this.loadingFinished = true;
                this.pendingResetPositionUs = C.TIME_UNSET;
                return;
            }
        }
        this.extractedSamplesCountAtStartOfLoad = OooOOO();
        this.loader.OooO0O0(oooo0oO, this, ((C2151OooO0OO) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
        OyIbF7L6XB eyd3OXAZgV = oooo0oO.dataSpec;
        C2095OooOooO oooOooO = this.mediaSourceEventDispatcher;
        long unused = oooo0oO.loadTaskId;
        OooOOOO oooOOOO = new OooOOOO(eyd3OXAZgV);
        long DxDJysLV5r = oooo0oO.seekTimeUs;
        long j2 = this.durationUs;
        oooOooO.getClass();
        oooOooO.R7N8DF4OVS(oooOOOO, new C2087OooOo0((Object) null, C1919OooOo0o.Oooo000(DxDJysLV5r), C1919OooOo0o.Oooo000(j2), 1, -1));
    }

    public final long R7N8DF4OVS(long j, o00Ooo o00ooo) {
        long j2 = j;
        o00Ooo o00ooo2 = o00ooo;
        OooOOO0();
        if (!this.seekMap.isSeekable()) {
            return 0;
        }
        oOOO0O0O.o00O0OoO.Oooo0 seekPoints = this.seekMap.getSeekPoints(j2);
        long j3 = seekPoints.HISPj7KHQ7.HISPj7KHQ7;
        long j4 = seekPoints.Wja3o2vx62.HISPj7KHQ7;
        long j5 = o00ooo2.HISPj7KHQ7;
        int i = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        long j6 = o00ooo2.Wja3o2vx62;
        if (i == 0 && j6 == 0) {
            return j2;
        }
        int i2 = C1919OooOo0o.HISPj7KHQ7;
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

    public final void SJowARcXwM(C2203Oooo0OO oooo0OO) {
        this.handler.post(new HISPj7KHQ7(22, this, oooo0OO));
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        this.callback = oooOo0O;
        this.loadCondition.BsUTWEAMAI();
        OooOoo0();
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final void cWbN6pumKk(C2156OooO0oo oooO0oo) {
        C2203Oooo0OO oooo0OO;
        C2104Oooo0oO oooo0oO = (C2104Oooo0oO) oooO0oo;
        if (this.durationUs == C.TIME_UNSET && (oooo0OO = this.seekMap) != null) {
            boolean isSeekable = oooo0OO.isSeekable();
            long OooOOOO = OooOOOO(true);
            long j = OooOOOO == Long.MIN_VALUE ? 0 : OooOOOO + DEFAULT_LAST_SAMPLE_DURATION_US;
            this.durationUs = j;
            ((o000oOoO) this.listener).OooOOo(j, isSeekable, this.isLive);
        }
        C1924OooOO0o HISPj7KHQ7 = oooo0oO.dataSource;
        long unused = oooo0oO.loadTaskId;
        OyIbF7L6XB unused2 = oooo0oO.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
        long unused3 = oooo0oO.loadTaskId;
        oooO0Oo.getClass();
        C2095OooOooO oooOooO = this.mediaSourceEventDispatcher;
        long DxDJysLV5r = oooo0oO.seekTimeUs;
        long j2 = this.durationUs;
        oooOooO.getClass();
        oooOooO.DxDJysLV5r(obj, new C2087OooOo0((Object) null, C1919OooOo0o.Oooo000(DxDJysLV5r), C1919OooOo0o.Oooo000(j2), 1, -1));
        this.loadingFinished = true;
        C2088OooOo0O oooOo0O = this.callback;
        oooOo0O.getClass();
        oooOo0O.DxDJysLV5r(this);
    }

    public final void discardBuffer(long j, boolean z) {
        if (!this.isSingleSample) {
            OooOOO0();
            if (!OooOOOo()) {
                boolean[] zArr = this.trackState.eyd3OXAZgV;
                int length = this.sampleQueues.length;
                for (int i = 0; i < length; i++) {
                    this.sampleQueues[i].R7N8DF4OVS(j, z, zArr[i]);
                }
            }
        }
    }

    public final void endTracks() {
        this.sampleQueuesBuilt = true;
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final C2153OooO0o eyd3OXAZgV(C2156OooO0oo oooO0oo, IOException iOException, int i) {
        C2153OooO0o oooO0o;
        C2203Oooo0OO oooo0OO;
        IOException iOException2 = iOException;
        C2104Oooo0oO oooo0oO = (C2104Oooo0oO) oooO0oo;
        C1924OooOO0o HISPj7KHQ7 = oooo0oO.dataSource;
        long unused = oooo0oO.loadTaskId;
        OyIbF7L6XB unused2 = oooo0oO.dataSpec;
        HISPj7KHQ7.getClass();
        ? obj = new Object();
        long unused3 = oooo0oO.seekTimeUs;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        ((C2151OooO0OO) this.loadErrorHandlingPolicy).getClass();
        long min = ((iOException2 instanceof ParserException) || (iOException2 instanceof FileNotFoundException) || (iOException2 instanceof HttpDataSource$CleartextNotPermittedException) || (iOException2 instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : (long) Math.min((i - 1) * 1000, 5000);
        if (min == C.TIME_UNSET) {
            oooO0o = C2158OooOO0O.Wja3o2vx62;
        } else {
            int OooOOO = OooOOO();
            int i3 = OooOOO > this.extractedSamplesCountAtStartOfLoad ? 1 : 0;
            if (this.isLengthKnown || !((oooo0OO = this.seekMap) == null || oooo0OO.getDurationUs() == C.TIME_UNSET)) {
                this.extractedSamplesCountAtStartOfLoad = OooOOO;
            } else if (!this.prepared || OooOoo()) {
                this.notifyDiscontinuity = this.prepared;
                this.lastSeekPositionUs = 0;
                this.extractedSamplesCountAtStartOfLoad = 0;
                for (C2116Ooooo00 OooOOOo : this.sampleQueues) {
                    OooOOOo.OooOOOo(false);
                }
                C2104Oooo0oO.BsUTWEAMAI(oooo0oO, 0, 0);
            } else {
                this.pendingDeferredRetry = true;
                oooO0o = C2158OooOO0O.HISPj7KHQ7;
            }
            oooO0o = new C2153OooO0o(i3, min);
        }
        boolean eyd3OXAZgV = true ^ oooO0o.eyd3OXAZgV();
        C2095OooOooO oooOooO = this.mediaSourceEventDispatcher;
        long DxDJysLV5r = oooo0oO.seekTimeUs;
        long j = this.durationUs;
        oooOooO.getClass();
        long Oooo000 = C1919OooOo0o.Oooo000(DxDJysLV5r);
        long Oooo0002 = C1919OooOo0o.Oooo000(j);
        C2087OooOo0 oooOo0 = r11;
        C2087OooOo0 oooOo02 = new C2087OooOo0((Object) null, Oooo000, Oooo0002, 1, -1);
        oooOooO.BsUTWEAMAI(obj, oooOo0, iOException2, eyd3OXAZgV);
        if (eyd3OXAZgV) {
            C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
            long unused4 = oooo0oO.loadTaskId;
            oooO0Oo.getClass();
        }
        return oooO0o;
    }

    public final long getBufferedPositionUs() {
        long j;
        OooOOO0();
        if (this.loadingFinished || this.enabledTrackCount == 0) {
            return Long.MIN_VALUE;
        }
        if (OooOOOo()) {
            return this.pendingResetPositionUs;
        }
        if (this.haveAudioVideoTracks) {
            int length = this.sampleQueues.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                C2107OoooO0 ooooO0 = this.trackState;
                if (ooooO0.Wja3o2vx62[i] && ooooO0.eyd3OXAZgV[i] && !this.sampleQueues[i].OooO()) {
                    j = Math.min(j, this.sampleQueues[i].OooO0O0());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = OooOOOO(false);
        }
        return j == Long.MIN_VALUE ? this.lastSeekPositionUs : j;
    }

    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    public final C2126o00ooo getTrackGroups() {
        OooOOO0();
        return this.trackState.HISPj7KHQ7;
    }

    public final boolean isLoading() {
        return this.loader.SJowARcXwM() && this.loadCondition.DxDJysLV5r();
    }

    public final void maybeThrowPrepareError() {
        this.loader.OyIbF7L6XB(((C2151OooO0OO) this.loadErrorHandlingPolicy).HISPj7KHQ7(this.dataType));
        if (this.loadingFinished && !this.prepared) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", (Throwable) null);
        }
    }

    public final long readDiscontinuity() {
        if (!this.notifyDiscontinuity) {
            return C.TIME_UNSET;
        }
        if (!this.loadingFinished && OooOOO() <= this.extractedSamplesCountAtStartOfLoad) {
            return C.TIME_UNSET;
        }
        this.notifyDiscontinuity = false;
        return this.lastSeekPositionUs;
    }

    public final void reevaluateBuffer(long j) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0056, code lost:
        r0 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long seekToUs(long r7) {
        /*
            r6 = this;
            r6.OooOOO0()
            oOOO0O0O.o00O0OO0.OoooO0 r0 = r6.trackState
            boolean[] r0 = r0.Wja3o2vx62
            oOOO0O0O.o00O0OoO.Oooo0OO r1 = r6.seekMap
            boolean r1 = r1.isSeekable()
            if (r1 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r7 = 0
        L_0x0012:
            r1 = 0
            r6.notifyDiscontinuity = r1
            r6.lastSeekPositionUs = r7
            boolean r2 = r6.OooOOOo()
            if (r2 == 0) goto L_0x0020
            r6.pendingResetPositionUs = r7
            return r7
        L_0x0020:
            int r2 = r6.dataType
            r3 = 7
            if (r2 == r3) goto L_0x005f
            boolean r2 = r6.loadingFinished
            if (r2 != 0) goto L_0x0031
            oOOO0O0O.o00O0Oo0.OooOO0O r2 = r6.loader
            boolean r2 = r2.SJowARcXwM()
            if (r2 == 0) goto L_0x005f
        L_0x0031:
            oOOO0O0O.o00O0OO0.Ooooo00[] r2 = r6.sampleQueues
            int r2 = r2.length
            r3 = r1
        L_0x0035:
            if (r3 >= r2) goto L_0x005b
            oOOO0O0O.o00O0OO0.Ooooo00[] r4 = r6.sampleQueues
            r4 = r4[r3]
            boolean r5 = r6.isSingleSample
            if (r5 == 0) goto L_0x0048
            int r5 = r4.OooO00o()
            boolean r4 = r4.OooOOo0(r5)
            goto L_0x004c
        L_0x0048:
            boolean r4 = r4.OooOOo(r7, r1)
        L_0x004c:
            if (r4 != 0) goto L_0x0058
            boolean r4 = r0[r3]
            if (r4 != 0) goto L_0x0056
            boolean r4 = r6.haveAudioVideoTracks
            if (r4 != 0) goto L_0x0058
        L_0x0056:
            r0 = r1
            goto L_0x005c
        L_0x0058:
            int r3 = r3 + 1
            goto L_0x0035
        L_0x005b:
            r0 = 1
        L_0x005c:
            if (r0 == 0) goto L_0x005f
            return r7
        L_0x005f:
            r6.pendingDeferredRetry = r1
            r6.pendingResetPositionUs = r7
            r6.loadingFinished = r1
            oOOO0O0O.o00O0Oo0.OooOO0O r0 = r6.loader
            boolean r0 = r0.SJowARcXwM()
            if (r0 == 0) goto L_0x0080
            oOOO0O0O.o00O0OO0.Ooooo00[] r0 = r6.sampleQueues
            int r2 = r0.length
        L_0x0070:
            if (r1 >= r2) goto L_0x007a
            r3 = r0[r1]
            r3.cWbN6pumKk()
            int r1 = r1 + 1
            goto L_0x0070
        L_0x007a:
            oOOO0O0O.o00O0Oo0.OooOO0O r0 = r6.loader
            r0.BsUTWEAMAI()
            goto L_0x0093
        L_0x0080:
            oOOO0O0O.o00O0Oo0.OooOO0O r0 = r6.loader
            r0.R7N8DF4OVS()
            oOOO0O0O.o00O0OO0.Ooooo00[] r0 = r6.sampleQueues
            int r2 = r0.length
            r3 = r1
        L_0x0089:
            if (r3 >= r2) goto L_0x0093
            r4 = r0[r3]
            r4.OooOOOo(r1)
            int r3 = r3 + 1
            goto L_0x0089
        L_0x0093:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2109OoooO0O.seekToUs(long):long");
    }

    public final C2210OoooO00 track(int i, int i2) {
        return OooOo(new C2108OoooO00(i, false));
    }
}
