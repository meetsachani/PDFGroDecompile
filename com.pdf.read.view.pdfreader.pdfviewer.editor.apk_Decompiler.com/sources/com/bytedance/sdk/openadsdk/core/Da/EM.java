package com.bytedance.sdk.openadsdk.core.Da;

import android.graphics.Paint;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.openadsdk.core.widget.Is.Eq;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;

public class EM {
    private static volatile EM Eq;
    private static int vDE;
    private final List<eV> Is = new ArrayList();

    public static EM Is() {
        if (Eq == null) {
            synchronized (EM.class) {
                try {
                    if (Eq == null) {
                        Eq = new EM();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Eq;
    }

    public int Eq() {
        return this.Is.size();
    }

    @Nullable
    public eV vDE() {
        eV remove;
        if (Eq() > 0 && (remove = this.Is.remove(0)) != null) {
            return remove;
        }
        return null;
    }

    public void Eq(eV eVVar) {
        if (eVVar != null && eVVar.getWebView() != null) {
            if (eVVar.getParent() != null) {
                ((ViewGroup) eVVar.getParent()).removeView(eVVar);
            }
            try {
                eVVar.removeAllViews();
                eVVar.bTR();
                eVVar.setWebChromeClient((WebChromeClient) null);
                eVVar.setWebViewClient((WebViewClient) null);
                eVVar.setDownloadListener((DownloadListener) null);
                eVVar.setDefaultTextEncodingName(C.UTF8_NAME);
                eVVar.setAllowFileAccess(false);
                eVVar.setJavaScriptEnabled(true);
                eVVar.setCacheMode(-1);
                eVVar.setDatabaseEnabled(true);
                eVVar.setSupportZoom(false);
                eVVar.getWebView().setLayerType(0, (Paint) null);
                eVVar.setBackgroundColor(0);
                eVVar.getWebView().setHorizontalScrollBarEnabled(false);
                eVVar.getWebView().setHorizontalScrollbarOverlay(false);
                eVVar.getWebView().setVerticalScrollBarEnabled(false);
                eVVar.getWebView().setVerticalScrollbarOverlay(false);
                Eq.Is((rJU) eVVar);
                eVVar.Bm();
                eVVar.setMixedContentMode(0);
            } catch (Exception unused) {
            }
        }
    }

    public void vDE(eV eVVar) {
        if (eVVar == null) {
            return;
        }
        if (this.Is.size() >= vDE) {
            eVVar.YWK();
        } else if (!this.Is.contains(eVVar)) {
            Eq(eVVar);
            this.Is.add(eVVar);
        }
    }

    public void Is(eV eVVar) {
        if (eVVar != null) {
            vDE(eVVar);
        }
    }
}
