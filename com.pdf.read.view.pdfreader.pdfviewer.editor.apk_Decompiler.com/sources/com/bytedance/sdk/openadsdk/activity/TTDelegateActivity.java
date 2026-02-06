package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.openadsdk.Eq.Eq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.tool.Is;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class TTDelegateActivity extends TTBaseActivity {
    /* access modifiers changed from: private */
    public static final Map<String, bTR.Is> EM = C0810OooO0o.OooOOO0();
    /* access modifiers changed from: private */
    public SSI Eq;
    feP Is = null;
    private Intent vDE;

    private void Eq() {
        String TO;
        String Is2;
        String str;
        int intExtra = this.vDE.getIntExtra("type", 0);
        if (intExtra == 1) {
            return;
        }
        if (intExtra != 6) {
            finish();
            return;
        }
        if (vDE.Eq()) {
            TO = this.vDE.getStringExtra("ext_info");
            Is2 = this.vDE.getStringExtra("filter_words");
            str = this.vDE.getStringExtra("creative_info");
        } else {
            if (this.Is == null) {
                this.Is = DaZ.Is().Is(DaZ.Is(this.vDE));
            }
            feP fep = this.Is;
            if (fep == null) {
                finish();
                return;
            }
            TO = fep.TO();
            Is2 = Is.Is(this.Is.bx());
            str = "";
        }
        Is(TO, Is2, this.vDE.getStringExtra("closed_listener_key"), str, this.Is);
    }

    private void vDE() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!Bm.eV()) {
            finish();
            return;
        }
        vDE();
        this.vDE = getIntent();
        if (uQ.Is() == null) {
            uQ.vDE(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        SSI ssi = this.Eq;
        if (ssi != null) {
            ssi.vDE();
        }
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (uQ.Is() == null) {
            uQ.vDE(this);
        }
        setIntent(intent);
        this.vDE = intent;
    }

    public void onResume() {
        super.onResume();
        SSI ssi = this.Eq;
        if ((ssi == null || ((Eq) ssi).Is == null || !((Eq) ssi).Is.isShowing()) && this.vDE != null) {
            Eq();
        }
    }

    public static void Is(feP fep, String str, bTR.Is is) {
        if (fep != null) {
            Intent intent = new Intent(uQ.Is(), TTDelegateActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("type", 6);
            intent.putExtra("closed_listener_key", str);
            if (vDE.Eq()) {
                intent.putExtra("ext_info", fep.TO());
                intent.putExtra("filter_words", Is.Is(fep.bx()));
                intent.putExtra("creative_info", fep.FWH().toString());
            } else {
                intent.putExtra("meta_index", DaZ.Is().Is(fep));
            }
            if (is != null) {
                if (vDE.Eq()) {
                    VH.vDE().Is(str, is);
                } else {
                    EM.put(str, is);
                }
            }
            com.bytedance.sdk.component.utils.vDE.Is(uQ.Is(), intent, (vDE.C0060vDE) null);
        }
    }

    public static void Is(feP fep, String str) {
        Is(fep, str, (bTR.Is) null);
    }

    private void Is(String str, String str2, final String str3, String str4, feP fep) {
        if (!(str2 == null || str == null || this.Eq != null)) {
            Eq eq = new Eq(this, str, Is.Is(str2), str4, fep);
            this.Eq = eq;
            eq.Is(str3);
            this.Eq.Is(new SSI.Is() {
                public void Is(int i, String str) {
                    bTR.Is eV;
                    if (TTDelegateActivity.EM != null && TTDelegateActivity.EM.size() > 0 && !TextUtils.isEmpty(str3) && !com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                        bTR.Is is = (bTR.Is) TTDelegateActivity.EM.get(str3);
                        if (is != null) {
                            is.Is();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (eV = VH.vDE().eV(str3)) != null) {
                        eV.Is();
                        VH.vDE().rJU(str3);
                    }
                    TTDelegateActivity.this.Is(str3);
                    TTDelegateActivity.this.finish();
                }

                public void Is() {
                    if (!((Eq) TTDelegateActivity.this.Eq).Eq()) {
                        TTDelegateActivity.this.Is(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((Eq) TTDelegateActivity.this.Eq).Is(false);
                }
            });
        }
        SSI ssi = this.Eq;
        if (ssi != null) {
            ssi.Is();
        }
    }

    /* access modifiers changed from: private */
    public void Is(String str) {
        Map<String, bTR.Is> map = EM;
        if (map != null && !TextUtils.isEmpty(str)) {
            map.remove(str);
            if (sWS.EM()) {
                map.size();
            }
        }
    }
}
