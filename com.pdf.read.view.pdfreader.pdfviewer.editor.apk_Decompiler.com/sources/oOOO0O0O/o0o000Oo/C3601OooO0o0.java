package oOOO0O0O.o0O000oo;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import com.bumptech.glide.HISPj7KHQ7;
import com.bumptech.glide.Priority;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O0O0Oo.C3759OooOOo0;
import oOOO0O0O.o0O0O0Oo.OooO0O0;
import oOOO0O0O.o0O0O0Oo.OooOO0;
import oOOO0O0O.o0O0O0Oo.OyIbF7L6XB;
import oOOO0O0O.o0O0O0Oo.Wja3o2vx62;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O000oo.OooO0o0  reason: case insensitive filesystem */
public final class C3601OooO0o0 implements ComponentCallbacks2, OooO0O0 {
    private static final C3764R7N8DF4OVS DECODE_TYPE_BITMAP;
    private static final C3764R7N8DF4OVS DECODE_TYPE_GIF;
    private static final C3764R7N8DF4OVS DOWNLOAD_ONLY_OPTIONS = ((C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().BsUTWEAMAI(OooO.eyd3OXAZgV)).Oooo00o(Priority.LOW)).Oooo0oo());
    private final Runnable addSelfToLifecycle;
    private boolean clearOnStop;
    private final Wja3o2vx62 connectivityMonitor;
    private final CopyOnWriteArrayList<C3761BsUTWEAMAI> defaultRequestListeners;
    public final Context o0000OO;
    public final HISPj7KHQ7 o0000OO0;
    public final OyIbF7L6XB o0000OOO;
    private boolean pauseAllRequestsOnTrimMemoryModerate;
    private C3764R7N8DF4OVS requestOptions;
    private final OooOO0 requestTracker;
    private final C3759OooOOo0 targetTracker = new C3759OooOOo0();
    private final oOOO0O0O.o0O0O0Oo.OooO treeNode;

    static {
        C3764R7N8DF4OVS r7n8df4ovs = (C3764R7N8DF4OVS) new C3763HISPj7KHQ7().DxDJysLV5r(Bitmap.class);
        r7n8df4ovs.OooOoOO();
        DECODE_TYPE_BITMAP = r7n8df4ovs;
        C3764R7N8DF4OVS r7n8df4ovs2 = (C3764R7N8DF4OVS) new C3763HISPj7KHQ7().DxDJysLV5r(C4809R7N8DF4OVS.class);
        r7n8df4ovs2.OooOoOO();
        DECODE_TYPE_GIF = r7n8df4ovs2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: oOOO0O0O.o0O0O0Oo.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: oOOO0O0O.o0O0O0Oo.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: oOOO0O0O.o0O0O0Oo.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C3601OooO0o0(com.bumptech.glide.HISPj7KHQ7 r7, oOOO0O0O.o0O0O0Oo.OyIbF7L6XB r8, oOOO0O0O.o0O0O0Oo.OooO r9, android.content.Context r10) {
        /*
            r6 = this;
            oOOO0O0O.o0O0O0Oo.OooOO0 r0 = new oOOO0O0O.o0O0O0Oo.OooOO0
            r0.<init>()
            oOOO0O0O.o0O0O0Oo.eyd3OXAZgV r1 = r7.DxDJysLV5r()
            r6.<init>()
            oOOO0O0O.o0O0O0Oo.OooOOo0 r2 = new oOOO0O0O.o0O0O0Oo.OooOOo0
            r2.<init>()
            r6.targetTracker = r2
            oOOO0O0O.OooOO0.OooO0Oo r2 = new oOOO0O0O.OooOO0.OooO0Oo
            r3 = 25
            r2.<init>((java.lang.Object) r6, (int) r3)
            r6.addSelfToLifecycle = r2
            r6.o0000OO0 = r7
            r6.o0000OOO = r8
            r6.treeNode = r9
            r6.requestTracker = r0
            r6.o0000OO = r10
            android.content.Context r9 = r10.getApplicationContext()
            oOOO0O0O.o0O000oo.OooO0Oo r10 = new oOOO0O0O.o0O000oo.OooO0Oo
            r10.<init>(r6, r0)
            oOOO0O0O.o0O0O0Oo.BsUTWEAMAI r1 = (oOOO0O0O.o0O0O0Oo.BsUTWEAMAI) r1
            r1.getClass()
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(r9, r0)
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L_0x0040
            r0 = r3
            goto L_0x0041
        L_0x0040:
            r0 = r1
        L_0x0041:
            java.lang.String r4 = "ConnectivityMonitor"
            r5 = 3
            boolean r5 = android.util.Log.isLoggable(r4, r5)
            if (r5 == 0) goto L_0x0054
            if (r0 == 0) goto L_0x004f
            java.lang.String r5 = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor"
            goto L_0x0051
        L_0x004f:
            java.lang.String r5 = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor"
        L_0x0051:
            android.util.Log.d(r4, r5)
        L_0x0054:
            if (r0 == 0) goto L_0x005c
            oOOO0O0O.o0O0O0Oo.DxDJysLV5r r0 = new oOOO0O0O.o0O0O0Oo.DxDJysLV5r
            r0.<init>(r9, r10)
            goto L_0x0061
        L_0x005c:
            oOOO0O0O.o0O0O0Oo.OooO0o r0 = new oOOO0O0O.o0O0O0Oo.OooO0o
            r0.<init>()
        L_0x0061:
            r6.connectivityMonitor = r0
            r7.OyIbF7L6XB(r6)
            int r9 = oOOO0O0O.o0O0OO0O.OooO0o.HISPj7KHQ7
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r10 = android.os.Looper.getMainLooper()
            if (r9 != r10) goto L_0x0073
            r1 = r3
        L_0x0073:
            r9 = r1 ^ 1
            if (r9 == 0) goto L_0x007f
            android.os.Handler r9 = oOOO0O0O.o0O0OO0O.OooO0o.R7N8DF4OVS()
            r9.post(r2)
            goto L_0x0082
        L_0x007f:
            r8.OyIbF7L6XB(r6)
        L_0x0082:
            r8.OyIbF7L6XB(r0)
            java.util.concurrent.CopyOnWriteArrayList r8 = new java.util.concurrent.CopyOnWriteArrayList
            oOOO0O0O.o0O000oo.R7N8DF4OVS r9 = r7.R7N8DF4OVS()
            java.util.List r9 = r9.eyd3OXAZgV()
            r8.<init>(r9)
            r6.defaultRequestListeners = r8
            oOOO0O0O.o0O000oo.R7N8DF4OVS r7 = r7.R7N8DF4OVS()
            oOOO0O0O.o0O0O0oO.R7N8DF4OVS r7 = r7.DxDJysLV5r()
            monitor-enter(r6)
            oOOO0O0O.o0O0O0oO.HISPj7KHQ7 r7 = r7.clone()     // Catch:{ all -> 0x00aa }
            oOOO0O0O.o0O0O0oO.R7N8DF4OVS r7 = (oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS) r7     // Catch:{ all -> 0x00aa }
            r7.Wja3o2vx62()     // Catch:{ all -> 0x00aa }
            r6.requestOptions = r7     // Catch:{ all -> 0x00aa }
            monitor-exit(r6)
            return
        L_0x00aa:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3601OooO0o0.<init>(com.bumptech.glide.HISPj7KHQ7, oOOO0O0O.o0O0O0Oo.OyIbF7L6XB, oOOO0O0O.o0O0O0Oo.OooO, android.content.Context):void");
    }

    public final void BsUTWEAMAI(C3777cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk != null) {
            boolean OooO00o = OooO00o(cwbn6pumkk);
            C3768eyd3OXAZgV request = cwbn6pumkk.getRequest();
            if (!OooO00o && !this.o0000OO0.OooO00o(cwbn6pumkk) && request != null) {
                cwbn6pumkk.setRequest((C3768eyd3OXAZgV) null);
                request.clear();
            }
        }
    }

    public final C3599OooO0OO DxDJysLV5r() {
        return Wja3o2vx62(C4809R7N8DF4OVS.class).HISPj7KHQ7(DECODE_TYPE_GIF);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void HISPj7KHQ7(oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            monitor-enter(r1)     // Catch:{ all -> 0x0012 }
            oOOO0O0O.o0O0O0oO.R7N8DF4OVS r0 = r1.requestOptions     // Catch:{ all -> 0x000f }
            oOOO0O0O.o0O0O0oO.HISPj7KHQ7 r2 = r0.HISPj7KHQ7(r2)     // Catch:{ all -> 0x000f }
            oOOO0O0O.o0O0O0oO.R7N8DF4OVS r2 = (oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS) r2     // Catch:{ all -> 0x000f }
            r1.requestOptions = r2     // Catch:{ all -> 0x000f }
            monitor-exit(r1)     // Catch:{ all -> 0x0012 }
            monitor-exit(r1)
            return
        L_0x000f:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0012 }
            throw r2     // Catch:{ all -> 0x0012 }
        L_0x0012:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3601OooO0o0.HISPj7KHQ7(oOOO0O0O.o0O0O0oO.R7N8DF4OVS):void");
    }

    public final synchronized boolean OooO00o(C3777cWbN6pumKk cwbn6pumkk) {
        C3768eyd3OXAZgV request = cwbn6pumkk.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.requestTracker.HISPj7KHQ7(request)) {
            return false;
        }
        this.targetTracker.DxDJysLV5r(cwbn6pumkk);
        cwbn6pumkk.setRequest((C3768eyd3OXAZgV) null);
        return true;
    }

    public final synchronized void OyIbF7L6XB(C3777cWbN6pumKk cwbn6pumkk, C3768eyd3OXAZgV eyd3oxazgv) {
        this.targetTracker.eyd3OXAZgV(cwbn6pumkk);
        this.requestTracker.cWbN6pumKk(eyd3oxazgv);
    }

    public final synchronized void R7N8DF4OVS() {
        try {
            Iterator it2 = this.targetTracker.Wja3o2vx62().iterator();
            while (it2.hasNext()) {
                BsUTWEAMAI((C3777cWbN6pumKk) it2.next());
            }
            this.targetTracker.HISPj7KHQ7();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized C3764R7N8DF4OVS SJowARcXwM() {
        return this.requestOptions;
    }

    public final C3599OooO0OO Wja3o2vx62(Class cls) {
        return new C3599OooO0OO(this.o0000OO0, this, cls, this.o0000OO);
    }

    public final CopyOnWriteArrayList cWbN6pumKk() {
        return this.defaultRequestListeners;
    }

    public final C3599OooO0OO eyd3OXAZgV() {
        return Wja3o2vx62(Bitmap.class).HISPj7KHQ7(DECODE_TYPE_BITMAP);
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final synchronized void onDestroy() {
        this.targetTracker.onDestroy();
        R7N8DF4OVS();
        this.requestTracker.Wja3o2vx62();
        this.o0000OOO.cWbN6pumKk(this);
        this.o0000OOO.cWbN6pumKk(this.connectivityMonitor);
        OooO0o.R7N8DF4OVS().removeCallbacks(this.addSelfToLifecycle);
        this.o0000OO0.OooO0O0(this);
    }

    public final void onLowMemory() {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void onStart() {
        /*
            r1 = this;
            monitor-enter(r1)
            monitor-enter(r1)     // Catch:{ all -> 0x000f }
            oOOO0O0O.o0O0O0Oo.OooOO0 r0 = r1.requestTracker     // Catch:{ all -> 0x0011 }
            r0.R7N8DF4OVS()     // Catch:{ all -> 0x0011 }
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            oOOO0O0O.o0O0O0Oo.OooOOo0 r0 = r1.targetTracker     // Catch:{ all -> 0x000f }
            r0.onStart()     // Catch:{ all -> 0x000f }
            monitor-exit(r1)
            return
        L_0x000f:
            r0 = move-exception
            goto L_0x0014
        L_0x0011:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            throw r0     // Catch:{ all -> 0x000f }
        L_0x0014:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3601OooO0o0.onStart():void");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void onStop() {
        /*
            r1 = this;
            monitor-enter(r1)
            oOOO0O0O.o0O0O0Oo.OooOOo0 r0 = r1.targetTracker     // Catch:{ all -> 0x000e }
            r0.onStop()     // Catch:{ all -> 0x000e }
            boolean r0 = r1.clearOnStop     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0010
            r1.R7N8DF4OVS()     // Catch:{ all -> 0x000e }
            goto L_0x0017
        L_0x000e:
            r0 = move-exception
            goto L_0x001c
        L_0x0010:
            monitor-enter(r1)     // Catch:{ all -> 0x000e }
            oOOO0O0O.o0O0O0Oo.OooOO0 r0 = r1.requestTracker     // Catch:{ all -> 0x0019 }
            r0.DxDJysLV5r()     // Catch:{ all -> 0x0019 }
            monitor-exit(r1)     // Catch:{ all -> 0x000e }
        L_0x0017:
            monitor-exit(r1)
            return
        L_0x0019:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x000e }
            throw r0     // Catch:{ all -> 0x000e }
        L_0x001c:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3601OooO0o0.onStop():void");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void onTrimMemory(int r3) {
        /*
            r2 = this;
            r0 = 60
            if (r3 != r0) goto L_0x003a
            boolean r3 = r2.pauseAllRequestsOnTrimMemoryModerate
            if (r3 == 0) goto L_0x003a
            monitor-enter(r2)
            monitor-enter(r2)     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o0O0O0Oo.OooOO0 r3 = r2.requestTracker     // Catch:{ all -> 0x0035 }
            r3.eyd3OXAZgV()     // Catch:{ all -> 0x0035 }
            monitor-exit(r2)     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o0O0O0Oo.OooO r3 = r2.treeNode     // Catch:{ all -> 0x0031 }
            java.util.Set r3 = r3.OooO0Oo()     // Catch:{ all -> 0x0031 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0031 }
        L_0x001a:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x0033
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o0O000oo.OooO0o0 r0 = (oOOO0O0O.o0O000oo.C3601OooO0o0) r0     // Catch:{ all -> 0x0031 }
            monitor-enter(r0)     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o0O0O0Oo.OooOO0 r1 = r0.requestTracker     // Catch:{ all -> 0x002e }
            r1.eyd3OXAZgV()     // Catch:{ all -> 0x002e }
            monitor-exit(r0)     // Catch:{ all -> 0x0031 }
            goto L_0x001a
        L_0x002e:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0031 }
            throw r3     // Catch:{ all -> 0x0031 }
        L_0x0031:
            r3 = move-exception
            goto L_0x0038
        L_0x0033:
            monitor-exit(r2)
            goto L_0x003a
        L_0x0035:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0031 }
            throw r3     // Catch:{ all -> 0x0031 }
        L_0x0038:
            monitor-exit(r2)
            throw r3
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3601OooO0o0.onTrimMemory(int):void");
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.requestTracker + ", treeNode=" + this.treeNode + "}";
    }
}
