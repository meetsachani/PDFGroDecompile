package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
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

public class eAq {
    private static volatile eAq Is;
    private final Is.C0071Is Eq;
    private final Context vDE;

    private eAq(Context context) {
        this.vDE = context == null ? uQ.Is() : context.getApplicationContext();
        this.Eq = new Is.C0071Is("sp_reward_video");
    }

    private boolean vDE(feP fep) {
        if (fep != null) {
            return SSI.Eq(fep) || fep.Zs() != null;
        }
        return false;
    }

    public void Is(String str, feP fep) {
        if (Is.Is()) {
            Is.Is("sp_reward_video").Is(str, fep);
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
            java.lang.String r1 = "sp_reward_video"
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
            com.bytedance.sdk.openadsdk.component.reward.eAq$1 r2 = new com.bytedance.sdk.openadsdk.component.reward.eAq$1     // Catch:{ all -> 0x005e }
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
            com.bytedance.sdk.openadsdk.component.reward.eAq$2 r2 = new com.bytedance.sdk.openadsdk.component.reward.eAq$2     // Catch:{ all -> 0x0088 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.eAq.Is():void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:27|28|29|30) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0060 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.sdk.openadsdk.AdSlot r4, com.bytedance.sdk.openadsdk.core.model.Is r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L_0x0013
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r5.bTR()
            if (r0 == 0) goto L_0x0013
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r5.bTR()
            boolean r0 = r0.ij()
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            boolean r0 = com.bytedance.sdk.openadsdk.common.Is.Is()
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = "sp_reward_video"
            com.bytedance.sdk.openadsdk.common.Is r0 = com.bytedance.sdk.openadsdk.common.Is.Is((java.lang.String) r0)
            r0.Is((com.bytedance.sdk.openadsdk.AdSlot) r4, (com.bytedance.sdk.openadsdk.core.model.Is) r5)
            return
        L_0x0023:
            if (r5 == 0) goto L_0x006a
            boolean r0 = r5.eAq()
            if (r0 != 0) goto L_0x006a
            if (r4 == 0) goto L_0x006a
            java.lang.String r0 = r4.getBidAdm()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0038
            goto L_0x006a
        L_0x0038:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r5.bTR()
            if (r0 != 0) goto L_0x003f
            return
        L_0x003f:
            int r0 = r0.Luy()
            r1 = 2
            if (r0 != r1) goto L_0x0047
            return
        L_0x0047:
            java.lang.String r0 = r5.vDE()
            monitor-enter(r5)
            boolean r1 = r5.eAq()     // Catch:{ all -> 0x0064 }
            if (r1 != 0) goto L_0x0066
            com.bytedance.sdk.openadsdk.common.Is$Is r1 = r3.Eq     // Catch:{ all -> 0x0060 }
            org.json.JSONObject r2 = r5.uQ()     // Catch:{ all -> 0x0060 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0060 }
            r1.Is(r4, r2, r0)     // Catch:{ all -> 0x0060 }
            goto L_0x0066
        L_0x0060:
            r5.vZ()     // Catch:{ all -> 0x0064 }
            goto L_0x0066
        L_0x0064:
            r4 = move-exception
            goto L_0x0068
        L_0x0066:
            monitor-exit(r5)     // Catch:{ all -> 0x0064 }
            return
        L_0x0068:
            monitor-exit(r5)
            throw r4
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.eAq.Is(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Is):void");
    }

    public static eAq Is(Context context) {
        if (Is == null) {
            synchronized (eAq.class) {
                try {
                    if (Is == null) {
                        Is = new eAq(context);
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
            return Is.Is("sp_reward_video").Is(fep);
        }
        if (fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooO())) {
            return null;
        }
        return Is(fep.Zs().OooO(), fep.Zs().HISPj7KHQ7(), fep.sEn());
    }

    public String Is(String str, String str2, int i) {
        File Is2;
        if (Is.Is()) {
            return Is.Is("sp_reward_video").Is(str, str2, i);
        }
        if (!TextUtils.isEmpty(str) && (Is2 = Is(str2, i)) != null && Is2.exists() && Is2.isFile() && Is2.length() > 0) {
            return Is2.getAbsolutePath();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.model.Is Is(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.Is is;
        if (Is.Is()) {
            Is Is2 = Is.Is("sp_reward_video");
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
            Is.Is("sp_reward_video").vDE(str);
        } else {
            this.Eq.bTR(str);
        }
    }
}
