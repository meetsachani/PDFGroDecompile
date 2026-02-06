package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.uQ;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.eV.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.Is.Eq;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;
import java.net.URLEncoder;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class TTWebsiteActivity extends TTBaseActivity {
    /* access modifiers changed from: private */
    public WebView Eq;
    private String Is = null;
    /* access modifiers changed from: private */
    public uQ vDE;

    public void onCreate(@Nullable Bundle bundle) {
        String str;
        String str2;
        String str3;
        feP fep;
        String str4;
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.uQ.vDE(getApplicationContext());
        if (!Bm.eV()) {
            finish();
            return;
        }
        if (vDE.Eq()) {
            str4 = getIntent().getStringExtra("_extra_meta");
            String stringExtra = getIntent().getStringExtra("_extra_glo_d");
            String stringExtra2 = getIntent().getStringExtra("_privacy_url");
            str = getIntent().getStringExtra("_privacy_title");
            str2 = stringExtra2;
            str3 = stringExtra;
            fep = null;
        } else {
            feP Is2 = DaZ.Is().Is(DaZ.Is(getIntent()));
            if (Is2 == null) {
                finish();
                return;
            }
            String HO = Is2.HO();
            String Eq2 = Is2.ff().Eq();
            str = Is2.ff().EM();
            str2 = Eq2;
            str3 = HO;
            fep = Is2;
            str4 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            finish();
            return;
        }
        eV eVVar = new eV(this);
        if (Build.VERSION.SDK_INT >= 35) {
            eVVar.setFitsSystemWindows(true);
        }
        eVVar.setBackgroundColor(-1);
        eVVar.setId(520093726);
        eVVar.setOrientation(1);
        eVVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(eVVar);
            int vDE2 = Ayh.vDE((Context) this, 5.0f);
            int vDE3 = Ayh.vDE((Context) this, 8.0f);
            int vDE4 = Ayh.vDE((Context) this, 10.0f);
            int vDE5 = Ayh.vDE((Context) this, 12.0f);
            int vDE6 = Ayh.vDE((Context) this, 14.0f);
            int vDE7 = Ayh.vDE((Context) this, 20.0f);
            int vDE8 = Ayh.vDE((Context) this, 24.0f);
            int vDE9 = Ayh.vDE((Context) this, 40.0f);
            int vDE10 = Ayh.vDE((Context) this, 44.0f);
            String str5 = str3;
            int vDE11 = Ayh.vDE((Context) this, 191.0f);
            String str6 = str2;
            bTR btr = new bTR(this);
            String str7 = str4;
            btr.setGravity(15);
            feP fep2 = fep;
            btr.setLayoutParams(new LinearLayout.LayoutParams(-1, vDE10));
            EM em = new EM(this);
            em.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(vDE9, vDE10);
            layoutParams.setMarginStart(vDE3);
            em.setLayoutParams(layoutParams);
            em.setClickable(true);
            em.setFocusable(true);
            em.setPadding(vDE6, vDE5, vDE6, vDE5);
            em.setImageDrawable(iEF.Eq(this, "tt_ad_arrow_backward"));
            final EM em2 = new EM(this);
            String str8 = str;
            em2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(vDE9, vDE10);
            eV eVVar2 = eVVar;
            EM em3 = em;
            layoutParams2.addRule(17, 520093720);
            em2.setLayoutParams(layoutParams2);
            em2.setClickable(true);
            em2.setFocusable(true);
            em2.setPadding(vDE5, vDE6, vDE5, vDE6);
            em2.setImageDrawable(iEF.Eq(this, "tt_ad_xmark"));
            Da da = new Da(this);
            da.setId(YWK.sJ);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(vDE11, vDE8);
            layoutParams3.setMarginStart(vDE2);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            da.setLayoutParams(layoutParams3);
            da.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            da.setGravity(17);
            da.setSingleLine(true);
            da.setTextColor(Color.parseColor("#222222"));
            da.setTextSize(17.0f);
            EM em4 = new EM(this);
            em4.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(vDE9, vDE10);
            layoutParams4.addRule(16, 520093742);
            em4.setLayoutParams(layoutParams4);
            em4.setPadding(vDE4, vDE5, vDE4, vDE5);
            em4.setImageDrawable(iEF.Eq(this, "tt_ad_link"));
            EM em5 = new EM(this);
            em5.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(vDE9, vDE10);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(vDE3);
            em5.setLayoutParams(layoutParams5);
            em5.setPadding(vDE5, vDE7, vDE5, vDE7);
            em5.setImageDrawable(iEF.Eq(this, "tt_ad_threedots"));
            final rJU rju = new rJU(this, (AttributeSet) null, 16973855);
            rju.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, Ayh.vDE((Context) this, 2.0f));
            layoutParams6.addRule(12);
            rju.setLayoutParams(layoutParams6);
            rju.setProgress(1);
            rju.setProgressDrawable(PLq.Is((Context) this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, Ayh.vDE((Context) this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            EM em6 = em3;
            btr.addView(em6);
            btr.addView(em2);
            btr.addView(da);
            btr.addView(em4);
            btr.addView(em5);
            btr.addView(rju);
            btr.addView(view);
            eV eVVar3 = eVVar2;
            eVVar3.addView(btr);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.Eq = webView;
                webView.setBackgroundColor(-1);
                eVVar3.addView(this.Eq, new ViewGroup.LayoutParams(-1, -1));
                em6.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (TTWebsiteActivity.this.Eq.canGoBack()) {
                            TTWebsiteActivity.this.Eq.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                em2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                em2.setVisibility(4);
                em2.setClickable(false);
                if (!TextUtils.isEmpty(str8)) {
                    da.setText(str8);
                }
                em4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.Eq.getUrl();
                        if (!TextUtils.isEmpty(url)) {
                            intent.setData(Uri.parse(url));
                            com.bytedance.sdk.component.utils.vDE.Is(TTWebsiteActivity.this, intent, (vDE.C0060vDE) null);
                        }
                    }
                });
                final String str9 = str7;
                final feP fep3 = fep2;
                em5.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (TTWebsiteActivity.this.vDE == null) {
                            uQ unused = TTWebsiteActivity.this.vDE = new uQ(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.vDE.Is(str9, fep3);
                            TTWebsiteActivity.this.vDE.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.vDE.show();
                    }
                });
                this.Is = str6;
                if (!TextUtils.isEmpty(str5)) {
                    String encode = URLEncoder.encode(str5);
                    if (this.Is.contains("?")) {
                        this.Is = C0810OooO0o.OooOO0O(new StringBuilder(), this.Is, "&gdid_encrypted=", encode);
                    } else {
                        this.Is = C0810OooO0o.OooOO0O(new StringBuilder(), this.Is, "?gdid_encrypted=", encode);
                    }
                }
                if (this.Is != null) {
                    WebSettings settings = this.Eq.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable unused) {
                    }
                    try {
                        this.Eq.loadUrl(this.Is, C3038OoooO.OooO0oo("Referer", TTAdConstant.REQUEST_HEAD_REFERER));
                    } catch (Throwable unused2) {
                        this.Eq.loadUrl(this.Is);
                    }
                    this.Eq.setWebChromeClient(new WebChromeClient() {
                        public void onProgressChanged(WebView webView, int i) {
                            super.onProgressChanged(webView, i);
                            if (rju != null && !TTWebsiteActivity.this.isFinishing()) {
                                if (i == 100) {
                                    rju.setVisibility(8);
                                    if (webView.canGoBack()) {
                                        em2.setVisibility(0);
                                        em2.setClickable(true);
                                        return;
                                    }
                                    em2.setVisibility(4);
                                    em2.setClickable(false);
                                    return;
                                }
                                rju.setVisibility(0);
                                rju.setProgress(i);
                            }
                        }
                    });
                    this.Eq.setWebViewClient(new rJU.Is() {
                        public void onPageFinished(WebView webView, String str) {
                            super.onPageFinished(webView, str);
                        }

                        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            super.onReceivedError(webView, webResourceRequest, webResourceError);
                            webResourceError.getErrorCode();
                        }

                        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                            Objects.toString(webResourceResponse);
                        }

                        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                            try {
                                Uri parse = Uri.parse(str);
                                if (!ID.Is(str)) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setData(parse);
                                        intent.addFlags(268435456);
                                        com.bytedance.sdk.component.utils.vDE.Is(TTWebsiteActivity.this, intent, (vDE.C0060vDE) null);
                                        return true;
                                    } catch (Throwable unused) {
                                        return true;
                                    }
                                }
                            } catch (Throwable unused2) {
                            }
                            return super.shouldOverrideUrlLoading(webView, str);
                        }

                        public void onReceivedError(WebView webView, int i, String str, String str2) {
                            super.onReceivedError(webView, i, str, str2);
                        }
                    });
                    Eq.vDE(this.Eq);
                    return;
                }
                finish();
            } catch (Exception e) {
                ySz.Is("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    public void onDestroy() {
        JB.Is(this.Eq);
        super.onDestroy();
    }

    public static void Is(Context context, feP fep, String str) {
        if (context != null) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, str, "open_policy");
            if (!TextUtils.isEmpty(fep.ff().Eq())) {
                Intent intent = new Intent(context, TTWebsiteActivity.class);
                if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                    intent.putExtra("_extra_meta", fep.dP().toString());
                    intent.putExtra("_extra_glo_d", fep.HO());
                    intent.putExtra("_privacy_url", fep.ff().Eq());
                    intent.putExtra("_privacy_title", fep.ff().EM());
                } else {
                    intent.putExtra("meta_index", DaZ.Is().Is(fep));
                }
                com.bytedance.sdk.component.utils.vDE.Is(context, intent, (vDE.C0060vDE) null);
            }
        }
    }
}
