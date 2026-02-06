package com.bytedance.sdk.openadsdk.EM;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.VH.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Da {
    private final WebView Da;
    private final Map<Integer, String> EM = new HashMap();
    private final List<Integer> Eq = new ArrayList();
    private final feP Is;
    private String VH = "landingpage";
    private int bTR;
    private final boolean eV;
    private long nO;
    private int rJU;
    private final Map<Integer, Long> vDE = new HashMap();

    public Da(feP fep, WebView webView, boolean z) {
        this.Is = fep;
        this.Da = webView;
        this.eV = z;
    }

    public void Eq(String str) {
        this.VH = str;
    }

    public void Is(String str, int i) {
        if (this.eV) {
            i++;
        }
        if (Is(true)) {
            Eq.Is(this.Is, this.VH, this.rJU, str, i);
            this.EM.put(Integer.valueOf(this.rJU), str);
            this.nO = SystemClock.elapsedRealtime();
        }
    }

    public void vDE(String str) {
        String str2 = this.EM.get(Integer.valueOf(this.rJU));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i = this.rJU;
        if (i > 0) {
            Eq.Is(this.Is, this.VH, i, str3, str, 1);
        }
    }

    private void vDE(boolean z) {
        try {
            WebBackForwardList copyBackForwardList = this.Da.copyBackForwardList();
            if (copyBackForwardList == null) {
                return;
            }
            if (z) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                this.rJU = currentIndex + 1;
                if (this.eV) {
                    this.rJU = currentIndex + 2;
                    return;
                }
                return;
            }
            int currentIndex2 = copyBackForwardList.getCurrentIndex();
            this.bTR = currentIndex2 + 1;
            if (this.eV) {
                this.bTR = currentIndex2 + 2;
            }
        } catch (Throwable th) {
            ySz.Eq("ArbitrageLandingLog", th.toString());
        }
    }

    public void Is(String str) {
        if (Is(false)) {
            Eq.Is(this.Is, this.VH, this.rJU, str, (float) (SystemClock.elapsedRealtime() - this.nO));
        }
    }

    public void Is(WebView webView, String str) {
        feP fep = this.Is;
        if (fep != null && vDE.Is(fep.Dv().vDE(), str)) {
            String str2 = this.EM.get(Integer.valueOf(this.rJU));
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            Eq.Is(this.Is, this.VH, this.rJU, str2, str, 2);
        }
    }

    private boolean Is(boolean z) {
        int i = z ? this.rJU : this.bTR;
        vDE(z);
        int i2 = z ? this.rJU : this.bTR;
        return i2 > 0 && i2 != i;
    }
}
