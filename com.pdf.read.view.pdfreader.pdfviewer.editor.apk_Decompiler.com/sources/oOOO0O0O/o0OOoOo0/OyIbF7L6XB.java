package oOOO0O0O.o0OOOoo0;

import android.content.Context;
import java.util.Map;

public final class OyIbF7L6XB {
    private final Context applicationContext;
    private Map<String, String> backendProviders = null;

    public OyIbF7L6XB(Context context) {
        this.applicationContext = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.datatransport.cct.CctBackendFactory HISPj7KHQ7(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r0 = "."
            java.lang.String r1 = "Could not instantiate "
            java.util.Map<java.lang.String, java.lang.String> r2 = r13.backendProviders
            r3 = 0
            java.lang.String r4 = "BackendRegistry"
            if (r2 != 0) goto L_0x0096
            android.content.Context r2 = r13.applicationContext
            android.content.pm.PackageManager r5 = r2.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0032 }
            if (r5 != 0) goto L_0x001a
            java.lang.String r2 = "Context has no PackageManager."
            android.util.Log.w(r4, r2)     // Catch:{ NameNotFoundException -> 0x0032 }
        L_0x0018:
            r2 = r3
            goto L_0x0038
        L_0x001a:
            android.content.ComponentName r6 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x0032 }
            java.lang.Class<com.google.android.datatransport.runtime.backends.TransportBackendDiscovery> r7 = com.google.android.datatransport.runtime.backends.TransportBackendDiscovery.class
            r6.<init>(r2, r7)     // Catch:{ NameNotFoundException -> 0x0032 }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ServiceInfo r2 = r5.getServiceInfo(r6, r2)     // Catch:{ NameNotFoundException -> 0x0032 }
            if (r2 != 0) goto L_0x002f
            java.lang.String r2 = "TransportBackendDiscovery has no service info."
            android.util.Log.w(r4, r2)     // Catch:{ NameNotFoundException -> 0x0032 }
            goto L_0x0018
        L_0x002f:
            android.os.Bundle r2 = r2.metaData     // Catch:{ NameNotFoundException -> 0x0032 }
            goto L_0x0038
        L_0x0032:
            java.lang.String r2 = "Application info not found."
            android.util.Log.w(r4, r2)
            goto L_0x0018
        L_0x0038:
            if (r2 != 0) goto L_0x0044
            java.lang.String r2 = "Could not retrieve metadata, returning empty list of transport backends."
            android.util.Log.w(r4, r2)
            java.util.Map r2 = java.util.Collections.emptyMap()
            goto L_0x0094
        L_0x0044:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Set r6 = r2.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0051:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0093
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r2.get(r7)
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto L_0x0051
            java.lang.String r9 = "backend:"
            boolean r9 = r7.startsWith(r9)
            if (r9 == 0) goto L_0x0051
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = ","
            r10 = -1
            java.lang.String[] r8 = r8.split(r9, r10)
            int r9 = r8.length
            r10 = 0
        L_0x0078:
            if (r10 >= r9) goto L_0x0051
            r11 = r8[r10]
            java.lang.String r11 = r11.trim()
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L_0x0087
            goto L_0x0090
        L_0x0087:
            r12 = 8
            java.lang.String r12 = r7.substring(r12)
            r5.put(r11, r12)
        L_0x0090:
            int r10 = r10 + 1
            goto L_0x0078
        L_0x0093:
            r2 = r5
        L_0x0094:
            r13.backendProviders = r2
        L_0x0096:
            java.util.Map<java.lang.String, java.lang.String> r2 = r13.backendProviders
            java.lang.Object r14 = r2.get(r14)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L_0x00a1
            return r3
        L_0x00a1:
            java.lang.Class r2 = java.lang.Class.forName(r14)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, InstantiationException -> 0x00ba, NoSuchMethodException -> 0x00b8, InvocationTargetException -> 0x00b6 }
            java.lang.Class<com.google.android.datatransport.cct.CctBackendFactory> r5 = com.google.android.datatransport.cct.CctBackendFactory.class
            java.lang.Class r2 = r2.asSubclass(r5)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, InstantiationException -> 0x00ba, NoSuchMethodException -> 0x00b8, InvocationTargetException -> 0x00b6 }
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, InstantiationException -> 0x00ba, NoSuchMethodException -> 0x00b8, InvocationTargetException -> 0x00b6 }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, InstantiationException -> 0x00ba, NoSuchMethodException -> 0x00b8, InvocationTargetException -> 0x00b6 }
            com.google.android.datatransport.cct.CctBackendFactory r2 = (com.google.android.datatransport.cct.CctBackendFactory) r2     // Catch:{ ClassNotFoundException -> 0x00be, IllegalAccessException -> 0x00bc, InstantiationException -> 0x00ba, NoSuchMethodException -> 0x00b8, InvocationTargetException -> 0x00b6 }
            return r2
        L_0x00b6:
            r0 = move-exception
            goto L_0x00c0
        L_0x00b8:
            r0 = move-exception
            goto L_0x00c8
        L_0x00ba:
            r2 = move-exception
            goto L_0x00d0
        L_0x00bc:
            r2 = move-exception
            goto L_0x00e3
        L_0x00be:
            r0 = move-exception
            goto L_0x00f6
        L_0x00c0:
            java.lang.String r14 = r1.concat(r14)
            android.util.Log.w(r4, r14, r0)
            goto L_0x010c
        L_0x00c8:
            java.lang.String r14 = r1.concat(r14)
            android.util.Log.w(r4, r14, r0)
            goto L_0x010c
        L_0x00d0:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r14)
            r5.append(r0)
            java.lang.String r14 = r5.toString()
            android.util.Log.w(r4, r14, r2)
            goto L_0x010c
        L_0x00e3:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r1)
            r5.append(r14)
            r5.append(r0)
            java.lang.String r14 = r5.toString()
            android.util.Log.w(r4, r14, r2)
            goto L_0x010c
        L_0x00f6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Class "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r14 = " is not found."
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            android.util.Log.w(r4, r14, r0)
        L_0x010c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOOoo0.OyIbF7L6XB.HISPj7KHQ7(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }
}
