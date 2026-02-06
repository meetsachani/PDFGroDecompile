package com.inmobi.media;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

public final class B5 extends Lambda implements Function1 {
    public final /* synthetic */ ArrayList a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B5(C5 c5, ArrayList arrayList) {
        super(1);
        this.a = arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            com.inmobi.media.z6 r5 = (com.inmobi.media.C6101z6) r5
            java.lang.String r0 = "dbData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = com.inmobi.media.K6.a
            java.lang.String r0 = r5.a
            java.lang.String r1 = "fileName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r1 = 0
            java.util.concurrent.CopyOnWriteArrayList r2 = com.inmobi.media.K6.a     // Catch:{ Exception -> 0x002e }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x002e }
        L_0x0017:
            boolean r3 = r2.hasNext()     // Catch:{ Exception -> 0x002e }
            if (r3 == 0) goto L_0x0045
            java.lang.Object r3 = r2.next()     // Catch:{ Exception -> 0x002e }
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch:{ Exception -> 0x002e }
            java.lang.Object r3 = r3.get()     // Catch:{ Exception -> 0x002e }
            com.inmobi.media.Ca r3 = (com.inmobi.media.Ca) r3     // Catch:{ Exception -> 0x002e }
            if (r3 == 0) goto L_0x0030
            java.lang.String r3 = r3.j     // Catch:{ Exception -> 0x002e }
            goto L_0x0031
        L_0x002e:
            r0 = move-exception
            goto L_0x0038
        L_0x0030:
            r3 = r1
        L_0x0031:
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r0)     // Catch:{ Exception -> 0x002e }
            if (r3 == 0) goto L_0x0017
            goto L_0x008a
        L_0x0038:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r0)
        L_0x0045:
            java.lang.String r0 = r5.a
            java.lang.String r2 = "filePath"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L_0x0063
            boolean r0 = r2.isFile()
            if (r0 != 0) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            java.lang.String r0 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0O0(r2)     // Catch:{ Exception -> 0x0063 }
            goto L_0x0064
        L_0x0063:
            r0 = r1
        L_0x0064:
            if (r0 == 0) goto L_0x0083
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "vitals"
            org.json.JSONObject r0 = r1.getJSONObject(r0)
            java.lang.String r2 = "log"
            org.json.JSONArray r1 = r1.getJSONArray(r2)
            com.inmobi.media.D5 r2 = new com.inmobi.media.D5
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            r2.<init>(r0, r1, r5)
            r1 = r2
        L_0x0083:
            if (r1 == 0) goto L_0x008a
            java.util.ArrayList r5 = r4.a
            r5.add(r1)
        L_0x008a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.B5.invoke(java.lang.Object):java.lang.Object");
    }
}
