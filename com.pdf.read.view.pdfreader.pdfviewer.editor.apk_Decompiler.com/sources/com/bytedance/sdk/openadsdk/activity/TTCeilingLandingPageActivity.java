package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.common.EM;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;

public class TTCeilingLandingPageActivity extends TTBaseLandingPageActivity {
    private String EM;
    private vW Eq;
    Is Is;
    private rJU PLq;
    /* access modifiers changed from: private */
    public PLq VH;
    private String bTR;
    private String eV;
    private EM nO;
    private int rJU;
    /* access modifiers changed from: private */
    public feP vDE;

    public interface Is {
        void Is();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!Bm.eV()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.rJU = intent.getIntExtra("source", -1);
        feP Is2 = DaZ.Is().Is(DaZ.Is(intent));
        this.vDE = Is2;
        if (Is2 == null) {
            finish();
            return;
        }
        this.bTR = Is2.bTR();
        this.EM = this.vDE.GVh();
        this.eV = this.vDE.TO();
        int i = 7;
        if (this.vDE.yy().getDurationSlotType() != 7) {
            i = 5;
        }
        this.rJU = i;
        Eq eq = new Eq(this);
        Is(this, eq);
        setContentView(eq);
        Is();
    }

    public void onStop() {
        super.onStop();
        PLq pLq = this.VH;
        if (pLq != null) {
            pLq.Da();
        }
    }

    private void Is(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.eV.EM em;
        this.PLq = new rJU(context);
        frameLayout.addView(this.PLq, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.eV.EM vDE2 = com.bytedance.sdk.openadsdk.core.widget.rJU.vDE(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = Ayh.vDE(context, 18.0f);
        layoutParams.rightMargin = Ayh.vDE(context, 18.0f);
        frameLayout.addView(vDE2, layoutParams);
        final int bTR2 = this.vDE.ySz().bTR();
        if (bTR2 != 3) {
            em = new com.bytedance.sdk.openadsdk.core.eV.EM(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Ayh.vDE(context, 28.0f), Ayh.vDE(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = Ayh.vDE(context, 18.0f);
            layoutParams2.leftMargin = Ayh.vDE(context, 18.0f);
            int vDE3 = Ayh.vDE(context, 5.0f);
            em.setPadding(vDE3, vDE3, vDE3, vDE3);
            em.setScaleType(ImageView.ScaleType.FIT_XY);
            em.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
            em.setImageDrawable(iEF.Eq(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(em, layoutParams2);
        } else {
            em = null;
        }
        com.bytedance.sdk.openadsdk.utils.feP.Is(this.PLq, this.bTR);
        final WebView webView = this.PLq.getWebView();
        vDE2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        PLq pLq = new PLq(this.vDE, webView, true);
        this.VH = pLq;
        pLq.Is("landingpage_split_ceiling");
        final rJU.Is is = this.VH.Is;
        if (em != null) {
            em.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    int i = bTR2;
                    if (i == 1) {
                        TTCeilingLandingPageActivity.this.finish();
                    } else if (i != 2) {
                        return;
                    }
                    WebView webView = webView;
                    if (webView == null || !webView.canGoBack()) {
                        TTCeilingLandingPageActivity.this.finish();
                        return;
                    }
                    webView.goBack();
                    rJU.Is is = is;
                    if (is != null) {
                        is.Is();
                    }
                }
            });
        }
        EM Is2 = sp.Is(this.vDE, this.PLq, this, "landingpage_split_ceiling");
        this.nO = Is2;
        if (Is2 != null) {
            Is2.Is("landingpage_split_ceiling");
            this.nO.Is();
        }
        sp.Is(this.vDE, this.PLq, true);
        this.Is = new Is() {
            public void Is() {
                if (TTCeilingLandingPageActivity.this.vDE.ySz().Da() == uQ.vDE) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        AnonymousClass4 r0 = new eV(this, this.Eq, this.EM, this.nO, this.VH, true, true, this.Is) {
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }
        };
        r0.Is(this.vDE);
        AnonymousClass5 r02 = new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.Eq, this.VH, this.nO) {
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        };
        com.bytedance.sdk.component.VH.rJU rju = this.PLq;
        if (rju != null) {
            rju.setWebViewClient(r0);
            this.PLq.setWebChromeClient(r02);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTCeilingLandingPageActivity.this.VH == null) {
                        return false;
                    }
                    TTCeilingLandingPageActivity.this.VH.Is(motionEvent);
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() {
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (TTCeilingLandingPageActivity.this.VH != null) {
                        TTCeilingLandingPageActivity.this.VH.vDE(i2);
                    }
                }
            });
        }
    }

    private void Is() {
        vW vWVar = new vW(this);
        this.Eq = vWVar;
        vWVar.vDE(this.PLq).Eq(this.EM).EM(this.eV).Is(this.vDE).vDE(this.rJU).Is(this.vDE.CM()).eV(this.vDE.pUl()).Is(this.PLq).vDE("landingpage_split_ceiling");
    }
}
