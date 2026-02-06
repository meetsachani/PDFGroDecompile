package com.bytedance.sdk.component.VH;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.VH.Is;
import com.bytedance.sdk.component.utils.Xfp;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class rJU extends FrameLayout {
    private static Eq Vf;
    private EM Ayh;
    private volatile WebView Bm;
    private float Da;
    private WebViewClient DaZ;
    private EM Dv;
    private com.bytedance.sdk.component.VH.vDE.Is EM;
    public int Eq;
    private boolean HO;
    private List<String> ID;
    public int Is;
    private Context JB;
    private long Ki;
    private long PLq;
    private float SSI;
    private AttributeSet Tf;
    private float VH;
    private boolean Xfp;
    private Is.C0047Is YWK;
    private AtomicBoolean Zgl;
    private int aW;
    private boolean bTR;
    private Xfp by;
    private long eAq;
    private String eV;
    private boolean feP;
    private float hi;
    private boolean iEF;
    private AtomicBoolean jT;
    private long nO;
    private long oGK;
    private JSONObject rJU;
    private View sWS;
    private AtomicBoolean sp;
    private Is uQ;
    public int vDE;
    private vDE vW;
    private boolean vZ;
    private boolean ySz;
    private float zN;

    public interface EM {
    }

    public interface Eq {
        WebView createWebView(Context context, AttributeSet attributeSet, int i);
    }

    public static class Is extends WebViewClient {
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == null) {
                return true;
            }
            webView.post(new Runnable() {
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                    } catch (Exception unused) {
                    }
                }
            });
            return true;
        }
    }

    public interface vDE {
    }

    public rJU(Context context) {
        this(Is(context), false);
    }

    private void Dv() {
        if (this.Bm != null) {
            try {
                this.Bm.removeJavascriptInterface("searchBoxJavaBridge_");
                this.Bm.removeJavascriptInterface("accessibility");
                this.Bm.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        }
    }

    private static void Eq(Context context) {
    }

    private static Context Is(Context context) {
        return context;
    }

    private void feP() {
        if (this.by == null) {
            this.sp.set(false);
            this.by = new Xfp(getContext());
        }
        new Object() {
        };
        this.sp.set(true);
    }

    public static void setDataDirectorySuffix(String str) {
        WebView.setDataDirectorySuffix(str);
    }

    public static void setWebViewProvider(Eq eq) {
        Vf = eq;
    }

    private void ySz() {
        try {
            WebSettings settings = this.Bm.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    public void Bm() {
        try {
            this.Bm.clearHistory();
        } catch (Throwable unused) {
        }
    }

    public void Da() {
        try {
            this.Bm.reload();
        } catch (Throwable unused) {
        }
    }

    public boolean EM() {
        return this.iEF;
    }

    public void ID() {
        try {
            this.Bm.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public boolean PLq() {
        if (this.Bm == null) {
            return false;
        }
        try {
            return this.Bm.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean VH() {
        if (this.Bm == null) {
            return false;
        }
        try {
            return this.Bm.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void YWK() {
        if (this.Bm != null) {
            try {
                this.Bm.destroy();
            } catch (Throwable unused) {
            }
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.Bm.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    public void bTR() {
        try {
            this.Bm.stopLoading();
        } catch (Throwable unused) {
        }
    }

    public void b_(String str) {
        try {
            this.Bm.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    public void computeScroll() {
        if (this.Bm != null) {
            try {
                this.Bm.computeScroll();
            } catch (Throwable unused) {
            }
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void eAq() {
        try {
            this.Bm.goForward();
        } catch (Throwable unused) {
        }
    }

    public void eV() {
        try {
            this.Bm = Is(this.Tf, 0);
            rJU();
            vDE(Is(this.JB));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public View getArbitrageLoadingView() {
        return this.sWS;
    }

    public int getContentHeight() {
        if (this.Bm == null) {
            return 0;
        }
        try {
            return this.Bm.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.Ki;
    }

    public long getLandingPageClickEnd() {
        return this.oGK;
    }

    public com.bytedance.sdk.component.VH.vDE.Is getMaterialMeta() {
        return this.EM;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        r2 = r4.Bm.getUrl();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getOriginalUrl() {
        /*
            r4 = this;
            android.webkit.WebView r0 = r4.Bm
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            android.webkit.WebView r0 = r4.Bm     // Catch:{ all -> 0x0028 }
            java.lang.String r0 = r0.getOriginalUrl()     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x0027
            java.lang.String r2 = "data:text/html"
            boolean r2 = r0.startsWith(r2)     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0027
            android.webkit.WebView r2 = r4.Bm     // Catch:{ all -> 0x0028 }
            java.lang.String r2 = r2.getUrl()     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x0027
            java.lang.String r3 = "file://"
            boolean r1 = r2.startsWith(r3)     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0027
            r0 = r2
        L_0x0027:
            return r0
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.VH.rJU.getOriginalUrl():java.lang.String");
    }

    public int getProgress() {
        if (this.Bm == null) {
            return 0;
        }
        try {
            return this.Bm.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    public String getUrl() {
        if (this.Bm == null) {
            return null;
        }
        try {
            return this.Bm.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.Bm == null) {
            return "";
        }
        try {
            return this.Bm.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.Bm;
    }

    public WebViewClient getWebViewClient() {
        return this.DaZ;
    }

    public boolean hasOverlappingRendering() {
        return false;
    }

    public boolean l_() {
        return this.ySz;
    }

    public void nO() {
        try {
            this.Bm.goBack();
        } catch (Throwable unused) {
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.jT.set(true);
        if (this.Zgl.get() && !this.sp.get()) {
            feP();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.jT.set(false);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent Is2;
        try {
            Is(motionEvent);
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.vZ && (Is2 = Is((View) this)) != null) {
                Is2.requestDisallowInterceptTouchEvent(true);
            }
            return onInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public void rJU() {
        if (this.Bm != null) {
            removeAllViews();
            setBackground((Drawable) null);
            try {
                this.Bm.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.Bm, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void removeAllViews() {
        try {
            this.Bm.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void sWS() {
        if (this.Bm != null) {
            try {
                this.Bm.onPause();
            } catch (Throwable unused) {
            }
        }
    }

    public void setAllowFileAccess(boolean z) {
        try {
            this.Bm.getSettings().setAllowFileAccess(z);
        } catch (Throwable unused) {
        }
    }

    public void setAlpha(float f) {
        try {
            super.setAlpha(f);
            this.Bm.setAlpha(f);
        } catch (Throwable unused) {
        }
    }

    public void setBackgroundColor(int i) {
        try {
            this.Bm.setBackgroundColor(i);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        try {
            this.Bm.getSettings().setBuiltInZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i) {
        try {
            this.Bm.getSettings().setCacheMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i) {
        this.aW = i;
    }

    public void setDatabaseEnabled(boolean z) {
        try {
            this.Bm.getSettings().setDatabaseEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f) {
        this.hi = f;
    }

    public void setDefaultFontSize(int i) {
        try {
            this.Bm.getSettings().setDefaultFontSize(i);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.Bm.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z) {
        try {
            this.Bm.getSettings().setDisplayZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z) {
        try {
            this.Bm.getSettings().setDomStorageEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.Bm.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.vZ = z;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        try {
            this.Bm.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z) {
        try {
            this.Bm.getSettings().setJavaScriptEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z) {
        this.bTR = z;
    }

    public void setLandingPageClickBegin(long j) {
        this.Ki = j;
    }

    public void setLandingPageClickEnd(long j) {
        this.oGK = j;
    }

    public void setLayerType(int i, Paint paint) {
        try {
            this.Bm.setLayerType(i, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.Bm.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        try {
            this.Bm.getSettings().setLoadWithOverviewMode(z);
        } catch (Throwable unused) {
        }
    }

    public void setLpPreRender(boolean z) {
        this.ySz = z;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.VH.vDE.Is is) {
        this.EM = is;
    }

    public void setMixedContentMode(int i) {
        try {
            this.Bm.getSettings().setMixedContentMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z) {
        try {
            this.Bm.setNetworkAvailable(z);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(vDE vde) {
        this.vW = vde;
    }

    public void setOverScrollMode(int i) {
        try {
            this.Bm.setOverScrollMode(i);
            super.setOverScrollMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setPreError(boolean z) {
        this.Xfp = z;
    }

    public void setPreFinish(boolean z) {
        this.HO = z;
    }

    public void setPreProgressHundred(boolean z) {
        this.iEF = z;
    }

    public void setPreStart(boolean z) {
        this.feP = z;
    }

    public void setRecycler(boolean z) {
        if (this.Bm != null && (this.Bm instanceof eV)) {
            ((eV) this.Bm).setRecycler(z);
        }
    }

    public void setShakeValue(float f) {
        this.SSI = f;
    }

    public void setSupportZoom(boolean z) {
        try {
            this.Bm.getSettings().setSupportZoom(z);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.eV = str;
        Is is = this.uQ;
        if (is != null) {
            is.Is(str);
        }
        EM em = this.Dv;
        if (em != null) {
            em.Is(str);
        }
    }

    public void setTouchStateListener(EM em) {
        this.Ayh = em;
    }

    public void setUseWideViewPort(boolean z) {
        try {
            this.Bm.getSettings().setUseWideViewPort(z);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.Bm.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    public void setVisibility(int i) {
        try {
            super.setVisibility(i);
            this.Bm.setVisibility(i);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.Bm.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof EM) {
                setTouchStateListener((EM) webViewClient);
            } else {
                setTouchStateListener((EM) null);
            }
            if (webViewClient == null) {
                webViewClient = new Is();
            }
            this.DaZ = webViewClient;
            this.Bm.setWebViewClient(new bTR(this.YWK, webViewClient, this.ID));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f) {
        this.zN = f;
    }

    public void uQ() {
        try {
            this.Bm.clearView();
        } catch (Throwable unused) {
        }
    }

    public boolean vDE() {
        return this.feP;
    }

    public void vZ() {
        if (this.Bm != null) {
            this.Bm.onResume();
        }
    }

    public rJU(Context context, boolean z) {
        super(Is(context));
        this.Da = 0.0f;
        this.VH = 0.0f;
        this.nO = 0;
        this.PLq = 0;
        this.eAq = 0;
        this.vZ = false;
        this.SSI = 20.0f;
        this.zN = 50.0f;
        this.jT = new AtomicBoolean();
        this.Zgl = new AtomicBoolean();
        this.sp = new AtomicBoolean();
        this.JB = context;
        if (!z) {
            try {
                this.Bm = Is((AttributeSet) null, 0);
                rJU();
            } catch (Throwable unused) {
            }
            vDE(Is(context));
        }
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.Bm.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    private void vDE(Context context) {
        Eq(context);
        ySz();
        Dv();
    }

    public boolean Eq() {
        return this.HO;
    }

    public void Is(boolean z, int i, int i2, List<Integer> list, int i3, List<String> list2) {
        if (z && this.Bm != null && (this.Bm instanceof eV)) {
            this.uQ = new Is(this.JB, i, i2, list, i3);
            this.ID = list2;
            if (!TextUtils.isEmpty(this.eV)) {
                this.uQ.Is(this.eV);
            }
            ((eV) this.Bm).setTouchListenerProxy(this.uQ);
            this.YWK = this.uQ.Is();
        }
    }

    public String getTag() {
        return this.eV;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0018 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean Eq(android.view.View r3) {
        /*
            r0 = 1
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x0018 }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = "android.support.v4.view.ScrollingView"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            boolean r1 = r1.isInstance(r3)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            return r0
        L_0x0018:
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x002f }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x002f }
            java.lang.String r2 = "androidx.core.view.ScrollingView"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x002f
            boolean r3 = r1.isInstance(r3)     // Catch:{ all -> 0x002f }
            if (r3 == 0) goto L_0x002f
            return r0
        L_0x002f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.VH.rJU.Eq(android.view.View):boolean");
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0018 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean vDE(android.view.View r3) {
        /*
            r0 = 1
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x0018 }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = "android.support.v4.view.ViewPager"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            boolean r1 = r1.isInstance(r3)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            return r0
        L_0x0018:
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x002f }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ all -> 0x002f }
            java.lang.String r2 = "androidx.viewpager.widget.ViewPager"
            java.lang.Class r1 = r1.loadClass(r2)     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x002f
            boolean r3 = r1.isInstance(r3)     // Catch:{ all -> 0x002f }
            if (r3 == 0) goto L_0x002f
            return r0
        L_0x002f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.VH.rJU.vDE(android.view.View):boolean");
    }

    public void Is(int i, long j) {
        if (this.Bm != null && (this.Bm instanceof eV)) {
            this.Dv = new EM(this.JB, this.uQ, i, j, this);
            if (!TextUtils.isEmpty(this.eV)) {
                this.Dv.Is(this.eV);
            }
            ((eV) this.Bm).setTouchListenerProxy(this.Dv);
        }
    }

    public void Is(boolean z, View view) {
        if (z) {
            this.sWS = view;
            view.setVisibility(8);
            View view2 = this.sWS;
            if (view2 != null && view2.getParent() == null) {
                addView(this.sWS, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    private WebView Is(AttributeSet attributeSet, int i) {
        Eq eq = Vf;
        if (eq != null) {
            return eq.createWebView(getContext(), attributeSet, i);
        }
        if (attributeSet == null) {
            return new WebView(Is(this.JB));
        }
        return new WebView(Is(this.JB), attributeSet);
    }

    public void Is(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.Bm.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    public void Is(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.Bm.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    public void Is(boolean z) {
        try {
            this.Bm.clearCache(z);
        } catch (Throwable unused) {
        }
    }

    public ViewParent Is(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (vDE(view2) || Eq(view2)) ? parent : Is(view2);
    }

    public void Is(Object obj, String str) {
        try {
            this.Bm.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    private void Is(MotionEvent motionEvent) {
        if (this.bTR && this.EM != null) {
            if ((this.eV != null || this.rJU != null) && motionEvent != null) {
                try {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        this.Da = motionEvent.getRawX();
                        this.VH = motionEvent.getRawY();
                        this.nO = System.currentTimeMillis();
                        this.rJU = new JSONObject();
                        if (this.Bm != null) {
                            this.Ki = this.nO;
                        }
                    } else if (action == 1 || action == 3) {
                        this.rJU.put("start_x", String.valueOf(this.Da));
                        this.rJU.put("start_y", String.valueOf(this.VH));
                        this.rJU.put("offset_x", String.valueOf(motionEvent.getRawX() - this.Da));
                        this.rJU.put("offset_y", String.valueOf(motionEvent.getRawY() - this.VH));
                        this.rJU.put("url", String.valueOf(getUrl()));
                        this.rJU.put("tag", "");
                        this.PLq = System.currentTimeMillis();
                        if (this.Bm != null) {
                            this.oGK = this.PLq;
                        }
                        this.rJU.put("down_time", this.nO);
                        this.rJU.put("up_time", this.PLq);
                        if (com.bytedance.sdk.component.VH.Is.Is.Is().vDE() != null) {
                            long j = this.eAq;
                            long j2 = this.nO;
                            if (j != j2) {
                                this.eAq = j2;
                                com.bytedance.sdk.component.VH.Is.Is.Is().vDE().Is(this.EM, this.eV, "in_web_click", this.rJU, this.PLq - this.nO);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
