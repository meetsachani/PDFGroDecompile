package com.bytedance.sdk.component.adexpress.eV;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Is.DaZ;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.adexpress.Is.Is.Eq;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class eV {
    private static int Da = 10;
    private static volatile eV VH = null;
    private static final byte[] eV = new byte[0];
    private static int rJU = 10;
    private Map<Integer, EM> EM = new HashMap();
    private Map<Integer, Eq> Eq = new HashMap();
    private List<rJU> Is = new ArrayList();
    private final AtomicBoolean bTR = new AtomicBoolean(false);
    private List<rJU> vDE = new ArrayList();

    private eV() {
        Eq Eq2 = Is.Is().Eq();
        if (Eq2 != null) {
            rJU = Eq2.nO();
            Da = Eq2.PLq();
        }
    }

    public static eV Is() {
        if (VH == null) {
            synchronized (eV.class) {
                try {
                    if (VH == null) {
                        VH = new eV();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return VH;
    }

    private void bTR(rJU rju) {
        try {
            rju.removeAllViews();
            rju.bTR();
            rju.setWebChromeClient((WebChromeClient) null);
            rju.setWebViewClient((WebViewClient) null);
            rju.setDownloadListener((DownloadListener) null);
            rju.setJavaScriptEnabled(true);
            rju.setCacheMode(-1);
            rju.setSupportZoom(false);
            rju.setUseWideViewPort(true);
            rju.setJavaScriptCanOpenWindowsAutomatically(true);
            rju.setDomStorageEnabled(true);
            rju.setBuiltInZoomControls(false);
            rju.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            rju.setLoadWithOverviewMode(false);
            rju.setDefaultTextEncodingName(C.UTF8_NAME);
            rju.setDefaultFontSize(16);
        } catch (Throwable unused) {
        }
    }

    public void EM(rJU rju) {
        if (rju != null) {
            if (this.Is.size() >= rJU) {
                try {
                    Context context = rju.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    rju.YWK();
                } catch (Throwable th) {
                    th.getMessage();
                }
            } else if (!this.Is.contains(rju)) {
                try {
                    Context context2 = rju.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                        rju.setRecycler(true);
                        this.Is.add(rju);
                        Eq();
                    }
                } catch (Throwable th2) {
                    Eq();
                    th2.getMessage();
                }
            }
        }
    }

    public void Eq(rJU rju) {
        if (rju != null) {
            bTR(rju);
            rju.b_("SDK_INJECT_GLOBAL");
            rJU(rju);
            EM(rju);
        }
    }

    public boolean eV(rJU rju) {
        if (rju == null) {
            return false;
        }
        try {
            Context context = rju.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            rju.YWK();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public void rJU(rJU rju) {
        if (rju != null) {
            Eq eq = this.Eq.get(Integer.valueOf(rju.hashCode()));
            if (eq != null) {
                eq.Is((vDE) null);
            }
            rju.b_("SDK_INJECT_GLOBAL");
        }
    }

    public void vDE(rJU rju) {
        if (rju != null) {
            bTR(rju);
            rju.b_("SDK_INJECT_GLOBAL");
            rJU(rju);
            Is(rju);
        }
    }

    public int Eq() {
        return this.Is.size();
    }

    @Nullable
    public rJU vDE(Context context, String str) {
        if (Eq() <= 0) {
            return null;
        }
        if (!com.bytedance.sdk.component.adexpress.EM.eV.Is(str) || Eq() > 1) {
            rJU remove = this.Is.remove(0);
            if (remove == null) {
                return null;
            }
            try {
                Context context2 = remove.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                    remove.setRecycler(false);
                    Eq();
                }
                return remove;
            } catch (Throwable unused) {
                Eq();
                return null;
            }
        } else {
            Eq();
            return null;
        }
    }

    @Nullable
    public rJU Is(Context context, String str) {
        if (EM() <= 0) {
            return null;
        }
        if (!com.bytedance.sdk.component.adexpress.EM.eV.Is(str) || EM() > 1) {
            rJU remove = this.vDE.remove(0);
            if (remove == null) {
                return null;
            }
            try {
                Context context2 = remove.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                    remove.setRecycler(false);
                    EM();
                }
                return remove;
            } catch (Throwable unused) {
                EM();
                return null;
            }
        } else {
            EM();
            return null;
        }
    }

    public int EM() {
        return this.vDE.size();
    }

    public void vDE() {
        for (rJU next : this.Is) {
            if (next != null) {
                try {
                    Context context = next.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    next.YWK();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
        this.Is.clear();
        for (rJU next2 : this.vDE) {
            if (next2 != null) {
                try {
                    Context context2 = next2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    next2.YWK();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.vDE.clear();
    }

    public void Is(rJU rju) {
        if (rju != null) {
            if (this.vDE.size() >= Da) {
                try {
                    Context context = rju.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    rju.YWK();
                } catch (Throwable th) {
                    th.getMessage();
                }
            } else if (!this.vDE.contains(rju)) {
                try {
                    Context context2 = rju.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                        rju.setRecycler(true);
                        this.vDE.add(rju);
                        EM();
                    }
                } catch (Throwable th2) {
                    EM();
                    th2.getMessage();
                }
            }
        }
    }

    public void vDE(int i) {
        synchronized (eV) {
            Da = i;
        }
    }

    public void Is(rJU rju, vDE vde) {
        if (rju != null && vde != null) {
            Eq eq = this.Eq.get(Integer.valueOf(rju.hashCode()));
            if (eq != null) {
                eq.Is(vde);
            } else {
                eq = new Eq(vde);
                this.Eq.put(Integer.valueOf(rju.hashCode()), eq);
            }
            rju.Is((Object) eq, "SDK_INJECT_GLOBAL");
        }
    }

    public void Is(WebView webView, DaZ daZ, String str) {
        if (webView != null && daZ != null && !TextUtils.isEmpty(str)) {
            EM em = this.EM.get(Integer.valueOf(webView.hashCode()));
            if (em != null) {
                em.Is(daZ);
            } else {
                em = new EM(daZ);
                this.EM.put(Integer.valueOf(webView.hashCode()), em);
            }
            webView.addJavascriptInterface(em, str);
        }
    }

    public void Is(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            EM em = this.EM.get(Integer.valueOf(webView.hashCode()));
            if (em != null) {
                em.Is((DaZ) null);
            }
            webView.removeJavascriptInterface(str);
        }
    }

    public void Is(int i) {
        synchronized (eV) {
            rJU = i;
        }
    }
}
