package com.bytedance.sdk.openadsdk.core.eAq.Eq;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.ySz.Is.EM;
import com.bytedance.sdk.openadsdk.ySz.Is.Eq;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.dc;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONObject;

public class Is {
    private static volatile Is Is;
    /* access modifiers changed from: private */
    public final Map<String, String> Da = new ConcurrentHashMap();
    private final Map<String, JSONObject> EM = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public final Map<feP, vDE> Eq = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, com.bytedance.sdk.component.bTR.vDE.Is> bTR = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    public final AtomicBoolean eV = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final Set<String> rJU = Collections.synchronizedSet(new HashSet());
    private String vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$Is  reason: collision with other inner class name */
    public interface C0080Is {
        void Is(boolean z);
    }

    public static class vDE {
        long EM;
        long Eq;
        long Is;
        long vDE;

        private vDE() {
        }

        public vDE EM(long j) {
            this.EM = j;
            return this;
        }

        public vDE Eq(long j) {
            this.Eq = j;
            return this;
        }

        public long Is() {
            return this.vDE - this.Is;
        }

        public long vDE() {
            return this.EM - this.Eq;
        }

        public vDE Is(long j) {
            this.Is = j;
            return this;
        }

        public vDE vDE(long j) {
            this.vDE = j;
            return this;
        }
    }

    private Is() {
    }

    /* access modifiers changed from: private */
    public File EM(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        if (eV(file2)) {
            return file2;
        }
        return new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    public static void Eq(File file) {
        try {
            if (file.exists() && !file.setLastModified(System.currentTimeMillis())) {
                file.renameTo(file);
                file.lastModified();
            }
        } catch (Throwable unused) {
        }
    }

    private boolean eV(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public void vDE() {
        if (!this.eV.get()) {
            jT.Is((Da) new Da("PlayableCache_init") {
                public void run() {
                    File[] listFiles;
                    try {
                        String Is2 = Is.this.EM();
                        if (!TextUtils.isEmpty(Is2)) {
                            File file = new File(Is2);
                            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                                for (File file2 : listFiles) {
                                    if (file2 != null) {
                                        try {
                                            File Is3 = Is.Is(file2);
                                            if (Is3 != null && Is3.exists()) {
                                                Is.this.Da.put(file2.getName(), Is3.getAbsolutePath());
                                            }
                                            JSONObject unused = Is.this.Is(Is.this.EM(Is3), true);
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    Eq.Is().Is((Map<String, String>) Is.this.Da);
                    Is.this.eV.set(true);
                }
            });
        }
    }

    private String eV() {
        if (TextUtils.isEmpty(this.vDE)) {
            try {
                File file = new File(uQ.Is().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.vDE = file.getAbsolutePath();
            } catch (Throwable th) {
                ySz.Eq("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.vDE;
    }

    public static void vDE(File file) {
        Eq(file);
        try {
            VH.vDE().YWK().Is(file);
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: private */
    public String EM() {
        File file = new File(eV(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void vDE(feP fep) {
        com.bytedance.sdk.component.bTR.vDE.Is is;
        if (fep != null && fep.Zs() != null && !TextUtils.isEmpty(fep.Zs().OooOoOO()) && com.bytedance.sdk.openadsdk.feP.Is.Is("can_cancel_playable", false) && (is = this.bTR.get(fep.Zs().OooOoOO())) != null) {
            is.vDE();
        }
    }

    public Map<String, String> Eq() {
        return this.Da;
    }

    public boolean Is(feP fep) {
        if (!(!this.eV.get() || fep == null || fep.Zs() == null || fep.Zs().OooOoOO() == null)) {
            try {
                if (!TextUtils.isEmpty(this.Da.get(eV.Is(fep.Zs().OooOoOO())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public JSONObject Is(File file, boolean z) {
        byte[] EM2;
        String str;
        try {
            if (!eV(file) || (EM2 = bTR.EM(file)) == null || EM2.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                str = com.bytedance.sdk.component.utils.Is.Eq(new String(EM2));
            } else {
                str = com.bytedance.sdk.component.EM.Is.vDE(new String(EM2), com.bytedance.sdk.openadsdk.core.Is.vDE());
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (z && jSONObject.length() > 0) {
                this.EM.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse Is(String str, String str2, String str3) {
        String str4;
        File file;
        try {
            WebResourceResponse Is2 = Eq.Is().Is(str3);
            if (Is2 != null) {
                return Is2;
            }
            if (this.eV.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                try {
                    if ((str3.startsWith("http://") || str3.startsWith("https://")) && str3.contains("?")) {
                        str3 = str3.split("\\?")[0];
                        if (str3.endsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                            str3 = str3.substring(0, str3.length() - 1);
                        }
                    }
                    str4 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str3));
                } catch (Throwable unused) {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    return null;
                }
                String Is3 = eV.Is(str);
                if (TextUtils.isEmpty(Is3)) {
                    return null;
                }
                String str5 = this.Da.get(Is3);
                if (!TextUtils.isEmpty(str5)) {
                    file = new File(str5);
                } else {
                    file = Is(new File(EM(), Is3));
                    if (file != null && file.exists()) {
                        this.Da.put(Is3, file.getAbsolutePath());
                    }
                }
                if (file != null && file.exists()) {
                    String Is4 = Is(str2);
                    if (TextUtils.isEmpty(Is4)) {
                        return null;
                    }
                    String replace = str3.replace(Is4, "");
                    if (!TextUtils.isEmpty(replace) && !replace.startsWith("https://")) {
                        if (!replace.startsWith("http://")) {
                            File file2 = new File(file, replace);
                            if (file2.exists() && Is(Is3, replace, file2) && file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                                return new WebResourceResponse(str4, dc.N, new FileInputStream(file2));
                            }
                        }
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            ySz.Is("PlayableCache", "playable intercept error: ", th);
        }
    }

    public static File Is(File file) {
        File[] listFiles;
        if (!(file == null || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2 != null && file2.isFile() && C7804OooO0Oo.AD_INDEX_FILE_NAME.equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : listFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return Is(file3);
                }
            }
        }
        return null;
    }

    private String Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\?");
        if (split != null && split.length == 2) {
            String str2 = split[0];
            if (str2 != null && str2.endsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                str = str.substring(0, split.length - 1);
            }
            String str3 = split[0];
            if (str3 != null && str3.endsWith(C7804OooO0Oo.AD_INDEX_FILE_NAME)) {
                str = split[0];
            }
        }
        return str.replace(C7804OooO0Oo.AD_INDEX_FILE_NAME, "");
    }

    private boolean Is(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.EM.get(str);
            if (jSONObject == null) {
                return true;
            }
            String optString = jSONObject.optString(str2);
            if (optString == null || !optString.equalsIgnoreCase(eV.Is(file))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public void Is(feP fep, C0080Is is) {
        File file;
        if (EM.Is().vDE() && fep != null && SSI.rJU(fep) && fep.yy() != null && !TextUtils.isEmpty(fep.yy().getBidAdm())) {
            vDE.Is(fep, -705, "server bidding pre render");
            Is(is, false);
        } else if (fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooOoOO())) {
            vDE.Is(fep, -701, (String) null);
            Is(is, false);
        } else {
            final String OooOoOO = fep.Zs().OooOoOO();
            if (!this.rJU.contains(OooOoOO)) {
                this.Eq.put(fep, new vDE().Is(System.currentTimeMillis()));
                vDE.Is(fep);
                String Is2 = eV.Is(OooOoOO);
                final File file2 = new File(EM(), Is2);
                String str = this.Da.get(Is2);
                if (TextUtils.isEmpty(str)) {
                    file = Is(file2);
                    if (file != null && file.exists()) {
                        this.Da.put(Is2, file.getAbsolutePath());
                    }
                } else {
                    file = new File(str);
                }
                if (file == null || !file.exists()) {
                    try {
                        bTR.Eq(file2);
                    } catch (Throwable unused) {
                    }
                    this.rJU.add(OooOoOO);
                    File file3 = new File(eV(), C2371HISPj7KHQ7.OyIbF7L6XB(Is2, ".zip"));
                    com.bytedance.sdk.component.bTR.vDE.Is EM2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().EM();
                    this.bTR.put(OooOoOO, EM2);
                    EM2.vDE(OooOoOO);
                    EM2.Is(file3.getParent(), file3.getName());
                    EM2.Is(7);
                    EM2.Is("playable_download");
                    final feP fep2 = fep;
                    final C0080Is is2 = is;
                    EM2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, final com.bytedance.sdk.component.bTR.vDE vde) {
                            Is.this.rJU.remove(OooOoOO);
                            Is.this.bTR.remove(OooOoOO);
                            final vDE vde2 = (vDE) Is.this.Eq.remove(fep2);
                            if (vde2 != null) {
                                vde2.vDE(System.currentTimeMillis());
                            }
                            if (!vde.rJU() || vde.eV() == null || !vde.eV().exists()) {
                                vDE.Is(fep2, vde.Is() != 0 ? vde.Is() : -700, (String) null);
                                Is.this.Is(is2, false);
                                return;
                            }
                            jT.vDE((Da) new Da("downloadZip") {
                                /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|(1:3)|6|(1:8)|9|(1:11)(1:12)|13|14|15|16|(1:20)|21|23|24|25|27) */
                                /* JADX WARNING: Failed to process nested try/catch */
                                /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x009c */
                                /* Code decompiled incorrectly, please refer to instructions dump. */
                                public void run() {
                                    /*
                                        r5 = this;
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$vDE r0 = r3     // Catch:{ all -> 0x000c }
                                        if (r0 == 0) goto L_0x000f
                                        long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x000c }
                                        r0.Eq(r1)     // Catch:{ all -> 0x000c }
                                        goto L_0x000f
                                    L_0x000c:
                                        r0 = move-exception
                                        goto L_0x0087
                                    L_0x000f:
                                        com.bytedance.sdk.component.bTR.vDE r0 = r4     // Catch:{ all -> 0x000c }
                                        java.io.File r0 = r0.eV()     // Catch:{ all -> 0x000c }
                                        java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r1 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x000c }
                                        java.io.File r1 = r6     // Catch:{ all -> 0x000c }
                                        java.lang.String r1 = r1.getAbsolutePath()     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.component.utils.vW.Is(r0, r1)     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$vDE r0 = r3     // Catch:{ all -> 0x000c }
                                        if (r0 == 0) goto L_0x002f
                                        long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x000c }
                                        r0.EM(r1)     // Catch:{ all -> 0x000c }
                                    L_0x002f:
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$vDE r0 = r3     // Catch:{ all -> 0x000c }
                                        if (r0 == 0) goto L_0x003e
                                        long r0 = r0.Is()     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$vDE r2 = r3     // Catch:{ all -> 0x000c }
                                        long r2 = r2.vDE()     // Catch:{ all -> 0x000c }
                                        goto L_0x0041
                                    L_0x003e:
                                        r0 = 0
                                        r2 = r0
                                    L_0x0041:
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r4 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.model.feP r4 = r5     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.vDE.Is((com.bytedance.sdk.openadsdk.core.model.feP) r4, (long) r0, (long) r2)     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r0 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x000c }
                                        java.io.File r0 = r6     // Catch:{ all -> 0x000c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.vDE((java.io.File) r0)     // Catch:{ all -> 0x000c }
                                        r0 = 1
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r1 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x009c }
                                        java.io.File r1 = r6     // Catch:{ all -> 0x009c }
                                        java.io.File r1 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is((java.io.File) r1)     // Catch:{ all -> 0x009c }
                                        if (r1 == 0) goto L_0x0077
                                        boolean r2 = r1.exists()     // Catch:{ all -> 0x009c }
                                        if (r2 == 0) goto L_0x0077
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x009c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.this     // Catch:{ all -> 0x009c }
                                        java.util.Map r2 = r2.Da     // Catch:{ all -> 0x009c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r3 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x009c }
                                        java.io.File r3 = r6     // Catch:{ all -> 0x009c }
                                        java.lang.String r3 = r3.getName()     // Catch:{ all -> 0x009c }
                                        java.lang.String r4 = r1.getAbsolutePath()     // Catch:{ all -> 0x009c }
                                        r2.put(r3, r4)     // Catch:{ all -> 0x009c }
                                    L_0x0077:
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x009c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.this     // Catch:{ all -> 0x009c }
                                        java.io.File r1 = r2.EM((java.io.File) r1)     // Catch:{ all -> 0x009c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this     // Catch:{ all -> 0x009c }
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.this     // Catch:{ all -> 0x009c }
                                        org.json.JSONObject unused = r2.Is((java.io.File) r1, (boolean) r0)     // Catch:{ all -> 0x009c }
                                        goto L_0x009c
                                    L_0x0087:
                                        java.lang.String r1 = "PlayableCache"
                                        java.lang.String r2 = "unzip error: "
                                        com.bytedance.sdk.component.utils.ySz.Is(r1, r2, r0)
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r1 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this
                                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r5
                                        r2 = -704(0xfffffffffffffd40, float:NaN)
                                        java.lang.String r0 = r0.getMessage()
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.vDE.Is((com.bytedance.sdk.openadsdk.core.model.feP) r1, (int) r2, (java.lang.String) r0)
                                        r0 = 0
                                    L_0x009c:
                                        com.bytedance.sdk.component.bTR.vDE r1 = r4     // Catch:{ all -> 0x00a5 }
                                        java.io.File r1 = r1.eV()     // Catch:{ all -> 0x00a5 }
                                        r1.delete()     // Catch:{ all -> 0x00a5 }
                                    L_0x00a5:
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$2 r1 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.this
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is r2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.this
                                        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is$Is r1 = r7
                                        r2.Is((com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.C0080Is) r1, (boolean) r0)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.AnonymousClass2.AnonymousClass1.run():void");
                                }
                            });
                        }

                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                            Is.this.rJU.remove(OooOoOO);
                            Is.this.bTR.remove(OooOoOO);
                            Is.this.Eq.remove(fep2);
                            vDE.Is(fep2, -700, iOException.getMessage());
                            Is.this.Is(is2, false);
                        }
                    });
                    return;
                }
                vDE.Is(fep, -702, (String) null);
                Eq(file2);
                this.Eq.remove(fep);
                Is(is, true);
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(final C0080Is is, final boolean z) {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                C0080Is is = is;
                if (is != null) {
                    is.Is(z);
                }
            }
        });
    }
}
