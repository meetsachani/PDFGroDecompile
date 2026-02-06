package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.vDE.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import org.json.JSONObject;

public class YWK {
    /* access modifiers changed from: private */
    public rJU.Is Da;
    private final String EM;
    private final feP Eq;
    private final LinearLayout Is;
    private ImageView bTR;
    /* access modifiers changed from: private */
    public final Context eV;
    private ImageView rJU;
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.component.VH.rJU vDE;

    public YWK(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.VH.rJU rju, feP fep, String str) {
        this.eV = context;
        this.Is = linearLayout;
        this.vDE = rju;
        this.Eq = fep;
        this.EM = str;
        Eq();
    }

    private void Eq() {
        this.rJU = (ImageView) this.Is.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.ZFE);
        this.bTR = (ImageView) this.Is.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Jx);
        this.rJU.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (YWK.this.vDE != null && YWK.this.vDE.VH()) {
                    if (YWK.this.Da != null) {
                        YWK.this.Da.Is();
                    }
                    YWK.this.Is(ToolBar.BACKWARD);
                    YWK.this.vDE.nO();
                }
            }
        });
        this.bTR.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (YWK.this.vDE != null && YWK.this.vDE.PLq()) {
                    YWK.this.Is(ToolBar.FORWARD);
                    YWK.this.vDE.eAq();
                }
            }
        });
        ((ImageView) this.Is.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Pal)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (YWK.this.vDE != null) {
                    YWK.this.vDE(ToolBar.REFRESH);
                    YWK.this.vDE.Da();
                }
            }
        });
        ((ImageView) this.Is.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.sY)).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (YWK.this.vDE != null) {
                    YWK.this.vDE("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = YWK.this.vDE.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        intent.setData(Uri.parse(url));
                        vDE.Is(YWK.this.eV, intent, (vDE.C0060vDE) null);
                    }
                }
            }
        });
        this.Is.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
            }
        });
        this.rJU.setClickable(false);
        this.bTR.setClickable(false);
        ImageView imageView = this.rJU;
        int parseColor = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView.setColorFilter(parseColor, mode);
        this.bTR.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    public void Is(WebView webView, rJU.Is is) {
        this.Da = is;
        try {
            if (this.rJU != null) {
                if (webView.canGoBack()) {
                    this.rJU.setClickable(true);
                    this.rJU.clearColorFilter();
                } else {
                    this.rJU.setClickable(false);
                    this.rJU.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.bTR == null) {
                return;
            }
            if (webView.canGoForward()) {
                this.bTR.setClickable(true);
                this.bTR.clearColorFilter();
                return;
            }
            this.bTR.setClickable(false);
            this.bTR.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
        } catch (Throwable unused) {
        }
    }

    public void vDE() {
        if (this.Is.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.Is, "alpha", new float[]{1.0f, 0.0f}).setDuration(300).start();
        }
    }

    /* access modifiers changed from: private */
    public void vDE(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!(this.vDE.getWebView() == null || (copyBackForwardList = this.vDE.getWebView().copyBackForwardList()) == null)) {
                String url = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.vDE.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        Eq.Is(System.currentTimeMillis(), this.Eq, this.EM, str, jSONObject, (bTR) null, (Is) null);
    }

    public void Is() {
        if (this.Is.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.Is, "alpha", new float[]{0.0f, 1.0f}).setDuration(300).start();
        }
    }

    /* access modifiers changed from: private */
    public void Is(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!(this.vDE.getWebView() == null || (copyBackForwardList = this.vDE.getWebView().copyBackForwardList()) == null)) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                String url = copyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.vDE.getUrl();
                }
                String str2 = "";
                if (str.equals(ToolBar.BACKWARD)) {
                    str2 = copyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl();
                }
                int i = 1;
                if (str.equals(ToolBar.FORWARD)) {
                    str2 = copyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", str2);
                if (copyBackForwardList.getCurrentIndex() != 0) {
                    i = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        Eq.Is(System.currentTimeMillis(), this.Eq, this.EM, str, jSONObject, (bTR) null, (Is) null);
    }
}
