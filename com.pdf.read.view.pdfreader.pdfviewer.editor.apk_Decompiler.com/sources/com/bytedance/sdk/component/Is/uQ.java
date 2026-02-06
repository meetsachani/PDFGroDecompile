package com.bytedance.sdk.component.Is;

import android.webkit.WebView;
import com.bytedance.sdk.component.Is.EM;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class uQ {
    static HO Is;
    private final nO EM;
    private final WebView Eq;
    private final List<Bm> eV;
    private volatile boolean rJU = false;
    private final Is vDE;

    public uQ(nO nOVar) {
        ArrayList arrayList = new ArrayList();
        this.eV = arrayList;
        this.EM = nOVar;
        if (!nOVar.Da || Is == null) {
            if (nOVar.Is != null) {
                Is is = nOVar.vDE;
                if (is == null) {
                    this.vDE = new DaZ();
                } else {
                    this.vDE = is;
                }
            } else {
                this.vDE = nOVar.vDE;
            }
            this.vDE.Is(nOVar, (feP) null);
            this.Eq = nOVar.Is;
            arrayList.add(nOVar.nO);
            Xfp.Is(nOVar.bTR);
            return;
        }
        throw null;
    }

    public static nO Is(WebView webView) {
        return new nO(webView);
    }

    private void vDE() {
        if (this.rJU) {
            VH.Is(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public uQ Is(String str, eV<?, ?> eVVar) {
        return Is(str, (String) null, eVVar);
    }

    public uQ Is(String str, String str2, eV<?, ?> eVVar) {
        vDE();
        this.vDE.bTR.Is(str, eVVar);
        return this;
    }

    public uQ Is(String str, EM.vDE vde) {
        return Is(str, (String) null, vde);
    }

    public uQ Is(String str, String str2, EM.vDE vde) {
        vDE();
        this.vDE.bTR.Is(str, vde);
        return this;
    }

    public void Is() {
        if (!this.rJU) {
            this.vDE.vDE();
            this.rJU = true;
            Iterator<Bm> it2 = this.eV.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
    }
}
