package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.Is;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE;
import java.io.File;
import java.util.Iterator;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

class EM {
    private static volatile EM Is;
    private final Is.C0071Is Eq;
    private final Context vDE;

    private EM(Context context) {
        this.vDE = context == null ? uQ.Is() : context.getApplicationContext();
        this.Eq = new Is.C0071Is("sp_full_screen_video");
    }

    private boolean vDE(feP fep) {
        if (fep != null) {
            return SSI.Eq(fep) || fep.Zs() != null;
        }
        return false;
    }

    public void Is(String str, feP fep) {
        if (Is.Is()) {
            Is.Is("sp_full_screen_video").Is(str, fep);
        } else if (!TextUtils.isEmpty(str)) {
            String Eq2 = this.Eq.Eq(str);
            String EX = fep != null ? fep.EX() : "";
            if (TextUtils.isEmpty(Eq2) || TextUtils.isEmpty(EX) || Eq2.equals(EX)) {
                this.Eq.VH(str);
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:4|5|6|(1:8)(1:9)|10|(2:16|(3:18|(3:20|21|43)(2:22|42)|23))|25|26|(1:50)(4:34|(5:36|37|38|45|39)|44|51)) */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005e */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007d A[Catch:{ all -> 0x0088 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is() {
        /*
            r8 = this;
            boolean r0 = com.bytedance.sdk.openadsdk.common.Is.Is()
            java.lang.String r1 = "sp_full_screen_video"
            if (r0 == 0) goto L_0x0010
            com.bytedance.sdk.openadsdk.common.Is r0 = com.bytedance.sdk.openadsdk.common.Is.Is((java.lang.String) r1)
            r0.vDE()
            return
        L_0x0010:
            r0 = 0
            boolean r1 = com.bytedance.sdk.openadsdk.core.VH.bTR(r1)     // Catch:{ all -> 0x005e }
            if (r1 == 0) goto L_0x001a
            java.lang.String r2 = "files"
            goto L_0x001c
        L_0x001a:
            java.lang.String r2 = "shared_prefs"
        L_0x001c:
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x005e }
            android.content.Context r4 = r8.vDE     // Catch:{ all -> 0x005e }
            java.io.File r4 = r4.getDataDir()     // Catch:{ all -> 0x005e }
            r3.<init>(r4, r2)     // Catch:{ all -> 0x005e }
            boolean r2 = r3.exists()     // Catch:{ all -> 0x005e }
            if (r2 == 0) goto L_0x005e
            boolean r2 = r3.isDirectory()     // Catch:{ all -> 0x005e }
            if (r2 == 0) goto L_0x005e
            com.bytedance.sdk.openadsdk.component.reward.EM$1 r2 = new com.bytedance.sdk.openadsdk.component.reward.EM$1     // Catch:{ all -> 0x005e }
            r2.<init>()     // Catch:{ all -> 0x005e }
            java.io.File[] r2 = r3.listFiles(r2)     // Catch:{ all -> 0x005e }
            if (r2 == 0) goto L_0x005e
            int r3 = r2.length     // Catch:{ all -> 0x005e }
            r4 = r0
        L_0x0040:
            if (r4 >= r3) goto L_0x005e
            r5 = r2[r4]     // Catch:{ all -> 0x005e }
            if (r1 == 0) goto L_0x004a
            com.bytedance.sdk.component.utils.bTR.Eq(r5)     // Catch:{ all -> 0x005b }
            goto L_0x005b
        L_0x004a:
            java.lang.String r5 = r5.getName()     // Catch:{ all -> 0x005b }
            java.lang.String r6 = ".xml"
            java.lang.String r7 = ""
            java.lang.String r5 = r5.replace(r6, r7)     // Catch:{ all -> 0x005b }
            android.content.Context r6 = r8.vDE     // Catch:{ all -> 0x005b }
            r6.deleteSharedPreferences(r5)     // Catch:{ all -> 0x005b }
        L_0x005b:
            int r4 = r4 + 1
            goto L_0x0040
        L_0x005e:
            android.content.Context r1 = r8.vDE     // Catch:{ all -> 0x0088 }
            java.io.File r1 = r1.getCacheDir()     // Catch:{ all -> 0x0088 }
            if (r1 == 0) goto L_0x0088
            boolean r2 = r1.exists()     // Catch:{ all -> 0x0088 }
            if (r2 == 0) goto L_0x0088
            boolean r2 = r1.isDirectory()     // Catch:{ all -> 0x0088 }
            if (r2 == 0) goto L_0x0088
            com.bytedance.sdk.openadsdk.component.reward.EM$2 r2 = new com.bytedance.sdk.openadsdk.component.reward.EM$2     // Catch:{ all -> 0x0088 }
            r2.<init>()     // Catch:{ all -> 0x0088 }
            java.io.File[] r1 = r1.listFiles(r2)     // Catch:{ all -> 0x0088 }
            if (r1 == 0) goto L_0x0088
            int r2 = r1.length     // Catch:{ all -> 0x0088 }
        L_0x007e:
            if (r0 >= r2) goto L_0x0088
            r3 = r1[r0]     // Catch:{ all -> 0x0088 }
            com.bytedance.sdk.component.utils.bTR.Eq(r3)     // Catch:{ all -> 0x0085 }
        L_0x0085:
            int r0 = r0 + 1
            goto L_0x007e
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.EM.Is():void");
    }

    public void Is(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Is is) {
        feP bTR;
        if (is != null && is.bTR() != null && is.bTR().ij()) {
            return;
        }
        if (Is.Is()) {
            Is.Is("sp_full_screen_video").Is(adSlot, is);
        } else if (is != null && adSlot != null && TextUtils.isEmpty(adSlot.getBidAdm()) && (bTR = is.bTR()) != null && bTR.Luy() != 2) {
            try {
                this.Eq.Is(adSlot, is.uQ().toString(), is.vDE());
            } catch (Throwable unused) {
            }
        }
    }

    public static EM Is(Context context) {
        if (Is == null) {
            synchronized (EM.class) {
                try {
                    if (Is == null) {
                        Is = new EM(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public String Is(feP fep) {
        if (Is.Is()) {
            return Is.Is("sp_full_screen_video").Is(fep);
        }
        if (fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooO())) {
            return null;
        }
        return Is(fep.Zs().OooO(), fep.Zs().HISPj7KHQ7(), fep.sEn());
    }

    public String Is(String str, String str2, int i) {
        if (Is.Is()) {
            return Is.Is("sp_full_screen_video").Is(str, str2, i);
        }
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
        if (Is.Is()) {
            Is Is2 = Is.Is("sp_full_screen_video");
            com.bytedance.sdk.openadsdk.core.model.Is Is3 = Is2.Is(str, 10500000);
            if (!z || Is3 == null || eV.vDE() != 2 || !Is2.Eq(str)) {
                return Is3;
            }
            return null;
        }
        long eV = this.Eq.eV(str);
        boolean rJU = this.Eq.rJU(str);
        boolean Da = this.Eq.Da(str);
        int vDE2 = eV.vDE();
        if (System.currentTimeMillis() - eV < 10500000 && !rJU && (!z || vDE2 != 2 || !Da)) {
            try {
                String vDE3 = this.Eq.vDE(str);
                if (!TextUtils.isEmpty(vDE3)) {
                    JSONObject jSONObject = new JSONObject(vDE3);
                    if (jSONObject.has("cypher")) {
                        jSONObject = uQ.Eq().Is(jSONObject);
                    }
                    if (jSONObject.has("creatives")) {
                        is = com.bytedance.sdk.openadsdk.core.model.Is.Eq(jSONObject);
                    } else {
                        feP Is4 = vDE.Is(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.Is is2 = new com.bytedance.sdk.openadsdk.core.model.Is();
                        is2.Is(Is4);
                        is = is2;
                    }
                    if (is != null) {
                        if (is.rJU()) {
                            Iterator<feP> it2 = is.eV().iterator();
                            while (it2.hasNext()) {
                                if (!vDE(it2.next())) {
                                    it2.remove();
                                }
                            }
                            if (is.rJU()) {
                                return is;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private File Is(String str, int i) {
        return new File(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(i)).eyd3OXAZgV(), str);
    }

    public void Is(String str) {
        if (Is.Is()) {
            Is.Is("sp_full_screen_video").vDE(str);
        } else {
            this.Eq.bTR(str);
        }
    }
}
