package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.ironsource.d9;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3603R7N8DF4OVS;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O00OO.OooOOO0;
import oOOO0O0O.o0O00oO0.BsUTWEAMAI;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0O0O0oO.C3762DxDJysLV5r;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3767cWbN6pumKk;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.o0O0O0oo.C3774R7N8DF4OVS;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;
import oOOO0O0O.o0O0OO.C3784cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0O0OO0O.OyIbF7L6XB;
import oOOO0O0O.o0ooO.eyd3OXAZgV;

public final class HISPj7KHQ7 implements C3768eyd3OXAZgV, C3774R7N8DF4OVS, C3767cWbN6pumKk {
    private static final String GLIDE_TAG = "Glide";
    private static final boolean IS_VERBOSE_LOGGABLE = Log.isLoggable(TAG, 2);
    private static final String TAG = "GlideRequest";
    private final eyd3OXAZgV animationFactory;
    private final Executor callbackExecutor;
    private final Context context;
    private int cookie;
    private volatile OooOOO engine;
    @Nullable
    private Drawable errorDrawable;
    @Nullable
    private Drawable fallbackDrawable;
    private final C3603R7N8DF4OVS glideContext;
    private int height;
    private boolean isCallingCallbacks;
    private OooOOO0 loadStatus;
    @Nullable
    private final Object model;
    private final int overrideHeight;
    private final int overrideWidth;
    @Nullable
    private Drawable placeholderDrawable;
    private final Priority priority;
    private final C3762DxDJysLV5r requestCoordinator;
    @Nullable
    private final List<C3761BsUTWEAMAI> requestListeners;
    private final Object requestLock;
    private final C3763HISPj7KHQ7 requestOptions;
    @Nullable
    private RuntimeException requestOrigin;
    private C3627OooOoo resource;
    private long startTime;
    private final C3784cWbN6pumKk stateVerifier;
    private SingleRequest$Status status;
    @Nullable
    private final String tag;
    private final C3777cWbN6pumKk target;
    @Nullable
    private final C3761BsUTWEAMAI targetListener;
    private final Class<Object> transcodeClass;
    private int width;

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.o0O0OO.cWbN6pumKk] */
    public HISPj7KHQ7(Context context2, C3603R7N8DF4OVS r7n8df4ovs, Object obj, Object obj2, Class cls, C3763HISPj7KHQ7 hISPj7KHQ7, int i, int i2, Priority priority2, C3777cWbN6pumKk cwbn6pumkk, List list, C3762DxDJysLV5r dxDJysLV5r, OooOOO oooOOO, eyd3OXAZgV eyd3oxazgv, Executor executor) {
        this.tag = IS_VERBOSE_LOGGABLE ? String.valueOf(hashCode()) : null;
        this.stateVerifier = new Object();
        this.requestLock = obj;
        this.context = context2;
        this.glideContext = r7n8df4ovs;
        this.model = obj2;
        this.transcodeClass = cls;
        this.requestOptions = hISPj7KHQ7;
        this.overrideWidth = i;
        this.overrideHeight = i2;
        this.priority = priority2;
        this.target = cwbn6pumkk;
        this.targetListener = null;
        this.requestListeners = list;
        this.requestCoordinator = dxDJysLV5r;
        this.engine = oooOOO;
        this.animationFactory = eyd3oxazgv;
        this.callbackExecutor = executor;
        this.status = SingleRequest$Status.PENDING;
        if (this.requestOrigin == null && r7n8df4ovs.cWbN6pumKk().HISPj7KHQ7(C3595DxDJysLV5r.class)) {
            this.requestOrigin = new RuntimeException("Glide request origin trace");
        }
    }

    public final boolean BsUTWEAMAI() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.status == SingleRequest$Status.CLEARED;
        }
        return z;
    }

    public final Drawable DxDJysLV5r() {
        if (this.placeholderDrawable == null) {
            Drawable OooO0oO = this.requestOptions.OooO0oO();
            this.placeholderDrawable = OooO0oO;
            if (OooO0oO == null && this.requestOptions.OooO0oo() > 0) {
                this.placeholderDrawable = SJowARcXwM(this.requestOptions.OooO0oo());
            }
        }
        return this.placeholderDrawable;
    }

    public final boolean HISPj7KHQ7() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.status == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    public final void OooO00o(GlideException glideException, int i) {
        boolean z;
        this.stateVerifier.Wja3o2vx62();
        synchronized (this.requestLock) {
            try {
                glideException.setOrigin(this.requestOrigin);
                int SJowARcXwM = this.glideContext.SJowARcXwM();
                if (SJowARcXwM <= i) {
                    Log.w(GLIDE_TAG, "Load failed for [" + this.model + "] with dimensions [" + this.width + "x" + this.height + d9.i.e, glideException);
                    if (SJowARcXwM <= 4) {
                        glideException.logRootCauses(GLIDE_TAG);
                    }
                }
                this.loadStatus = null;
                this.status = SingleRequest$Status.FAILED;
                C3762DxDJysLV5r dxDJysLV5r = this.requestCoordinator;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.SJowARcXwM(this);
                }
                boolean z2 = true;
                this.isCallingCallbacks = true;
                List<C3761BsUTWEAMAI> list = this.requestListeners;
                if (list != null) {
                    z = false;
                    for (C3761BsUTWEAMAI onLoadFailed : list) {
                        z |= onLoadFailed.onLoadFailed(glideException, this.model, this.target, R7N8DF4OVS());
                    }
                } else {
                    z = false;
                }
                C3761BsUTWEAMAI bsUTWEAMAI = this.targetListener;
                if (bsUTWEAMAI == null || !bsUTWEAMAI.onLoadFailed(glideException, this.model, this.target, R7N8DF4OVS())) {
                    z2 = false;
                }
                if (!z && !z2) {
                    OooO0o0();
                }
                this.isCallingCallbacks = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0O0(C3627OooOoo oooOoo, DataSource dataSource, boolean z) {
        this.stateVerifier.Wja3o2vx62();
        C3627OooOoo oooOoo2 = null;
        try {
            synchronized (this.requestLock) {
                this.loadStatus = null;
                if (oooOoo == null) {
                    OooO00o(new GlideException("Expected to receive a Resource<R> with an object of " + this.transcodeClass + " inside, but instead got null."), 5);
                    return;
                }
                Object obj = oooOoo.get();
                if (obj != null) {
                    if (this.transcodeClass.isAssignableFrom(obj.getClass())) {
                        C3762DxDJysLV5r dxDJysLV5r = this.requestCoordinator;
                        if (dxDJysLV5r == null || dxDJysLV5r.DxDJysLV5r(this)) {
                            try {
                                OooO0OO(oooOoo, obj, dataSource);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } else {
                            try {
                                this.resource = null;
                                this.status = SingleRequest$Status.COMPLETE;
                                this.engine.getClass();
                                OooOOO.SJowARcXwM(oooOoo);
                                return;
                            } catch (Throwable th2) {
                                oooOoo2 = oooOoo;
                                th = th2;
                                throw th;
                            }
                        }
                    }
                }
                this.resource = null;
                StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                sb.append(this.transcodeClass);
                sb.append(" but instead got ");
                sb.append(obj != null ? obj.getClass() : "");
                sb.append("{");
                sb.append(obj);
                sb.append("} inside Resource{");
                sb.append(oooOoo);
                sb.append("}.");
                sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                OooO00o(new GlideException(sb.toString()), 5);
                this.engine.getClass();
                OooOOO.SJowARcXwM(oooOoo);
            }
        } catch (Throwable th3) {
            if (oooOoo2 != null) {
                this.engine.getClass();
                OooOOO.SJowARcXwM(oooOoo2);
            }
            throw th3;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ad A[Catch:{ all -> 0x0094 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO(oOOO0O0O.o0O00OO.C3627OooOoo r11, java.lang.Object r12, com.bumptech.glide.load.DataSource r13) {
        /*
            r10 = this;
            boolean r6 = r10.R7N8DF4OVS()
            com.bumptech.glide.request.SingleRequest$Status r0 = com.bumptech.glide.request.SingleRequest$Status.COMPLETE
            r10.status = r0
            r10.resource = r11
            oOOO0O0O.o0O000oo.R7N8DF4OVS r11 = r10.glideContext
            int r11 = r11.SJowARcXwM()
            r0 = 3
            if (r11 > r0) goto L_0x0067
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Finished loading "
            r11.<init>(r0)
            java.lang.Class r0 = r12.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r11.append(r0)
            java.lang.String r0 = " from "
            r11.append(r0)
            r11.append(r13)
            java.lang.String r0 = " for "
            r11.append(r0)
            java.lang.Object r0 = r10.model
            r11.append(r0)
            java.lang.String r0 = " with size ["
            r11.append(r0)
            int r0 = r10.width
            r11.append(r0)
            java.lang.String r0 = "x"
            r11.append(r0)
            int r0 = r10.height
            r11.append(r0)
            java.lang.String r0 = "] in "
            r11.append(r0)
            long r0 = r10.startTime
            double r0 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r0)
            r11.append(r0)
            java.lang.String r0 = " ms"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "Glide"
            android.util.Log.d(r0, r11)
        L_0x0067:
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r11 = r10.requestCoordinator
            if (r11 == 0) goto L_0x006e
            r11.R7N8DF4OVS(r10)
        L_0x006e:
            r11 = 1
            r10.isCallingCallbacks = r11
            r7 = 0
            java.util.List<oOOO0O0O.o0O0O0oO.BsUTWEAMAI> r0 = r10.requestListeners     // Catch:{ all -> 0x0094 }
            if (r0 == 0) goto L_0x0096
            java.util.Iterator r8 = r0.iterator()     // Catch:{ all -> 0x0094 }
            r9 = r7
        L_0x007b:
            boolean r0 = r8.hasNext()     // Catch:{ all -> 0x0094 }
            if (r0 == 0) goto L_0x0097
            java.lang.Object r0 = r8.next()     // Catch:{ all -> 0x0094 }
            oOOO0O0O.o0O0O0oO.BsUTWEAMAI r0 = (oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI) r0     // Catch:{ all -> 0x0094 }
            java.lang.Object r2 = r10.model     // Catch:{ all -> 0x0094 }
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r3 = r10.target     // Catch:{ all -> 0x0094 }
            r1 = r12
            r4 = r13
            r5 = r6
            boolean r0 = r0.onResourceReady(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0094 }
            r9 = r9 | r0
            goto L_0x007b
        L_0x0094:
            r11 = move-exception
            goto L_0x00bc
        L_0x0096:
            r9 = r7
        L_0x0097:
            oOOO0O0O.o0O0O0oO.BsUTWEAMAI r0 = r10.targetListener     // Catch:{ all -> 0x0094 }
            if (r0 == 0) goto L_0x00a9
            java.lang.Object r2 = r10.model     // Catch:{ all -> 0x0094 }
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r3 = r10.target     // Catch:{ all -> 0x0094 }
            r1 = r12
            r4 = r13
            r5 = r6
            boolean r13 = r0.onResourceReady(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0094 }
            if (r13 == 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r11 = r7
        L_0x00aa:
            r11 = r11 | r9
            if (r11 != 0) goto L_0x00b9
            oOOO0O0O.o0ooO.eyd3OXAZgV r11 = r10.animationFactory     // Catch:{ all -> 0x0094 }
            r11.getClass()     // Catch:{ all -> 0x0094 }
            oOOO0O0O.o0ooO.HISPj7KHQ7 r11 = oOOO0O0O.o0ooO.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ all -> 0x0094 }
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r13 = r10.target     // Catch:{ all -> 0x0094 }
            r13.onResourceReady(r12, r11)     // Catch:{ all -> 0x0094 }
        L_0x00b9:
            r10.isCallingCallbacks = r7
            return
        L_0x00bc:
            r10.isCallingCallbacks = r7
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.HISPj7KHQ7.OooO0OO(oOOO0O0O.o0O00OO.OooOoo, java.lang.Object, com.bumptech.glide.load.DataSource):void");
    }

    public final void OooO0Oo(int i, int i2) {
        Object obj;
        int i3 = i;
        int i4 = i2;
        this.stateVerifier.Wja3o2vx62();
        Object obj2 = this.requestLock;
        synchronized (obj2) {
            try {
                boolean z = IS_VERBOSE_LOGGABLE;
                if (z) {
                    OyIbF7L6XB("Got onSizeReady in " + OyIbF7L6XB.HISPj7KHQ7(this.startTime));
                }
                if (this.status == SingleRequest$Status.WAITING_FOR_SIZE) {
                    SingleRequest$Status singleRequest$Status = SingleRequest$Status.RUNNING;
                    this.status = singleRequest$Status;
                    float OooOO0o = this.requestOptions.OooOO0o();
                    if (i3 != Integer.MIN_VALUE) {
                        i3 = Math.round(((float) i3) * OooOO0o);
                    }
                    this.width = i3;
                    this.height = i4 == Integer.MIN_VALUE ? i4 : Math.round(OooOO0o * ((float) i4));
                    if (z) {
                        OyIbF7L6XB("finished setup for calling load in " + OyIbF7L6XB.HISPj7KHQ7(this.startTime));
                    }
                    SingleRequest$Status singleRequest$Status2 = singleRequest$Status;
                    obj = obj2;
                    String str = "finished onSizeReady in ";
                    try {
                        this.loadStatus = this.engine.HISPj7KHQ7(this.glideContext, this.model, this.requestOptions.OooOO0O(), this.width, this.height, this.requestOptions.OooOO0(), this.transcodeClass, this.priority, this.requestOptions.cWbN6pumKk(), this.requestOptions.OooOOO(), this.requestOptions.OooOo(), this.requestOptions.OooOo0(), this.requestOptions.OooO0Oo(), this.requestOptions.OooOOoo(), this.requestOptions.OooOOOo(), this.requestOptions.OooOOOO(), this.requestOptions.OooO0OO(), this, this.callbackExecutor);
                        if (this.status != singleRequest$Status2) {
                            this.loadStatus = null;
                        }
                        if (z) {
                            OyIbF7L6XB(str + OyIbF7L6XB.HISPj7KHQ7(this.startTime));
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
                throw th;
            }
        }
    }

    public final void OooO0o0() {
        C3762DxDJysLV5r dxDJysLV5r = this.requestCoordinator;
        if (dxDJysLV5r == null || dxDJysLV5r.eyd3OXAZgV(this)) {
            Drawable Wja3o2vx62 = this.model == null ? Wja3o2vx62() : null;
            if (Wja3o2vx62 == null) {
                if (this.errorDrawable == null) {
                    Drawable OyIbF7L6XB = this.requestOptions.OyIbF7L6XB();
                    this.errorDrawable = OyIbF7L6XB;
                    if (OyIbF7L6XB == null && this.requestOptions.SJowARcXwM() > 0) {
                        this.errorDrawable = SJowARcXwM(this.requestOptions.SJowARcXwM());
                    }
                }
                Wja3o2vx62 = this.errorDrawable;
            }
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = DxDJysLV5r();
            }
            this.target.onLoadFailed(Wja3o2vx62);
        }
    }

    public final void OyIbF7L6XB(String str) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " this: ");
        OooOO0o.append(this.tag);
        Log.v(TAG, OooOO0o.toString());
    }

    public final boolean R7N8DF4OVS() {
        C3762DxDJysLV5r dxDJysLV5r = this.requestCoordinator;
        return dxDJysLV5r == null || !dxDJysLV5r.Wja3o2vx62().HISPj7KHQ7();
    }

    public final Drawable SJowARcXwM(int i) {
        Resources.Theme OooOOO0 = this.requestOptions.OooOOO0() != null ? this.requestOptions.OooOOO0() : this.context.getTheme();
        Context context2 = this.context;
        return BsUTWEAMAI.HISPj7KHQ7(context2, context2, i, OooOOO0);
    }

    public final Drawable Wja3o2vx62() {
        if (this.fallbackDrawable == null) {
            Drawable OooO00o = this.requestOptions.OooO00o();
            this.fallbackDrawable = OooO00o;
            if (OooO00o == null && this.requestOptions.OooO0O0() > 0) {
                this.fallbackDrawable = SJowARcXwM(this.requestOptions.OooO0O0());
            }
        }
        return this.fallbackDrawable;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00c5, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void begin() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.requestLock
            monitor-enter(r0)
            boolean r1 = r4.isCallingCallbacks     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x00ce
            oOOO0O0O.o0O0OO.cWbN6pumKk r1 = r4.stateVerifier     // Catch:{ all -> 0x002b }
            r1.Wja3o2vx62()     // Catch:{ all -> 0x002b }
            int r1 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7     // Catch:{ all -> 0x002b }
            long r1 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x002b }
            r4.startTime = r1     // Catch:{ all -> 0x002b }
            java.lang.Object r1 = r4.model     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x0043
            int r1 = r4.overrideWidth     // Catch:{ all -> 0x002b }
            int r2 = r4.overrideHeight     // Catch:{ all -> 0x002b }
            boolean r1 = oOOO0O0O.o0O0OO0O.OooO0o.OyIbF7L6XB(r1, r2)     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x002e
            int r1 = r4.overrideWidth     // Catch:{ all -> 0x002b }
            r4.width = r1     // Catch:{ all -> 0x002b }
            int r1 = r4.overrideHeight     // Catch:{ all -> 0x002b }
            r4.height = r1     // Catch:{ all -> 0x002b }
            goto L_0x002e
        L_0x002b:
            r1 = move-exception
            goto L_0x00d6
        L_0x002e:
            android.graphics.drawable.Drawable r1 = r4.Wja3o2vx62()     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x0036
            r1 = 5
            goto L_0x0037
        L_0x0036:
            r1 = 3
        L_0x0037:
            com.bumptech.glide.load.engine.GlideException r2 = new com.bumptech.glide.load.engine.GlideException     // Catch:{ all -> 0x002b }
            java.lang.String r3 = "Received null model"
            r2.<init>(r3)     // Catch:{ all -> 0x002b }
            r4.OooO00o(r2, r1)     // Catch:{ all -> 0x002b }
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x0043:
            com.bumptech.glide.request.SingleRequest$Status r1 = r4.status     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest$Status.RUNNING     // Catch:{ all -> 0x002b }
            if (r1 == r2) goto L_0x00c6
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest$Status.COMPLETE     // Catch:{ all -> 0x002b }
            if (r1 != r2) goto L_0x0057
            oOOO0O0O.o0O00OO.OooOoo r1 = r4.resource     // Catch:{ all -> 0x002b }
            com.bumptech.glide.load.DataSource r2 = com.bumptech.glide.load.DataSource.MEMORY_CACHE     // Catch:{ all -> 0x002b }
            r3 = 0
            r4.OooO0O0(r1, r2, r3)     // Catch:{ all -> 0x002b }
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x0057:
            java.util.List<oOOO0O0O.o0O0O0oO.BsUTWEAMAI> r1 = r4.requestListeners     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x005c
            goto L_0x006d
        L_0x005c:
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002b }
        L_0x0060:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x002b }
            if (r2 == 0) goto L_0x006d
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x002b }
            oOOO0O0O.o0O0O0oO.BsUTWEAMAI r2 = (oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI) r2     // Catch:{ all -> 0x002b }
            goto L_0x0060
        L_0x006d:
            r1 = -1
            r4.cookie = r1     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest$Status.WAITING_FOR_SIZE     // Catch:{ all -> 0x002b }
            r4.status = r1     // Catch:{ all -> 0x002b }
            int r2 = r4.overrideWidth     // Catch:{ all -> 0x002b }
            int r3 = r4.overrideHeight     // Catch:{ all -> 0x002b }
            boolean r2 = oOOO0O0O.o0O0OO0O.OooO0o.OyIbF7L6XB(r2, r3)     // Catch:{ all -> 0x002b }
            if (r2 == 0) goto L_0x0086
            int r2 = r4.overrideWidth     // Catch:{ all -> 0x002b }
            int r3 = r4.overrideHeight     // Catch:{ all -> 0x002b }
            r4.OooO0Oo(r2, r3)     // Catch:{ all -> 0x002b }
            goto L_0x008b
        L_0x0086:
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r2 = r4.target     // Catch:{ all -> 0x002b }
            r2.getSize(r4)     // Catch:{ all -> 0x002b }
        L_0x008b:
            com.bumptech.glide.request.SingleRequest$Status r2 = r4.status     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.SingleRequest$Status r3 = com.bumptech.glide.request.SingleRequest$Status.RUNNING     // Catch:{ all -> 0x002b }
            if (r2 == r3) goto L_0x0093
            if (r2 != r1) goto L_0x00a6
        L_0x0093:
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r1 = r4.requestCoordinator     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x009d
            boolean r1 = r1.eyd3OXAZgV(r4)     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x00a6
        L_0x009d:
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r1 = r4.target     // Catch:{ all -> 0x002b }
            android.graphics.drawable.Drawable r2 = r4.DxDJysLV5r()     // Catch:{ all -> 0x002b }
            r1.onLoadStarted(r2)     // Catch:{ all -> 0x002b }
        L_0x00a6:
            boolean r1 = IS_VERBOSE_LOGGABLE     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x00c4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            r1.<init>()     // Catch:{ all -> 0x002b }
            java.lang.String r2 = "finished run method in "
            r1.append(r2)     // Catch:{ all -> 0x002b }
            long r2 = r4.startTime     // Catch:{ all -> 0x002b }
            double r2 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r2)     // Catch:{ all -> 0x002b }
            r1.append(r2)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x002b }
            r4.OyIbF7L6XB(r1)     // Catch:{ all -> 0x002b }
        L_0x00c4:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x00c6:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x002b }
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch:{ all -> 0x002b }
            throw r1     // Catch:{ all -> 0x002b }
        L_0x00ce:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002b }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x002b }
            throw r1     // Catch:{ all -> 0x002b }
        L_0x00d6:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.HISPj7KHQ7.begin():void");
    }

    public final boolean cWbN6pumKk(C3768eyd3OXAZgV eyd3oxazgv) {
        int i;
        int i2;
        Object obj;
        Class<Object> cls;
        C3763HISPj7KHQ7 hISPj7KHQ7;
        Priority priority2;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<Object> cls2;
        C3763HISPj7KHQ7 hISPj7KHQ72;
        Priority priority3;
        int size2;
        C3768eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        if (!(eyd3oxazgv2 instanceof HISPj7KHQ7)) {
            return false;
        }
        synchronized (this.requestLock) {
            try {
                i = this.overrideWidth;
                i2 = this.overrideHeight;
                obj = this.model;
                cls = this.transcodeClass;
                hISPj7KHQ7 = this.requestOptions;
                priority2 = this.priority;
                List<C3761BsUTWEAMAI> list = this.requestListeners;
                size = list != null ? list.size() : 0;
            } finally {
                while (true) {
                }
            }
        }
        HISPj7KHQ7 hISPj7KHQ73 = (HISPj7KHQ7) eyd3oxazgv2;
        synchronized (hISPj7KHQ73.requestLock) {
            try {
                i3 = hISPj7KHQ73.overrideWidth;
                i4 = hISPj7KHQ73.overrideHeight;
                obj2 = hISPj7KHQ73.model;
                cls2 = hISPj7KHQ73.transcodeClass;
                hISPj7KHQ72 = hISPj7KHQ73.requestOptions;
                priority3 = hISPj7KHQ73.priority;
                List<C3761BsUTWEAMAI> list2 = hISPj7KHQ73.requestListeners;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (i == i3 && i2 == i4) {
            int i5 = OooO0o.HISPj7KHQ7;
            if ((obj == null ? obj2 == null : obj.equals(obj2)) && cls.equals(cls2)) {
                if ((hISPj7KHQ7 == null ? hISPj7KHQ72 == null : hISPj7KHQ7.OooOOo(hISPj7KHQ72)) && priority2 == priority3 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004b, code lost:
        if (r3 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004d, code lost:
        r5.engine.getClass();
        oOOO0O0O.o0O00OO.OooOOO.SJowARcXwM(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.requestLock
            monitor-enter(r0)
            boolean r1 = r5.isCallingCallbacks     // Catch:{ all -> 0x0014 }
            if (r1 != 0) goto L_0x005e
            oOOO0O0O.o0O0OO.cWbN6pumKk r1 = r5.stateVerifier     // Catch:{ all -> 0x0014 }
            r1.Wja3o2vx62()     // Catch:{ all -> 0x0014 }
            com.bumptech.glide.request.SingleRequest$Status r1 = r5.status     // Catch:{ all -> 0x0014 }
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest$Status.CLEARED     // Catch:{ all -> 0x0014 }
            if (r1 != r2) goto L_0x0016
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r1 = move-exception
            goto L_0x0066
        L_0x0016:
            boolean r1 = r5.isCallingCallbacks     // Catch:{ all -> 0x0014 }
            if (r1 != 0) goto L_0x0056
            oOOO0O0O.o0O0OO.cWbN6pumKk r1 = r5.stateVerifier     // Catch:{ all -> 0x0014 }
            r1.Wja3o2vx62()     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r1 = r5.target     // Catch:{ all -> 0x0014 }
            r1.removeCallback(r5)     // Catch:{ all -> 0x0014 }
            oOOO0O0O.o0O00OO.OooOOO0 r1 = r5.loadStatus     // Catch:{ all -> 0x0014 }
            r3 = 0
            if (r1 == 0) goto L_0x002e
            r1.HISPj7KHQ7()     // Catch:{ all -> 0x0014 }
            r5.loadStatus = r3     // Catch:{ all -> 0x0014 }
        L_0x002e:
            oOOO0O0O.o0O00OO.OooOoo r1 = r5.resource     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x0035
            r5.resource = r3     // Catch:{ all -> 0x0014 }
            r3 = r1
        L_0x0035:
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r1 = r5.requestCoordinator     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x003f
            boolean r1 = r1.OyIbF7L6XB(r5)     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x0048
        L_0x003f:
            oOOO0O0O.o0O0O0oo.cWbN6pumKk r1 = r5.target     // Catch:{ all -> 0x0014 }
            android.graphics.drawable.Drawable r4 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0014 }
            r1.onLoadCleared(r4)     // Catch:{ all -> 0x0014 }
        L_0x0048:
            r5.status = r2     // Catch:{ all -> 0x0014 }
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            if (r3 == 0) goto L_0x0055
            oOOO0O0O.o0O00OO.OooOOO r0 = r5.engine
            r0.getClass()
            oOOO0O0O.o0O00OO.OooOOO.SJowARcXwM(r3)
        L_0x0055:
            return
        L_0x0056:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x0014 }
            throw r1     // Catch:{ all -> 0x0014 }
        L_0x005e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = "You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."
            r1.<init>(r2)     // Catch:{ all -> 0x0014 }
            throw r1     // Catch:{ all -> 0x0014 }
        L_0x0066:
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.HISPj7KHQ7.clear():void");
    }

    public final Object eyd3OXAZgV() {
        this.stateVerifier.Wja3o2vx62();
        return this.requestLock;
    }

    public final boolean isComplete() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.status == SingleRequest$Status.COMPLETE;
        }
        return z;
    }

    public final boolean isRunning() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                SingleRequest$Status singleRequest$Status = this.status;
                if (singleRequest$Status != SingleRequest$Status.RUNNING) {
                    if (singleRequest$Status != SingleRequest$Status.WAITING_FOR_SIZE) {
                        z = false;
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void pause() {
        synchronized (this.requestLock) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class<Object> cls;
        synchronized (this.requestLock) {
            obj = this.model;
            cls = this.transcodeClass;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + d9.i.e;
    }
}
