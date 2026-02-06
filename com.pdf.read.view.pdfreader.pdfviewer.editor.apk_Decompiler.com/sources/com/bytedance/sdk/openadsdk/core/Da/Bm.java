package com.bytedance.sdk.openadsdk.core.Da;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.bTR.vDE.Is;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.VH.vDE;
import com.bytedance.sdk.openadsdk.core.model.aW;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.Eq;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;

public class Bm {
    /* access modifiers changed from: private */
    public static void EM(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    String Is = Eq.Is(optString, str);
                    File Is2 = Is(Is);
                    if (Is2 == null || !Is2.exists() || Is2.length() <= 0) {
                        Eq(Is);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static void Eq(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    String Is = Eq.Is(optString, str);
                    File Is2 = Is(Is);
                    if (Is2 == null || !Is2.exists() || Is2.length() <= 0) {
                        Eq(Is);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public static void Is(final feP fep) {
        jT.vDE((Da) new Da("preloadStaticRes") {
            public void run() {
                aW YOp;
                aW.Is rJU;
                feP fep = fep;
                if (fep != null && (YOp = fep.YOp()) != null && (rJU = YOp.rJU()) != null) {
                    String AE = vZ.eC().AE();
                    Bm.Is(fep, rJU.Is(), AE);
                    Bm.Eq(rJU.vDE(), AE);
                    Bm.EM(rJU.Eq(), AE);
                }
            }
        });
    }

    public static boolean vDE(feP fep) {
        aW YOp;
        if (fep == null || (YOp = fep.YOp()) == null || YOp.rJU() == null) {
            return false;
        }
        return true;
    }

    public static void Is(feP fep, JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    String Is = Eq.Is(optString, str);
                    String Is2 = eV.Is(Is);
                    InputStream Is3 = EM.Is(Is, Is2);
                    if (Is3 != null) {
                        try {
                            Is3.close();
                        } catch (IOException unused) {
                        }
                    } else {
                        EM.Is(Is).Eq(1).Is(Is2).Is(new vDE(fep, Is, new YWK() {
                            public void Is(int i, String str, @Nullable Throwable th) {
                            }

                            public void Is(PLq pLq) {
                                pLq.Is();
                            }
                        }), 4);
                    }
                }
            }
        }
    }

    public static InputStream vDE(String str) {
        File Is = Is(str);
        if (Is != null && Is.exists() && Is.length() > 0) {
            try {
                return new FileInputStream(Is);
            } catch (Throwable th) {
                ySz.Eq("ExpressStaticResPreload", th.getMessage());
            }
        }
        return null;
    }

    private static void Eq(String str) {
        File Is = Is(str);
        if (Is != null) {
            File file = new File(Is + ".tmp");
            Is EM = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().EM();
            EM.Is(8);
            EM.Is("preloadStaticRes");
            EM.vDE(str);
            EM.Is(Is.getParent(), Is.getName());
            com.bytedance.sdk.component.bTR.vDE Is2 = EM.Is();
            if (Is2 == null || !Is2.rJU() || Is2.eV() == null || !Is2.eV().exists()) {
                if (Is.exists()) {
                    try {
                        Is.delete();
                    } catch (Throwable th) {
                        ySz.Eq("ExpressStaticResPreload", th.getMessage());
                    }
                }
                if (file.exists()) {
                    try {
                        file.delete();
                    } catch (Throwable th2) {
                        ySz.Eq("ExpressStaticResPreload", th2.getMessage());
                    }
                }
            } else {
                ySz.Is("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            }
        }
    }

    public static File Is(String str) {
        String str2;
        String Is = eV.Is(str);
        if (Is == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            str2 = C2371HISPj7KHQ7.OyIbF7L6XB(name, "/express_static_res/");
        } else {
            str2 = C2371HISPj7KHQ7.OyIbF7L6XB(name, "/express_static_res/");
        }
        return bTR.Is(uQ.Is(), com.bytedance.sdk.openadsdk.multipro.vDE.Eq(), str2, Is);
    }
}
