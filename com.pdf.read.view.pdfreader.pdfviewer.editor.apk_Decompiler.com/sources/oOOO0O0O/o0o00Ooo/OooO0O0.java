package oOOO0O0O.o0O00OOO;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO0O0 implements Wja3o2vx62 {
    private static final int DEFAULT_SIZE = 4194304;
    private static final int SINGLE_ARRAY_MAX_SIZE_DIVISOR = 2;
    private final Map<Class<?>, HISPj7KHQ7> adapters = new HashMap();
    private int currentSize;
    private final cWbN6pumKk groupedMap = new cWbN6pumKk();
    private final OooO00o keyPool = new eyd3OXAZgV();
    private final int maxSize;
    private final Map<Class<?>, NavigableMap<Integer, Integer>> sortedSizes = new HashMap();

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0O00OOO.OooO00o, oOOO0O0O.o0O00OOO.eyd3OXAZgV] */
    public OooO0O0(int i) {
        this.maxSize = i;
    }

    public final synchronized Object BsUTWEAMAI() {
        Object R7N8DF4OVS;
        Class<byte[]> cls = byte[].class;
        synchronized (this) {
            OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.keyPool.Wja3o2vx62();
            oyIbF7L6XB.Wja3o2vx62(cls, 8);
            R7N8DF4OVS = R7N8DF4OVS(oyIbF7L6XB, cls);
        }
        return R7N8DF4OVS;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: oOOO0O0O.o0O00OOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: oOOO0O0O.o0O00OOO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: oOOO0O0O.o0O00OOO.HISPj7KHQ7} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O00OOO.HISPj7KHQ7 DxDJysLV5r(java.lang.Class r3) {
        /*
            r2 = this;
            java.util.Map<java.lang.Class<?>, oOOO0O0O.o0O00OOO.HISPj7KHQ7> r0 = r2.adapters
            java.lang.Object r0 = r0.get(r3)
            oOOO0O0O.o0O00OOO.HISPj7KHQ7 r0 = (oOOO0O0O.o0O00OOO.HISPj7KHQ7) r0
            if (r0 != 0) goto L_0x003b
            java.lang.Class<int[]> r0 = int[].class
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0018
            oOOO0O0O.o0O00OOO.SJowARcXwM r0 = new oOOO0O0O.o0O00OOO.SJowARcXwM
            r0.<init>()
            goto L_0x0025
        L_0x0018:
            java.lang.Class<byte[]> r0 = byte[].class
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x002b
            oOOO0O0O.o0O00OOO.BsUTWEAMAI r0 = new oOOO0O0O.o0O00OOO.BsUTWEAMAI
            r0.<init>()
        L_0x0025:
            java.util.Map<java.lang.Class<?>, oOOO0O0O.o0O00OOO.HISPj7KHQ7> r1 = r2.adapters
            r1.put(r3, r0)
            goto L_0x003b
        L_0x002b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r1 = "No array pool found for: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00OOO.OooO0O0.DxDJysLV5r(java.lang.Class):oOOO0O0O.o0O00OOO.HISPj7KHQ7");
    }

    public final void HISPj7KHQ7(Class cls, int i) {
        NavigableMap cWbN6pumKk = cWbN6pumKk(cls);
        Integer num = (Integer) cWbN6pumKk.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        } else if (num.intValue() == 1) {
            cWbN6pumKk.remove(Integer.valueOf(i));
        } else {
            cWbN6pumKk.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void OyIbF7L6XB(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            r0 = 40
            if (r2 < r0) goto L_0x000f
            monitor-enter(r1)     // Catch:{ all -> 0x0020 }
            r2 = 0
            r1.Wja3o2vx62(r2)     // Catch:{ all -> 0x000c }
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            goto L_0x001e
        L_0x000c:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0020 }
            throw r2     // Catch:{ all -> 0x0020 }
        L_0x000f:
            r0 = 20
            if (r2 >= r0) goto L_0x0017
            r0 = 15
            if (r2 != r0) goto L_0x001e
        L_0x0017:
            int r2 = r1.maxSize     // Catch:{ all -> 0x0020 }
            int r2 = r2 / 2
            r1.Wja3o2vx62(r2)     // Catch:{ all -> 0x0020 }
        L_0x001e:
            monitor-exit(r1)
            return
        L_0x0020:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00OOO.OooO0O0.OyIbF7L6XB(int):void");
    }

    public final Object R7N8DF4OVS(OyIbF7L6XB oyIbF7L6XB, Class cls) {
        HISPj7KHQ7 DxDJysLV5r = DxDJysLV5r(cls);
        Object HISPj7KHQ7 = this.groupedMap.HISPj7KHQ7(oyIbF7L6XB);
        if (HISPj7KHQ7 != null) {
            this.currentSize -= DxDJysLV5r.HISPj7KHQ7() * DxDJysLV5r.Wja3o2vx62(HISPj7KHQ7);
            HISPj7KHQ7(cls, DxDJysLV5r.Wja3o2vx62(HISPj7KHQ7));
        }
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7;
        }
        if (Log.isLoggable(DxDJysLV5r.getTag(), 2)) {
            Log.v(DxDJysLV5r.getTag(), "Allocated " + oyIbF7L6XB.HISPj7KHQ7 + " bytes");
        }
        return DxDJysLV5r.newArray(oyIbF7L6XB.HISPj7KHQ7);
    }

    public final synchronized void SJowARcXwM(Object obj) {
        Class<?> cls = obj.getClass();
        HISPj7KHQ7 DxDJysLV5r = DxDJysLV5r(cls);
        int Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(obj);
        int HISPj7KHQ7 = DxDJysLV5r.HISPj7KHQ7() * Wja3o2vx62;
        if (HISPj7KHQ7 <= this.maxSize / 2) {
            OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.keyPool.Wja3o2vx62();
            oyIbF7L6XB.Wja3o2vx62(cls, Wja3o2vx62);
            this.groupedMap.Wja3o2vx62(oyIbF7L6XB, obj);
            NavigableMap cWbN6pumKk = cWbN6pumKk(cls);
            Integer num = (Integer) cWbN6pumKk.get(Integer.valueOf(oyIbF7L6XB.HISPj7KHQ7));
            Integer valueOf = Integer.valueOf(oyIbF7L6XB.HISPj7KHQ7);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            cWbN6pumKk.put(valueOf, Integer.valueOf(i));
            this.currentSize += HISPj7KHQ7;
            Wja3o2vx62(this.maxSize);
        }
    }

    public final void Wja3o2vx62(int i) {
        while (this.currentSize > i) {
            Object eyd3OXAZgV = this.groupedMap.eyd3OXAZgV();
            C8368OooOo0o.OooOOOo(eyd3OXAZgV);
            HISPj7KHQ7 DxDJysLV5r = DxDJysLV5r(eyd3OXAZgV.getClass());
            this.currentSize -= DxDJysLV5r.HISPj7KHQ7() * DxDJysLV5r.Wja3o2vx62(eyd3OXAZgV);
            HISPj7KHQ7(eyd3OXAZgV.getClass(), DxDJysLV5r.Wja3o2vx62(eyd3OXAZgV));
            if (Log.isLoggable(DxDJysLV5r.getTag(), 2)) {
                Log.v(DxDJysLV5r.getTag(), "evicted: " + DxDJysLV5r.Wja3o2vx62(eyd3OXAZgV));
            }
        }
    }

    public final NavigableMap cWbN6pumKk(Class cls) {
        NavigableMap navigableMap = this.sortedSizes.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.sortedSizes.put(cls, treeMap);
        return treeMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        if (r0.intValue() <= (r5 * 8)) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.Object eyd3OXAZgV(java.lang.Class r4, int r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.NavigableMap r0 = r3.cWbN6pumKk(r4)     // Catch:{ all -> 0x0034 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch:{ all -> 0x0034 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0036
            int r1 = r3.currentSize     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0024
            int r2 = r3.maxSize     // Catch:{ all -> 0x0034 }
            int r2 = r2 / r1
            r1 = 2
            if (r2 < r1) goto L_0x001c
            goto L_0x0024
        L_0x001c:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0034 }
            int r2 = r5 * 8
            if (r1 > r2) goto L_0x0036
        L_0x0024:
            oOOO0O0O.o0O00OOO.OooO00o r5 = r3.keyPool     // Catch:{ all -> 0x0034 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o0O00OOO.OooO0o r5 = r5.Wja3o2vx62()     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o0O00OOO.OyIbF7L6XB r5 = (oOOO0O0O.o0O00OOO.OyIbF7L6XB) r5     // Catch:{ all -> 0x0034 }
            r5.Wja3o2vx62(r4, r0)     // Catch:{ all -> 0x0034 }
            goto L_0x0042
        L_0x0034:
            r4 = move-exception
            goto L_0x0048
        L_0x0036:
            oOOO0O0O.o0O00OOO.OooO00o r0 = r3.keyPool     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o0O00OOO.OooO0o r0 = r0.Wja3o2vx62()     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o0O00OOO.OyIbF7L6XB r0 = (oOOO0O0O.o0O00OOO.OyIbF7L6XB) r0     // Catch:{ all -> 0x0034 }
            r0.Wja3o2vx62(r4, r5)     // Catch:{ all -> 0x0034 }
            r5 = r0
        L_0x0042:
            java.lang.Object r4 = r3.R7N8DF4OVS(r5, r4)     // Catch:{ all -> 0x0034 }
            monitor-exit(r3)
            return r4
        L_0x0048:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00OOO.OooO0O0.eyd3OXAZgV(java.lang.Class, int):java.lang.Object");
    }
}
