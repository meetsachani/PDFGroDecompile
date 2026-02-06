package oOOO0O0O.oO00ooOo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.oO00ooo0.C7655OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO00ooOo.o00oO0o  reason: case insensitive filesystem */
public final class C7625o00oO0o {
    private static C7625o00oO0o instance;
    private static final Logger logger = Logger.getLogger(C7625o00oO0o.class.getName());
    private final LinkedHashSet<C7626o00ooo> allProviders = new LinkedHashSet<>();
    private List<C7626o00ooo> effectiveProviders = Collections.emptyList();

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0060, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0088, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized oOOO0O0O.oO00ooOo.C7625o00oO0o HISPj7KHQ7() {
        /*
            java.lang.Class<oOOO0O0O.oO00ooOo.o00oO0o> r0 = oOOO0O0O.oO00ooOo.C7625o00oO0o.class
            monitor-enter(r0)
            oOOO0O0O.oO00ooOo.o00oO0o r1 = instance     // Catch:{ all -> 0x0060 }
            if (r1 != 0) goto L_0x0083
            java.lang.Class<oOOO0O0O.oO00ooOo.o00ooo> r1 = oOOO0O0O.oO00ooOo.C7626o00ooo.class
            java.util.List r2 = Wja3o2vx62()     // Catch:{ all -> 0x0060 }
            java.lang.Class<oOOO0O0O.oO00ooOo.o00ooo> r3 = oOOO0O0O.oO00ooOo.C7626o00ooo.class
            java.lang.ClassLoader r3 = r3.getClassLoader()     // Catch:{ all -> 0x0060 }
            oOOO0O0O.oO00ooOo.Oooo0o r4 = new oOOO0O0O.oO00ooOo.Oooo0o     // Catch:{ all -> 0x0060 }
            r5 = 3
            r4.<init>((int) r5)     // Catch:{ all -> 0x0060 }
            java.util.List r1 = oOOO0O0O.oO00ooOo.Oooo000.HISPj7KHQ7(r1, r2, r3, r4)     // Catch:{ all -> 0x0060 }
            oOOO0O0O.oO00ooOo.o00oO0o r2 = new oOOO0O0O.oO00ooOo.o00oO0o     // Catch:{ all -> 0x0060 }
            r2.<init>()     // Catch:{ all -> 0x0060 }
            instance = r2     // Catch:{ all -> 0x0060 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0060 }
        L_0x0028:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0060 }
            if (r2 == 0) goto L_0x0062
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0060 }
            oOOO0O0O.oO00ooOo.o00ooo r2 = (oOOO0O0O.oO00ooOo.C7626o00ooo) r2     // Catch:{ all -> 0x0060 }
            java.util.logging.Logger r3 = logger     // Catch:{ all -> 0x0060 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0060 }
            r4.<init>()     // Catch:{ all -> 0x0060 }
            java.lang.String r5 = "Service loader found "
            r4.append(r5)     // Catch:{ all -> 0x0060 }
            r4.append(r2)     // Catch:{ all -> 0x0060 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0060 }
            r3.fine(r4)     // Catch:{ all -> 0x0060 }
            oOOO0O0O.oO00ooOo.o00oO0o r3 = instance     // Catch:{ all -> 0x0060 }
            monitor-enter(r3)     // Catch:{ all -> 0x0060 }
            boolean r4 = r2.Wja3o2vx62()     // Catch:{ all -> 0x005d }
            java.lang.String r5 = "isAvailable() returned false"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo0oO(r4, r5)     // Catch:{ all -> 0x005d }
            java.util.LinkedHashSet<oOOO0O0O.oO00ooOo.o00ooo> r4 = r3.allProviders     // Catch:{ all -> 0x005d }
            r4.add(r2)     // Catch:{ all -> 0x005d }
            monitor-exit(r3)     // Catch:{ all -> 0x0060 }
            goto L_0x0028
        L_0x005d:
            r1 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0060 }
            throw r1     // Catch:{ all -> 0x0060 }
        L_0x0060:
            r1 = move-exception
            goto L_0x0087
        L_0x0062:
            oOOO0O0O.oO00ooOo.o00oO0o r1 = instance     // Catch:{ all -> 0x0060 }
            monitor-enter(r1)     // Catch:{ all -> 0x0060 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0080 }
            java.util.LinkedHashSet<oOOO0O0O.oO00ooOo.o00ooo> r3 = r1.allProviders     // Catch:{ all -> 0x0080 }
            r2.<init>(r3)     // Catch:{ all -> 0x0080 }
            oOOO0O0O.oO00ooOo.oo000o r3 = new oOOO0O0O.oO00ooOo.oo000o     // Catch:{ all -> 0x0080 }
            r3.<init>()     // Catch:{ all -> 0x0080 }
            java.util.Comparator r3 = java.util.Collections.reverseOrder(r3)     // Catch:{ all -> 0x0080 }
            java.util.Collections.sort(r2, r3)     // Catch:{ all -> 0x0080 }
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)     // Catch:{ all -> 0x0080 }
            r1.effectiveProviders = r2     // Catch:{ all -> 0x0080 }
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            goto L_0x0083
        L_0x0080:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0060 }
            throw r2     // Catch:{ all -> 0x0060 }
        L_0x0083:
            oOOO0O0O.oO00ooOo.o00oO0o r1 = instance     // Catch:{ all -> 0x0060 }
            monitor-exit(r0)
            return r1
        L_0x0087:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOo.C7625o00oO0o.HISPj7KHQ7():oOOO0O0O.oO00ooOo.o00oO0o");
    }

    public static List Wja3o2vx62() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(C7655OyIbF7L6XB.class);
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Unable to find OkHttpChannelProvider", e);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Unable to find NettyChannelProvider", e2);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e3) {
            logger.log(Level.FINE, "Unable to find UdsNettyChannelProvider", e3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final C7626o00ooo eyd3OXAZgV() {
        List<C7626o00ooo> list;
        synchronized (this) {
            list = this.effectiveProviders;
        }
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
