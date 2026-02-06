package com.applovin.impl.mediation;

import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import com.artifex.mupdf.fitz.Document;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class g {
    private final Map a = Collections.synchronizedMap(new HashMap(16));

    /* renamed from: b  reason: collision with root package name */
    private final k f3401b;
    private final o c;
    private final Object d = new Object();
    private final Map e = new HashMap();
    private final Set f = new HashSet();
    private final Object g = new Object();
    private final Set h = new HashSet();

    public static class a {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final String f3402b;
        private final MaxAdFormat c;
        private final JSONObject d;

        public a(String str, String str2, q2 q2Var, k kVar) {
            this.a = str;
            this.f3402b = str2;
            JSONObject jSONObject = new JSONObject();
            this.d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (q2Var != null) {
                this.c = q2Var.getFormat();
                JsonUtils.putString(jSONObject, Document.META_FORMAT, q2Var.getFormat().getLabel());
                return;
            }
            this.c = null;
        }

        public JSONObject a() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.a.equals(aVar.a) || !this.f3402b.equals(aVar.f3402b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.c;
            MaxAdFormat maxAdFormat2 = aVar.c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f3402b);
            MaxAdFormat maxAdFormat = this.c;
            return HISPj7KHQ7 + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.a + "', operationTag='" + this.f3402b + "', format=" + this.c + '}';
        }
    }

    public g(k kVar) {
        if (kVar != null) {
            this.f3401b = kVar;
            this.c = kVar.O();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    public Collection a() {
        ArrayList arrayList;
        synchronized (this.g) {
            try {
                arrayList = new ArrayList(this.h.size());
                for (a a2 : this.h) {
                    arrayList.add(a2.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public Collection b() {
        Set unmodifiableSet;
        synchronized (this.d) {
            unmodifiableSet = Collections.unmodifiableSet(this.f);
        }
        return unmodifiableSet;
    }

    public Collection c() {
        Set unmodifiableSet;
        synchronized (this.d) {
            try {
                HashSet hashSet = new HashSet(this.e.size());
                for (Class name : this.e.values()) {
                    hashSet.add(name.getName());
                }
                unmodifiableSet = Collections.unmodifiableSet(hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
        return unmodifiableSet;
    }

    public h a(a3 a3Var) {
        return a(a3Var, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f0, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0130, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.applovin.impl.mediation.h a(com.applovin.impl.a3 r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "Not attempting to load "
            java.lang.String r1 = "Failed to load "
            java.lang.String r2 = "Loaded "
            java.lang.String r3 = "Adapter "
            if (r10 == 0) goto L_0x0133
            java.lang.String r4 = r10.c()
            java.lang.String r5 = r10.b()
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            r7 = 0
            if (r6 == 0) goto L_0x003a
            boolean r10 = com.applovin.impl.sdk.o.a()
            if (r10 == 0) goto L_0x0039
            com.applovin.impl.sdk.o r10 = r9.c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "No adapter name provided for "
            r11.<init>(r0)
            r11.append(r5)
            java.lang.String r0 = ", not loading the adapter "
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "MediationAdapterManager"
            r10.b(r0, r11)
        L_0x0039:
            return r7
        L_0x003a:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L_0x0061
            boolean r10 = com.applovin.impl.sdk.o.a()
            if (r10 == 0) goto L_0x0060
            com.applovin.impl.sdk.o r10 = r9.c
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to find default className for '"
            r11.<init>(r0)
            r11.append(r4)
            java.lang.String r0 = "'"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "MediationAdapterManager"
            r10.b(r0, r11)
        L_0x0060:
            return r7
        L_0x0061:
            if (r11 == 0) goto L_0x006e
            java.util.Map r6 = r9.a
            java.lang.Object r6 = r6.get(r5)
            com.applovin.impl.mediation.h r6 = (com.applovin.impl.mediation.h) r6
            if (r6 == 0) goto L_0x006e
            return r6
        L_0x006e:
            java.lang.Object r6 = r9.d
            monitor-enter(r6)
            java.util.Set r8 = r9.f     // Catch:{ all -> 0x008a }
            boolean r8 = r8.contains(r5)     // Catch:{ all -> 0x008a }
            if (r8 != 0) goto L_0x0111
            java.util.Map r0 = r9.e     // Catch:{ all -> 0x008a }
            boolean r0 = r0.containsKey(r5)     // Catch:{ all -> 0x008a }
            if (r0 == 0) goto L_0x008d
            java.util.Map r0 = r9.e     // Catch:{ all -> 0x008a }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x008a }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x008a }
            goto L_0x00c0
        L_0x008a:
            r10 = move-exception
            goto L_0x0131
        L_0x008d:
            java.lang.Class r0 = r9.a((java.lang.String) r5)     // Catch:{ all -> 0x008a }
            if (r0 != 0) goto L_0x00c0
            boolean r10 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x008a }
            if (r10 == 0) goto L_0x00b9
            com.applovin.impl.sdk.o r10 = r9.c     // Catch:{ all -> 0x008a }
            java.lang.String r11 = "MediationAdapterManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r0.<init>(r3)     // Catch:{ all -> 0x008a }
            r0.append(r4)     // Catch:{ all -> 0x008a }
            java.lang.String r1 = " could not be loaded, class "
            r0.append(r1)     // Catch:{ all -> 0x008a }
            r0.append(r5)     // Catch:{ all -> 0x008a }
            java.lang.String r1 = " not found"
            r0.append(r1)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008a }
            r10.k(r11, r0)     // Catch:{ all -> 0x008a }
        L_0x00b9:
            java.util.Set r10 = r9.f     // Catch:{ all -> 0x008a }
            r10.add(r5)     // Catch:{ all -> 0x008a }
            monitor-exit(r6)     // Catch:{ all -> 0x008a }
            return r7
        L_0x00c0:
            com.applovin.impl.mediation.h r3 = r9.a((com.applovin.impl.a3) r10, (java.lang.Class) r0, (boolean) r11)     // Catch:{ all -> 0x008a }
            if (r3 == 0) goto L_0x00f1
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x008a }
            if (r1 == 0) goto L_0x00df
            com.applovin.impl.sdk.o r1 = r9.c     // Catch:{ all -> 0x008a }
            java.lang.String r7 = "MediationAdapterManager"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r8.<init>(r2)     // Catch:{ all -> 0x008a }
            r8.append(r4)     // Catch:{ all -> 0x008a }
            java.lang.String r2 = r8.toString()     // Catch:{ all -> 0x008a }
            r1.a((java.lang.String) r7, (java.lang.String) r2)     // Catch:{ all -> 0x008a }
        L_0x00df:
            java.util.Map r1 = r9.e     // Catch:{ all -> 0x008a }
            r1.put(r5, r0)     // Catch:{ all -> 0x008a }
            if (r11 == 0) goto L_0x00ef
            java.util.Map r11 = r9.a     // Catch:{ all -> 0x008a }
            java.lang.String r10 = r10.b()     // Catch:{ all -> 0x008a }
            r11.put(r10, r3)     // Catch:{ all -> 0x008a }
        L_0x00ef:
            monitor-exit(r6)     // Catch:{ all -> 0x008a }
            return r3
        L_0x00f1:
            boolean r10 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x008a }
            if (r10 == 0) goto L_0x010a
            com.applovin.impl.sdk.o r10 = r9.c     // Catch:{ all -> 0x008a }
            java.lang.String r11 = "MediationAdapterManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r0.<init>(r1)     // Catch:{ all -> 0x008a }
            r0.append(r4)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008a }
            r10.b(r11, r0)     // Catch:{ all -> 0x008a }
        L_0x010a:
            java.util.Set r10 = r9.f     // Catch:{ all -> 0x008a }
            r10.add(r5)     // Catch:{ all -> 0x008a }
            monitor-exit(r6)     // Catch:{ all -> 0x008a }
            return r7
        L_0x0111:
            boolean r10 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x008a }
            if (r10 == 0) goto L_0x012f
            com.applovin.impl.sdk.o r10 = r9.c     // Catch:{ all -> 0x008a }
            java.lang.String r11 = "MediationAdapterManager"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x008a }
            r1.<init>(r0)     // Catch:{ all -> 0x008a }
            r1.append(r4)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = " due to prior errors"
            r1.append(r0)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x008a }
            r10.a((java.lang.String) r11, (java.lang.String) r0)     // Catch:{ all -> 0x008a }
        L_0x012f:
            monitor-exit(r6)     // Catch:{ all -> 0x008a }
            return r7
        L_0x0131:
            monitor-exit(r6)     // Catch:{ all -> 0x008a }
            throw r10
        L_0x0133:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "No adapter spec specified"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.g.a(com.applovin.impl.a3, boolean):com.applovin.impl.mediation.h");
    }

    public void a(String str, String str2, q2 q2Var) {
        synchronized (this.g) {
            try {
                this.f3401b.O();
                if (o.a()) {
                    o O = this.f3401b.O();
                    O.b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
                }
                this.h.add(new a(str, str2, q2Var, this.f3401b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private h a(a3 a3Var, Class cls, boolean z) {
        try {
            return new h(a3Var, (MediationAdapterBase) cls.getConstructor(new Class[]{AppLovinSdk.class}).newInstance(new Object[]{this.f3401b.y0()}), z, this.f3401b);
        } catch (Throwable th) {
            o.c("MediationAdapterManager", "Failed to load adapter: " + a3Var, th);
            return null;
        }
    }

    private Class a(String str) {
        Class<MaxAdapter> cls = MaxAdapter.class;
        try {
            Class<?> cls2 = Class.forName(str);
            if (cls.isAssignableFrom(cls2)) {
                return cls2.asSubclass(cls);
            }
            o.h("MediationAdapterManager", str + " error: not an instance of '" + cls.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
