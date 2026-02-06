package oOOO0O0O.oO00oOo;

import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import oOOO0O0O.o0oOoOoo.C5646cWbN6pumKk;
import oOOO0O0O.oO00oO0.C7448OooOOoo;
import oOOO0O0O.oO00oOo0.BsUTWEAMAI;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO0O0;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9917BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7533R7N8DF4OVS extends RelativeLayout {
    @NotNull
    public static final C7535Wja3o2vx62 Companion = new C7535Wja3o2vx62((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "MRAIDAdWidget";
    @Nullable
    private C7530HISPj7KHQ7 closeDelegate;
    @Nullable
    private C7529DxDJysLV5r onViewTouchListener;
    @Nullable
    private C7528BsUTWEAMAI orientationDelegate;
    /* access modifiers changed from: private */
    @Nullable
    public WebView webView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7533R7N8DF4OVS(@NotNull Context context) throws InstantiationException {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        WebView webView2 = OooOo00.INSTANCE.getWebView(context);
        this.webView = webView2;
        if (webView2 != null) {
            webView2.setLayoutParams(layoutParams);
        }
        WebView webView3 = this.webView;
        if (webView3 != null) {
            webView3.setTag("VungleWebView");
        }
        addView(this.webView, layoutParams);
        bindListeners();
        prepare();
    }

    private final void bindListeners() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setOnTouchListener(new C5646cWbN6pumKk(this, 2));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: bindListeners$lambda-0  reason: not valid java name */
    public static final boolean m4407bindListeners$lambda0(C7533R7N8DF4OVS r7n8df4ovs, View view, MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "this$0");
        C7529DxDJysLV5r dxDJysLV5r = r7n8df4ovs.onViewTouchListener;
        if (dxDJysLV5r != null) {
            return dxDJysLV5r.onTouch(motionEvent);
        }
        return false;
    }

    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    private final void prepare() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setLayerType(2, (Paint) null);
            webView2.setBackgroundColor(0);
            webView2.setVisibility(8);
        }
    }

    public final void close() {
        C7530HISPj7KHQ7 hISPj7KHQ7 = this.closeDelegate;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.close();
        }
    }

    public final void destroyWebView(long j) {
        if (j <= 0) {
            new C7537eyd3OXAZgV(this).run();
        } else {
            new OooO0O0().schedule(new C7537eyd3OXAZgV(this), j);
        }
    }

    @Nullable
    public final C7530HISPj7KHQ7 getCloseDelegate$vungle_ads_release() {
        return this.closeDelegate;
    }

    @Nullable
    public final C7529DxDJysLV5r getOnViewTouchListener$vungle_ads_release() {
        return this.onViewTouchListener;
    }

    @Nullable
    public final C7528BsUTWEAMAI getOrientationDelegate$vungle_ads_release() {
        return this.orientationDelegate;
    }

    @Nullable
    public final String getUrl() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            return webView2.getUrl();
        }
        return null;
    }

    public final void linkWebView(@NotNull WebViewClient webViewClient, @Nullable C7448OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(webViewClient, "vngWebViewClient");
        WebView webView2 = this.webView;
        if (webView2 != null) {
            C9917BsUTWEAMAI.INSTANCE.applyWebSettings(webView2, oooOOoo);
            webView2.setWebViewClient(webViewClient);
        }
    }

    public void onAttachedToWindow() {
        ViewGroup.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -1;
            layoutParams2.width = -1;
        }
        WebView webView2 = this.webView;
        if (webView2 != null && (layoutParams = webView2.getLayoutParams()) != null) {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public final void pauseWeb() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.onPause();
        }
    }

    public final void resumeWeb() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.onResume();
        }
    }

    public final void setCloseDelegate(@NotNull C7530HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "closeDelegate");
        this.closeDelegate = hISPj7KHQ7;
    }

    public final void setCloseDelegate$vungle_ads_release(@Nullable C7530HISPj7KHQ7 hISPj7KHQ7) {
        this.closeDelegate = hISPj7KHQ7;
    }

    public final void setOnViewTouchListener(@Nullable C7529DxDJysLV5r dxDJysLV5r) {
        this.onViewTouchListener = dxDJysLV5r;
    }

    public final void setOnViewTouchListener$vungle_ads_release(@Nullable C7529DxDJysLV5r dxDJysLV5r) {
        this.onViewTouchListener = dxDJysLV5r;
    }

    public final void setOrientation(int i) {
        C7528BsUTWEAMAI bsUTWEAMAI = this.orientationDelegate;
        if (bsUTWEAMAI != null) {
            ((BsUTWEAMAI) bsUTWEAMAI).setOrientation(i);
        }
    }

    public final void setOrientationDelegate(@Nullable C7528BsUTWEAMAI bsUTWEAMAI) {
        this.orientationDelegate = bsUTWEAMAI;
    }

    public final void setOrientationDelegate$vungle_ads_release(@Nullable C7528BsUTWEAMAI bsUTWEAMAI) {
        this.orientationDelegate = bsUTWEAMAI;
    }

    public final void showWebsite(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        OooO.Companion.d(TAG, "loadUrl: ".concat(str));
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setVisibility(0);
            webView2.loadUrl(str);
        }
    }
}
