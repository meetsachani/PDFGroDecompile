package com.bytedance.sdk.component.Is;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.Is.PLq;
import java.util.LinkedHashSet;
import java.util.Set;

public class nO {
    boolean Bm;
    boolean Da;
    Da EM;
    String Eq = "IESJSBridge";
    WebView Is;
    String PLq = "host";
    vZ VH;
    PLq.Is YWK;
    boolean bTR;
    final Set<String> eAq = new LinkedHashSet();
    Context eV;
    Bm nO;
    boolean rJU;
    boolean sWS;
    Is vDE;
    final Set<String> vZ = new LinkedHashSet();

    public nO(WebView webView) {
        this.Is = webView;
    }

    private void Eq() {
        if ((this.Is == null && !this.Bm && this.vDE == null) || ((TextUtils.isEmpty(this.Eq) && this.Is != null) || this.EM == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public nO Is(Is is) {
        this.vDE = is;
        return this;
    }

    public nO vDE(boolean z) {
        this.bTR = z;
        return this;
    }

    public nO Is(String str) {
        this.Eq = str;
        return this;
    }

    public uQ vDE() {
        Eq();
        return new uQ(this);
    }

    public nO Is(eAq eaq) {
        this.EM = Da.Is(eaq);
        return this;
    }

    public nO Is(boolean z) {
        this.rJU = z;
        return this;
    }

    public nO Is() {
        this.sWS = true;
        return this;
    }

    public nO() {
    }
}
