package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3603R7N8DF4OVS;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.cWbN6pumKk;
import oOOO0O0O.o0O00OO.C3612OooO0Oo;
import oOOO0O0O.o0O00OO.C3613OooO0o0;
import oOOO0O0O.o0O00OO.C3616OooOO0o;
import oOOO0O0O.o0O00OO.C3625OooOoO0;
import oOOO0O0O.o0O00OO.C3626OooOoOO;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OO.C3628OooOoo0;
import oOOO0O0O.o0O00OO.C3629OooOooO;
import oOOO0O0O.o0O00OO.C3631Oooo00O;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O00OO.OooO00o;
import oOOO0O0O.o0O00OO.OooO0O0;
import oOOO0O0O.o0O00OO.OooO0OO;
import oOOO0O0O.o0O00OO.OooO0o;
import oOOO0O0O.o0O00OO.OooOo00;
import oOOO0O0O.o0O00OO.OyIbF7L6XB;
import oOOO0O0O.o0O00OO.SJowARcXwM;
import oOOO0O0O.o0O00o0o.OooOO0;
import oOOO0O0O.o0O0OO.C3783Wja3o2vx62;
import oOOO0O0O.o0O0OO.C3784cWbN6pumKk;
import oOOO0O0O.o0O0OO.C3785eyd3OXAZgV;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

public final class Wja3o2vx62 implements SJowARcXwM, Runnable, Comparable, C3785eyd3OXAZgV {
    private static final String TAG = "DecodeJob";
    private OooO0O0 callback;
    private C4724BsUTWEAMAI currentAttemptingKey;
    private Object currentData;
    private DataSource currentDataSource;
    private BsUTWEAMAI currentFetcher;
    private volatile OyIbF7L6XB currentGenerator;
    private C4724BsUTWEAMAI currentSourceKey;
    private Thread currentThread;
    private final OooO00o decodeHelper = new OooO00o();
    private final C3612OooO0Oo deferredEncodeManager = new Object();
    private final C3613OooO0o0 diskCacheProvider;
    private OooO diskCacheStrategy;
    private C3603R7N8DF4OVS glideContext;
    private int height;
    private volatile boolean isCallbackNotified;
    private volatile boolean isCancelled;
    private boolean isLoadingFromAlternateCacheKey;
    private OooOo00 loadKey;
    private Object model;
    private boolean onlyRetrieveFromCache;
    private C4731SJowARcXwM options;
    private int order;
    private final C1502DxDJysLV5r pool;
    private Priority priority;
    private final OooO0o releaseManager = new Object();
    private DecodeJob$RunReason runReason;
    private C4724BsUTWEAMAI signature;
    private DecodeJob$Stage stage;
    private long startFetchTime;
    private final C3784cWbN6pumKk stateVerifier = new Object();
    private final List<Throwable> throwables = new ArrayList();
    private int width;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.o0O0OO.cWbN6pumKk] */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.o0O00OO.OooO0Oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o0O00OO.OooO0o, java.lang.Object] */
    public Wja3o2vx62(C3616OooOO0o oooOO0o, C3783Wja3o2vx62 wja3o2vx62) {
        this.diskCacheProvider = oooOO0o;
        this.pool = wja3o2vx62;
    }

    public final void BsUTWEAMAI() {
        this.isCancelled = true;
        OyIbF7L6XB oyIbF7L6XB = this.currentGenerator;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.cancel();
        }
    }

    public final void DxDJysLV5r(C4724BsUTWEAMAI bsUTWEAMAI, Exception exc, BsUTWEAMAI bsUTWEAMAI2, DataSource dataSource) {
        bsUTWEAMAI2.Wja3o2vx62();
        GlideException glideException = new GlideException("Fetching data failed", (Throwable) exc);
        glideException.setLoggingDetails(bsUTWEAMAI, dataSource, bsUTWEAMAI2.HISPj7KHQ7());
        this.throwables.add(glideException);
        if (Thread.currentThread() != this.currentThread) {
            OooO0oo(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            OooO();
        }
    }

    public final void HISPj7KHQ7(C4724BsUTWEAMAI bsUTWEAMAI, Object obj, BsUTWEAMAI bsUTWEAMAI2, DataSource dataSource, C4724BsUTWEAMAI bsUTWEAMAI3) {
        this.currentSourceKey = bsUTWEAMAI;
        this.currentData = obj;
        this.currentFetcher = bsUTWEAMAI2;
        this.currentDataSource = dataSource;
        this.currentAttemptingKey = bsUTWEAMAI3;
        boolean z = false;
        if (bsUTWEAMAI != this.decodeHelper.eyd3OXAZgV().get(0)) {
            z = true;
        }
        this.isLoadingFromAlternateCacheKey = z;
        if (Thread.currentThread() != this.currentThread) {
            OooO0oo(DecodeJob$RunReason.DECODE_DATA);
        } else {
            SJowARcXwM();
        }
    }

    public final void OooO() {
        this.currentThread = Thread.currentThread();
        int i = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7;
        this.startFetchTime = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.isCancelled && this.currentGenerator != null && !(z = this.currentGenerator.Wja3o2vx62())) {
            this.stage = OooO00o(this.stage);
            this.currentGenerator = OyIbF7L6XB();
            if (this.stage == DecodeJob$Stage.SOURCE) {
                OooO0oo(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.stage == DecodeJob$Stage.FINISHED || this.isCancelled) && !z) {
            OooO0Oo();
        }
    }

    public final DecodeJob$Stage OooO00o(DecodeJob$Stage decodeJob$Stage) {
        int i = HISPj7KHQ7.Wja3o2vx62[decodeJob$Stage.ordinal()];
        if (i == 1) {
            return this.diskCacheStrategy.HISPj7KHQ7() ? DecodeJob$Stage.DATA_CACHE : OooO00o(DecodeJob$Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.onlyRetrieveFromCache ? DecodeJob$Stage.FINISHED : DecodeJob$Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return DecodeJob$Stage.FINISHED;
        }
        if (i == 5) {
            return this.diskCacheStrategy.Wja3o2vx62() ? DecodeJob$Stage.RESOURCE_CACHE : OooO00o(DecodeJob$Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + decodeJob$Stage);
    }

    public final void OooO0O0(C3603R7N8DF4OVS r7n8df4ovs, Object obj, OooOo00 oooOo00, C4724BsUTWEAMAI bsUTWEAMAI, int i, int i2, Class cls, Class cls2, Priority priority2, OooO oooO, Map map, boolean z, boolean z2, boolean z3, C4731SJowARcXwM sJowARcXwM, DxDJysLV5r dxDJysLV5r, int i3) {
        this.decodeHelper.OooOO0o(r7n8df4ovs, obj, bsUTWEAMAI, i, i2, oooO, cls, cls2, priority2, sJowARcXwM, map, z, z2, this.diskCacheProvider);
        this.glideContext = r7n8df4ovs;
        this.signature = bsUTWEAMAI;
        this.priority = priority2;
        this.loadKey = oooOo00;
        this.width = i;
        this.height = i2;
        this.diskCacheStrategy = oooO;
        this.onlyRetrieveFromCache = z3;
        this.options = sJowARcXwM;
        this.callback = dxDJysLV5r;
        this.order = i3;
        this.runReason = DecodeJob$RunReason.INITIALIZE;
        this.model = obj;
    }

    public final void OooO0OO(String str, String str2, long j) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " in ");
        OooOO0o.append(oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(j));
        OooOO0o.append(", load key: ");
        OooOO0o.append(this.loadKey);
        OooOO0o.append(str2 != null ? ", ".concat(str2) : "");
        OooOO0o.append(", thread: ");
        OooOO0o.append(Thread.currentThread().getName());
        Log.v(TAG, OooOO0o.toString());
    }

    public final void OooO0Oo() {
        OooOO0O();
        ((DxDJysLV5r) this.callback).OyIbF7L6XB(new GlideException("Failed to load resource", (List<Throwable>) new ArrayList(this.throwables)));
        if (this.releaseManager.eyd3OXAZgV()) {
            OooO0oO();
        }
    }

    public final void OooO0o() {
        if (this.releaseManager.DxDJysLV5r()) {
            OooO0oO();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: oOOO0O0O.o0O00OO.OooOooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: oOOO0O0O.o0O00OO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: oOOO0O0O.o0O00OO.OooOooo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: oOOO0O0O.o0O00OO.OooOooo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O00OO.C3627OooOoo OooO0o0(com.bumptech.glide.load.DataSource r12, oOOO0O0O.o0O00OO.C3627OooOoo r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r13.get()
            java.lang.Class r8 = r0.getClass()
            com.bumptech.glide.load.DataSource r0 = com.bumptech.glide.load.DataSource.RESOURCE_DISK_CACHE
            r1 = 0
            if (r12 == r0) goto L_0x0020
            oOOO0O0O.o0O00OO.OooO00o r0 = r11.decodeHelper
            oOOO0O0O.o0OoO00O.OooO0O0 r0 = r0.OooOO0(r8)
            oOOO0O0O.o0O000oo.R7N8DF4OVS r2 = r11.glideContext
            int r3 = r11.width
            int r4 = r11.height
            oOOO0O0O.o0O00OO.OooOoo r2 = r0.Wja3o2vx62(r2, r13, r3, r4)
            r7 = r0
            r0 = r2
            goto L_0x0022
        L_0x0020:
            r0 = r13
            r7 = r1
        L_0x0022:
            boolean r2 = r13.equals(r0)
            if (r2 != 0) goto L_0x002b
            r13.HISPj7KHQ7()
        L_0x002b:
            oOOO0O0O.o0O00OO.OooO00o r13 = r11.decodeHelper
            boolean r13 = r13.OooOOO0(r0)
            if (r13 == 0) goto L_0x0041
            oOOO0O0O.o0O00OO.OooO00o r13 = r11.decodeHelper
            oOOO0O0O.o0OoO00O.OooO00o r1 = r13.OooO0o0(r0)
            oOOO0O0O.o0OoO00O.SJowARcXwM r13 = r11.options
            com.bumptech.glide.load.EncodeStrategy r13 = r1.HISPj7KHQ7(r13)
        L_0x003f:
            r10 = r1
            goto L_0x0044
        L_0x0041:
            com.bumptech.glide.load.EncodeStrategy r13 = com.bumptech.glide.load.EncodeStrategy.NONE
            goto L_0x003f
        L_0x0044:
            oOOO0O0O.o0O00OO.OooO00o r1 = r11.decodeHelper
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r2 = r11.currentSourceKey
            java.util.List r1 = r1.cWbN6pumKk()
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L_0x0052:
            r6 = 1
            if (r5 >= r3) goto L_0x0068
            java.lang.Object r9 = r1.get(r5)
            oOOO0O0O.o0O00Ooo.OooOoo r9 = (oOOO0O0O.o0O00Ooo.C3679OooOoo) r9
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r9 = r9.HISPj7KHQ7
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L_0x0065
            r4 = r6
            goto L_0x0068
        L_0x0065:
            int r5 = r5 + 1
            goto L_0x0052
        L_0x0068:
            r1 = r4 ^ 1
            oOOO0O0O.o0O00OO.OooO r2 = r11.diskCacheStrategy
            boolean r12 = r2.DxDJysLV5r(r1, r12, r13)
            if (r12 == 0) goto L_0x00cd
            if (r10 == 0) goto L_0x00bf
            int[] r12 = com.bumptech.glide.load.engine.HISPj7KHQ7.eyd3OXAZgV
            int r1 = r13.ordinal()
            r12 = r12[r1]
            if (r12 == r6) goto L_0x00ac
            r1 = 2
            if (r12 != r1) goto L_0x0098
            oOOO0O0O.o0O00OO.OooOooo r12 = new oOOO0O0O.o0O00OO.OooOooo
            oOOO0O0O.o0O00OO.OooO00o r13 = r11.decodeHelper
            oOOO0O0O.o0O00OOO.Wja3o2vx62 r2 = r13.Wja3o2vx62()
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r3 = r11.currentSourceKey
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r4 = r11.signature
            int r5 = r11.width
            int r6 = r11.height
            oOOO0O0O.o0OoO00O.SJowARcXwM r9 = r11.options
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x00b5
        L_0x0098:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown strategy: "
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        L_0x00ac:
            oOOO0O0O.o0O00OO.R7N8DF4OVS r12 = new oOOO0O0O.o0O00OO.R7N8DF4OVS
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r13 = r11.currentSourceKey
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r1 = r11.signature
            r12.<init>(r13, r1)
        L_0x00b5:
            oOOO0O0O.o0O00OO.OooOoo0 r0 = oOOO0O0O.o0O00OO.C3628OooOoo0.DxDJysLV5r(r0)
            oOOO0O0O.o0O00OO.OooO0Oo r13 = r11.deferredEncodeManager
            r13.DxDJysLV5r(r12, r10, r0)
            goto L_0x00cd
        L_0x00bf:
            com.bumptech.glide.Registry$NoResultEncoderAvailableException r12 = new com.bumptech.glide.Registry$NoResultEncoderAvailableException
            java.lang.Object r13 = r0.get()
            java.lang.Class r13 = r13.getClass()
            r12.<init>(r13)
            throw r12
        L_0x00cd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.Wja3o2vx62.OooO0o0(com.bumptech.glide.load.DataSource, oOOO0O0O.o0O00OO.OooOoo):oOOO0O0O.o0O00OO.OooOoo");
    }

    public final void OooO0oO() {
        this.releaseManager.BsUTWEAMAI();
        this.deferredEncodeManager.HISPj7KHQ7();
        this.decodeHelper.HISPj7KHQ7();
        this.isCallbackNotified = false;
        this.glideContext = null;
        this.signature = null;
        this.options = null;
        this.priority = null;
        this.loadKey = null;
        this.callback = null;
        this.stage = null;
        this.currentGenerator = null;
        this.currentThread = null;
        this.currentSourceKey = null;
        this.currentData = null;
        this.currentDataSource = null;
        this.currentFetcher = null;
        this.startFetchTime = 0;
        this.isCancelled = false;
        this.model = null;
        this.throwables.clear();
        this.pool.HISPj7KHQ7(this);
    }

    public final void OooO0oo(DecodeJob$RunReason decodeJob$RunReason) {
        this.runReason = decodeJob$RunReason;
        ((DxDJysLV5r) this.callback).BsUTWEAMAI().execute(this);
    }

    public final void OooOO0() {
        int i = HISPj7KHQ7.HISPj7KHQ7[this.runReason.ordinal()];
        if (i == 1) {
            this.stage = OooO00o(DecodeJob$Stage.INITIALIZE);
            this.currentGenerator = OyIbF7L6XB();
            OooO();
        } else if (i == 2) {
            OooO();
        } else if (i == 3) {
            SJowARcXwM();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.runReason);
        }
    }

    public final void OooOO0O() {
        this.stateVerifier.Wja3o2vx62();
        if (this.isCallbackNotified) {
            throw new IllegalStateException("Already notified", this.throwables.isEmpty() ? null : (Throwable) C3038OoooO.OooO00o(1, this.throwables));
        }
        this.isCallbackNotified = true;
    }

    public final OyIbF7L6XB OyIbF7L6XB() {
        int i = HISPj7KHQ7.Wja3o2vx62[this.stage.ordinal()];
        if (i == 1) {
            return new C3629OooOooO(this.decodeHelper, this);
        }
        if (i == 2) {
            OooO00o oooO00o = this.decodeHelper;
            return new oOOO0O0O.o0O00OO.BsUTWEAMAI(oooO00o.eyd3OXAZgV(), oooO00o, this);
        } else if (i == 3) {
            return new C3631Oooo00O(this.decodeHelper, this);
        } else {
            if (i == 4) {
                return null;
            }
            throw new IllegalStateException("Unrecognized stage: " + this.stage);
        }
    }

    public final C3627OooOoo R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, Object obj, DataSource dataSource) {
        if (obj == null) {
            bsUTWEAMAI.Wja3o2vx62();
            return null;
        }
        try {
            int i = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            C3627OooOoo cWbN6pumKk = cWbN6pumKk(obj, dataSource);
            if (Log.isLoggable(TAG, 2)) {
                OooO0OO("Decoded result " + cWbN6pumKk, (String) null, elapsedRealtimeNanos);
            }
            return cWbN6pumKk;
        } finally {
            bsUTWEAMAI.Wja3o2vx62();
        }
    }

    public final void SJowARcXwM() {
        C3627OooOoo oooOoo;
        if (Log.isLoggable(TAG, 2)) {
            long j = this.startFetchTime;
            OooO0OO("Retrieved data", "data: " + this.currentData + ", cache key: " + this.currentSourceKey + ", fetcher: " + this.currentFetcher, j);
        }
        C3628OooOoo0 oooOoo0 = null;
        try {
            oooOoo = R7N8DF4OVS(this.currentFetcher, this.currentData, this.currentDataSource);
        } catch (GlideException e) {
            e.setLoggingDetails(this.currentAttemptingKey, this.currentDataSource);
            this.throwables.add(e);
            oooOoo = oooOoo0;
        }
        if (oooOoo != null) {
            DataSource dataSource = this.currentDataSource;
            boolean z = this.isLoadingFromAlternateCacheKey;
            if (oooOoo instanceof C3625OooOoO0) {
                ((C3625OooOoO0) oooOoo).initialize();
            }
            if (this.deferredEncodeManager.eyd3OXAZgV()) {
                oooOoo0 = C3628OooOoo0.DxDJysLV5r(oooOoo);
                oooOoo = oooOoo0;
            }
            OooOO0O();
            ((DxDJysLV5r) this.callback).OooO00o(oooOoo, dataSource, z);
            this.stage = DecodeJob$Stage.ENCODE;
            try {
                if (this.deferredEncodeManager.eyd3OXAZgV()) {
                    this.deferredEncodeManager.Wja3o2vx62(this.diskCacheProvider, this.options);
                }
                if (this.releaseManager.Wja3o2vx62()) {
                    OooO0oO();
                }
            } finally {
                if (oooOoo0 != null) {
                    oooOoo0.BsUTWEAMAI();
                }
            }
        } else {
            OooO();
        }
    }

    public final C3784cWbN6pumKk Wja3o2vx62() {
        return this.stateVerifier;
    }

    public final C3627OooOoo cWbN6pumKk(Object obj, DataSource dataSource) {
        C3626OooOoOO SJowARcXwM = this.decodeHelper.SJowARcXwM(obj.getClass());
        C4731SJowARcXwM sJowARcXwM = this.options;
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.decodeHelper.OooOOO();
        C4733cWbN6pumKk cwbn6pumkk = OooOO0.DxDJysLV5r;
        Boolean bool = (Boolean) sJowARcXwM.eyd3OXAZgV(cwbn6pumkk);
        if (bool == null || (bool.booleanValue() && !z)) {
            sJowARcXwM = new C4731SJowARcXwM();
            sJowARcXwM.DxDJysLV5r(this.options);
            sJowARcXwM.R7N8DF4OVS(cwbn6pumkk, Boolean.valueOf(z));
        }
        C4731SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        cWbN6pumKk OooO00o = this.glideContext.OyIbF7L6XB().OooO00o(obj);
        try {
            return SJowARcXwM.HISPj7KHQ7(this.width, this.height, OooO00o, new OooO0OO(this, dataSource), sJowARcXwM2);
        } finally {
            OooO00o.Wja3o2vx62();
        }
    }

    public final int compareTo(Object obj) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        int ordinal = this.priority.ordinal() - wja3o2vx62.priority.ordinal();
        return ordinal == 0 ? this.order - wja3o2vx62.order : ordinal;
    }

    public final void eyd3OXAZgV() {
        OooO0oo(DecodeJob$RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    public final void run() {
        BsUTWEAMAI bsUTWEAMAI = this.currentFetcher;
        try {
            if (this.isCancelled) {
                OooO0Oo();
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.Wja3o2vx62();
                    return;
                }
                return;
            }
            OooOO0();
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.Wja3o2vx62();
            }
        } catch (CallbackException e) {
            throw e;
        } catch (Throwable th) {
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.Wja3o2vx62();
            }
            throw th;
        }
    }
}
