package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private static final HashMap<String, Is> Is = new HashMap<>();
    private static final HashMap<String, C0071Is> vDE = new HashMap<>();
    private final C0071Is EM;
    private final Context Eq;
    /* access modifiers changed from: private */
    public final String eV;
    private final Map<feP, Long> rJU = C0810OooO0o.OooOOO0();

    private Is(Context context, String str) {
        this.Eq = context;
        C0071Is is = vDE.get(str);
        this.EM = is == null ? new C0071Is(str) : is;
        this.eV = str;
    }

    private String Eq() {
        return ((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(0)).eyd3OXAZgV();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|(1:3)(1:4)|5|(2:11|(3:13|(3:15|16|28)(2:17|27)|18))|20|21|(1:32)(2:25|29)) */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x004f */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0064 A[Catch:{ all -> 0x0067 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE() {
        /*
            r7 = this;
            java.lang.String r0 = r7.eV     // Catch:{ all -> 0x004f }
            boolean r0 = com.bytedance.sdk.openadsdk.core.VH.bTR(r0)     // Catch:{ all -> 0x004f }
            if (r0 == 0) goto L_0x000b
            java.lang.String r1 = "files"
            goto L_0x000d
        L_0x000b:
            java.lang.String r1 = "shared_prefs"
        L_0x000d:
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x004f }
            android.content.Context r3 = r7.Eq     // Catch:{ all -> 0x004f }
            java.io.File r3 = r3.getDataDir()     // Catch:{ all -> 0x004f }
            r2.<init>(r3, r1)     // Catch:{ all -> 0x004f }
            boolean r1 = r2.exists()     // Catch:{ all -> 0x004f }
            if (r1 == 0) goto L_0x004f
            boolean r1 = r2.isDirectory()     // Catch:{ all -> 0x004f }
            if (r1 == 0) goto L_0x004f
            com.bytedance.sdk.openadsdk.common.Is$1 r1 = new com.bytedance.sdk.openadsdk.common.Is$1     // Catch:{ all -> 0x004f }
            r1.<init>()     // Catch:{ all -> 0x004f }
            java.io.File[] r1 = r2.listFiles(r1)     // Catch:{ all -> 0x004f }
            if (r1 == 0) goto L_0x004f
            int r2 = r1.length     // Catch:{ all -> 0x004f }
            r3 = 0
        L_0x0031:
            if (r3 >= r2) goto L_0x004f
            r4 = r1[r3]     // Catch:{ all -> 0x004f }
            if (r0 == 0) goto L_0x003b
            com.bytedance.sdk.component.utils.bTR.Eq(r4)     // Catch:{ all -> 0x004c }
            goto L_0x004c
        L_0x003b:
            java.lang.String r4 = r4.getName()     // Catch:{ all -> 0x004c }
            java.lang.String r5 = ".xml"
            java.lang.String r6 = ""
            java.lang.String r4 = r4.replace(r5, r6)     // Catch:{ all -> 0x004c }
            android.content.Context r5 = r7.Eq     // Catch:{ all -> 0x004c }
            r5.deleteSharedPreferences(r4)     // Catch:{ all -> 0x004c }
        L_0x004c:
            int r3 = r3 + 1
            goto L_0x0031
        L_0x004f:
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x0067 }
            java.lang.String r1 = r7.Eq()     // Catch:{ all -> 0x0067 }
            r0.<init>(r1)     // Catch:{ all -> 0x0067 }
            boolean r1 = r0.exists()     // Catch:{ all -> 0x0067 }
            if (r1 == 0) goto L_0x0067
            boolean r1 = r0.isDirectory()     // Catch:{ all -> 0x0067 }
            if (r1 == 0) goto L_0x0067
            com.bytedance.sdk.component.utils.bTR.Eq(r0)     // Catch:{ all -> 0x0067 }
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.common.Is.vDE():void");
    }

    public static boolean Is() {
        return com.bytedance.sdk.openadsdk.feP.Is.Is("material_cache_disk_format", 0) == 1;
    }

    public boolean Eq(String str) {
        return this.EM.Da(str);
    }

    public static Is Is(String str) {
        Is is;
        HashMap<String, Is> hashMap = Is;
        Is is2 = hashMap.get(str);
        if (is2 != null) {
            return is2;
        }
        synchronized (Is.class) {
            try {
                is = hashMap.get(str);
                if (is == null) {
                    is = new Is(uQ.Is(), str);
                    hashMap.put(str, is);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return is;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.common.Is$Is  reason: collision with other inner class name */
    public static class C0071Is {
        private final HashSet<String> Da = new HashSet<>();
        String EM = "create_time";
        String Eq = "has_played";
        protected final String Is;
        String bTR = "ad_slot";
        String eV = "in_use_process";
        String rJU = "req_id";
        String vDE = "material_data";

        public C0071Is(String str) {
            this.Is = TextUtils.isEmpty(str) ? "" : str;
        }

        public boolean Da(String str) {
            try {
                String Is2 = Is(str);
                String vDE2 = EM.vDE(Is2, this.eV, "");
                if (TextUtils.isEmpty(vDE2)) {
                    return false;
                }
                if (vDE2.equals(com.bytedance.sdk.component.utils.feP.vDE(uQ.Is())) && !this.Da.contains(str)) {
                    EM.Is(Is2, this.eV, "");
                    return false;
                }
                return true;
            } catch (Throwable unused) {
            }
        }

        public String EM(String str) {
            try {
                return EM.vDE(Is(str), this.bTR, (String) null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String Eq(String str) {
            try {
                return EM.vDE(Is(str), this.rJU, (String) null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String Is(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return C0810OooO0o.OooOO0O(new StringBuilder(), this.Is, "_cache_", str);
        }

        public void VH(String str) {
            try {
                EM.Is(Is(str));
                this.Da.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void bTR(String str) {
            try {
                EM.Is(Is(str), this.eV, com.bytedance.sdk.component.utils.feP.vDE(uQ.Is()));
                this.Da.add(str);
            } catch (Throwable unused) {
            }
        }

        public long eV(String str) {
            try {
                return EM.Is(Is(str), this.EM, 0);
            } catch (Throwable unused) {
                return 0;
            }
        }

        public boolean rJU(String str) {
            try {
                return EM.Is(Is(str), this.Eq, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public String vDE(String str) {
            try {
                return EM.vDE(Is(str), this.vDE, (String) null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public void Is(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String Is2 = Is(codeId);
                EM.Is(Is2, this.Eq, Boolean.FALSE);
                EM.Is(Is2, this.EM, Long.valueOf(System.currentTimeMillis()));
                EM.Is(Is2, this.vDE, str);
                EM.Is(Is2, this.eV, "");
                EM.Is(Is2, this.rJU, str2);
                EM.Is(Is2, this.bTR, adSlot.toJsonObj().toString());
                this.Da.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(String str, C0071Is is) {
        vDE.put(str, is);
    }

    public void Is(String str, feP fep) {
        if (!TextUtils.isEmpty(str)) {
            String Eq2 = this.EM.Eq(str);
            String EX = fep != null ? fep.EX() : "";
            if (TextUtils.isEmpty(Eq2) || TextUtils.isEmpty(EX) || Eq2.equals(EX)) {
                this.EM.VH(str);
            }
        }
    }

    private boolean vDE(feP fep) {
        if (fep == null) {
            return false;
        }
        if (!SSI.uQ(fep) && fep.Zs() == null) {
            return false;
        }
        return true;
    }

    public void Is(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is) {
        feP bTR;
        if ((is == null || is.bTR() == null || !is.bTR().ij()) && is != null && adSlot != null && TextUtils.isEmpty(adSlot.getBidAdm()) && (bTR = is.bTR()) != null && bTR.Luy() != 2) {
            try {
                this.EM.Is(adSlot, is.ID(), is.vDE());
            } catch (Throwable unused) {
            }
        }
    }

    public void vDE(String str) {
        this.EM.bTR(str);
    }

    public String Is(feP fep) {
        if (fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooO())) {
            return null;
        }
        return Is(fep.Zs().OooO(), fep.Zs().HISPj7KHQ7(), fep.sEn());
    }

    public String Is(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = eV.Is(str);
        }
        File Is2 = Is(str2, i);
        if (Is2 == null || !Is2.exists() || !Is2.isFile() || Is2.length() <= 0) {
            return null;
        }
        return Is2.getAbsolutePath();
    }

    public com.bytedance.sdk.openadsdk.core.model.Is Is(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.Is is;
        AdSlot vDE2;
        feP bTR;
        try {
            String vDE3 = this.EM.vDE(str);
            if (!TextUtils.isEmpty(vDE3)) {
                JSONObject jSONObject = new JSONObject(vDE3);
                if (jSONObject.has("cypher")) {
                    jSONObject = uQ.Eq().Is(jSONObject);
                }
                if (jSONObject.has("creatives")) {
                    is = com.bytedance.sdk.openadsdk.core.model.Is.Eq(jSONObject);
                } else {
                    feP Is2 = vDE.Is(jSONObject);
                    com.bytedance.sdk.openadsdk.core.model.Is is2 = new com.bytedance.sdk.openadsdk.core.model.Is();
                    is2.Is(Is2);
                    is = is2;
                }
                if (is != null) {
                    if (is.rJU()) {
                        if (z) {
                            Iterator<feP> it2 = is.eV().iterator();
                            while (it2.hasNext()) {
                                if (!vDE(it2.next())) {
                                    it2.remove();
                                }
                            }
                        }
                        if (is.rJU()) {
                            String EM2 = this.EM.EM(str);
                            if (!(TextUtils.isEmpty(EM2) || (vDE2 = vDE.vDE(new JSONObject(EM2))) == null || (bTR = is.bTR()) == null)) {
                                bTR.Is(vDE2);
                            }
                            return is;
                        }
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.model.Is Is(String str, long j) {
        long eV2 = this.EM.eV(str);
        boolean rJU2 = this.EM.rJU(str);
        if (System.currentTimeMillis() - eV2 >= j || rJU2) {
            return null;
        }
        return Is(str, true);
    }

    private File Is(String str, int i) {
        return new File(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(i)).eyd3OXAZgV(), str);
    }
}
