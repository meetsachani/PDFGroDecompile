package com.bytedance.sdk.openadsdk.EM;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Is;
import com.bytedance.sdk.openadsdk.EM.Is.EM;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.bTR.vDE;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.Xfp;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.ironsource.m5;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {
    public static void Da(feP fep, String str, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, "click_playable_button", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("pag_json_data", jSONObject.toString());
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    private static void EM(feP fep, String str, String str2, JSONObject jSONObject) {
        if (fep != null && !TextUtils.isEmpty(str)) {
            if (!fep.Zgl() || !m5.v.equals(str)) {
                if (m5.v.equals(str)) {
                    fep.bTR(true);
                }
                final long currentTimeMillis = System.currentTimeMillis();
                final feP fep2 = fep;
                final String str3 = str2;
                final String str4 = str;
                final JSONObject jSONObject2 = jSONObject;
                Is((Da) new Da("onShow") {
                    public void run() {
                        final String str;
                        if (uQ.EM().vH()) {
                            str = com.bytedance.sdk.openadsdk.core.VH.Is.Is.Is((Application) uQ.Is()).Is(str3, DeviceUtils.Is(), fep2.aqf());
                        } else {
                            str = "none";
                        }
                        Eq.Is(currentTimeMillis, fep2, str3, str4, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                            public JSONObject Is() {
                                Object obj;
                                try {
                                    Xfp.vDE(fep2);
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        AnonymousClass52 r1 = AnonymousClass52.this;
                                        JSONObject jSONObject2 = jSONObject2;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("interaction_method", fep2.Zc());
                                            AnonymousClass52 r12 = AnonymousClass52.this;
                                            jSONObject2.put("real_interaction_method", fep2.SFV());
                                            jSONObject2.put("video_skip_result", uQ.EM().eAq(String.valueOf(fep2.aqf())));
                                            jSONObject2.put("au_show", str);
                                            AnonymousClass52 r13 = AnonymousClass52.this;
                                            com.bytedance.sdk.openadsdk.ySz.Is.Is.Is(fep2, jSONObject2);
                                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                                        } else {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("interaction_method", fep2.Zc());
                                            jSONObject3.put("real_interaction_method", fep2.SFV());
                                            jSONObject3.put("video_skip_result", uQ.EM().eAq(String.valueOf(fep2.aqf())));
                                            jSONObject3.put("au_show", str);
                                            com.bytedance.sdk.openadsdk.ySz.Is.Is.Is(fep2, jSONObject3);
                                            jSONObject.put("ad_extra_data", jSONObject3.toString());
                                        }
                                        jSONObject.putOpt("log_extra", fep2.TO());
                                        float floatValue = Double.valueOf(((double) (System.currentTimeMillis() / 1000)) - fep2.kQk()).floatValue();
                                        if (floatValue <= 0.0f) {
                                            floatValue = 0.0f;
                                        }
                                        jSONObject.putOpt("show_time", Float.valueOf(floatValue));
                                        jSONObject.putOpt("ua_policy", Integer.valueOf(fep2.CM()));
                                        String LD = fep2.LD();
                                        if (!TextUtils.isEmpty(LD)) {
                                            if (!TextUtils.isEmpty(LD)) {
                                                try {
                                                    jSONObject.put("ttdsp_price", Math.round(Float.parseFloat(LD) * 100000.0f));
                                                } catch (Throwable th) {
                                                    jSONObject.put("ttdsp_price", 0);
                                                    ySz.Eq("TTAD.AdEvent", th.getMessage());
                                                }
                                            }
                                        }
                                        if (fep2.XLR() == null) {
                                            return jSONObject;
                                        }
                                        try {
                                            Object obj2 = fep2.XLR().get(TTAdConstant.SDK_BIDDING_TYPE);
                                            if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = fep2.XLR().get("price")) == null) {
                                                return jSONObject;
                                            }
                                            jSONObject.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                            return jSONObject;
                                        } catch (Throwable th2) {
                                            ySz.Is("TTAD.AdEvent", "client bidding price error: ", th2);
                                            return jSONObject;
                                        }
                                    } catch (Exception unused) {
                                        return jSONObject;
                                    }
                                } catch (Exception unused2) {
                                    return null;
                                }
                            }
                        });
                        if (m5.v.equals(str4)) {
                            if (!fep2.HDQ()) {
                                if (fep2.aQC()) {
                                    com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(fep2.rU(), new Eq.vDE("show_urls", fep2));
                                } else {
                                    Eq.Is(fep2);
                                }
                            }
                            JSONObject jSONObject = jSONObject2;
                            if (jSONObject != null) {
                                int optInt = jSONObject.optInt("dynamic_show_type");
                                if (fep2.jT() == 1 && (optInt == 7 || optInt == 10)) {
                                    VH.Is().postDelayed(new Runnable() {
                                        public void run() {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("auto_click", true);
                                                AnonymousClass52 r1 = AnonymousClass52.this;
                                                Eq.vDE(fep2, str3, "click", jSONObject);
                                            } catch (Exception unused) {
                                                ySz.Eq("TTAD.AdEvent", "ugen click exception");
                                            }
                                        }
                                    }, (long) vZ.eC().Pal());
                                }
                            }
                            com.bytedance.sdk.openadsdk.core.VH.Eq.Is(fep2, str);
                        }
                    }
                });
            }
        }
    }

    public static void Eq(feP fep, String str, final long j) {
        Is(System.currentTimeMillis(), fep, str, "load_feeling_duration", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", th.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    public static void Is() {
        try {
            Class.forName(Eq.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void bTR(feP fep, String str, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, "click_next_ad_button", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("pag_json_data", jSONObject.toString());
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }
        });
    }

    public static void eV(feP fep, final com.bytedance.sdk.openadsdk.sWS.Is.Is is, final String str) {
        Is(System.currentTimeMillis(), fep, str, "web_behavior_click", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", is.Eq());
                    jSONObject2.put("current_url_index", is.EM());
                    jSONObject2.put("arbi_start_x", (double) is.eV());
                    jSONObject2.put("arbi_start_y", (double) is.rJU());
                    jSONObject2.put("click_duration", (double) is.bTR());
                    jSONObject2.put("is_trigger_jump", is.Da());
                    jSONObject2.put("click_type", String.valueOf(is.Dv()));
                    if (is.Is() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", is.Is());
                        jSONObject3.put("hit_extra", is.vDE());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void rJU(feP fep, String str, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, "show_next_ad_hint", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("pag_json_data", jSONObject.toString());
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(feP fep, String str, final long j) {
        if (fep != null && j > 0 && j < 200000) {
            Is(System.currentTimeMillis(), fep, str, "video_click_duration", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void Eq(feP fep, String str, final int i) {
        Is(System.currentTimeMillis(), fep, str, "check_meta_more", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", vZ.eC().Xr());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, String str, final int i) {
        Is(System.currentTimeMillis(), fep, str, "open_url_h5", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void eV(feP fep, String str, JSONObject jSONObject) {
        EM(fep, "activity_recreate", str, jSONObject);
    }

    public static void vDE(feP fep, String str, final int i) {
        Is(System.currentTimeMillis(), fep, str, "check_meta", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", vZ.eC().Xr());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static class Is {
        public static void Is(String str, final JSONObject jSONObject, feP fep) {
            String Is = sp.Is(fep);
            if (Is != null) {
                feP fep2 = fep;
                Eq.Is(System.currentTimeMillis(), fep2, Is.concat("_landingpage"), str, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ad_extra_data", jSONObject.toString());
                        } catch (Throwable th) {
                            Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th);
                        }
                        return jSONObject;
                    }
                });
            }
        }

        public static void Is(final int i, final int i2, feP fep) {
            String Is = sp.Is(fep);
            if (Is != null) {
                feP fep2 = fep;
                Eq.Is(System.currentTimeMillis(), fep2, Is.concat("_landingpage"), "local_res_hit_rate", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("all_times", i2);
                            jSONObject2.put("hit_times", i);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (Throwable th) {
                            Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        }
                        return jSONObject;
                    }
                });
            }
        }

        public static void Is(long j, feP fep, String str, ILoader iLoader, String str2) {
            if (str != null) {
                final ILoader iLoader2 = iLoader;
                final String str3 = str2;
                final feP fep2 = fep;
                final long j2 = j;
                Eq.Is(System.currentTimeMillis(), fep, str, "landingpage_init", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            int Is2 = vDE.Is().Is(iLoader2, str3);
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            int i = 0;
                            jSONObject3.put(feP.vDE, fep2.rmy() ? 1 : 0);
                            jSONObject2.put("pag_json_data", jSONObject3.toString());
                            jSONObject2.put("url", fep2.iM());
                            jSONObject2.put("channel_name", fep2.kGI());
                            if (!TextUtils.isEmpty(fep2.kGI())) {
                                if (Is2 > 0) {
                                    i = 1;
                                }
                            }
                            jSONObject2.put("interceptor_status", i);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("resource_count", Is2);
                            jSONObject2.put("resource_info", jSONObject4);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
                        } catch (Throwable th) {
                            Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        }
                        return jSONObject;
                    }
                });
            }
        }

        public static void Is(int i, int i2, int i3, int i4, feP fep, String str, int i5) {
            if (str != null && !TextUtils.isEmpty(fep.kGI())) {
                final feP fep2 = fep;
                final int i6 = i;
                final int i7 = i5;
                final int i8 = i2;
                final int i9 = i3;
                final int i10 = i4;
                Eq.Is(System.currentTimeMillis(), fep, str, "landing_page_resource_detail", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("next_url", fep2.iM());
                            jSONObject2.put("channel_name", fep2.kGI());
                            jSONObject2.put("preload_status", i6 <= 0 ? 0 : 2);
                            jSONObject2.put("first_page", i7);
                            jSONObject2.put("preload_h5_type", fep2.aW());
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("channel_response", i6);
                            jSONObject3.put("failResourceCount", i8);
                            jSONObject3.put("successCount", i9);
                            jSONObject3.put("failCount", i10);
                            jSONObject2.put("resource_info", jSONObject3);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (Throwable th) {
                            Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                        }
                        return jSONObject;
                    }
                });
            }
        }
    }

    public static void Eq(final feP fep, String str) {
        if (fep != null && feP.Eq(fep) && fep.hi() != null) {
            Is(System.currentTimeMillis(), fep, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("url", fep.hi().Eq());
                        jSONObject2.putOpt("id", fep.hi().Is());
                        jSONObject2.putOpt("md5", fep.hi().vDE());
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", Integer.valueOf(fep.Zs().BsUTWEAMAI()));
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Is(final feP fep, String str) {
        Is(System.currentTimeMillis(), fep, str, "endcard_load_start", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (feP.Eq(fep)) {
                        if (fep.hi() != null) {
                            jSONObject2.putOpt("url", fep.hi().Eq());
                            jSONObject2.putOpt("id", fep.hi().Is());
                            jSONObject2.putOpt("md5", fep.hi().vDE());
                        }
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", fep.Zs().OooOOO0());
                        jSONObject2.putOpt("style_id", fep.DaZ());
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception e) {
                    ySz.Eq(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(final feP fep, String str) {
        Is(System.currentTimeMillis(), fep, str, "picture_click", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", fep.yy().getNativeAdType());
                    jSONObject.put("interaction_method", fep.Zc());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(final feP fep, String str, final long j) {
        Is(System.currentTimeMillis(), fep, str, "endcard_load_finish", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (feP.Eq(fep)) {
                        if (fep.hi() != null) {
                            jSONObject2.putOpt("url", fep.hi().Eq());
                            jSONObject2.putOpt("id", fep.hi().Is());
                            jSONObject2.putOpt("md5", fep.hi().vDE());
                        }
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", fep.Zs().OooOOO0());
                        jSONObject2.putOpt("style_id", fep.DaZ());
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                } catch (Exception e) {
                    ySz.Eq(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(feP fep, String str, String str2, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Eq(feP fep, final com.bytedance.sdk.openadsdk.sWS.Is.Is is, final String str) {
        Is(System.currentTimeMillis(), fep, str, "web_behavior_stay", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", is.Eq());
                    jSONObject2.put("current_url_index", is.EM());
                    jSONObject2.put("arbi_stay_duration", (double) is.Bm());
                    jSONObject2.put("browsing_percentage", is.sWS());
                    jSONObject2.put("out_focus_scene", is.YWK());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, String str, long j, int i, String str2, String str3) {
        final feP fep2 = fep;
        final String str4 = str3;
        final int i2 = i;
        final String str5 = str2;
        final long j2 = j;
        Is(System.currentTimeMillis(), fep, str, "endcard_load_fail", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (feP.Eq(fep2)) {
                        if (fep2.hi() != null) {
                            jSONObject2.putOpt("url", fep2.hi().Eq());
                            jSONObject2.putOpt("id", fep2.hi().Is());
                            jSONObject2.putOpt("md5", fep2.hi().vDE());
                        }
                        if (fep2.Zs() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", fep2.Zs().OooOOO0());
                        jSONObject2.putOpt("style_id", fep2.DaZ());
                        if (!TextUtils.isEmpty(str4)) {
                            jSONObject2.putOpt("error_url", str4);
                        }
                        if (fep2.Zs() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put("error_code", i2);
                    jSONObject2.put("error_msg", str5);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
                } catch (Exception e) {
                    ySz.Eq(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(final long j, final feP fep, String str, final String str2) {
        Is(System.currentTimeMillis(), fep, str, "endcard_feeling_duraion", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    if (feP.Eq(fep)) {
                        if (fep.hi() != null) {
                            jSONObject2.putOpt("url", fep.hi().Eq());
                            jSONObject2.putOpt("id", fep.hi().Is());
                            jSONObject2.putOpt("md5", fep.hi().vDE());
                        }
                        jSONObject2.putOpt(Constants.MessagePayloadKeys.FROM, str2);
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", fep.Zs().OooOOO0());
                        jSONObject2.put("style_id", fep.DaZ());
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception e) {
                    ySz.Eq(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void EM(final feP fep, final String str, final int i) {
        Is(System.currentTimeMillis(), fep, str, "material_status", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("trigger_type", i);
                    jSONObject3.put("image_mode", fep.sLi());
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject.toString();
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Eq(feP fep, final String str, final String str2, final JSONObject jSONObject) {
        if (fep != null && jSONObject != null) {
            Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ad_extra_data", jSONObject.toString());
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Is(feP fep, String str, long j, int i, int i2) {
        final feP fep2 = fep;
        final int i3 = i2;
        final int i4 = i;
        final long j2 = j;
        Is(System.currentTimeMillis(), fep, str, "load", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(fep2.Zc()));
                    jSONObject2.put("first_page", i3);
                    jSONObject2.put("preload_h5_type", fep2.aW());
                    int i = i4;
                    if (i >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, Math.min(j2, 600000));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(feP fep, final com.bytedance.sdk.openadsdk.sWS.Is.Is is, final String str) {
        Is(System.currentTimeMillis(), fep, str, "web_behavior_load", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", is.Eq());
                    jSONObject2.put("current_url_index", is.EM());
                    jSONObject2.put("arbi_load_duration", (double) is.ID());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void EM(feP fep, final com.bytedance.sdk.openadsdk.sWS.Is.Is is, final String str) {
        Is(System.currentTimeMillis(), fep, str, "web_behavior_scroll", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", is.Eq());
                    jSONObject2.put("current_url_index", is.EM());
                    jSONObject2.put("trigger_scroll_x", (double) is.VH());
                    jSONObject2.put("trigger_scroll_y", (double) is.nO());
                    jSONObject2.put("arbi_offset_y", (double) is.PLq());
                    jSONObject2.put("scroll_type", is.eAq());
                    jSONObject2.put("scroll_duration", (double) is.vZ());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Eq(feP fep, final String str, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, vDE.rJU, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pag_json_data", jSONObject);
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (JSONException unused) {
                }
                String str = vDE.Is;
                return jSONObject;
            }
        });
    }

    public static void Is(String str, feP fep, String str2, final Map<String, Object> map) {
        Is(System.currentTimeMillis(), fep, str2, str, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void vDE(feP fep, String str, String str2, final JSONObject jSONObject, final long j) {
        if (fep != null && jSONObject != null) {
            Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ad_extra_data", jSONObject.toString());
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void EM(feP fep, String str, JSONObject jSONObject) {
        if (fep != null) {
            Is(fep, str, -1, jSONObject);
        }
    }

    public static void Is(long j, feP fep, String str, String str2, final JSONObject jSONObject, bTR btr, com.bytedance.sdk.openadsdk.EM.vDE.Is is) {
        Is(j, fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                return jSONObject;
            }
        });
    }

    public static void vDE(feP fep, final String str, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, vDE.eV, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pag_json_data", jSONObject);
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (JSONException unused) {
                }
                String str = vDE.Is;
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void Is(feP fep, String str, JSONObject jSONObject) {
        EM(fep, m5.v, str, jSONObject);
    }

    public static void vDE(feP fep, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        vDE(fep, str, "download_app_ad_track", jSONObject);
    }

    public static void Is(feP fep) {
        if (!TextUtils.isEmpty(eAq.Is(uQ.Is()))) {
            EM.Is(com.bytedance.sdk.openadsdk.Xfp.Is.Is(fep.rU(), true), 1, fep.GVh());
        }
    }

    @DungeonFlag
    public static void Is(final String str, final feP fep, final String str2, final bTR btr) {
        if (fep != null && btr != null && btr.Is()) {
            Is(System.currentTimeMillis(), fep, str2, "ad_show_time", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, str);
                        bTR btr = btr;
                        if (!(btr == null || btr.vDE() == null)) {
                            JSONObject vDE2 = btr.vDE();
                            if (str2.equals("open_ad")) {
                                vDE2.put("is_icon_only", fep.Xfp() ? 1 : 0);
                            }
                            jSONObject.put("ad_extra_data", vDE2.toString());
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Is(feP fep, String str, Zgl zgl) {
        if (fep != null) {
            final long EM = zgl.EM();
            final Zgl zgl2 = zgl;
            final String str2 = str;
            final feP fep2 = fep;
            Is(System.currentTimeMillis(), fep2, str, "stay_duration", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("click_stay_time", EM);
                        jSONObject.put("click_time", zgl2.Is);
                        if (str2.equals("open_ad")) {
                            jSONObject.put("is_icon_only", fep2.Xfp() ? 1 : 0);
                        }
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void Is(feP fep, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        final int i3 = i;
        final String str3 = str2;
        final long j3 = j;
        final boolean z2 = z;
        final int i4 = i2;
        final long j4 = j2;
        final String str4 = str;
        Is(System.currentTimeMillis(), fep, str, vDE.EM, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i3);
                    jSONObject.put("arbi_current_url", str3);
                    jSONObject.put("loading_visible_time", j3);
                    jSONObject.put("arbi_trigger_start", z2);
                    jSONObject.put("arbi_convert_count", i4);
                    jSONObject.put("loading_start_timestamp", j4);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, String str, final long j, final boolean z) {
        Is(System.currentTimeMillis(), fep, str, "lp_loading", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z ? 1 : 2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j);
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, final String str, final int i, final String str2, final int i2) {
        Is(System.currentTimeMillis(), fep, str, vDE.Is, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(FirebaseAnalytics.Param.INDEX, i);
                    jSONObject.put("arbi_current_url", str2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("new_index", i2);
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, final String str, final int i, final String str2, final float f) {
        Is(System.currentTimeMillis(), fep, str, vDE.vDE, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(FirebaseAnalytics.Param.INDEX, i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", (double) f);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, String str, int i, String str2, String str3, int i2) {
        final int i3 = i;
        final String str4 = str2;
        final String str5 = str3;
        final int i4 = i2;
        final String str6 = str;
        Is(System.currentTimeMillis(), fep, str, vDE.Eq, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(FirebaseAnalytics.Param.INDEX, i3);
                    jSONObject.put("arbi_current_url", str4);
                    jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str5);
                    jSONObject.put("url_flag", i4);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void Is(String str, feP fep, nO nOVar, String str2, boolean z, Map<String, Object> map, int i) {
        final long currentTimeMillis = System.currentTimeMillis();
        final feP fep2 = fep;
        final String str3 = str2;
        final String str4 = str;
        final nO nOVar2 = nOVar;
        final boolean z2 = z;
        final int i2 = i;
        final Map<String, Object> map2 = map;
        Is((Da) new Da("onClick") {
            public void run() {
                feP fep = fep2;
                if (fep != null) {
                    Eq.Is(currentTimeMillis, fep, str3, str4, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                        public JSONObject Is() {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                nO nOVar = nOVar2;
                                if (nOVar != null) {
                                    JSONObject Is2 = nOVar.Is();
                                    Is2.put("is_valid", z2);
                                    int i = i2;
                                    if (i > 0 && i <= 2) {
                                        Is2.put("user_behavior_type", i);
                                    }
                                    Map map = map2;
                                    if (map != null) {
                                        if (map.containsKey(IronSourceConstants.EVENTS_DURATION)) {
                                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, map2.get(IronSourceConstants.EVENTS_DURATION));
                                        }
                                        for (Map.Entry entry : map2.entrySet()) {
                                            if (!IronSourceConstants.EVENTS_DURATION.equals(entry.getKey())) {
                                                Is2.put((String) entry.getKey(), entry.getValue());
                                            }
                                        }
                                    }
                                    Is2.put("interaction_method", fep2.Zc());
                                    if (str3.equals("open_ad")) {
                                        Is2.put("is_icon_only", fep2.Xfp() ? 1 : 0);
                                    }
                                    jSONObject.put("ad_extra_data", Is2.toString());
                                }
                                jSONObject.putOpt("log_extra", fep2.TO());
                                float floatValue = Double.valueOf(((double) (System.currentTimeMillis() / 1000)) - fep2.kQk()).floatValue();
                                if (floatValue <= 0.0f) {
                                    floatValue = 0.0f;
                                }
                                jSONObject.putOpt("show_time", Float.valueOf(floatValue));
                                jSONObject.putOpt("ua_policy", Integer.valueOf(fep2.CM()));
                            } catch (Exception unused) {
                            }
                            return jSONObject;
                        }
                    });
                    if (!TextUtils.isEmpty(eAq.Is(uQ.Is())) && "click".equals(str4)) {
                        EM.Is(com.bytedance.sdk.openadsdk.Xfp.Is.Is(fep2.JSb(), true), 2, fep2.GVh());
                    }
                    if ("click".equals(str4)) {
                        Xfp.Eq(fep2);
                    }
                }
            }
        });
    }

    public static void Is(feP fep, String str, String str2, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ad_extra_data", jSONObject.toString());
                    if (jSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, jSONObject.get(IronSourceConstants.EVENTS_DURATION));
                    }
                } catch (Exception e) {
                    ySz.Eq("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject;
            }
        });
        if ("click".equals(str2)) {
            Xfp.Eq(fep);
        }
    }

    public static void Is(feP fep, String str, final int i, final long j) {
        Is(System.currentTimeMillis(), fep, str, "video_choose", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("video_choose", i);
                    jSONObject2.put("video_choose_duration", j);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, String str, String str2, long j, int i, JSONObject jSONObject, bTR btr) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        final long j2 = j;
        final int i2 = i;
        final String str3 = str2;
        final bTR btr2 = btr;
        Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                bTR btr;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
                    jSONObject.put("percent", i2);
                    if (("feed_break".equals(str3) || "feed_over".equals(str3)) && (btr = btr2) != null) {
                        btr.Is(jSONObject2);
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, String str, String str2, final JSONObject jSONObject, final long j) {
        Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Is(final feP fep, String str, String str2, final Map<String, Object> map) {
        Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map = map;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        Object obj = map.get(IronSourceConstants.EVENTS_DURATION);
                        if (obj instanceof Long) {
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, obj);
                        }
                    }
                    jSONObject2.put("dp_creative_type", fep.lv());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void Is(long j, feP fep, String str, String str2) {
        Is(j, fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) null);
    }

    @DungeonFlag
    public static void Is(long j, feP fep, String str, String str2, com.bytedance.sdk.openadsdk.sWS.Eq.Is is) {
        if (fep != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !Is(fep.oGK(), str2)) {
            final com.bytedance.sdk.openadsdk.sWS.Eq.Is is2 = is;
            final String str3 = str2;
            final feP fep2 = fep;
            final long j2 = j;
            final String str4 = str;
            Is((Da) new Da(str2) {
                public void run() {
                    JSONObject jSONObject;
                    try {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is is = is2;
                        if (is != null) {
                            jSONObject = is.Is();
                            if (jSONObject == null) {
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                            }
                        } else {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.putOpt("log_extra", fep2.TO());
                        jSONObject.putOpt("ua_policy", Integer.valueOf(fep2.CM()));
                    } catch (Exception unused2) {
                        jSONObject = null;
                    }
                    new Is.C0064Is(j2, fep2).vDE(str4).Eq(str3).eV(fep2.GVh()).Da(fep2.Vf()).Is(fep2.mE()).Is(jSONObject).bTR(fep2.EX()).Is((com.bytedance.sdk.openadsdk.EM.vDE.Is) null);
                }
            });
        }
    }

    public static void Is(feP fep, String str, final String str2, final com.bytedance.sdk.openadsdk.sWS.Eq.Is is) {
        Is(System.currentTimeMillis(), fep, str, "playable_track", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.sWS.Eq.Is is = is;
                    if (is != null) {
                        jSONObject = is.Is();
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("is_new_playable", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("pag_json_data", jSONObject.toString());
                    jSONObject3.put("playable_event", str2);
                    jSONObject2.put("ad_extra_data", jSONObject3.toString());
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void Is(feP fep, final com.bytedance.sdk.openadsdk.sWS.Is.Is is, final String str) {
        Is(System.currentTimeMillis(), fep, str, "web_behavior_keyword", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", is.Eq());
                    jSONObject2.put("keyword", is.uQ());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    ySz.Eq("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Is(final long j, final feP fep, String str) {
        if (fep != null && feP.Eq(fep) && fep.hi() != null) {
            Is(System.currentTimeMillis(), fep, str, "endcard_close", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("url", fep.hi().Eq());
                        jSONObject2.putOpt("id", fep.hi().Is());
                        jSONObject2.putOpt("md5", fep.hi().vDE());
                        if (fep.Zs() != null) {
                            jSONObject2.putOpt("render_type", Integer.valueOf(fep.Zs().BsUTWEAMAI()));
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    } catch (Exception e) {
                        ySz.Eq(e.getMessage(), new Object[0]);
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Is(feP fep, String str, final String str2) {
        Is(System.currentTimeMillis(), fep, str, "show_error", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, String str, String str2, final long j, final JSONObject jSONObject) {
        if (fep != null && jSONObject != null) {
            Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                        jSONObject.put("ad_extra_data", jSONObject.toString());
                    } catch (Exception e) {
                        ySz.Eq("TTAD.AdEvent", e.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void Is(String str, long j) {
        com.bytedance.sdk.openadsdk.core.bTR.Eq.Is(str, j);
    }

    @DungeonFlag
    public static void Is(feP fep, String str, String str2, String str3, long j, long j2, JSONObject jSONObject, boolean z) {
        if (fep != null && !Is(fep.oGK(), str3)) {
            final long currentTimeMillis = System.currentTimeMillis();
            final feP fep2 = fep;
            final JSONObject jSONObject2 = jSONObject;
            final String str4 = str3;
            final boolean z2 = z;
            final String str5 = str2;
            final long j3 = j;
            final String str6 = str;
            final long j4 = j2;
            Is((Da) new Da("sendJsAdEvent") {
                /* JADX WARNING: Can't wrap try/catch for region: R(18:2|3|4|(1:6)|7|(1:9)|10|(3:12|13|(2:15|16)(2:17|(1:19)))|20|21|(6:23|24|(1:26)|27|(1:29)|30)|31|32|(3:34|(1:36)|37)|38|(1:41)|42|(4:44|(1:46)(1:47)|48|(2:50|(2:60|(1:62))(2:53|(4:55|(2:58|56)|80|59))))(2:63|(4:72|(2:75|73)|81|76))) */
                /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x008a */
                /* JADX WARNING: Removed duplicated region for block: B:34:0x0093 A[Catch:{ Exception -> 0x01af }] */
                /* JADX WARNING: Removed duplicated region for block: B:44:0x00de A[Catch:{ Exception -> 0x01af }] */
                /* JADX WARNING: Removed duplicated region for block: B:63:0x0167 A[Catch:{ Exception -> 0x01af }] */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void run() {
                    /*
                        r12 = this;
                        java.lang.String r0 = "ad_extra_data"
                        java.lang.String r1 = "click"
                        com.bytedance.sdk.openadsdk.core.model.feP r2 = r2
                        java.lang.String r2 = r2.mE()
                        org.json.JSONObject r3 = r3
                        if (r3 == 0) goto L_0x01af
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                        org.json.JSONObject r4 = r3     // Catch:{ Exception -> 0x01af }
                        java.lang.String r4 = r4.optString(r0)     // Catch:{ Exception -> 0x01af }
                        boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x01af }
                        if (r5 != 0) goto L_0x0024
                        org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x01af }
                        r3.<init>(r4)     // Catch:{ Exception -> 0x01af }
                    L_0x0024:
                        java.lang.String r4 = r4     // Catch:{ Exception -> 0x01af }
                        boolean r4 = r1.equals(r4)     // Catch:{ Exception -> 0x01af }
                        if (r4 != 0) goto L_0x003d
                        java.lang.String r4 = "device"
                        android.content.Context r5 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ Exception -> 0x01af }
                        org.json.JSONObject r5 = com.bytedance.sdk.openadsdk.utils.DeviceUtils.bTR(r5)     // Catch:{ Exception -> 0x01af }
                        java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x01af }
                        r3.put(r4, r5)     // Catch:{ Exception -> 0x01af }
                    L_0x003d:
                        java.lang.String r4 = r4     // Catch:{ Exception -> 0x01af }
                        boolean r4 = r1.equals(r4)     // Catch:{ Exception -> 0x01af }
                        r5 = 1
                        if (r4 == 0) goto L_0x005c
                        boolean r4 = r5     // Catch:{ Exception -> 0x01af }
                        java.lang.String r6 = "click_scence"
                        if (r4 == 0) goto L_0x0050
                        r3.put(r6, r5)     // Catch:{ Exception -> 0x01af }
                        goto L_0x005c
                    L_0x0050:
                        com.bytedance.sdk.openadsdk.core.model.feP r4 = r2     // Catch:{ Exception -> 0x01af }
                        boolean r4 = com.bytedance.sdk.openadsdk.core.model.SSI.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r4)     // Catch:{ Exception -> 0x01af }
                        if (r4 == 0) goto L_0x005c
                        r4 = 3
                        r3.put(r6, r4)     // Catch:{ Exception -> 0x01af }
                    L_0x005c:
                        com.bytedance.sdk.openadsdk.core.model.feP r4 = r2     // Catch:{ Exception -> 0x01af }
                        boolean r4 = r4.QnE()     // Catch:{ Exception -> 0x01af }
                        java.lang.String r6 = "pag_json_data"
                        if (r4 == 0) goto L_0x008a
                        org.json.JSONObject r4 = r3.optJSONObject(r6)     // Catch:{ all -> 0x008a }
                        if (r4 != 0) goto L_0x0071
                        org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x008a }
                        r4.<init>()     // Catch:{ all -> 0x008a }
                    L_0x0071:
                        java.lang.String r7 = "is_new_playable"
                        r4.put(r7, r5)     // Catch:{ all -> 0x008a }
                        com.bytedance.sdk.openadsdk.core.model.feP r7 = r2     // Catch:{ all -> 0x008a }
                        boolean r7 = r7.BRw()     // Catch:{ all -> 0x008a }
                        if (r7 == 0) goto L_0x0083
                        java.lang.String r7 = "is_pre_render"
                        r4.put(r7, r5)     // Catch:{ all -> 0x008a }
                    L_0x0083:
                        java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x008a }
                        r3.put(r6, r4)     // Catch:{ all -> 0x008a }
                    L_0x008a:
                        com.bytedance.sdk.openadsdk.core.model.feP r4 = r2     // Catch:{ Exception -> 0x01af }
                        boolean r4 = com.bytedance.sdk.openadsdk.vZ.Is.Eq(r4)     // Catch:{ Exception -> 0x01af }
                        r7 = 0
                        if (r4 == 0) goto L_0x00b0
                        org.json.JSONObject r4 = r3.optJSONObject(r6)     // Catch:{ Exception -> 0x01af }
                        if (r4 != 0) goto L_0x009e
                        org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x01af }
                        r4.<init>()     // Catch:{ Exception -> 0x01af }
                    L_0x009e:
                        java.lang.String r8 = "is_lp_pre_render"
                        com.bytedance.sdk.openadsdk.core.model.feP r9 = r2     // Catch:{ Exception -> 0x01af }
                        boolean r9 = r9.SET()     // Catch:{ Exception -> 0x01af }
                        r4.put(r8, r9)     // Catch:{ Exception -> 0x01af }
                        java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x01af }
                        r3.put(r6, r4)     // Catch:{ Exception -> 0x01af }
                    L_0x00b0:
                        org.json.JSONObject r4 = r3     // Catch:{ Exception -> 0x01af }
                        java.lang.String r6 = r3.toString()     // Catch:{ Exception -> 0x01af }
                        r4.put(r0, r6)     // Catch:{ Exception -> 0x01af }
                        org.json.JSONObject r0 = r3     // Catch:{ Exception -> 0x01af }
                        java.lang.String r4 = "tag"
                        java.lang.String r6 = r6     // Catch:{ Exception -> 0x01af }
                        r0.put(r4, r6)     // Catch:{ Exception -> 0x01af }
                        java.lang.String r0 = "agg_request_type"
                        r4 = -1
                        int r0 = r3.optInt(r0, r4)     // Catch:{ Exception -> 0x01af }
                        boolean r4 = r5     // Catch:{ Exception -> 0x01af }
                        r6 = 2
                        if (r4 == 0) goto L_0x00d6
                        if (r0 != r6) goto L_0x00d6
                        java.lang.String r4 = "app_log_url"
                        java.lang.String r2 = r3.optString(r4)     // Catch:{ Exception -> 0x01af }
                    L_0x00d6:
                        java.lang.String r4 = r4     // Catch:{ Exception -> 0x01af }
                        boolean r1 = r1.equals(r4)     // Catch:{ Exception -> 0x01af }
                        if (r1 == 0) goto L_0x0167
                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r2     // Catch:{ Exception -> 0x01af }
                        com.bytedance.sdk.openadsdk.core.Xfp.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r1)     // Catch:{ Exception -> 0x01af }
                        org.json.JSONObject r1 = r3     // Catch:{ Exception -> 0x01af }
                        java.lang.String r4 = "log_extra"
                        java.lang.String r1 = r1.optString(r4)     // Catch:{ Exception -> 0x01af }
                        long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x01af }
                        r10 = 1000(0x3e8, double:4.94E-321)
                        long r8 = r8 / r10
                        double r8 = (double) r8     // Catch:{ Exception -> 0x01af }
                        double r10 = com.bytedance.sdk.openadsdk.core.model.feP.vDE((java.lang.String) r1)     // Catch:{ Exception -> 0x01af }
                        double r8 = r8 - r10
                        java.lang.Double r1 = java.lang.Double.valueOf(r8)     // Catch:{ Exception -> 0x01af }
                        float r1 = r1.floatValue()     // Catch:{ Exception -> 0x01af }
                        org.json.JSONObject r4 = r3     // Catch:{ Exception -> 0x01af }
                        java.lang.String r8 = "show_time"
                        r9 = 0
                        int r10 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                        if (r10 <= 0) goto L_0x010a
                        goto L_0x010b
                    L_0x010a:
                        r1 = r9
                    L_0x010b:
                        java.lang.Float r1 = java.lang.Float.valueOf(r1)     // Catch:{ Exception -> 0x01af }
                        r4.putOpt(r8, r1)     // Catch:{ Exception -> 0x01af }
                        android.content.Context r1 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ Exception -> 0x01af }
                        java.lang.String r1 = com.bytedance.sdk.openadsdk.core.eAq.Is(r1)     // Catch:{ Exception -> 0x01af }
                        boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x01af }
                        if (r1 != 0) goto L_0x01af
                        boolean r1 = r5     // Catch:{ Exception -> 0x01af }
                        if (r1 == 0) goto L_0x0151
                        if (r0 != r6) goto L_0x0151
                        java.lang.String r0 = "click_tracking_url"
                        org.json.JSONArray r0 = r3.optJSONArray(r0)     // Catch:{ Exception -> 0x01af }
                        if (r0 == 0) goto L_0x01af
                        java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ Exception -> 0x01af }
                        r1.<init>()     // Catch:{ Exception -> 0x01af }
                    L_0x0133:
                        int r3 = r0.length()     // Catch:{ Exception -> 0x01af }
                        if (r7 >= r3) goto L_0x0143
                        java.lang.String r3 = r0.optString(r7)     // Catch:{ Exception -> 0x01af }
                        r1.add(r3)     // Catch:{ Exception -> 0x01af }
                        int r7 = r7 + 1
                        goto L_0x0133
                    L_0x0143:
                        java.util.List r0 = com.bytedance.sdk.openadsdk.Xfp.Is.Is(r1, r5)     // Catch:{ Exception -> 0x01af }
                        long r3 = r7     // Catch:{ Exception -> 0x01af }
                        java.lang.String r1 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x01af }
                        com.bytedance.sdk.openadsdk.EM.Is.EM.Is(r0, r6, r1)     // Catch:{ Exception -> 0x01af }
                        goto L_0x01af
                    L_0x0151:
                        com.bytedance.sdk.openadsdk.core.model.feP r0 = r2     // Catch:{ Exception -> 0x01af }
                        if (r0 == 0) goto L_0x01af
                        java.util.List r0 = r0.JSb()     // Catch:{ Exception -> 0x01af }
                        java.util.List r0 = com.bytedance.sdk.openadsdk.Xfp.Is.Is(r0, r5)     // Catch:{ Exception -> 0x01af }
                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r2     // Catch:{ Exception -> 0x01af }
                        java.lang.String r1 = r1.GVh()     // Catch:{ Exception -> 0x01af }
                        com.bytedance.sdk.openadsdk.EM.Is.EM.Is(r0, r6, r1)     // Catch:{ Exception -> 0x01af }
                        goto L_0x01af
                    L_0x0167:
                        java.lang.String r1 = "show"
                        java.lang.String r4 = r4     // Catch:{ Exception -> 0x01af }
                        boolean r1 = r1.equals(r4)     // Catch:{ Exception -> 0x01af }
                        if (r1 == 0) goto L_0x01af
                        android.content.Context r1 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ Exception -> 0x01af }
                        java.lang.String r1 = com.bytedance.sdk.openadsdk.core.eAq.Is(r1)     // Catch:{ Exception -> 0x01af }
                        boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x01af }
                        if (r1 != 0) goto L_0x01af
                        boolean r1 = r5     // Catch:{ Exception -> 0x01af }
                        if (r1 == 0) goto L_0x01af
                        if (r0 != r6) goto L_0x01af
                        java.lang.String r0 = "show_tracking_url"
                        org.json.JSONArray r0 = r3.optJSONArray(r0)     // Catch:{ Exception -> 0x01af }
                        if (r0 == 0) goto L_0x01af
                        java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ Exception -> 0x01af }
                        r1.<init>()     // Catch:{ Exception -> 0x01af }
                    L_0x0192:
                        int r3 = r0.length()     // Catch:{ Exception -> 0x01af }
                        if (r7 >= r3) goto L_0x01a2
                        java.lang.String r3 = r0.optString(r7)     // Catch:{ Exception -> 0x01af }
                        r1.add(r3)     // Catch:{ Exception -> 0x01af }
                        int r7 = r7 + 1
                        goto L_0x0192
                    L_0x01a2:
                        java.util.List r0 = com.bytedance.sdk.openadsdk.Xfp.Is.Is(r1, r5)     // Catch:{ Exception -> 0x01af }
                        long r3 = r7     // Catch:{ Exception -> 0x01af }
                        java.lang.String r1 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x01af }
                        com.bytedance.sdk.openadsdk.EM.Is.EM.Is(r0, r5, r1)     // Catch:{ Exception -> 0x01af }
                    L_0x01af:
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = new com.bytedance.sdk.openadsdk.EM.Is$Is
                        long r3 = r9
                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r2
                        r0.<init>(r3, r1)
                        java.lang.String r1 = r11
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.EM((java.lang.String) r1)
                        java.lang.String r1 = r6
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.vDE((java.lang.String) r1)
                        java.lang.String r1 = r4
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.Eq((java.lang.String) r1)
                        long r3 = r7
                        java.lang.String r1 = java.lang.String.valueOf(r3)
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.eV((java.lang.String) r1)
                        long r3 = r12
                        java.lang.String r1 = java.lang.String.valueOf(r3)
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.rJU((java.lang.String) r1)
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.Is((java.lang.String) r2)
                        org.json.JSONObject r1 = r3
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.Is((org.json.JSONObject) r1)
                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r2
                        java.lang.String r1 = r1.Vf()
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.Da((java.lang.String) r1)
                        com.bytedance.sdk.openadsdk.core.model.feP r1 = r2
                        java.lang.String r1 = r1.EX()
                        com.bytedance.sdk.openadsdk.EM.Is$Is r0 = r0.bTR((java.lang.String) r1)
                        r1 = 0
                        r0.Is((com.bytedance.sdk.openadsdk.EM.vDE.Is) r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EM.Eq.AnonymousClass40.run():void");
                }
            });
        }
    }

    public static void Is(feP fep, String str, final long j, final JSONObject jSONObject) {
        Is(System.currentTimeMillis(), fep, "open_ad", str, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    long j = j;
                    if (j != -1) {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } else {
                        jSONObject.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e) {
                    ySz.Eq("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void Is(final Da da) {
        if (da != null) {
            if (jT.rJU()) {
                VH.Is().post(new Runnable() {
                    public void run() {
                        jT.vDE(da, 10);
                    }
                });
            } else if (!jT.bTR()) {
                jT.vDE(da, 10);
            } else {
                da.run();
            }
        }
    }

    public static void Is(final com.bytedance.sdk.openadsdk.sWS.Is.vDE vde) {
        if (vde != null && vde.vDE() != null) {
            final feP vDE = vde.vDE();
            final int tm = vDE.tm();
            if (tm == 2 || tm == 8 || (sp.EM(vDE) && vDE.Is.EM.equals(vde.Is()))) {
                Is(System.currentTimeMillis(), vDE, vde.Eq(), "open_browser", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            int EM = vde.EM();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("count", sp.Bm(uQ.Is()));
                            jSONObject2.put("interceptor", EM);
                            jSONObject2.put("success", vde.eV());
                            jSONObject2.put("link", vde.Is());
                            jSONObject2.put("interaction_type", tm);
                            jSONObject2.put("real_interaction_type", vde.bTR());
                            if (vde.EM() == 9) {
                                jSONObject2.put("is_act_signals_api_available", vde.Da());
                                jSONObject2.put("is_act_signals_callback", vde.VH());
                            }
                            if (!TextUtils.isEmpty(vde.rJU())) {
                                jSONObject2.put("exception_msg", vde.rJU());
                            }
                            if (EM == 2 || EM == 5) {
                                jSONObject2.put("meta", vDE.FWH().toString());
                            }
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (Exception e) {
                            ySz.Eq("TTAD.AdEvent", e.getMessage());
                        }
                        return jSONObject;
                    }
                });
            }
        }
    }

    public static void Is(JSONObject jSONObject, int i, int i2) {
        try {
            jSONObject.put("skip_show_time", i);
            jSONObject.put("skip_time", i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_after_time", i2 - (i * 1000));
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public static void Is(feP fep, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        vDE(fep, str, "open_ad_land_page_links", jSONObject);
    }

    public static void Is(feP fep, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Map<String, Object> map) {
        final boolean z5 = z;
        final boolean z6 = z2;
        final boolean z7 = z3;
        final boolean z8 = z4;
        final int i2 = i;
        final Map<String, Object> map2 = map;
        Is(System.currentTimeMillis(), fep, str, "start_show_plb", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z5);
                    jSONObject2.put("force", z6);
                    jSONObject2.put("isFromLandingPage", z7);
                    jSONObject2.put("finishing", z8);
                    jSONObject2.put(Constants.MessagePayloadKeys.FROM, i2);
                    Map map = map2;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, boolean z, String str, String str2, long j, String str3, String str4, int i, String str5) {
        final String str6 = str4;
        final boolean z2 = z;
        final feP fep2 = fep;
        final String str7 = str2;
        final String str8 = str3;
        final int i2 = i;
        final String str9 = str5;
        final long j2 = j;
        Is(System.currentTimeMillis(), fep, str, "load_ugen_template", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            /* JADX WARNING: Removed duplicated region for block: B:23:0x004f  */
            /* JADX WARNING: Removed duplicated region for block: B:32:0x0091 A[Catch:{ all -> 0x002f, all -> 0x011b }] */
            /* JADX WARNING: Removed duplicated region for block: B:42:0x00ef A[Catch:{ all -> 0x002f, all -> 0x011b }] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public org.json.JSONObject Is() {
                /*
                    r10 = this;
                    java.lang.String r0 = "error_msg"
                    java.lang.String r1 = "error_code"
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    org.json.JSONObject r3 = new org.json.JSONObject
                    r3.<init>()
                    java.lang.String r4 = r3     // Catch:{ all -> 0x002f }
                    int r5 = r4.hashCode()     // Catch:{ all -> 0x002f }
                    r6 = -1606803861(0xffffffffa03a1e6b, float:-1.5764877E-19)
                    r7 = 1
                    r8 = 2
                    if (r5 == r6) goto L_0x003c
                    r6 = 3107(0xc23, float:4.354E-42)
                    if (r5 == r6) goto L_0x0032
                    r6 = 2989536(0x2d9de0, float:4.189232E-39)
                    if (r5 == r6) goto L_0x0025
                    goto L_0x0046
                L_0x0025:
                    java.lang.String r5 = "adv3"
                    boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x0046
                    r4 = r8
                    goto L_0x0047
                L_0x002f:
                    r4 = move-exception
                    goto L_0x0101
                L_0x0032:
                    java.lang.String r5 = "ad"
                    boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x0046
                    r4 = r7
                    goto L_0x0047
                L_0x003c:
                    java.lang.String r5 = "endcard"
                    boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x0046
                    r4 = 0
                    goto L_0x0047
                L_0x0046:
                    r4 = -1
                L_0x0047:
                    java.lang.String r5 = "md5"
                    java.lang.String r6 = "id"
                    java.lang.String r9 = "url"
                    if (r4 == 0) goto L_0x0091
                    if (r4 == r7) goto L_0x0073
                    if (r4 == r8) goto L_0x0055
                    goto L_0x00d0
                L_0x0055:
                    com.bytedance.sdk.openadsdk.core.model.feP r4 = r5     // Catch:{ all -> 0x002f }
                    com.bytedance.sdk.openadsdk.core.model.aW r4 = r4.YOp()     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00d0
                    java.lang.String r7 = r4.Eq()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r9, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r7 = r4.Is()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r6, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = r4.vDE()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r5, r4)     // Catch:{ all -> 0x002f }
                    goto L_0x00d0
                L_0x0073:
                    com.bytedance.sdk.openadsdk.core.model.feP r4 = r5     // Catch:{ all -> 0x002f }
                    com.bytedance.sdk.openadsdk.core.model.feP$Is r4 = r4.RP()     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00d0
                    java.lang.String r7 = r4.sWS()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r9, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r7 = r4.rJU()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r6, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = r4.YWK()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r5, r4)     // Catch:{ all -> 0x002f }
                    goto L_0x00d0
                L_0x0091:
                    boolean r4 = r4     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00b3
                    com.bytedance.sdk.openadsdk.core.model.feP r4 = r5     // Catch:{ all -> 0x002f }
                    com.bytedance.sdk.openadsdk.core.nO.Da.Is r4 = r4.zN()     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00d0
                    java.lang.String r7 = r4.Eq()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r9, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r7 = r4.Is()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r6, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = r4.vDE()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r5, r4)     // Catch:{ all -> 0x002f }
                    goto L_0x00d0
                L_0x00b3:
                    com.bytedance.sdk.openadsdk.core.model.feP r4 = r5     // Catch:{ all -> 0x002f }
                    com.bytedance.sdk.openadsdk.core.nO.Da.Is r4 = r4.hi()     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00d0
                    java.lang.String r7 = r4.Eq()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r9, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r7 = r4.Is()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r6, r7)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = r4.vDE()     // Catch:{ all -> 0x002f }
                    r3.putOpt(r5, r4)     // Catch:{ all -> 0x002f }
                L_0x00d0:
                    java.lang.String r4 = "ugen_status"
                    java.lang.String r5 = r6     // Catch:{ all -> 0x002f }
                    r3.put(r4, r5)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = "from"
                    java.lang.String r5 = r7     // Catch:{ all -> 0x002f }
                    r3.put(r4, r5)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = "ugen_scene"
                    java.lang.String r5 = r3     // Catch:{ all -> 0x002f }
                    r3.put(r4, r5)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = "fail"
                    java.lang.String r5 = r6     // Catch:{ all -> 0x002f }
                    boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x002f }
                    if (r4 == 0) goto L_0x00f9
                    int r4 = r8     // Catch:{ all -> 0x002f }
                    r3.put(r1, r4)     // Catch:{ all -> 0x002f }
                    java.lang.String r4 = r9     // Catch:{ all -> 0x002f }
                    r3.put(r0, r4)     // Catch:{ all -> 0x002f }
                L_0x00f9:
                    java.lang.String r4 = "duration"
                    long r5 = r10     // Catch:{ all -> 0x002f }
                    r2.put(r4, r5)     // Catch:{ all -> 0x002f }
                    goto L_0x011b
                L_0x0101:
                    r5 = 133(0x85, float:1.86E-43)
                    r3.put(r1, r5)     // Catch:{ all -> 0x011b }
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x011b }
                    java.lang.String r5 = "send template error "
                    r1.<init>(r5)     // Catch:{ all -> 0x011b }
                    java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x011b }
                    r1.append(r4)     // Catch:{ all -> 0x011b }
                    java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x011b }
                    r3.put(r0, r1)     // Catch:{ all -> 0x011b }
                L_0x011b:
                    java.lang.String r0 = "ad_extra_data"
                    java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0124 }
                    r2.put(r0, r1)     // Catch:{ all -> 0x0124 }
                L_0x0124:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EM.Eq.AnonymousClass46.Is():org.json.JSONObject");
            }
        });
    }

    private static boolean Is(int i, String str) {
        int zN;
        try {
            Set<String> Gj = vZ.eC().Gj();
            if ((i == 1 && Gj != null && Gj.contains(str)) || (zN = vZ.eC().zN(str)) == 0) {
                return true;
            }
            if (zN == 100 || ((int) ((Math.random() * 100.0d) + 1.0d)) <= zN) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            ySz.Eq("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    public static void Is(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_show_order", i);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (Throwable unused) {
        }
    }
}
