package com.bytedance.sdk.openadsdk.core.settings;

import android.os.SystemClock;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.settings.eV;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class eAq implements eV {
    /* access modifiers changed from: private */
    public Properties Da = new Properties();
    private final Object EM = new Object();
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, Object> Eq = new ConcurrentHashMap<>();
    private volatile boolean VH = false;
    private final String bTR;
    private final Object eV = new Object();
    private Is nO;
    private final CountDownLatch rJU = new CountDownLatch(1);

    public interface Is {
        void Is();

        void vDE();
    }

    public eAq(String str, Is is) {
        this.bTR = str;
        this.nO = is;
        jT.Is((Da) new Da("SetL_".concat(String.valueOf(str))) {
            public void run() {
                eAq.this.Is(false);
            }
        });
    }

    private void eV() {
        if (!this.VH) {
            try {
                SystemClock.elapsedRealtime();
                this.rJU.await((long) (jT.rJU() ? 4 : 8), TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                ySz.Is("SdkSettings.Prop", "awaitLoadedLocked: ", e);
            }
        }
    }

    private File rJU() {
        return new File(uQ.Is().getFilesDir(), this.bTR);
    }

    public void EM() {
        Is is = this.nO;
        if (is != null) {
            is.vDE();
        }
    }

    public void Eq() {
        File rJU2 = rJU();
        if (rJU2.exists()) {
            rJU2.delete();
        }
    }

    public String Is(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        eV();
        return this.Da.getProperty(str, str2);
    }

    public boolean vDE() {
        return this.VH;
    }

    public int Is(String str, int i) {
        if (str != null && !str.isEmpty()) {
            eV();
            try {
                return Integer.parseInt(this.Da.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                ySz.Is("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long Is(String str, long j) {
        if (str != null && !str.isEmpty()) {
            eV();
            try {
                return Long.parseLong(this.Da.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                ySz.Is("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float Is(String str, float f) {
        if (str != null && !str.isEmpty()) {
            eV();
            try {
                return Float.parseFloat(this.Da.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                ySz.Is("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public class vDE implements eV.Is {
        private final Object Eq = new Object();
        private final Map<String, Object> vDE = new HashMap();

        public vDE() {
        }

        public void Is() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.Eq) {
                try {
                    properties.putAll(eAq.this.Da);
                    boolean z = false;
                    for (Map.Entry next : this.vDE.entrySet()) {
                        String str = (String) next.getKey();
                        Object value = next.getValue();
                        if (value != this) {
                            if (value != null) {
                                if (properties.containsKey(str) && (obj = properties.get(str)) != null) {
                                    if (!obj.equals(value)) {
                                    }
                                }
                                properties.put(str, String.valueOf(value));
                                z = true;
                            }
                        }
                        if (properties.containsKey(str)) {
                            properties.remove(str);
                            z = true;
                        }
                    }
                    this.vDE.clear();
                    if (z) {
                        eAq.this.Is(properties);
                        Properties unused = eAq.this.Da = properties;
                        eAq.this.Eq.clear();
                    }
                } finally {
                }
            }
        }

        public eV.Is Is(String str, String str2) {
            synchronized (this.Eq) {
                this.vDE.put(str, str2);
            }
            return this;
        }

        public eV.Is Is(String str, int i) {
            synchronized (this.Eq) {
                this.vDE.put(str, Integer.valueOf(i));
            }
            return this;
        }

        public eV.Is Is(String str, long j) {
            synchronized (this.Eq) {
                this.vDE.put(str, Long.valueOf(j));
            }
            return this;
        }

        public eV.Is Is(String str) {
            synchronized (this.Eq) {
                this.vDE.put(str, this);
            }
            return this;
        }

        public eV.Is Is(String str, float f) {
            synchronized (this.Eq) {
                this.vDE.put(str, Float.valueOf(f));
            }
            return this;
        }

        public eV.Is Is(String str, boolean z) {
            synchronized (this.Eq) {
                this.vDE.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    public boolean Is(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            eV();
            try {
                return Boolean.parseBoolean(this.Da.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                ySz.Is("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0065, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x007b, code lost:
        if (r3 != null) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x007d, code lost:
        com.bytedance.sdk.openadsdk.utils.vZ.Is(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0080, code lost:
        r8.EM.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0085, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x010d, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000b, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:22:0x0049, B:29:0x005a] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:36:0x0067 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00f8 */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x005f A[SYNTHETIC, Splitter:B:32:0x005f] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0075 A[SYNTHETIC, Splitter:B:43:0x0075] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(boolean r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.EM
            monitor-enter(r0)
            boolean r1 = r8.VH     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x000e
            if (r9 != 0) goto L_0x000e
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r9 = move-exception
            goto L_0x010c
        L_0x000e:
            java.io.File r9 = r8.rJU()     // Catch:{ all -> 0x000b }
            boolean r1 = r9.exists()     // Catch:{ all -> 0x000b }
            r2 = 1
            if (r1 == 0) goto L_0x0086
            java.util.Properties r1 = new java.util.Properties     // Catch:{ all -> 0x000b }
            r1.<init>()     // Catch:{ all -> 0x000b }
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ OutOfMemoryError -> 0x0067, all -> 0x0055 }
            r4.<init>(r9)     // Catch:{ OutOfMemoryError -> 0x0067, all -> 0x0055 }
            r1.load(r4)     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            r1.size()     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            java.lang.String r5 = "items from "
            r3.<init>(r5)     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            java.lang.String r5 = r9.getAbsolutePath()     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            r3.append(r5)     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            boolean r3 = r1.isEmpty()     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            if (r3 != 0) goto L_0x0049
            r8.Da = r1     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r8.Eq     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            r1.clear()     // Catch:{ OutOfMemoryError -> 0x0053, all -> 0x0046 }
            goto L_0x0049
        L_0x0046:
            r9 = move-exception
            r3 = r4
            goto L_0x0056
        L_0x0049:
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r4)     // Catch:{ all -> 0x000b }
            java.lang.Object r9 = r8.EM     // Catch:{ all -> 0x000b }
        L_0x004e:
            r9.notifyAll()     // Catch:{ all -> 0x000b }
            goto L_0x00f8
        L_0x0053:
            r3 = r4
            goto L_0x0067
        L_0x0055:
            r9 = move-exception
        L_0x0056:
            java.lang.String r1 = "SdkSettings.Prop"
            java.lang.String r4 = "reload: "
            com.bytedance.sdk.component.utils.ySz.Is(r1, r4, r9)     // Catch:{ all -> 0x0065 }
            if (r3 == 0) goto L_0x0062
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r3)     // Catch:{ all -> 0x000b }
        L_0x0062:
            java.lang.Object r9 = r8.EM     // Catch:{ all -> 0x000b }
            goto L_0x004e
        L_0x0065:
            r9 = move-exception
            goto L_0x007b
        L_0x0067:
            com.bytedance.sdk.component.utils.bTR.Eq(r9)     // Catch:{ all -> 0x006b }
            goto L_0x0073
        L_0x006b:
            r9 = move-exception
            java.lang.String r1 = "SdkSettings.Prop"
            java.lang.String r4 = "delete: "
            com.bytedance.sdk.component.utils.ySz.Is(r1, r4, r9)     // Catch:{ all -> 0x0065 }
        L_0x0073:
            if (r3 == 0) goto L_0x0078
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r3)     // Catch:{ all -> 0x000b }
        L_0x0078:
            java.lang.Object r9 = r8.EM     // Catch:{ all -> 0x000b }
            goto L_0x004e
        L_0x007b:
            if (r3 == 0) goto L_0x0080
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r3)     // Catch:{ all -> 0x000b }
        L_0x0080:
            java.lang.Object r1 = r8.EM     // Catch:{ all -> 0x000b }
            r1.notifyAll()     // Catch:{ all -> 0x000b }
            throw r9     // Catch:{ all -> 0x000b }
        L_0x0086:
            android.content.Context r9 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x000b }
            boolean r9 = com.bytedance.sdk.component.utils.feP.Is(r9)     // Catch:{ all -> 0x000b }
            if (r9 == 0) goto L_0x00f8
            java.lang.String r9 = "tt_sdk_settings.prop"
            java.lang.String r1 = r8.bTR     // Catch:{ all -> 0x000b }
            boolean r9 = r9.equals(r1)     // Catch:{ all -> 0x000b }
            if (r9 == 0) goto L_0x00f8
            android.content.Context r9 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ Exception -> 0x00f8 }
            java.lang.String r1 = "tt_sdk_settings"
            r3 = 0
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r1, r3)     // Catch:{ Exception -> 0x00f8 }
            java.util.Map r1 = r9.getAll()     // Catch:{ Exception -> 0x00f8 }
            boolean r1 = r1.isEmpty()     // Catch:{ Exception -> 0x00f8 }
            if (r1 != 0) goto L_0x00f8
            com.bytedance.sdk.openadsdk.core.settings.eV$Is r1 = r8.Is()     // Catch:{ Exception -> 0x00f8 }
            java.util.Map r4 = r9.getAll()     // Catch:{ Exception -> 0x00f8 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00f8 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00f8 }
        L_0x00bf:
            boolean r5 = r4.hasNext()     // Catch:{ Exception -> 0x00f8 }
            if (r5 == 0) goto L_0x00e8
            java.lang.Object r5 = r4.next()     // Catch:{ Exception -> 0x00f8 }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ Exception -> 0x00f8 }
            java.lang.Object r6 = r5.getKey()     // Catch:{ Exception -> 0x00f8 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x00f8 }
            java.lang.Object r5 = r5.getValue()     // Catch:{ Exception -> 0x00f8 }
            if (r6 == 0) goto L_0x00bf
            boolean r7 = r6.isEmpty()     // Catch:{ Exception -> 0x00f8 }
            if (r7 != 0) goto L_0x00bf
            if (r5 == 0) goto L_0x00bf
            java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x00f8 }
            r1.Is((java.lang.String) r6, (java.lang.String) r3)     // Catch:{ Exception -> 0x00f8 }
            r3 = r2
            goto L_0x00bf
        L_0x00e8:
            if (r3 == 0) goto L_0x00ed
            r1.Is()     // Catch:{ Exception -> 0x00f8 }
        L_0x00ed:
            android.content.SharedPreferences$Editor r9 = r9.edit()     // Catch:{ Exception -> 0x00f8 }
            android.content.SharedPreferences$Editor r9 = r9.clear()     // Catch:{ Exception -> 0x00f8 }
            r9.commit()     // Catch:{ Exception -> 0x00f8 }
        L_0x00f8:
            boolean r9 = r8.VH     // Catch:{ all -> 0x000b }
            if (r9 != 0) goto L_0x0103
            com.bytedance.sdk.openadsdk.core.settings.eAq$Is r9 = r8.nO     // Catch:{ all -> 0x000b }
            if (r9 == 0) goto L_0x0103
            r9.Is()     // Catch:{ all -> 0x000b }
        L_0x0103:
            r8.VH = r2     // Catch:{ all -> 0x000b }
            java.util.concurrent.CountDownLatch r9 = r8.rJU     // Catch:{ all -> 0x000b }
            r9.countDown()     // Catch:{ all -> 0x000b }
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x010c:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.eAq.Is(boolean):void");
    }

    public eV.Is Is() {
        return new vDE();
    }

    public <T> T Is(String str, T t, eV.vDE<T> vde) {
        T vDE2;
        if (str != null && !str.isEmpty()) {
            if (this.Eq.containsKey(str)) {
                try {
                    return this.Eq.get(str);
                } catch (Exception e) {
                    ySz.Is("SdkSettings.Prop", "", e);
                    return t;
                }
            } else {
                eV();
                String property = this.Da.getProperty(str, (String) null);
                if (!(property == null || vde == null || (vDE2 = vde.vDE(property)) == null)) {
                    this.Eq.put(str, vDE2);
                    return vDE2;
                }
            }
        }
        return t;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x002b A[SYNTHETIC, Splitter:B:22:0x002b] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0035 A[SYNTHETIC, Splitter:B:28:0x0035] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.util.Properties r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.eV
            monitor-enter(r0)
            java.io.File r1 = r4.rJU()     // Catch:{ all -> 0x0017 }
            r2 = 0
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0021 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x0021 }
            r5.store(r3, r2)     // Catch:{ Exception -> 0x001c, all -> 0x0019 }
            r1.getAbsolutePath()     // Catch:{ Exception -> 0x001c, all -> 0x0019 }
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r3)     // Catch:{ all -> 0x0017 }
            goto L_0x002e
        L_0x0017:
            r5 = move-exception
            goto L_0x0039
        L_0x0019:
            r5 = move-exception
            r2 = r3
            goto L_0x0033
        L_0x001c:
            r5 = move-exception
            r2 = r3
            goto L_0x0022
        L_0x001f:
            r5 = move-exception
            goto L_0x0033
        L_0x0021:
            r5 = move-exception
        L_0x0022:
            java.lang.String r1 = "SdkSettings.Prop"
            java.lang.String r3 = "saveToLocal: "
            com.bytedance.sdk.component.utils.ySz.Is(r1, r3, r5)     // Catch:{ all -> 0x001f }
            if (r2 == 0) goto L_0x002e
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r2)     // Catch:{ all -> 0x0017 }
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            com.bytedance.sdk.openadsdk.core.settings.vZ.ob()
            return
        L_0x0033:
            if (r2 == 0) goto L_0x0038
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r2)     // Catch:{ all -> 0x0017 }
        L_0x0038:
            throw r5     // Catch:{ all -> 0x0017 }
        L_0x0039:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.eAq.Is(java.util.Properties):void");
    }
}
