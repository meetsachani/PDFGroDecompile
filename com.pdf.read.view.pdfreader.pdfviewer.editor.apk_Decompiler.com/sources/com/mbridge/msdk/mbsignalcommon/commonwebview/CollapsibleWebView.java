package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class CollapsibleWebView extends CommonWebView {
    private CopyOnWriteArrayList<CommonWebView.h> v;
    private CopyOnWriteArrayList<CommonWebView.h> w;
    private CopyOnWriteArrayList<e> x;
    private String y;
    private String z;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            CollapsibleWebView.this.hideToolBarButton("doCollapse");
            CollapsibleWebView.this.showToolBarButton("doSpand");
            CollapsibleWebView.this.d();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            CollapsibleWebView.this.hideToolBarButton("doSpand");
            CollapsibleWebView.this.showToolBarButton("doCollapse");
            CollapsibleWebView.this.e();
        }
    }

    public class c implements CommonWebView.i {
        public c() {
        }

        public void a(String str) {
            CollapsibleWebView collapsibleWebView = CollapsibleWebView.this;
            collapsibleWebView.b((View) collapsibleWebView.j, str);
        }
    }

    public class d extends WebViewClient {
        Boolean a = Boolean.FALSE;

        /* renamed from: b  reason: collision with root package name */
        String f5740b = "";

        public d() {
        }

        public void onPageFinished(WebView webView, String str) {
            if (!this.a.booleanValue()) {
                CollapsibleWebView.this.a((View) webView, str);
                this.a = Boolean.FALSE;
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (!TextUtils.isEmpty(str)) {
                this.f5740b = str;
            }
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "error");
            hashMap.put("url", str2);
            hashMap.put("description", str);
            if (!this.a.booleanValue() && this.f5740b.equals(str2)) {
                this.a = Boolean.TRUE;
                CollapsibleWebView.this.b((View) webView, (Map<String, String>) hashMap);
            }
            CollapsibleWebView.this.a((View) webView, (Map<String, String>) hashMap);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            HashMap OooO0oo = C3038OoooO.OooO0oo("type", "http");
            String str = webResourceRequest.getUrl() + "";
            OooO0oo.put("url", str);
            OooO0oo.put("statusCode", webResourceResponse.getStatusCode() + "");
            OooO0oo.put("description", "http error");
            if (!this.a.booleanValue() && (this.f5740b.equals(str) || TextUtils.isEmpty(this.f5740b))) {
                this.a = Boolean.TRUE;
                CollapsibleWebView.this.b((View) webView, (Map<String, String>) OooO0oo);
            }
            CollapsibleWebView.this.a((View) webView, (Map<String, String>) OooO0oo);
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            HashMap OooO0oo = C3038OoooO.OooO0oo("type", "ssl");
            OooO0oo.put("url", sslError.getUrl());
            OooO0oo.put("description", "ssl error");
            if (!this.a.booleanValue()) {
                String str = this.f5740b;
                if (str.equals(sslError.getUrl() + "")) {
                    this.a = Boolean.TRUE;
                    CollapsibleWebView.this.b((View) webView, (Map<String, String>) OooO0oo);
                }
            }
            CollapsibleWebView.this.a((View) webView, (Map<String, String>) OooO0oo);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            o0.b("CollapsibleWebView", "WebView called onRenderProcessGone");
            return true;
        }
    }

    public interface e {
        void a(View view, String str);

        void a(View view, Map<String, String> map);

        void b(View view, String str);

        void b(View view, Map<String, String> map);
    }

    public CollapsibleWebView(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public void d() {
        Iterator<CommonWebView.h> it2 = this.v.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    /* access modifiers changed from: private */
    public void e() {
        Iterator<CommonWebView.h> it2 = this.w.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    private ToolBar.b getCollapseButton() {
        return new ToolBar.b("doCollapse").a(false).a("mbridge_arrow_down_white_blackbg").a((View.OnClickListener) new a());
    }

    private ToolBar.b getExpandButton() {
        return new ToolBar.b("doSpand").a("mbridge_arrow_up_black").a((View.OnClickListener) new b());
    }

    public String getCollapseIconName() {
        return this.y;
    }

    public String getExpandIconName() {
        return this.z;
    }

    public void init() {
        super.init();
        this.v = new CopyOnWriteArrayList<>();
        this.w = new CopyOnWriteArrayList<>();
        this.x = new CopyOnWriteArrayList<>();
        this.y = "mbridge_arrow_down_white_blackbg";
        this.z = "mbridge_arrow_up_white";
        useDeeplink();
        initWebViewListener();
        useProgressBar();
        ArrayList arrayList = new ArrayList();
        arrayList.add(getCollapseButton());
        arrayList.add(getExpandButton());
        useDefaultToolBar();
        useCustomizedToolBar(arrayList, true);
    }

    public void initWebViewListener() {
        setPageLoadTimtoutListener(new c());
        setPageLoadTimtout(CommonWebView.DEFAULT_JUMP_TIMEOUT);
        addWebViewClient(new d());
    }

    public void setCollapseIconName(String str) {
        this.y = str;
    }

    public void setCollapseListener(CommonWebView.h hVar) {
        this.v.add(hVar);
    }

    public void setCustomizedToolBarMarginWidthPixel(int i, int i2, int i3, int i4) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.setMargins(i, i2, i3, i4);
        this.c.setLayoutParams(layoutParams);
    }

    public void setExpandIconName(String str) {
        this.z = str;
    }

    public void setExpandListener(CommonWebView.h hVar) {
        this.w.add(hVar);
    }

    public void setPageLoadListener(e eVar) {
        this.x.add(eVar);
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public void a(View view, String str) {
        Iterator<e> it2 = this.x.iterator();
        while (it2.hasNext()) {
            it2.next().a(view, str);
        }
    }

    /* access modifiers changed from: private */
    public void b(View view, Map<String, String> map) {
        Iterator<e> it2 = this.x.iterator();
        while (it2.hasNext()) {
            it2.next().b(view, map);
        }
    }

    /* access modifiers changed from: private */
    public void a(View view, Map<String, String> map) {
        Iterator<e> it2 = this.x.iterator();
        while (it2.hasNext()) {
            it2.next().a(view, map);
        }
    }

    /* access modifiers changed from: private */
    public void b(View view, String str) {
        Iterator<e> it2 = this.x.iterator();
        while (it2.hasNext()) {
            it2.next().b(view, str);
        }
    }
}
