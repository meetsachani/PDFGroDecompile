package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.Is;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.zN;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.uQ;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import oOOO0O0O.o0O0OOoo.C3799HISPj7KHQ7;
import org.json.JSONObject;

public class rJU {
    private static volatile rJU Eq = null;
    private static String Is = "/openad_image_cache";
    /* access modifiers changed from: private */
    public static String vDE = "openad_image_cache";
    private final com.bytedance.sdk.openadsdk.vDE.vDE EM;
    private final Map<String, AtomicInteger> bTR = new ConcurrentHashMap();
    private final ySz<com.bytedance.sdk.openadsdk.EM.Is> eV;
    private final Context rJU;

    public interface EM {
        void Is(Object obj);
    }

    public interface Eq {
        void Is();

        void Is(int i, String str);
    }

    public class Is extends Da {
        private final com.bytedance.sdk.openadsdk.component.eV.Is vDE;

        public Is(com.bytedance.sdk.openadsdk.component.eV.Is is) {
            super("App Open Ad Write Cache");
            this.vDE = is;
        }

        public void run() {
            try {
                if (com.bytedance.sdk.openadsdk.common.Is.Is()) {
                    com.bytedance.sdk.openadsdk.common.Is.Is("tt_openad_materialMeta").Is(this.vDE.vDE().yy(), this.vDE.Eq());
                    return;
                }
                String jSONObject = com.bytedance.sdk.component.utils.Is.Is(this.vDE.vDE().FWH()).toString();
                com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad_materialMeta", "material" + this.vDE.Is(), jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    public interface vDE {
        void Is();

        void Is(@Nullable com.bytedance.sdk.openadsdk.ID.Is.vDE vde);
    }

    private rJU(Context context) {
        if (context != null) {
            this.rJU = context.getApplicationContext();
        } else {
            this.rJU = uQ.Is();
        }
        this.EM = new com.bytedance.sdk.openadsdk.vDE.vDE(10, 8, true);
        this.eV = uQ.Eq();
        if (com.bytedance.sdk.openadsdk.VH.EM.vDE()) {
            Is = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), Is, "_p");
            vDE = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), vDE, "_p");
        }
        com.bytedance.sdk.openadsdk.common.Is.Is("tt_openad_materialMeta", (Is.C0071Is) new Is.C0071Is("tt_openad_materialMeta") {
            public String EM(String str) {
                return com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(str)), (String) null);
            }

            public String Is(String str) {
                return "tt_openad_materialMeta";
            }

            public String vDE(String str) {
                return com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE("tt_openad_materialMeta", "material".concat(String.valueOf(str)), (String) null);
            }

            public void Is(AdSlot adSlot, String str, String str2) {
                String codeId = adSlot.getCodeId();
                com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad_materialMeta", "material".concat(String.valueOf(codeId)), str);
                com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(codeId)), adSlot.toJsonObj().toString());
            }
        });
    }

    public boolean EM(int i) {
        return com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "image_has_cached".concat(String.valueOf(i)), false);
    }

    public void bTR(int i) {
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad_materialMeta", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "material_expiration_time".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "video_has_cached".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "image_has_cached".concat(String.valueOf(i)));
    }

    @Nullable
    public feP eV(int i) {
        feP fep;
        if (com.bytedance.sdk.openadsdk.common.Is.Is()) {
            com.bytedance.sdk.openadsdk.core.model.Is Is2 = com.bytedance.sdk.openadsdk.common.Is.Is("tt_openad_materialMeta").Is(String.valueOf(i), false);
            fep = Is2 != null ? Is2.bTR() : null;
        } else {
            fep = rJU(i);
        }
        long Is3 = com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1);
        if (System.currentTimeMillis() / 1000 < Is3 && fep != null) {
            return fep;
        }
        if (!(fep == null && Is3 == -1)) {
            bTR(i);
            if (fep != null) {
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(fep);
            }
        }
        return null;
    }

    @Nullable
    public feP rJU(int i) {
        String vDE2 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE("tt_openad_materialMeta", "material".concat(String.valueOf(i)), (String) null);
        if (!TextUtils.isEmpty(vDE2)) {
            try {
                JSONObject Is2 = uQ.Eq().Is(new JSONObject(vDE2));
                return Is2.has("creatives") ? com.bytedance.sdk.openadsdk.core.model.Is.Eq(Is2).bTR() : com.bytedance.sdk.openadsdk.core.vDE.Is(Is2);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Eq("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void vDE(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.bTR.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.bTR.put(adSlot.getCodeId(), atomicInteger);
    }

    public void Eq(int i) {
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    private int Eq(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", sb.toString(), -1) == -1 ? 0 : 1;
    }

    public static rJU Is(Context context) {
        if (Eq == null) {
            synchronized (rJU.class) {
                try {
                    if (Eq == null) {
                        Eq = new rJU(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Eq;
    }

    /* access modifiers changed from: private */
    public void vDE(@NonNull feP fep, AdSlot adSlot, zN zNVar, com.bytedance.sdk.openadsdk.core.model.Is is) {
        final int aqf = fep.aqf();
        final feP fep2 = fep;
        final com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
        final zN zNVar2 = zNVar;
        final AdSlot adSlot2 = adSlot;
        Is(fep, zNVar, (vDE) new vDE() {
            public void Is(com.bytedance.sdk.openadsdk.ID.Is.vDE vde) {
                com.bytedance.sdk.openadsdk.component.eV.Is is = new com.bytedance.sdk.openadsdk.component.eV.Is(aqf, fep2, is2);
                rJU.this.Is(is);
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(is.vDE(), 1, zNVar2);
                rJU.this.vDE(adSlot2);
            }

            public void Is() {
                rJU.this.vDE(adSlot2);
            }
        });
    }

    public boolean vDE(int i) {
        return com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "video_has_cached".concat(String.valueOf(i)), false);
    }

    public static void Is(feP fep, EM em) {
        Is(fep, em, 0);
    }

    private void vDE(com.bytedance.sdk.openadsdk.component.eV.Is is) {
        jT.Is((Da) new Is(is), 5);
    }

    public static void Is(feP fep, final EM em, final int i) {
        String OooOOo = fep.Zs().OooOOo();
        if (!TextUtils.isEmpty(OooOOo)) {
            nO EM2 = com.bytedance.sdk.openadsdk.VH.EM.Is(OooOOo).Is(fep.Zs().SJowARcXwM()).vDE(fep.Zs().OooOo()).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is()));
            if (i > 0) {
                EM2.Eq(2).Is((com.bytedance.sdk.component.eV.Da) new com.bytedance.sdk.component.eV.Da() {
                    public Bitmap Is(Bitmap bitmap) {
                        return com.bytedance.sdk.component.adexpress.EM.Is.Is(uQ.Is(), bitmap, i);
                    }
                });
            } else {
                EM2.Eq(1);
            }
            EM2.Is((YWK) new com.bytedance.sdk.openadsdk.VH.vDE(fep, OooOOo, new YWK() {
                public void Is(int i, String str, @Nullable Throwable th) {
                }

                public void Is(PLq pLq) {
                    EM em;
                    if (pLq != null && pLq.vDE() != null && pLq.Eq() != null && (em = em) != null) {
                        em.Is(pLq.vDE());
                    }
                }
            }));
        }
    }

    public boolean vDE(feP fep) {
        if (fep == null || fep.ki() == null || fep.ki().size() == 0 || TextUtils.isEmpty(fep.ki().get(0).Is())) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.YWK ywk = fep.ki().get(0);
        return Is(ywk.Is(), ywk.bTR());
    }

    public String vDE() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            return C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0o(name, RemoteSettings.FORWARD_SLASH_STRING), vDE, RemoteSettings.FORWARD_SLASH_STRING);
        }
        return C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0o(name, RemoteSettings.FORWARD_SLASH_STRING), Is, RemoteSettings.FORWARD_SLASH_STRING);
    }

    public void Is(final AdSlot adSlot) {
        if (adSlot != null && TextUtils.isEmpty(adSlot.getBidAdm())) {
            AtomicInteger atomicInteger = this.bTR.get(adSlot.getCodeId());
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger(0);
            }
            if (atomicInteger.get() + Eq(adSlot) <= 0) {
                atomicInteger.incrementAndGet();
                this.bTR.put(adSlot.getCodeId(), atomicInteger);
                final zN zNVar = new zN();
                zNVar.Is(Zgl.vDE());
                Xfp xfp = new Xfp();
                xfp.PLq = zNVar;
                xfp.EM = 2;
                xfp.VH = 2;
                this.eV.Is(adSlot, xfp, 3, new ySz.Is() {
                    public void Is(int i, String str) {
                        rJU.this.vDE(adSlot);
                    }

                    public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, com.bytedance.sdk.openadsdk.core.model.Eq eq) {
                        if (is == null || is.eV() == null || is.eV().size() == 0) {
                            eq.Is(-3);
                            com.bytedance.sdk.openadsdk.core.model.Eq.Is(eq);
                            return;
                        }
                        feP fep = is.eV().get(0);
                        if (fep != null && fep.Xfp()) {
                            com.bytedance.sdk.openadsdk.component.eV.Is is2 = new com.bytedance.sdk.openadsdk.component.eV.Is(fep.aqf(), fep, is);
                            rJU.this.Is(is2);
                            com.bytedance.sdk.openadsdk.component.EM.Is.Is(is2.vDE(), 1, zNVar);
                            rJU.this.vDE(adSlot);
                        } else if (feP.eV(fep)) {
                            rJU.this.Is(fep, adSlot, zNVar, is);
                        } else {
                            rJU.this.vDE(fep, adSlot, zNVar, is);
                        }
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(@NonNull feP fep, AdSlot adSlot, zN zNVar, com.bytedance.sdk.openadsdk.core.model.Is is) {
        final int aqf = fep.aqf();
        final feP fep2 = fep;
        final com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
        final zN zNVar2 = zNVar;
        final AdSlot adSlot2 = adSlot;
        Is(fep, adSlot, zNVar, (Eq) new Eq() {
            public void Is() {
                com.bytedance.sdk.openadsdk.component.eV.Is is = new com.bytedance.sdk.openadsdk.component.eV.Is(aqf, fep2, is2);
                rJU.this.Is(is);
                com.bytedance.sdk.openadsdk.component.EM.Is.Is(is.vDE(), 1, zNVar2);
                rJU.this.vDE(adSlot2);
            }

            public void Is(int i, String str) {
                rJU.this.vDE(adSlot2);
            }
        });
    }

    public void Is(@NonNull feP fep, AdSlot adSlot, zN zNVar, Eq eq) {
        final Zgl vDE2 = Zgl.vDE();
        final int aqf = fep.aqf();
        Wja3o2vx62 Zs = fep.Zs();
        String OooO = Zs.OooO();
        String HISPj7KHQ7 = Zs.HISPj7KHQ7();
        if (TextUtils.isEmpty(HISPj7KHQ7)) {
            HISPj7KHQ7 = eV.Is(OooO);
        }
        final File Is2 = com.bytedance.sdk.openadsdk.component.bTR.Is.Is(HISPj7KHQ7);
        if (Is2.exists()) {
            com.bytedance.sdk.openadsdk.component.bTR.Is.Is(Is2);
            Is(aqf);
            long EM2 = vDE2.EM();
            if (zNVar != null) {
                zNVar.Is(EM2);
                zNVar.Is(1);
            }
            eq.Is();
            Is(fep, (EM) null);
        } else if (!uQ.EM().DaZ(String.valueOf(aqf)) || ID.EM(uQ.Is())) {
            com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is3 = feP.Is(Is2.getParent(), fep);
            Is3.Is("material_meta", fep);
            Is3.Is("ad_slot", adSlot);
            final feP fep2 = fep;
            final zN zNVar2 = zNVar;
            final Eq eq2 = eq;
            com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is3, new C3799HISPj7KHQ7() {
                public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                    rJU.this.Is(aqf);
                    long EM2 = vDE2.EM();
                    com.bytedance.sdk.openadsdk.component.EM.Is.vDE(fep2, EM2, true);
                    zN zNVar = zNVar2;
                    if (zNVar != null) {
                        zNVar.Is(EM2);
                        zNVar2.Is(2);
                    }
                    eq2.Is();
                    rJU.Is(fep2, (EM) null);
                }

                public void vDE(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                }

                public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i, String str) {
                    long EM2 = vDE2.EM();
                    com.bytedance.sdk.openadsdk.component.EM.Is.vDE(fep2, EM2, false);
                    zN zNVar = zNVar2;
                    if (zNVar != null) {
                        zNVar.Is(EM2);
                    }
                    eq2.Is(i, str);
                    try {
                        if (Is2.exists() && Is2.isFile()) {
                            bTR.Eq(Is2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } else {
            eq.Is(100, "OnlyWifi");
        }
    }

    public void Is(feP fep, zN zNVar, vDE vde) {
        final Zgl vDE2 = Zgl.vDE();
        final int aqf = fep.aqf();
        com.bytedance.sdk.openadsdk.core.model.YWK ywk = fep.ki().get(0);
        String bTR2 = ywk.bTR();
        String Is2 = ywk.Is();
        int vDE3 = ywk.vDE();
        int Eq2 = ywk.Eq();
        String Is3 = TextUtils.isEmpty(bTR2) ? eV.Is(Is2) : bTR2;
        if (!TextUtils.isEmpty(Is3)) {
            File vDE4 = com.bytedance.sdk.openadsdk.component.bTR.Is.vDE(Is3);
            if (Is(Is2, bTR2)) {
                Eq(aqf);
                long EM2 = vDE2.EM();
                if (zNVar != null) {
                    zNVar.Is(EM2);
                    zNVar.Is(1);
                }
                vde.Is((com.bytedance.sdk.openadsdk.ID.Is.vDE) null);
                return;
            }
            com.bytedance.sdk.openadsdk.ID.Is is = new com.bytedance.sdk.openadsdk.ID.Is(Is2, ywk.bTR());
            final feP fep2 = fep;
            final zN zNVar2 = zNVar;
            final vDE vde2 = vde;
            com.bytedance.sdk.openadsdk.utils.uQ.Is(is, vDE3, Eq2, new uQ.Is() {
                public void Is(@NonNull com.bytedance.sdk.openadsdk.ID.Is.vDE vde) {
                    if (vde.eV()) {
                        rJU.this.Eq(aqf);
                        long EM2 = vDE2.EM();
                        com.bytedance.sdk.openadsdk.component.EM.Is.Is(fep2, EM2, true);
                        zN zNVar = zNVar2;
                        if (zNVar != null) {
                            zNVar.Is(EM2);
                            zNVar2.Is(2);
                        }
                        vde2.Is(vde);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.EM.Is.Is(fep2, vDE2.EM(), false);
                    vde2.Is();
                }

                public void Is() {
                    com.bytedance.sdk.openadsdk.component.EM.Is.Is(fep2, vDE2.EM(), false);
                    vde2.Is();
                }
            }, vDE4.getParent());
        } else if (vde != null) {
            vde.Is();
        }
    }

    public void Is(int i) {
        com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public void Is(com.bytedance.sdk.openadsdk.component.eV.Is is) {
        if (is.vDE() != null && !feP.bTR(is.vDE()) && !is.vDE().ij()) {
            long FfN = is.vDE().FfN();
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is("tt_openad", "material_expiration_time" + is.Is(), Long.valueOf(FfN));
            vDE(is);
        }
    }

    @Nullable
    public String Is(feP fep) {
        if (!(fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooO()))) {
            String OooO = fep.Zs().OooO();
            String HISPj7KHQ7 = fep.Zs().HISPj7KHQ7();
            if (TextUtils.isEmpty(HISPj7KHQ7)) {
                HISPj7KHQ7 = eV.Is(OooO);
            }
            File Is2 = com.bytedance.sdk.openadsdk.component.bTR.Is.Is(HISPj7KHQ7);
            if (Is2.exists() && Is2.isFile()) {
                return Is2.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean Is(String str, String str2) {
        boolean z;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = eV.Is(str);
            }
            File vDE2 = com.bytedance.sdk.openadsdk.component.bTR.Is.vDE(str2);
            InputStream Is2 = com.bytedance.sdk.openadsdk.VH.EM.Is(str, str2);
            if (Is2 != null) {
                try {
                    Is2.close();
                } catch (IOException e) {
                    com.bytedance.sdk.component.utils.ySz.Eq("TTAppOpenAdCacheManager", e.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.VH.EM.Is(str, str2, vDE2.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.VH.EM.vDE()) {
                    file = new File(vDE2.getPath());
                } else {
                    file = new File(vDE2.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.ySz.Eq("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(1:26)(4:12|(5:14|15|16|21|17)|20|27)) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000a */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0029 A[Catch:{ all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is() {
        /*
            r4 = this;
            java.lang.String r0 = "tt_openad_materialMeta"
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is(r0)     // Catch:{ all -> 0x000a }
            java.lang.String r0 = "tt_openad"
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is(r0)     // Catch:{ all -> 0x000a }
        L_0x000a:
            android.content.Context r0 = r4.rJU     // Catch:{ all -> 0x0035 }
            java.io.File r0 = r0.getCacheDir()     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0035
            boolean r1 = r0.exists()     // Catch:{ all -> 0x0035 }
            if (r1 == 0) goto L_0x0035
            boolean r1 = r0.isDirectory()     // Catch:{ all -> 0x0035 }
            if (r1 == 0) goto L_0x0035
            com.bytedance.sdk.openadsdk.component.rJU$9 r1 = new com.bytedance.sdk.openadsdk.component.rJU$9     // Catch:{ all -> 0x0035 }
            r1.<init>()     // Catch:{ all -> 0x0035 }
            java.io.File[] r0 = r0.listFiles(r1)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0035
            int r1 = r0.length     // Catch:{ all -> 0x0035 }
            r2 = 0
        L_0x002b:
            if (r2 >= r1) goto L_0x0035
            r3 = r0[r2]     // Catch:{ all -> 0x0035 }
            com.bytedance.sdk.component.utils.bTR.Eq(r3)     // Catch:{ all -> 0x0032 }
        L_0x0032:
            int r2 = r2 + 1
            goto L_0x002b
        L_0x0035:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.rJU.Is():void");
    }
}
