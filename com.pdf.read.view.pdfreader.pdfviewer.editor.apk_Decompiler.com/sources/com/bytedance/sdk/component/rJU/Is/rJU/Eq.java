package com.bytedance.sdk.component.rJU.Is.rJU;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.eV.eV;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class Eq implements vDE {
    private final Context Is;
    /* access modifiers changed from: private */
    public final eV vDE;

    public class Is extends eV {
        private final Map<String, String> EM;
        private final String Eq;
        private final EM vDE;

        private String Eq(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.Eq)) ? str.replace("{UID}", this.Eq).replace("__UID__", this.Eq) : str;
        }

        public boolean Is(String str) {
            if (!TextUtils.isEmpty(str)) {
                return str.startsWith("http://") || str.startsWith("https://");
            }
            return false;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(7:29|(4:31|(2:34|32)|62|35)|36|(4:37|38|39|40)|43|44|(4:(1:51)|(2:56|(1:58)(1:59))(1:55)|60|63)(2:48|49)) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00ee */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x0101 A[Catch:{ all -> 0x0191 }] */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x011f A[Catch:{ all -> 0x0191 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r9 = this;
                com.bytedance.sdk.component.rJU.Is.Da r0 = com.bytedance.sdk.component.rJU.Is.Da.bTR()
                com.bytedance.sdk.component.rJU.Is.eV r1 = r0.YWK()
                if (r1 == 0) goto L_0x0191
                com.bytedance.sdk.component.rJU.Is.Da r0 = com.bytedance.sdk.component.rJU.Is.Da.bTR()
                android.content.Context r0 = r0.rJU()
                if (r0 != 0) goto L_0x0016
                goto L_0x0191
            L_0x0016:
                boolean r0 = r1.Eq()
                if (r0 != 0) goto L_0x001d
                return
            L_0x001d:
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE
                java.lang.String r0 = r0.vDE()
                boolean r0 = r9.Is(r0)
                if (r0 != 0) goto L_0x002a
                return
            L_0x002a:
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE
                int r0 = r0.EM()
                com.bytedance.sdk.component.rJU.Is.rJU.EM r2 = r9.vDE
                java.lang.String r2 = r2.rJU()
                int r2 = r1.Eq(r2)
                if (r0 < r2) goto L_0x0048
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE
                com.bytedance.sdk.component.rJU.Is.rJU.EM r1 = r9.vDE
                r0.Eq(r1)
                return
            L_0x0048:
                r1.vZ()     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                boolean r0 = r0.PLq()     // Catch:{ all -> 0x0191 }
                if (r0 == 0) goto L_0x005e
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r2 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.Is((com.bytedance.sdk.component.rJU.Is.rJU.EM) r2)     // Catch:{ all -> 0x0191 }
            L_0x005e:
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                android.content.Context r0 = r0.Is()     // Catch:{ all -> 0x0191 }
                boolean r0 = r1.Is((android.content.Context) r0)     // Catch:{ all -> 0x0191 }
                if (r0 != 0) goto L_0x006b
                return
            L_0x006b:
                long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                java.lang.String r0 = r0.vDE()     // Catch:{ all -> 0x0191 }
                int r4 = r1.rJU()     // Catch:{ all -> 0x0191 }
                if (r4 != 0) goto L_0x0091
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                java.lang.String r0 = r0.vDE()     // Catch:{ all -> 0x0191 }
                java.lang.String r0 = r9.Eq(r0)     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                boolean r4 = r4.Eq()     // Catch:{ all -> 0x0191 }
                if (r4 == 0) goto L_0x0091
                java.lang.String r0 = r9.vDE(r0)     // Catch:{ all -> 0x0191 }
            L_0x0091:
                com.bytedance.sdk.component.rJU.Is.eV.Eq r4 = r1.nO()     // Catch:{ all -> 0x0191 }
                if (r4 != 0) goto L_0x0098
                return
            L_0x0098:
                java.lang.String r5 = "User-Agent"
                java.lang.String r6 = r1.VH()     // Catch:{ all -> 0x0191 }
                r4.Is(r5, r6)     // Catch:{ all -> 0x0191 }
                java.lang.String r5 = "csj_client_source_from"
                java.lang.String r6 = "1"
                r4.Is(r5, r6)     // Catch:{ all -> 0x0191 }
                java.util.Map<java.lang.String, java.lang.String> r5 = r9.EM     // Catch:{ all -> 0x0191 }
                if (r5 == 0) goto L_0x00de
                org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0191 }
                r5.<init>()     // Catch:{ all -> 0x0191 }
                java.util.Map<java.lang.String, java.lang.String> r6 = r9.EM     // Catch:{ all -> 0x0191 }
                java.util.Set r6 = r6.entrySet()     // Catch:{ all -> 0x0191 }
                java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x0191 }
            L_0x00bb:
                boolean r7 = r6.hasNext()     // Catch:{ all -> 0x0191 }
                if (r7 == 0) goto L_0x00d5
                java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x0191 }
                java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ all -> 0x0191 }
                java.lang.Object r8 = r7.getKey()     // Catch:{ all -> 0x0191 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0191 }
                java.lang.Object r7 = r7.getValue()     // Catch:{ all -> 0x0191 }
                r5.put(r8, r7)     // Catch:{ all -> 0x0191 }
                goto L_0x00bb
            L_0x00d5:
                java.lang.String r6 = "csj_extra_info"
                java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0191 }
                r4.Is(r6, r5)     // Catch:{ all -> 0x0191 }
            L_0x00de:
                r4.Is(r0)     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.eV.EM r0 = r4.Is()     // Catch:{ all -> 0x00ed }
                boolean r4 = r0.Is()     // Catch:{ all -> 0x00ee }
                r1.Is((boolean) r4)     // Catch:{ all -> 0x00ee }
                goto L_0x00ee
            L_0x00ed:
                r0 = 0
            L_0x00ee:
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                int r5 = r4.EM()     // Catch:{ all -> 0x0191 }
                int r5 = r5 + 1
                r4.Is((int) r5)     // Catch:{ all -> 0x0191 }
                if (r0 == 0) goto L_0x011f
                boolean r4 = r0.Is()     // Catch:{ all -> 0x0191 }
                if (r4 == 0) goto L_0x011f
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.Eq(r4)     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.vDE()     // Catch:{ all -> 0x0191 }
                long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0191 }
                long r4 = r4 - r2
                com.bytedance.sdk.component.rJU.Is.rJU.EM r6 = r9.vDE     // Catch:{ all -> 0x0191 }
                r2 = 1
                r3 = 200(0xc8, float:2.8E-43)
                r1.Is(r2, r3, r4, r6)     // Catch:{ all -> 0x0191 }
                return
            L_0x011f:
                if (r0 == 0) goto L_0x0133
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                int r5 = r0.vDE()     // Catch:{ all -> 0x0191 }
                r4.vDE((int) r5)     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                java.lang.String r5 = r0.Eq()     // Catch:{ all -> 0x0191 }
                r4.Eq(r5)     // Catch:{ all -> 0x0191 }
            L_0x0133:
                if (r0 == 0) goto L_0x014c
                int r4 = r0.vDE()     // Catch:{ all -> 0x0191 }
                r5 = 8848(0x2290, float:1.2399E-41)
                if (r4 != r5) goto L_0x014c
                r0.Eq()     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.Eq(r4)     // Catch:{ all -> 0x0191 }
                goto L_0x017f
            L_0x014c:
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.vDE()     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                int r0 = r0.EM()     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                java.lang.String r4 = r4.rJU()     // Catch:{ all -> 0x0191 }
                int r4 = r1.Eq(r4)     // Catch:{ all -> 0x0191 }
                if (r0 < r4) goto L_0x0174
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.Eq(r4)     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.vDE()     // Catch:{ all -> 0x0191 }
                goto L_0x017f
            L_0x0174:
                com.bytedance.sdk.component.rJU.Is.rJU.Eq r0 = com.bytedance.sdk.component.rJU.Is.rJU.Eq.this     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.eV r0 = r0.vDE     // Catch:{ all -> 0x0191 }
                com.bytedance.sdk.component.rJU.Is.rJU.EM r4 = r9.vDE     // Catch:{ all -> 0x0191 }
                r0.vDE(r4)     // Catch:{ all -> 0x0191 }
            L_0x017f:
                com.bytedance.sdk.component.rJU.Is.rJU.EM r0 = r9.vDE     // Catch:{ all -> 0x0191 }
                int r0 = r0.Da()     // Catch:{ all -> 0x0191 }
                long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0191 }
                long r4 = r4 - r2
                com.bytedance.sdk.component.rJU.Is.rJU.EM r6 = r9.vDE     // Catch:{ all -> 0x0191 }
                r2 = 0
                r3 = r0
                r1.Is(r2, r3, r4, r6)     // Catch:{ all -> 0x0191 }
            L_0x0191:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.rJU.Eq.Is.run():void");
        }

        public String vDE(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(Eq.Eq().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception unused) {
                return str;
            }
        }

        private Is(EM em, String str, Map<String, String> map) {
            super("AdsStats");
            this.vDE = em;
            this.Eq = str;
            this.EM = map;
        }
    }

    public Eq(Context context, eV eVVar) {
        this.Is = context;
        this.vDE = eVVar;
    }

    /* access modifiers changed from: private */
    public static Random Eq() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public Context Is() {
        Context context = this.Is;
        return context == null ? Da.bTR().rJU() : context;
    }

    public void Is(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.rJU.Is.eV YWK = Da.bTR().YWK();
        if (YWK != null && Da.bTR().rJU() != null && YWK.EM() != null && YWK.Eq() && list != null && list.size() != 0) {
            for (String em : list) {
                YWK.EM().execute(new Is(new EM(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), em, z, i, str2), str, map));
            }
        }
    }

    public Runnable Is(final EM em, final String str, final Map<String, String> map) {
        if (em == null || TextUtils.isEmpty(em.Is())) {
            return null;
        }
        return new Runnable() {
            public void run() {
                if (Eq.this.vDE.Is(em.Is()) != null) {
                    new Is(em, str, map).run();
                }
            }
        };
    }

    public void Is(final String str, final boolean z) {
        com.bytedance.sdk.component.rJU.Is.eV YWK = Da.bTR().YWK();
        if (YWK != null && Da.bTR().rJU() != null && YWK.Eq()) {
            AnonymousClass2 r1 = new eV("trackFailedUrls") {
                public void run() {
                    Eq.this.Is(Eq.this.vDE.Is(), str, z);
                }
            };
            r1.Is(1);
            if (YWK.EM() != null) {
                YWK.EM().execute(r1);
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(List<EM> list, String str, boolean z) {
        if (list != null && list.size() != 0) {
            com.bytedance.sdk.component.rJU.Is.eV YWK = Da.bTR().YWK();
            for (EM next : list) {
                if (!(YWK == null || YWK.EM() == null)) {
                    next.Is(z);
                    YWK.EM().execute(new Is(next, str, (Map) null));
                }
            }
        }
    }
}
