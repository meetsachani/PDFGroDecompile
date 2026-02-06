package oOOO0O0O.oO00ooOo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0O000.C7677OooOo0o;
import oOOO0O0O.oOo0000O.C9686o000OooO;

public final class o00Oo0 {
    private static final Iterable<Class<?>> HARDCODED_CLASSES;
    private static o00Oo0 instance;
    private static final Logger logger = Logger.getLogger(o00Oo0.class.getName());
    private final LinkedHashSet<o00O0O> allProviders = new LinkedHashSet<>();
    private final LinkedHashMap<String, o00O0O> effectiveProviders = new LinkedHashMap<>();

    static {
        ArrayList arrayList = new ArrayList();
        Class<C9686o000OooO> cls = C9686o000OooO.class;
        try {
            boolean z = C9686o000OooO.HISPj7KHQ7;
            arrayList.add(cls);
        } catch (ClassNotFoundException e) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", e);
        }
        Class<C7677OooOo0o> cls2 = C7677OooOo0o.class;
        try {
            int i = C7677OooOo0o.HISPj7KHQ7;
            arrayList.add(cls2);
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", e2);
        }
        HARDCODED_CLASSES = Collections.unmodifiableList(arrayList);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005e, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006a, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized oOOO0O0O.oO00ooOo.o00Oo0 HISPj7KHQ7() {
        /*
            java.lang.Class<oOOO0O0O.oO00ooOo.o00Oo0> r0 = oOOO0O0O.oO00ooOo.o00Oo0.class
            monitor-enter(r0)
            oOOO0O0O.oO00ooOo.o00Oo0 r1 = instance     // Catch:{ all -> 0x005e }
            if (r1 != 0) goto L_0x0065
            java.lang.Class<oOOO0O0O.oO00ooOo.o00O0O> r1 = oOOO0O0O.oO00ooOo.o00O0O.class
            java.lang.Iterable<java.lang.Class<?>> r2 = HARDCODED_CLASSES     // Catch:{ all -> 0x005e }
            java.lang.Class<oOOO0O0O.oO00ooOo.o00O0O> r3 = oOOO0O0O.oO00ooOo.o00O0O.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ all -> 0x005e }
            oOOO0O0O.oO00ooOo.Oooo0o r4 = new oOOO0O0O.oO00ooOo.Oooo0o     // Catch:{ all -> 0x005e }
            r5 = 2
            r4.<init>((int) r5)     // Catch:{ all -> 0x005e }
            java.util.List r1 = oOOO0O0O.oO00ooOo.Oooo000.HISPj7KHQ7(r1, r2, r3, r4)     // Catch:{ all -> 0x005e }
            oOOO0O0O.oO00ooOo.o00Oo0 r2 = new oOOO0O0O.oO00ooOo.o00Oo0     // Catch:{ all -> 0x005e }
            r2.<init>()     // Catch:{ all -> 0x005e }
            instance = r2     // Catch:{ all -> 0x005e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x005e }
        L_0x0026:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x005e }
            if (r2 == 0) goto L_0x0060
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x005e }
            oOOO0O0O.oO00ooOo.o00O0O r2 = (oOOO0O0O.oO00ooOo.o00O0O) r2     // Catch:{ all -> 0x005e }
            java.util.logging.Logger r3 = logger     // Catch:{ all -> 0x005e }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x005e }
            r4.<init>()     // Catch:{ all -> 0x005e }
            java.lang.String r5 = "Service loader found "
            r4.append(r5)     // Catch:{ all -> 0x005e }
            r4.append(r2)     // Catch:{ all -> 0x005e }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x005e }
            r3.fine(r4)     // Catch:{ all -> 0x005e }
            oOOO0O0O.oO00ooOo.o00Oo0 r3 = instance     // Catch:{ all -> 0x005e }
            monitor-enter(r3)     // Catch:{ all -> 0x005e }
            boolean r4 = r2.DxDJysLV5r()     // Catch:{ all -> 0x005b }
            java.lang.String r5 = "isAvailable() returned false"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo0oO(r4, r5)     // Catch:{ all -> 0x005b }
            java.util.LinkedHashSet<oOOO0O0O.oO00ooOo.o00O0O> r4 = r3.allProviders     // Catch:{ all -> 0x005b }
            r4.add(r2)     // Catch:{ all -> 0x005b }
            monitor-exit(r3)     // Catch:{ all -> 0x005e }
            goto L_0x0026
        L_0x005b:
            r1 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x005e }
            throw r1     // Catch:{ all -> 0x005e }
        L_0x005e:
            r1 = move-exception
            goto L_0x0069
        L_0x0060:
            oOOO0O0O.oO00ooOo.o00Oo0 r1 = instance     // Catch:{ all -> 0x005e }
            r1.eyd3OXAZgV()     // Catch:{ all -> 0x005e }
        L_0x0065:
            oOOO0O0O.oO00ooOo.o00Oo0 r1 = instance     // Catch:{ all -> 0x005e }
            monitor-exit(r0)
            return r1
        L_0x0069:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOo.o00Oo0.HISPj7KHQ7():oOOO0O0O.oO00ooOo.o00Oo0");
    }

    public final synchronized o00O0O Wja3o2vx62(String str) {
        LinkedHashMap<String, o00O0O> linkedHashMap;
        linkedHashMap = this.effectiveProviders;
        C5505OooOOO0.OoooO0O(str, "policy");
        return linkedHashMap.get(str);
    }

    public final synchronized void eyd3OXAZgV() {
        try {
            this.effectiveProviders.clear();
            Iterator<o00O0O> it2 = this.allProviders.iterator();
            while (it2.hasNext()) {
                o00O0O next = it2.next();
                String Wja3o2vx62 = next.Wja3o2vx62();
                o00O0O o00o0o = this.effectiveProviders.get(Wja3o2vx62);
                if (o00o0o != null) {
                    if (o00o0o.eyd3OXAZgV() < next.eyd3OXAZgV()) {
                    }
                }
                this.effectiveProviders.put(Wja3o2vx62, next);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
