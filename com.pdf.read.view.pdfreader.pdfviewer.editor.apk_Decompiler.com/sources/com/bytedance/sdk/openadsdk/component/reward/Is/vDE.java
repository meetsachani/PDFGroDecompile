package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.model.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class vDE {
    private static final SparseArray<WeakReference<feP>> Is = new SparseArray<>();

    public static void Is(Is is, Intent intent, Bundle bundle) {
        Is(intent, is);
        Is(bundle, is);
    }

    public static feP Is(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        feP fep = null;
        if (!com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is vDE = DaZ.Is().vDE(DaZ.Is(intent));
            if (vDE != null) {
                fep = vDE.sWS();
            }
            if (vde != null) {
                vde.Is(bundle);
            }
            DaZ.Is().eV();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    fep = Is.Eq(new JSONObject(stringExtra)).sWS();
                }
            } catch (Exception e) {
                ySz.Is("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                WeakReference weakReference = Is.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    fep = (feP) weakReference.get();
                }
            } catch (Throwable th) {
                ySz.Is("TTAD.RFDM", "", th);
            }
        }
        if (fep != null) {
            fep.Is(fep.Zc(), 7);
        }
        return fep;
    }

    public static void Is(Intent intent, Is is) {
        if (intent != null) {
            boolean z = false;
            is.iEF.Eq(intent.getBooleanExtra("video_is_cached", false));
            is.UYW = intent.getStringExtra("multi_process_listener_key");
            if (intent.getIntExtra("orientation_angle", 0) == 3) {
                z = true;
            }
            is.pM = z;
        }
    }

    public static void Is(Bundle bundle, Is is) {
        if (bundle != null) {
            is.UYW = bundle.getString("multi_process_listener_key");
            is.iEF.Eq(bundle.getBoolean("video_is_cached", false));
            is.sO = bundle.getBoolean("is_mute");
            if (bundle.getLong("video_current") > 0) {
                is.iEF.vDE(bundle.getLong("video_current", 0));
            }
            is.Is(bundle.getBoolean("has_show_skip_btn"));
        }
    }

    public static void Is(Is is, Bundle bundle) {
        if (bundle != null) {
            try {
                feP fep = is.vDE;
                Is.append(fep.hashCode(), new WeakReference(fep));
                bundle.putInt("meta_tmp", fep.hashCode());
                bundle.putString("multi_process_listener_key", is.UYW);
                bundle.putBoolean("video_is_cached", is.iEF.by());
                bundle.putLong("video_current", is.iEF.eAq());
                bundle.putBoolean("is_mute", is.sO);
                bundle.putBoolean("has_show_skip_btn", is.lc);
            } catch (Throwable th) {
                ySz.Is("TTAD.RFDM", "onSaveInstanceState: ", th);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.Is r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L_0x0008
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L_0x001d
        L_0x0008:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch:{ Exception -> 0x0015 }
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch:{ Exception -> 0x0015 }
            int r3 = r3.getRotation()     // Catch:{ Exception -> 0x0015 }
            goto L_0x001e
        L_0x0015:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.ySz.Is(r0, r1, r3)
        L_0x001d:
            r3 = 0
        L_0x001e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()
            if (r3 == 0) goto L_0x0044
            org.json.JSONObject r3 = r5.uQ()
            if (r3 != 0) goto L_0x0035
            return
        L_0x0035:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L_0x0044:
            com.bytedance.sdk.openadsdk.core.DaZ r3 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            r3.eV()
            com.bytedance.sdk.openadsdk.core.DaZ r3 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            int r3 = r3.Is((com.bytedance.sdk.openadsdk.core.model.Is) r5)
            java.lang.String r4 = "meta_index"
            r2.putExtra(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.vDE.Is(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.Is, java.lang.String):void");
    }

    public static void Is(feP fep, Intent intent, Bundle bundle) {
        if (bundle != null && fep != null) {
            try {
                Is.append(fep.hashCode(), new WeakReference(fep));
                bundle.putInt("meta_tmp", fep.hashCode());
                if (intent != null) {
                    bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                    bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
                }
            } catch (Throwable th) {
                ySz.Is("TTAD.RFDM", "onSaveInstanceState: ", th);
            }
        }
    }
}
