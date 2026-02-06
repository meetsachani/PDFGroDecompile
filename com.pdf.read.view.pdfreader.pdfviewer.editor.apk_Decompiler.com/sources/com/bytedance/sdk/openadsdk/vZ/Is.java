package com.bytedance.sdk.openadsdk.vZ;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.bTR.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.uQ;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.EM;
import com.bytedance.sdk.openadsdk.core.widget.Is.Eq;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

public class Is {
    /* access modifiers changed from: private */
    public static long EM = 3600000;
    /* access modifiers changed from: private */
    public static int Eq = 2;
    private static volatile Is Is;
    /* access modifiers changed from: private */
    public LinkedHashMap<Integer, SoftReference<rJU>> eV;
    /* access modifiers changed from: private */
    public final Handler vDE;

    public Is() {
        Eq = com.bytedance.sdk.openadsdk.feP.Is.Is("pre_render_count", 2);
        long Is2 = (long) com.bytedance.sdk.openadsdk.feP.Is.Is("pre_render_duration", 3600000);
        EM = Is2;
        if (Eq <= 0) {
            Eq = 2;
        }
        if (Is2 <= 0) {
            EM = 3600000;
        }
        this.eV = new LinkedHashMap<>();
        this.vDE = new Handler(Looper.getMainLooper(), new Handler.Callback() {
            public boolean handleMessage(@NonNull Message message) {
                SoftReference softReference;
                int i = message.what;
                if (Is.this.eV == null || (softReference = (SoftReference) Is.this.eV.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                rJU rju = (rJU) softReference.get();
                Is.this.Is(i, 2, new feP(), rju == null ? "" : rju.getTag());
                return false;
            }
        });
    }

    public static boolean Eq(feP fep) {
        return ID.rJU(fep) || ID.vDE(fep) || ID.Eq(fep);
    }

    public rJU vDE(feP fep) {
        if (fep == null || TextUtils.isEmpty(fep.iM())) {
            return null;
        }
        String iM = fep.iM();
        if (TextUtils.isEmpty(iM)) {
            return null;
        }
        int hashCode = iM.hashCode();
        SoftReference softReference = this.eV.get(Integer.valueOf(hashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        rJU rju = (rJU) softReference.get();
        Is(fep, rju.getTag(), Double.valueOf(((double) (System.currentTimeMillis() / 1000)) - fep.kQk()).floatValue(), "web_use_pre_render");
        Is(hashCode, 3, fep, rju.getTag());
        return rju;
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(final feP fep) {
        final String str;
        if (fep != null && Eq(fep)) {
            uQ ySz = fep.ySz();
            if (ySz == null) {
                ySz = new uQ();
            }
            fep.SET();
            if (fep.SET()) {
                String iM = fep.iM();
                if (!TextUtils.isEmpty(iM)) {
                    final int hashCode = iM.hashCode();
                    if (ID.vDE(fep)) {
                        str = "landingpage_split_screen";
                    } else if (ID.EM(fep)) {
                        str = "landingpage_direct";
                    } else if (ID.Eq(fep)) {
                        str = "landingpage_split_ceiling";
                    } else {
                        str = "";
                    }
                    LinkedHashMap<Integer, SoftReference<rJU>> linkedHashMap = this.eV;
                    if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(hashCode))) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(fep.kGI(), fep);
                        if (ySz.vDE() == 2) {
                            vDE.Is().Is((Map<String, feP>) hashMap, (vDE.Is) new vDE.Is() {
                                public void Is() {
                                    Is.this.Is(hashCode, fep, str, true);
                                }
                            }, true);
                        } else if (ySz.vDE() == 1) {
                            vDE.Is().Is((Map<String, feP>) hashMap, (vDE.Is) null, true);
                            Is(hashCode, fep, str, true);
                        } else if (ySz.vDE() == 0) {
                            Is(hashCode, fep, str, false);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i, feP fep, String str, boolean z) {
        final feP fep2 = fep;
        final int i2 = i;
        final String str2 = str;
        final boolean z2 = z;
        jT.Is((Runnable) new Runnable() {
            private eV Is(@NonNull rJU rju, PLq pLq) {
                final rJU rju2 = rju;
                AnonymousClass3 r0 = new eV(com.bytedance.sdk.openadsdk.core.uQ.Is(), (vW) null, fep2.GVh(), pLq, true) {
                    public void onPageFinished(WebView webView, String str) {
                        rJU rju = rju2;
                        if (rju != null) {
                            rju.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str);
                    }

                    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                        rJU rju = rju2;
                        if (rju != null) {
                            rju.setPreStart(true);
                        }
                        super.onPageStarted(webView, str, bitmap);
                    }

                    public void onReceivedError(WebView webView, int i, String str, String str2) {
                        String EM = eV.EM(str2);
                        boolean z = false;
                        boolean z2 = EM != null && EM.startsWith("image");
                        if (EM != null && EM.startsWith("mp4")) {
                            z = true;
                        }
                        if (!z2 && !z && !rju2.Eq()) {
                            AnonymousClass3 r0 = AnonymousClass3.this;
                            Is.this.Is(i2, 4, fep2, str2);
                        }
                        super.onReceivedError(webView, i, str, str2);
                    }

                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 r0 = AnonymousClass3.this;
                            Is.this.Is(i2, 4, fep2, str2);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (!z2) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            rJU rju = rju2;
                            if (rju != null) {
                                rju.Is++;
                            }
                            WebResourceResponseModel Is2 = vDE.Is().Is(vDE.Is().vDE(), fep2.kGI(), str);
                            if (Is2 == null || Is2.getWebResourceResponse() == null) {
                                if (!(rju2 == null || Is2 == null || Is2.getMsg() != 2)) {
                                    rju2.Eq++;
                                }
                                return super.shouldInterceptRequest(webView, str);
                            }
                            rJU rju2 = rju2;
                            if (rju2 != null) {
                                rju2.vDE++;
                            }
                            return Is2.getWebResourceResponse();
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }

                    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                };
                r0.Is(fep2);
                r0.Is(str2);
                return r0;
            }

            public void run() {
                com.bytedance.sdk.openadsdk.utils.Is eV2;
                Activity vDE2;
                if (Is.this.eV != null && Is.this.eV.size() >= Is.Eq) {
                    Map.Entry entry = (Map.Entry) Is.this.eV.entrySet().iterator().next();
                    SoftReference softReference = (SoftReference) entry.getValue();
                    if (softReference != null) {
                        rJU rju = (rJU) softReference.get();
                        Is.this.Is(((Integer) entry.getKey()).intValue(), 1, fep2, rju == null ? "" : rju.getTag());
                    }
                }
                if (Is.this.vDE != null) {
                    Message obtain = Message.obtain();
                    obtain.what = i2;
                    Is.this.vDE.sendMessageDelayed(obtain, Is.EM);
                }
                int i = 0;
                SoftReference softReference2 = new SoftReference(new rJU(com.bytedance.sdk.openadsdk.core.uQ.Is(), false));
                final rJU rju2 = (rJU) softReference2.get();
                if (rju2 != null) {
                    rju2.setLayerType(2, (Paint) null);
                    Ayh.Is((View) rju2, 4);
                    rju2.setTag(str2);
                    rju2.setLandingPage(true);
                    uQ ySz = fep2.ySz();
                    int Is2 = ySz != null ? ySz.Is() : 3;
                    if (Is2 == 2) {
                        int Eq2 = Ayh.Eq(com.bytedance.sdk.openadsdk.core.uQ.Is());
                        int eV3 = Ayh.eV(com.bytedance.sdk.openadsdk.core.uQ.Is());
                        int rXH = fep2.rXH();
                        if (rXH == 1) {
                            if (Eq2 >= eV3) {
                                rju2.layout(0, 0, eV3, Eq2);
                            }
                        } else if (rXH == 2) {
                            if (Eq2 < eV3) {
                                rju2.layout(0, 0, eV3, Eq2);
                            }
                        }
                        rju2.layout(0, 0, Eq2, eV3);
                    } else if (!(Is2 != 1 || (eV2 = sWS.Is().eV()) == null || (vDE2 = eV2.vDE()) == null)) {
                        final int hashCode = vDE2.hashCode();
                        eV2.Is((com.bytedance.sdk.component.adexpress.Is) new com.bytedance.sdk.component.adexpress.Is() {
                            public void Is(Activity activity) {
                                int i = hashCode;
                                if (i != 0 && activity != null && i == activity.hashCode() && !rju2.Eq()) {
                                    AnonymousClass3 r5 = AnonymousClass3.this;
                                    Is.this.Is(i2, 5, fep2, str2);
                                }
                            }
                        });
                        FrameLayout frameLayout = (FrameLayout) vDE2.findViewById(16908290);
                        if (frameLayout != null) {
                            frameLayout.addView(rju2);
                        }
                    }
                    int Is3 = vDE.Is().Is(vDE.Is().vDE(), fep2.kGI());
                    PLq pLq = new PLq(fep2, rju2.getWebView());
                    if (Is3 > 0) {
                        i = 2;
                    }
                    pLq.Is(i);
                    pLq.Is(true);
                    pLq.vDE(true);
                    rju2.setWebViewClient(Is(rju2, pLq));
                    rju2.setWebChromeClient(new EM((vW) null, pLq) {
                        public void onProgressChanged(WebView webView, int i) {
                            super.onProgressChanged(webView, i);
                            if (i == 100) {
                                rju2.setPreProgressHundred(true);
                            }
                        }
                    });
                    Is.this.Is(rju2, fep2.iM());
                    Is.Is(fep2, str2, Double.valueOf(((double) (System.currentTimeMillis() / 1000)) - fep2.kQk()).floatValue(), "web_start_pre_render");
                    if (Is.this.eV != null) {
                        Is.this.eV.put(Integer.valueOf(i2), softReference2);
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void Is(int i, int i2, feP fep, String str) {
        LinkedHashMap<Integer, SoftReference<rJU>> linkedHashMap = this.eV;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i))) {
            this.eV.remove(Integer.valueOf(i));
        }
        Handler handler = this.vDE;
        if (handler != null) {
            handler.removeMessages(i);
        }
        Is(fep, str, i2);
    }

    /* access modifiers changed from: private */
    public void Is(rJU rju, String str) {
        if (rju != null) {
            Eq.Is(com.bytedance.sdk.openadsdk.core.uQ.Is()).Is(false).vDE(false).Is(rju.getWebView());
            rju.setMixedContentMode(0);
            com.bytedance.sdk.openadsdk.utils.feP.Is(rju, str);
        }
    }

    public static void Is(feP fep, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, str, str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, (double) f);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void Is(feP fep, final String str, final int i) {
        com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, str, "web_delete_pre_render", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                jSONObject2.toString();
                return jSONObject;
            }
        });
    }
}
