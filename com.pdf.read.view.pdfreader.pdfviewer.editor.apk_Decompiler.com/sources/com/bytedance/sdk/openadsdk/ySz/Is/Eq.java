package com.bytedance.sdk.openadsdk.ySz.Is;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.bTR.vDE.vDE;
import com.bytedance.sdk.component.utils.YWK;
import com.bytedance.sdk.component.utils.vW;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.ySz.vDE.Is;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Eq {
    private static volatile Eq Is;
    private String EM;
    private String Eq;
    private final Set<String> eV = Collections.synchronizedSet(new HashSet());
    private String vDE;

    private String EM() {
        if (TextUtils.isEmpty(this.vDE)) {
            try {
                File file = new File(uQ.Is().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.vDE = file.getAbsolutePath();
            } catch (Throwable th) {
                ySz.Eq("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.vDE;
    }

    /* access modifiers changed from: private */
    public void Eq() {
        jT.Is((Da) new Da("pag_plb_res_check") {
            public void run() {
                Is vDE = Is.vDE(EM.vDE("pag_plb_config", "model", ""));
                if (vDE != null) {
                    Eq.this.Is(vDE, (Is) null, 0);
                }
            }
        });
    }

    private String eV() {
        if (TextUtils.isEmpty(this.Eq)) {
            StringBuilder sb = new StringBuilder();
            sb.append(EM());
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, File.separator, "common");
            File file = new File(OooO0oO);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.Eq = OooO0oO;
        }
        return this.Eq;
    }

    private String rJU() {
        if (TextUtils.isEmpty(this.EM)) {
            StringBuilder sb = new StringBuilder();
            sb.append(EM());
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, File.separator, "pregames");
            File file = new File(OooO0oO);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.EM = OooO0oO;
        }
        return this.EM;
    }

    public void vDE() {
        if (VH.Is() && com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_enable", 0) == 1) {
            long currentTimeMillis = System.currentTimeMillis() - EM.Is("pag_plb_config", "last_update_time", 0);
            final String Is2 = com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res", "");
            long Is3 = (long) com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_fetch_interval", 3600000);
            if (Is3 <= 0 || Is3 > 259200000) {
                Is3 = 3600000;
            }
            if (currentTimeMillis >= Is3 && !TextUtils.isEmpty(Is2)) {
                int Is4 = com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_delay_fetch_time", 0);
                if (Is4 <= 0) {
                    vDE(Is2);
                } else {
                    Bm.vDE().postDelayed(new Runnable() {
                        public void run() {
                            Eq.this.vDE(Is2);
                        }
                    }, (long) Is4);
                }
            }
        }
    }

    private static String Eq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("?");
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(lastIndexOf + 1);
    }

    public static Eq Is() {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    /* access modifiers changed from: private */
    public void vDE(final String str) {
        jT.Is((Da) new Da("pag_plb_update_config") {
            public void run() {
                vDE Eq = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
                try {
                    Eq.vDE(com.bytedance.sdk.openadsdk.Da.EM.Is(Eq, str));
                    com.bytedance.sdk.component.bTR.vDE Is2 = Eq.Is();
                    if (Is2 != null && Is2.rJU()) {
                        String EM = Is2.EM();
                        Is vDE2 = Is.vDE(EM);
                        EM.Is("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                        if (vDE2 != null) {
                            Is vDE3 = Is.vDE(EM.vDE("pag_plb_config", "model", ""));
                            if (vDE3 != null) {
                                if (vDE2.Is().equals(vDE3.Is())) {
                                    return;
                                }
                            }
                            EM.Is("pag_plb_config", "model", EM);
                            Eq.this.Is(vDE2, vDE3, 1);
                        }
                    }
                } catch (Exception e) {
                    ySz.Eq("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public void Is(Map<String, String> map) {
        File[] listFiles;
        if (VH.Is() && com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_enable", 0) == 1) {
            String rJU = rJU();
            if (!TextUtils.isEmpty(rJU)) {
                File file = new File(rJU);
                if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2 != null) {
                            try {
                                File Is2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is(file2);
                                if (Is2 != null && Is2.exists()) {
                                    map.put(file2.getName(), Is2.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int Is3 = com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_delay_fetch_time", 0);
            if (Is3 <= 0) {
                Eq();
            } else {
                Bm.vDE().postDelayed(new Runnable() {
                    public void run() {
                        Eq.this.Eq();
                    }
                }, (long) Is3);
            }
        }
    }

    /* access modifiers changed from: private */
    public synchronized void Is(Is is, @Nullable Is is2, int i) {
        List<Is.C0094Is> list = null;
        Is(is.vDE(), is2 == null ? null : is2.vDE(), 1, i);
        List<Is.C0094Is> Eq2 = is.Eq();
        if (is2 != null) {
            list = is2.Eq();
        }
        Is(Eq2, list, 2, i);
    }

    private void Is(@Nullable List<Is.C0094Is> list, @Nullable List<Is.C0094Is> list2, int i, int i2) {
        if (list != null && !list.isEmpty()) {
            String eV2 = i == 1 ? eV() : rJU();
            for (Is.C0094Is next : list) {
                String Is2 = next.Is();
                String Is3 = YWK.Is(Is2);
                if (!TextUtils.isEmpty(Is3)) {
                    if (i == 1) {
                        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(Is3);
                        OooOO0O.append(Eq(Is2));
                        Is3 = OooOO0O.toString();
                    }
                    String str = Is3;
                    File file = new File(eV2, str);
                    boolean exists = file.exists();
                    if (i2 == 1) {
                        if (exists && list2 != null && list2.contains(next)) {
                            com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Eq(file);
                        }
                    } else if (exists) {
                    }
                    Is(Is2, eV2, str, i, file, exists);
                }
            }
        }
    }

    private void Is(String str, String str2, String str3, int i, File file, boolean z) {
        String str4;
        String str5 = str;
        String str6 = str3;
        int i2 = i;
        if (!this.eV.contains(str)) {
            if (i2 == 2) {
                str4 = C2371HISPj7KHQ7.OyIbF7L6XB(str3, ".zip");
            } else {
                str4 = z ? "tmp".concat(String.valueOf(str3)) : str6;
            }
            this.eV.add(str);
            com.bytedance.sdk.component.bTR.vDE.Is EM2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().EM();
            EM2.vDE(str);
            String str7 = str2;
            EM2.Is(str2, str4);
            final com.bytedance.sdk.component.bTR.vDE Is2 = EM2.Is();
            this.eV.remove(str);
            if (Is2 == null || !Is2.rJU() || Is2.eV() == null || !Is2.eV().exists()) {
                File file2 = new File(C0810OooO0o.OooOO0O(C2371HISPj7KHQ7.OooOO0O(str2), File.separator, str3, ".tmp"));
                if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused) {
                    }
                }
            } else if (i2 == 2) {
                final boolean z2 = z;
                final File file3 = file;
                final String str8 = str2;
                final String str9 = str3;
                final int i3 = i;
                final String str10 = str;
                jT.vDE((Da) new Da("downloadZip") {
                    public void run() {
                        try {
                            if (z2) {
                                file3.delete();
                            }
                            String str = str8 + File.separator + str9;
                            vW.Is(Is2.eV().getAbsolutePath(), str);
                            File file = new File(str);
                            File Is2 = com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is(file);
                            if (Is2 != null && Is2.exists()) {
                                com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Eq().put(file.getName(), Is2.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.vDE(file);
                        } catch (Throwable th) {
                            ySz.Eq("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i3), ", url=", str10);
                        }
                        try {
                            Is2.eV().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else if (z) {
                file.delete();
                Is2.eV().renameTo(file);
            }
        }
    }

    public WebResourceResponse Is(String str) {
        if (VH.Is() && com.bytedance.sdk.openadsdk.feP.Is.Is("plb_res_enable", 0) == 1) {
            String Is2 = YWK.Is(str);
            if (TextUtils.isEmpty(Is2)) {
                return null;
            }
            String eV2 = eV();
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(Is2);
            OooOO0O.append(Eq(str));
            File file = new File(eV2, OooOO0O.toString());
            if (file.exists()) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                    if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                        return null;
                    }
                    return new WebResourceResponse(mimeTypeFromExtension, C.UTF8_NAME, new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
