package oOOO0O0O.oOOOOo00;

import com.ironsource.d9;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.oOOOOo0.C9262Wja3o2vx62;
import oOOO0O0O.oOOOOo0O.HISPj7KHQ7;
import oOOO0O0O.oOOOOo0O.eyd3OXAZgV;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;

public abstract class Wja3o2vx62 {
    private static final String[] API_COMPATIBILITY_LIST = {"1.6", "1.7"};
    public static final boolean DxDJysLV5r;
    public static volatile int HISPj7KHQ7;
    private static String STATIC_LOGGER_BINDER_PATH = "org/slf4j/impl/StaticLoggerBinder.class";
    public static final C4023Wja3o2vx62 Wja3o2vx62;
    public static final oOOO0O0O.oOO0OO0O.Wja3o2vx62 eyd3OXAZgV = new oOOO0O0O.oOO0OO0O.Wja3o2vx62(4);

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    static {
        String str;
        ? obj = new Object();
        obj.o0000OO0 = false;
        obj.o0000OO = new HashMap();
        obj.o0000OOO = new LinkedBlockingQueue();
        Wja3o2vx62 = obj;
        try {
            str = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            str = null;
        }
        DxDJysLV5r = str == null ? false : str.equalsIgnoreCase("true");
    }

    public static boolean BsUTWEAMAI() {
        String str;
        try {
            str = System.getProperty("java.vendor.url");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        return str.toLowerCase().contains("android");
    }

    public static HISPj7KHQ7 DxDJysLV5r(String str) {
        return eyd3OXAZgV().BsUTWEAMAI(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006a, code lost:
        if (r3.contains("org.slf4j.impl.StaticLoggerBinder") != false) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7() {
        /*
            java.lang.String r0 = "Failed to instantiate SLF4J LoggerFactory"
            r1 = 2
            boolean r2 = BsUTWEAMAI()     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
            if (r2 != 0) goto L_0x001a
            java.util.LinkedHashSet r2 = Wja3o2vx62()     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
            SJowARcXwM(r2)     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
            goto L_0x001b
        L_0x0011:
            r0 = move-exception
            goto L_0x0086
        L_0x0014:
            r2 = move-exception
            goto L_0x0028
        L_0x0016:
            r0 = move-exception
            goto L_0x0035
        L_0x0018:
            r2 = move-exception
            goto L_0x0055
        L_0x001a:
            r2 = 0
        L_0x001b:
            org.slf4j.impl.StaticLoggerBinder.getSingleton()     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
            r3 = 3
            HISPj7KHQ7 = r3     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
            cWbN6pumKk(r2)     // Catch:{ NoClassDefFoundError -> 0x0018, NoSuchMethodError -> 0x0016, Exception -> 0x0014 }
        L_0x0024:
            R7N8DF4OVS()
            goto L_0x007f
        L_0x0028:
            HISPj7KHQ7 = r1     // Catch:{ all -> 0x0011 }
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.eyd3OXAZgV(r0, r2)     // Catch:{ all -> 0x0011 }
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "Unexpected initialization failure"
            r0.<init>(r1, r2)     // Catch:{ all -> 0x0011 }
            throw r0     // Catch:{ all -> 0x0011 }
        L_0x0035:
            java.lang.String r2 = r0.getMessage()     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x0054
            java.lang.String r3 = "org.slf4j.impl.StaticLoggerBinder.getSingleton()"
            boolean r2 = r2.contains(r3)     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x0054
            HISPj7KHQ7 = r1     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "slf4j-api 1.6.x (or later) is incompatible with this binding."
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "Your binding is version 1.5.5 or earlier."
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "Upgrade your binding to version 1.6.x."
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r1)     // Catch:{ all -> 0x0011 }
        L_0x0054:
            throw r0     // Catch:{ all -> 0x0011 }
        L_0x0055:
            java.lang.String r3 = r2.getMessage()     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0080
            java.lang.String r4 = "org/slf4j/impl/StaticLoggerBinder"
            boolean r4 = r3.contains(r4)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0064
            goto L_0x006c
        L_0x0064:
            java.lang.String r4 = "org.slf4j.impl.StaticLoggerBinder"
            boolean r3 = r3.contains(r4)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0080
        L_0x006c:
            r0 = 4
            HISPj7KHQ7 = r0     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = "Failed to load class \"org.slf4j.impl.StaticLoggerBinder\"."
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = "Defaulting to no-operation (NOP) logger implementation"
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = "See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details."
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.Wja3o2vx62(r0)     // Catch:{ all -> 0x0011 }
            goto L_0x0024
        L_0x007f:
            return
        L_0x0080:
            HISPj7KHQ7 = r1     // Catch:{ all -> 0x0011 }
            oOOO0O0O.oOOOOo0O.eyd3OXAZgV.eyd3OXAZgV(r0, r2)     // Catch:{ all -> 0x0011 }
            throw r2     // Catch:{ all -> 0x0011 }
        L_0x0086:
            R7N8DF4OVS()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOo00.Wja3o2vx62.HISPj7KHQ7():void");
    }

    public static final void OyIbF7L6XB() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (String startsWith : API_COMPATIBILITY_LIST) {
                if (str.startsWith(startsWith)) {
                    z = true;
                }
            }
            if (!z) {
                eyd3OXAZgV.Wja3o2vx62("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(API_COMPATIBILITY_LIST).toString());
                eyd3OXAZgV.Wja3o2vx62("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            eyd3OXAZgV.eyd3OXAZgV("Unexpected problem occured during version sanity check", th);
        }
    }

    public static void R7N8DF4OVS() {
        C4023Wja3o2vx62 wja3o2vx62 = Wja3o2vx62;
        synchronized (wja3o2vx62) {
            try {
                wja3o2vx62.o0000OO0 = true;
                Iterator it2 = new ArrayList(((HashMap) wja3o2vx62.o0000OO).values()).iterator();
                while (it2.hasNext()) {
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                    hISPj7KHQ7.R7N8DF4OVS(DxDJysLV5r(hISPj7KHQ7.getName()));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) Wja3o2vx62.o0000OOO;
        int size = linkedBlockingQueue.size();
        ArrayList arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C9262Wja3o2vx62 wja3o2vx622 = (C9262Wja3o2vx62) it3.next();
                if (wja3o2vx622 != null) {
                    HISPj7KHQ7 hISPj7KHQ72 = wja3o2vx622.Wja3o2vx62;
                    String name = hISPj7KHQ72.getName();
                    if (hISPj7KHQ72.DxDJysLV5r()) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    } else if (!hISPj7KHQ72.eyd3OXAZgV()) {
                        if (hISPj7KHQ72.Wja3o2vx62()) {
                            hISPj7KHQ72.BsUTWEAMAI(wja3o2vx622);
                        } else {
                            eyd3OXAZgV.Wja3o2vx62(name);
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (wja3o2vx622.Wja3o2vx62.Wja3o2vx62()) {
                        eyd3OXAZgV.Wja3o2vx62("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        eyd3OXAZgV.Wja3o2vx62("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        eyd3OXAZgV.Wja3o2vx62("See also http://www.slf4j.org/codes.html#replay");
                    } else if (!wja3o2vx622.Wja3o2vx62.eyd3OXAZgV()) {
                        eyd3OXAZgV.Wja3o2vx62("The following set of substitute loggers may have been accessed");
                        eyd3OXAZgV.Wja3o2vx62("during the initialization phase. Logging calls during this");
                        eyd3OXAZgV.Wja3o2vx62("phase were not honored. However, subsequent logging calls to these");
                        eyd3OXAZgV.Wja3o2vx62("loggers will work as normally expected.");
                        eyd3OXAZgV.Wja3o2vx62("See also http://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        C4023Wja3o2vx62 wja3o2vx623 = Wja3o2vx62;
        ((HashMap) wja3o2vx623.o0000OO).clear();
        ((LinkedBlockingQueue) wja3o2vx623.o0000OOO).clear();
    }

    public static void SJowARcXwM(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() > 1) {
            eyd3OXAZgV.Wja3o2vx62("Class path contains multiple SLF4J bindings.");
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                eyd3OXAZgV.Wja3o2vx62("Found binding in [" + ((URL) it2.next()) + d9.i.e);
            }
            eyd3OXAZgV.Wja3o2vx62("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static LinkedHashSet Wja3o2vx62() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = Wja3o2vx62.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(STATIC_LOGGER_BINDER_PATH) : classLoader.getResources(STATIC_LOGGER_BINDER_PATH);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e) {
            eyd3OXAZgV.eyd3OXAZgV("Error getting resources from path", e);
        }
        return linkedHashSet;
    }

    public static void cWbN6pumKk(LinkedHashSet linkedHashSet) {
        if (linkedHashSet != null && linkedHashSet.size() > 1) {
            eyd3OXAZgV.Wja3o2vx62("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + d9.i.e);
        }
    }

    public static ILoggerFactory eyd3OXAZgV() {
        if (HISPj7KHQ7 == 0) {
            synchronized (Wja3o2vx62.class) {
                try {
                    if (HISPj7KHQ7 == 0) {
                        HISPj7KHQ7 = 1;
                        HISPj7KHQ7();
                        if (HISPj7KHQ7 == 3) {
                            OyIbF7L6XB();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = HISPj7KHQ7;
        if (i == 1) {
            return Wja3o2vx62;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        } else if (i == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        } else {
            if (i == 4) {
                return eyd3OXAZgV;
            }
            throw new IllegalStateException("Unreachable code");
        }
    }
}
