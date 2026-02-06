package com.bytedance.sdk.openadsdk.core.nO.EM;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.EM;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.EM.Is;
import com.bytedance.sdk.openadsdk.core.nO.Is.vDE;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE implements YWK, Is.C0083Is {
    protected static int Is = 8;
    private float Bm;
    private String Da;
    private long Dv;
    private final feP EM;
    private final Activity Eq;
    private long ID;
    private com.bytedance.sdk.openadsdk.core.nO.bTR.Is PLq;
    /* access modifiers changed from: private */
    public JSONObject VH;
    private float YWK;
    private String bTR;
    private String eAq;
    private final com.bytedance.sdk.openadsdk.core.nO.Da.Is eV;
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.core.nO.bTR.vDE nO;
    private String rJU;
    private float sWS;
    private float uQ;
    private Is vDE;
    private View vZ;
    private boolean ySz = true;

    public vDE(Activity activity, feP fep, com.bytedance.sdk.openadsdk.core.nO.Da.Is is, String str, com.bytedance.sdk.openadsdk.core.nO.bTR.vDE vde) {
        this.Eq = activity;
        this.eAq = str;
        this.EM = fep;
        this.nO = vde;
        this.eV = is;
    }

    private void vDE() {
        int tm = this.EM.tm();
        if (tm == 2 || tm == 3) {
            if (tm == 3) {
                String iM = this.EM.iM();
                if (!TextUtils.isEmpty(iM) && iM.contains("play.google.com/store")) {
                    if (EM.Is(this.Eq, iM, iM.substring(iM.indexOf("?id=") + 4), this.eAq, this.EM)) {
                        return;
                    }
                }
            }
            Activity activity = this.Eq;
            feP fep = this.EM;
            int Is2 = sp.Is(this.eAq);
            String str = this.eAq;
            Tf.Is(activity, fep, Is2, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.Eq.Is) null, str, bTR.Is(this.Eq, str), true, 0);
        } else if (tm == 4) {
            bTR.Is(this.Eq, this.eAq).Eq(this.EM);
        } else if (tm == 5) {
            sp.vDE(this.Eq, this.EM.Sau());
        }
    }

    public void Is() {
        if (this.EM == null) {
            this.nO.Is(1, "material is null", "net");
        } else if (this.eV == null) {
            this.nO.Is(1, "material ugen template is null", "net");
        } else {
            this.vDE = new Is(this.Eq);
            this.Da = this.eV.Eq();
            this.rJU = this.eV.Is();
            this.bTR = this.eV.vDE();
            this.VH = this.EM.FWH();
            this.nO.Is(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
            com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.Da, this.rJU, this.bTR, "", (vDE.Is) new vDE.Is() {
                public void Is(JSONObject jSONObject, String str) {
                    vDE vde = vDE.this;
                    vde.Is(jSONObject, vde.VH);
                    vDE.this.nO.vDE(str);
                }

                public void Is(int i, String str, String str2) {
                    vDE.this.nO.Is(i, str, str2);
                }
            });
        }
    }

    public void Is(View view) {
        this.vZ = view;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.nO.bTR.Is is) {
        this.PLq = is;
    }

    /* access modifiers changed from: private */
    public void Is(JSONObject jSONObject, JSONObject jSONObject2) {
        this.vDE.Is((Is.C0083Is) this);
        this.vDE.Is((YWK) this);
        this.nO.Is();
        this.vDE.Is(jSONObject, jSONObject2, (com.bytedance.sdk.openadsdk.core.nO.bTR.EM) new com.bytedance.sdk.openadsdk.core.nO.bTR.EM() {
            public void Is(int i, String str) {
                if (vDE.this.nO != null) {
                    vDE.this.nO.Is(i, str);
                }
            }

            public void Is(Eq<View> eq) {
                if (vDE.this.nO != null) {
                    vDE.this.nO.Is(eq);
                }
            }
        });
    }

    public void Is(vZ vZVar) {
        String optString = vZVar.Eq().optString("type");
        optString.getClass();
        char c = 65535;
        switch (optString.hashCode()) {
            case -314498168:
                if (optString.equals(ShareConstants.WEB_DIALOG_PARAM_PRIVACY)) {
                    c = 0;
                    break;
                }
                break;
            case 94756344:
                if (optString.equals("close")) {
                    c = 1;
                    break;
                }
                break;
            case 1820422063:
                if (optString.equals("creative")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.Eq != null && !TextUtils.isEmpty(uQ.EM().Tf())) {
                    TTWebsiteActivity.Is(this.Eq, this.EM, this.eAq);
                    return;
                }
                return;
            case 1:
                com.bytedance.sdk.openadsdk.core.nO.bTR.Is is = this.PLq;
                if (is != null) {
                    is.vDE();
                    return;
                }
                return;
            case 2:
                if (this.Eq != null && this.EM != null) {
                    vDE();
                    Activity activity = this.Eq;
                    if (activity instanceof com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) {
                        ((com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) activity).rJU();
                    }
                    Is(vZVar, this.EM);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void Is(vZ vZVar, feP fep) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", (double) this.Bm);
            jSONObject.put("down_y", (double) this.sWS);
            jSONObject.put("down_time", this.ID);
            jSONObject.put("up_x", (double) this.YWK);
            jSONObject.put("up_y", (double) this.uQ);
            jSONObject.put("up_time", this.Dv);
            View PLq2 = vZVar.Is().PLq();
            int i = 1;
            if (PLq2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                PLq2.getLocationOnScreen(iArr);
                jSONObject2.put("width", (double) ((float) PLq2.getWidth()));
                jSONObject2.put("height", (double) ((float) PLq2.getHeight()));
                jSONObject2.put("left", (double) ((float) iArr[0]));
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, (double) ((float) iArr[1]));
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.vZ;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.vZ.getWidth());
                jSONObject.put("button_height", this.vZ.getHeight());
            }
            View findViewById = this.Eq.findViewById(16908290);
            if (findViewById != null) {
                int[] iArr3 = new int[2];
                findViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", findViewById.getWidth());
                jSONObject.put("height", findViewById.getHeight());
            }
            jSONObject.put("click_area_type", vZVar.Is().JB());
            jSONObject.put("brick_id", vZVar.Is().Tf());
            jSONObject.put("endcard_id", this.rJU);
            jSONObject.put("click_scence", 2);
            if (!this.ySz) {
                i = 2;
            }
            jSONObject.put("user_behavior_type", i);
            com.bytedance.sdk.openadsdk.core.nO.bTR.Is is = this.PLq;
            if (is != null) {
                jSONObject.put("endcard_type", is.Is());
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, this.eAq, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void Is(Eq eq, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ID = System.currentTimeMillis();
            this.Bm = motionEvent.getRawX();
            this.sWS = motionEvent.getRawY();
            this.ySz = true;
        } else if (action == 1) {
            this.YWK = motionEvent.getRawX();
            this.uQ = motionEvent.getRawY();
            if (Math.abs(this.YWK - this.Bm) >= ((float) Is) || Math.abs(this.uQ - this.sWS) >= ((float) Is)) {
                this.ySz = false;
            }
            this.Dv = System.currentTimeMillis();
        } else if (action == 2) {
            if (Math.abs(motionEvent.getRawX() - this.Bm) >= ((float) Is) || Math.abs(motionEvent.getRawY() - this.sWS) >= ((float) Is)) {
                this.ySz = false;
            }
        }
    }
}
