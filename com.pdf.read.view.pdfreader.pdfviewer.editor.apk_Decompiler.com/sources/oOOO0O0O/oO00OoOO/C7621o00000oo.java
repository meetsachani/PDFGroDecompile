package oOOO0O0O.oO00ooOo;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo0000O.C9644OooooOo;

/* renamed from: oOOO0O0O.oO00ooOo.o00000oo  reason: case insensitive filesystem */
public final class C7621o00000oo {
    private static final String UNKNOWN_SCHEME = "unknown";
    private static C7621o00000oo instance;
    private static final Logger logger = Logger.getLogger(C7621o00000oo.class.getName());
    private final LinkedHashSet<o0000Ooo> allProviders = new LinkedHashSet<>();
    private String defaultScheme = "unknown";
    private ImmutableMap<String, o0000Ooo> effectiveProviders = ImmutableMap.of();
    private final o00000 factory = new Object();

    public static synchronized C7621o00000oo HISPj7KHQ7() {
        C7621o00000oo o00000oo;
        synchronized (C7621o00000oo.class) {
            if (instance == null) {
                Class<o0000Ooo> cls = o0000Ooo.class;
                ArrayList arrayList = new ArrayList();
                Class<C9644OooooOo> cls2 = C9644OooooOo.class;
                try {
                    int i = C9644OooooOo.HISPj7KHQ7;
                    arrayList.add(cls2);
                } catch (ClassNotFoundException e) {
                    logger.log(Level.FINE, "Unable to find DNS NameResolver", e);
                } catch (Throwable th) {
                    throw th;
                }
                List<o0000Ooo> HISPj7KHQ7 = Oooo000.HISPj7KHQ7(cls, Collections.unmodifiableList(arrayList), o0000Ooo.class.getClassLoader(), new C7588Oooo0o(5));
                if (HISPj7KHQ7.isEmpty()) {
                    logger.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                instance = new C7621o00000oo();
                for (o0000Ooo o0000ooo : HISPj7KHQ7) {
                    Logger logger2 = logger;
                    logger2.fine("Service loader found " + o0000ooo);
                    C7621o00000oo o00000oo2 = instance;
                    synchronized (o00000oo2) {
                        C5505OooOOO0.Oooo0oO(o0000ooo.eyd3OXAZgV(), "isAvailable() returned false");
                        o00000oo2.allProviders.add(o0000ooo);
                    }
                }
                instance.DxDJysLV5r();
            }
            o00000oo = instance;
        }
        return o00000oo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0010 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void DxDJysLV5r() {
        /*
            r9 = this;
            monitor-enter(r9)
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0034 }
            r0.<init>()     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = "unknown"
            java.util.LinkedHashSet<oOOO0O0O.oO00ooOo.o0000Ooo> r2 = r9.allProviders     // Catch:{ all -> 0x0034 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0034 }
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x0010:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x0049
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO00ooOo.o0000Ooo r4 = (oOOO0O0O.oO00ooOo.o0000Ooo) r4     // Catch:{ all -> 0x0034 }
            r4.getClass()     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = "dns"
            java.lang.Object r6 = r0.get(r5)     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO00ooOo.o0000Ooo r6 = (oOOO0O0O.oO00ooOo.o0000Ooo) r6     // Catch:{ all -> 0x0034 }
            if (r6 == 0) goto L_0x0036
            int r6 = r6.DxDJysLV5r()     // Catch:{ all -> 0x0034 }
            int r7 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0034 }
            if (r6 >= r7) goto L_0x0039
            goto L_0x0036
        L_0x0034:
            r0 = move-exception
            goto L_0x0053
        L_0x0036:
            r0.put(r5, r4)     // Catch:{ all -> 0x0034 }
        L_0x0039:
            int r5 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0034 }
            if (r3 >= r5) goto L_0x0010
            int r1 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = "dns"
            r8 = r3
            r3 = r1
            r1 = r8
            goto L_0x0010
        L_0x0049:
            com.google.common.collect.ImmutableMap r0 = com.google.common.collect.ImmutableMap.copyOf(r0)     // Catch:{ all -> 0x0034 }
            r9.effectiveProviders = r0     // Catch:{ all -> 0x0034 }
            r9.defaultScheme = r1     // Catch:{ all -> 0x0034 }
            monitor-exit(r9)
            return
        L_0x0053:
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOo.C7621o00000oo.DxDJysLV5r():void");
    }

    public final synchronized String Wja3o2vx62() {
        return this.defaultScheme;
    }

    public final o0000Ooo eyd3OXAZgV(String str) {
        ImmutableMap<String, o0000Ooo> immutableMap;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            immutableMap = this.effectiveProviders;
        }
        return immutableMap.get(str.toLowerCase(Locale.US));
    }
}
