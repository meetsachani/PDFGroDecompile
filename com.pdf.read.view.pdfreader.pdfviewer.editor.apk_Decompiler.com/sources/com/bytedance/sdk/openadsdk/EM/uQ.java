package com.bytedance.sdk.openadsdk.EM;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class uQ implements eV {
    /* access modifiers changed from: private */
    public JSONArray Da;
    /* access modifiers changed from: private */
    public Boolean EM;
    private Boolean Eq;
    /* access modifiers changed from: private */
    public String Is;
    /* access modifiers changed from: private */
    public JSONArray bTR;
    private Boolean eV;
    /* access modifiers changed from: private */
    public JSONObject rJU;
    /* access modifiers changed from: private */
    public feP vDE;

    public uQ(int i, String str, feP fep) {
        Boolean bool = Boolean.FALSE;
        this.Eq = bool;
        this.EM = bool;
        this.eV = bool;
        this.Is = str;
        this.vDE = fep;
        this.rJU = new JSONObject();
        this.bTR = new JSONArray();
        this.Da = new JSONArray();
        Is(this.rJU, "webview_source", (Object) Integer.valueOf(i));
    }

    /* access modifiers changed from: private */
    public boolean uQ() {
        if (!this.eV.booleanValue()) {
            return this.EM.booleanValue() && this.Eq.booleanValue();
        }
        return true;
    }

    public void Bm() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "no_native_render", (Object) jSONObject);
            }
        });
    }

    public void Da() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "native_endcard_close", (Object) jSONObject);
            }
        });
    }

    public void PLq() {
        this.Eq = Boolean.TRUE;
    }

    public void VH() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ.this.Is(jSONObject, "type", (Object) "native_enterBackground");
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.bTR, (Object) jSONObject);
            }
        });
    }

    public void YWK() {
        try {
            VH.Is().post(new Runnable() {
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, "render_did_finish", (Object) jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void bTR() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "native_endcard_show", (Object) jSONObject);
            }
        });
    }

    public void eAq() {
        VH.Is().post(new Runnable() {
            public void run() {
                if (uQ.this.uQ()) {
                    if (!(uQ.this.bTR == null || uQ.this.bTR.length() == 0)) {
                        try {
                            uQ.this.rJU.put("native_switchBackgroundAndForeground", uQ.this.bTR);
                        } catch (Exception unused) {
                        }
                    }
                    if (!(uQ.this.Da == null || uQ.this.Da.length() == 0)) {
                        try {
                            uQ.this.rJU.put("intercept_source", uQ.this.Da);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", uQ.this.rJU);
                    } catch (JSONException e) {
                        ySz.Is("WebviewTimeTrack", "trySendTrackInfo json error", e);
                    }
                    if (com.bytedance.sdk.openadsdk.core.VH.vDE().Dv() && uQ.this.rJU != null) {
                        JSONObject unused3 = uQ.this.rJU;
                    }
                    Eq.vDE(uQ.this.vDE, uQ.this.Is, "webview_time_track", jSONObject);
                }
            }
        });
    }

    public void nO() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ.this.Is(jSONObject, "type", (Object) "native_enterForeground");
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.bTR, (Object) jSONObject);
            }
        });
    }

    public void sWS() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "render_failed", (Object) jSONObject);
            }
        });
    }

    public void vZ() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "native_render_end", (Object) jSONObject);
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                uQ.this.Is(jSONObject2, "ts", (Object) Long.valueOf(currentTimeMillis2));
                uQ uQVar2 = uQ.this;
                uQVar2.Is(uQVar2.rJU, "render_success", (Object) jSONObject2);
            }
        });
    }

    public void EM() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "native_render_end", (Object) jSONObject);
            }
        });
    }

    public void Eq() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "native_render_start", (Object) jSONObject);
            }
        });
    }

    public void bTR(final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
            }
        });
    }

    public void eV() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    public void rJU() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "webview_load_success", (Object) jSONObject);
            }
        });
    }

    public void vDE() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "render_success", (Object) jSONObject);
            }
        });
    }

    public void EM(final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
            }
        });
    }

    public void Eq(final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
            }
        });
    }

    public void eV(final String str) {
        try {
            VH.Is().post(new Runnable() {
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void rJU(final String str) {
        try {
            VH.Is().post(new Runnable() {
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void vDE(String str, long j, long j2, int i) {
        final String str2 = str;
        final long j3 = j2;
        final long j4 = j;
        final int i2 = i;
        VH.Is().post(new Runnable() {
            public void run() {
                if (!TextUtils.isEmpty(str2) && j3 >= j4) {
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "start_ts", (Object) Long.valueOf(j4));
                    uQ.this.Is(jSONObject, "end_ts", (Object) Long.valueOf(j3));
                    uQ.this.Is(jSONObject, "intercept_type", (Object) Integer.valueOf(i2));
                    uQ.this.Is(jSONObject, "type", (Object) "intercept_js");
                    uQ.this.Is(jSONObject, "url", (Object) str2);
                    uQ.this.Is(jSONObject, IronSourceConstants.EVENTS_DURATION, (Object) Long.valueOf(j3 - j4));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.Da, (Object) jSONObject);
                }
            }
        });
    }

    public void Eq(final int i, final String str) {
        try {
            VH.Is().post(new Runnable() {
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ.this.Is(jSONObject, "code", (Object) Integer.valueOf(i));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void vDE(final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                if (!TextUtils.isEmpty(str)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ.this.Is(jSONObject, "jsb", (Object) str);
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, "webview_jsb_end", (Object) jSONObject);
                }
            }
        });
    }

    public void vDE(final JSONObject jSONObject) {
        VH.Is().post(new Runnable() {
            public void run() {
                JSONObject jSONObject;
                if (uQ.this.rJU != null && (jSONObject = jSONObject) != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        uQ uQVar = uQ.this;
                        uQVar.Is(uQVar.rJU, next, jSONObject.opt(next));
                    }
                    Boolean unused = uQ.this.EM = Boolean.TRUE;
                    uQ.this.eAq();
                }
            }
        });
    }

    public void Is() {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ uQVar = uQ.this;
                uQVar.Is(jSONObject, "render_sequence", (Object) Integer.valueOf(uQVar.vDE.mKm()));
                if (uQ.this.vDE != null) {
                    if (uQ.this.vDE.RP() != null) {
                        if (uQ.this.vDE.RP().Bm()) {
                            uQ.this.Is(jSONObject, "webview_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().EM()));
                            uQ.this.Is(jSONObject, "available_cache_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().EM()));
                        } else {
                            uQ.this.Is(jSONObject, "webview_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().Eq()));
                            uQ.this.Is(jSONObject, "available_cache_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().Eq()));
                        }
                    } else if (uQ.this.vDE.YOp() != null) {
                        uQ.this.Is(jSONObject, "webview_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().EM()));
                        uQ.this.Is(jSONObject, "available_cache_count", (Object) Integer.valueOf(com.bytedance.sdk.component.adexpress.eV.eV.Is().EM()));
                    }
                }
                uQ uQVar2 = uQ.this;
                uQVar2.Is(uQVar2.rJU, "render_start", (Object) jSONObject);
            }
        });
    }

    public void vDE(final int i, final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ.this.Is(jSONObject, "code", (Object) Integer.valueOf(i));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, str, (Object) jSONObject);
            }
        });
    }

    public void Is(final int i, final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ.this.Is(jSONObject, "code", (Object) Integer.valueOf(i));
                String str = str;
                if (str != null) {
                    uQ.this.Is(jSONObject, "reason", (Object) str);
                }
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "render_error", (Object) jSONObject);
            }
        });
    }

    public void Is(final JSONObject jSONObject) {
        VH.Is().post(new Runnable() {
            public void run() {
                JSONObject jSONObject = jSONObject;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(System.currentTimeMillis()));
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "webview_load_error", (Object) jSONObject);
            }
        });
    }

    public void Is(String str, long j, long j2, int i) {
        final String str2 = str;
        final long j3 = j2;
        final long j4 = j;
        final int i2 = i;
        VH.Is().post(new Runnable() {
            public void run() {
                if (!TextUtils.isEmpty(str2) && j3 >= j4) {
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "start_ts", (Object) Long.valueOf(j4));
                    uQ.this.Is(jSONObject, "end_ts", (Object) Long.valueOf(j3));
                    uQ.this.Is(jSONObject, "intercept_type", (Object) Integer.valueOf(i2));
                    uQ.this.Is(jSONObject, "type", (Object) "intercept_html");
                    uQ.this.Is(jSONObject, "url", (Object) str2);
                    uQ.this.Is(jSONObject, IronSourceConstants.EVENTS_DURATION, (Object) Long.valueOf(j3 - j4));
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.Da, (Object) jSONObject);
                }
            }
        });
    }

    public void Is(final String str) {
        VH.Is().post(new Runnable() {
            public void run() {
                if (!TextUtils.isEmpty(str)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                    uQ.this.Is(jSONObject, "jsb", (Object) str);
                    uQ uQVar = uQ.this;
                    uQVar.Is(uQVar.rJU, "webview_jsb_start", (Object) jSONObject);
                }
            }
        });
    }

    public uQ() {
        this.Is = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.Eq = bool;
        this.EM = bool;
        this.eV = bool;
    }

    public void Is(boolean z) {
        this.eV = Boolean.valueOf(z);
    }

    /* access modifiers changed from: private */
    public void Is(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            if (!z) {
                try {
                    if (jSONObject.has(str)) {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            jSONObject.put(str, obj);
        }
    }

    /* access modifiers changed from: private */
    public void Is(JSONObject jSONObject, String str, Object obj) {
        Is(jSONObject, str, obj, true);
    }

    /* access modifiers changed from: private */
    public void Is(JSONArray jSONArray, Object obj) {
        if (jSONArray != null && jSONArray.length() < 10) {
            try {
                jSONArray.put(obj);
            } catch (Exception unused) {
            }
        }
    }

    public void Is(final int i) {
        VH.Is().post(new Runnable() {
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                uQ.this.Is(jSONObject, "ts", (Object) Long.valueOf(currentTimeMillis));
                uQ.this.Is(jSONObject, "isWebViewCache", (Object) Integer.valueOf(i));
                if (uQ.this.vDE != null) {
                    if (uQ.this.vDE.Gj()) {
                        uQ.this.Is(jSONObject, "engine_version", (Object) "v3");
                    } else {
                        uQ.this.Is(jSONObject, "engine_version", (Object) "v1");
                    }
                }
                uQ uQVar = uQ.this;
                uQVar.Is(uQVar.rJU, "before_webview_request", (Object) jSONObject);
            }
        });
    }
}
