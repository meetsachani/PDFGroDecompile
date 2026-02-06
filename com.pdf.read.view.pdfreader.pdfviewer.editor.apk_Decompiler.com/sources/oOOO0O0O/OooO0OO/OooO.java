package oOOO0O0O.oOOO0OO;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.greenrobot.eventbus.EventBusException;

public final class OooO {
    private static final int BRIDGE = 64;
    private static final C9212OooO0oo[] FIND_STATE_POOL = new C9212OooO0oo[4];
    private static final Map<Class<?>, List<C9211OooO0oO>> METHOD_CACHE = new ConcurrentHashMap();
    private static final int MODIFIERS_IGNORE = 5192;
    private static final int POOL_SIZE = 4;
    private static final int SYNTHETIC = 4096;
    private final boolean ignoreGeneratedIndex = false;
    private final boolean strictMethodVerification = false;
    private List<Object> subscriberInfoIndexes = null;

    public static C9212OooO0oo DxDJysLV5r() {
        synchronized (FIND_STATE_POOL) {
            int i = 0;
            while (i < 4) {
                try {
                    C9212OooO0oo[] oooO0ooArr = FIND_STATE_POOL;
                    C9212OooO0oo oooO0oo = oooO0ooArr[i];
                    if (oooO0oo != null) {
                        oooO0ooArr[i] = null;
                        return oooO0oo;
                    }
                    i++;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            return new C9212OooO0oo();
        }
    }

    public static ArrayList eyd3OXAZgV(C9212OooO0oo oooO0oo) {
        ArrayList arrayList = new ArrayList(oooO0oo.HISPj7KHQ7);
        oooO0oo.HISPj7KHQ7.clear();
        oooO0oo.Wja3o2vx62.clear();
        oooO0oo.eyd3OXAZgV.clear();
        int i = 0;
        oooO0oo.DxDJysLV5r.setLength(0);
        oooO0oo.BsUTWEAMAI = null;
        oooO0oo.R7N8DF4OVS = false;
        synchronized (FIND_STATE_POOL) {
            while (true) {
                if (i >= 4) {
                    break;
                }
                try {
                    C9212OooO0oo[] oooO0ooArr = FIND_STATE_POOL;
                    if (oooO0ooArr[i] == null) {
                        oooO0ooArr[i] = oooO0oo;
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public final List HISPj7KHQ7(Class cls) {
        ArrayList arrayList;
        List list = METHOD_CACHE.get(cls);
        if (list != null) {
            return list;
        }
        if (this.ignoreGeneratedIndex) {
            C9212OooO0oo DxDJysLV5r = DxDJysLV5r();
            DxDJysLV5r.BsUTWEAMAI = cls;
            DxDJysLV5r.R7N8DF4OVS = false;
            while (DxDJysLV5r.BsUTWEAMAI != null) {
                Wja3o2vx62(DxDJysLV5r);
                DxDJysLV5r.Wja3o2vx62();
            }
            arrayList = eyd3OXAZgV(DxDJysLV5r);
        } else {
            C9212OooO0oo DxDJysLV5r2 = DxDJysLV5r();
            DxDJysLV5r2.BsUTWEAMAI = cls;
            DxDJysLV5r2.R7N8DF4OVS = false;
            while (DxDJysLV5r2.BsUTWEAMAI != null) {
                List<Object> list2 = this.subscriberInfoIndexes;
                if (list2 != null) {
                    Iterator<Object> it2 = list2.iterator();
                    if (it2.hasNext()) {
                        C2371HISPj7KHQ7.OooOo00(it2.next());
                        throw null;
                    }
                }
                Wja3o2vx62(DxDJysLV5r2);
                DxDJysLV5r2.Wja3o2vx62();
            }
            arrayList = eyd3OXAZgV(DxDJysLV5r2);
        }
        if (!arrayList.isEmpty()) {
            METHOD_CACHE.put(cls, arrayList);
            return arrayList;
        }
        throw new EventBusException(C0810OooO0o.OooO00o(cls, "Subscriber ", " and its super classes have no public methods with the @Subscribe annotation"));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:3|4|5) */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00f4, code lost:
        r15 = "Could not inspect methods of ".concat(r15.BsUTWEAMAI.getName());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0102, code lost:
        if (r14.ignoreGeneratedIndex != false) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0104, code lost:
        r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r15, ". Please consider using EventBus annotation processor to avoid reflection.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010b, code lost:
        r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r15, ". Please make this class visible to EventBus annotation processor to avoid reflection.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0116, code lost:
        throw new org.greenrobot.eventbus.EventBusException(r15, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
        r1 = r15.BsUTWEAMAI.getMethods();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r15.R7N8DF4OVS = true;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0008 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.oOOO0OO.C9212OooO0oo r15) {
        /*
            r14 = this;
            r0 = 1
            java.lang.Class r1 = r15.BsUTWEAMAI     // Catch:{ all -> 0x0008 }
            java.lang.reflect.Method[] r1 = r1.getDeclaredMethods()     // Catch:{ all -> 0x0008 }
            goto L_0x0010
        L_0x0008:
            java.lang.Class r1 = r15.BsUTWEAMAI     // Catch:{ LinkageError -> 0x00f3 }
            java.lang.reflect.Method[] r1 = r1.getMethods()     // Catch:{ LinkageError -> 0x00f3 }
            r15.R7N8DF4OVS = r0
        L_0x0010:
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L_0x0013:
            if (r4 >= r2) goto L_0x00f2
            r6 = r1[r4]
            int r5 = r6.getModifiers()
            r7 = r5 & 1
            java.lang.String r8 = "."
            java.lang.Class<oOOO0O0O.oOOO0OO.OooO0o0> r9 = oOOO0O0O.oOOO0OO.C9210OooO0o0.class
            if (r7 == 0) goto L_0x00b9
            r5 = r5 & 5192(0x1448, float:7.276E-42)
            if (r5 != 0) goto L_0x00b9
            java.lang.Class[] r5 = r6.getParameterTypes()
            int r7 = r5.length
            if (r7 != r0) goto L_0x007a
            java.lang.annotation.Annotation r7 = r6.getAnnotation(r9)
            oOOO0O0O.oOOO0OO.OooO0o0 r7 = (oOOO0O0O.oOOO0OO.C9210OooO0o0) r7
            if (r7 == 0) goto L_0x00ee
            r8 = r5[r3]
            java.util.HashMap r5 = r15.Wja3o2vx62
            java.lang.Object r9 = r5.put(r8, r6)
            if (r9 != 0) goto L_0x0042
            r5 = r0
            goto L_0x005c
        L_0x0042:
            boolean r10 = r9 instanceof java.lang.reflect.Method
            if (r10 == 0) goto L_0x0058
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9
            boolean r9 = r15.HISPj7KHQ7(r8, r9)
            if (r9 == 0) goto L_0x0052
            r5.put(r8, r15)
            goto L_0x0058
        L_0x0052:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>()
            throw r15
        L_0x0058:
            boolean r5 = r15.HISPj7KHQ7(r8, r6)
        L_0x005c:
            if (r5 == 0) goto L_0x00ee
            org.greenrobot.eventbus.ThreadMode r9 = r7.threadMode()
            java.util.ArrayList r11 = r15.HISPj7KHQ7
            oOOO0O0O.oOOO0OO.OooO0oO r12 = new oOOO0O0O.oOOO0OO.OooO0oO
            int r10 = r7.priority()
            boolean r13 = r7.sticky()
            r5 = r12
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            r11.add(r12)
            goto L_0x00ee
        L_0x007a:
            boolean r7 = r14.strictMethodVerification
            if (r7 == 0) goto L_0x00ee
            boolean r7 = r6.isAnnotationPresent(r9)
            if (r7 != 0) goto L_0x0085
            goto L_0x00ee
        L_0x0085:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.Class r0 = r6.getDeclaringClass()
            java.lang.String r0 = r0.getName()
            r15.append(r0)
            r15.append(r8)
            java.lang.String r0 = r6.getName()
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            org.greenrobot.eventbus.EventBusException r0 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r1 = "@Subscribe method "
            java.lang.String r2 = "must have exactly 1 parameter but has "
            java.lang.StringBuilder r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r1, r15, r2)
            int r1 = r5.length
            r15.append(r1)
            java.lang.String r15 = r15.toString()
            r0.<init>((java.lang.String) r15)
            throw r0
        L_0x00b9:
            boolean r5 = r14.strictMethodVerification
            if (r5 == 0) goto L_0x00ee
            boolean r5 = r6.isAnnotationPresent(r9)
            if (r5 != 0) goto L_0x00c4
            goto L_0x00ee
        L_0x00c4:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.Class r0 = r6.getDeclaringClass()
            java.lang.String r0 = r0.getName()
            r15.append(r0)
            r15.append(r8)
            java.lang.String r0 = r6.getName()
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            org.greenrobot.eventbus.EventBusException r0 = new org.greenrobot.eventbus.EventBusException
            java.lang.String r1 = " is a illegal @Subscribe method: must be public, non-static, and non-abstract"
            java.lang.String r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r15, r1)
            r0.<init>((java.lang.String) r15)
            throw r0
        L_0x00ee:
            int r4 = r4 + 1
            goto L_0x0013
        L_0x00f2:
            return
        L_0x00f3:
            r0 = move-exception
            java.lang.Class r15 = r15.BsUTWEAMAI
            java.lang.String r15 = r15.getName()
            java.lang.String r1 = "Could not inspect methods of "
            java.lang.String r15 = r1.concat(r15)
            boolean r1 = r14.ignoreGeneratedIndex
            if (r1 == 0) goto L_0x010b
            java.lang.String r1 = ". Please consider using EventBus annotation processor to avoid reflection."
            java.lang.String r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r15, r1)
            goto L_0x0111
        L_0x010b:
            java.lang.String r1 = ". Please make this class visible to EventBus annotation processor to avoid reflection."
            java.lang.String r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r15, r1)
        L_0x0111:
            org.greenrobot.eventbus.EventBusException r1 = new org.greenrobot.eventbus.EventBusException
            r1.<init>(r15, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOO0OO.OooO.Wja3o2vx62(oOOO0O0O.oOOO0OO.OooO0oo):void");
    }
}
