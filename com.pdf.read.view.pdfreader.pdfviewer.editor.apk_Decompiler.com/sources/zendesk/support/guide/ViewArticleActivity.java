package zendesk.support.guide;

import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.supportv1.v7.app.AppCompatActivity;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import com.facebook.internal.C3571OooOOoo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.text.DateFormat;
import java.util.Locale;
import oOOO0O0O.OooO0oo.BsUTWEAMAI;
import oOOO0O0O.OooO0oo.OooO0O0;
import oOOO0O0O.OooO0oo.cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9321OooO0O0;
import oOOO0O0O.oOOOOoo.C9359Oooo0oO;
import oOOO0O0O.oOOOOoo.C9360Oooo0oo;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import oOOO0O0O.oOOOOooO.C9465HISPj7KHQ7;
import oOOO0O0O.oOOOOooO.C9473OooO0oo;
import oOOO0O0O.oOOOOooO.C9526o00000oO;
import oOOO0O0O.oOOOOooO.C9528o0000OOo;
import oOOO0O0O.oOOOOooO.C9539o0ooOoO;
import oOOO0O0O.oOOOOooO.o00000O;
import oOOO0O0O.oOOOOooO.o0OO00O;
import oOOO0O0O.oOOOOooo.C9545OyIbF7L6XB;
import oOOO0O0O.oOOOOooo.C9547SJowARcXwM;
import oOOO0O0O.oOOOOooo.C9548Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9739R7N8DF4OVS;
import okhttp3.OkHttpClient;
import zendesk.support.AttachmentType;
import zendesk.support.HISPj7KHQ7;
import zendesk.support.SdkDependencyProvider;

public class ViewArticleActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    private static final Integer NETWORK_AWARE_ID = 57564;
    public static final /* synthetic */ int o0000oOo = 0;
    /* access modifiers changed from: private */
    public C9545OyIbF7L6XB adapter;
    /* access modifiers changed from: private */
    public ArticleViewModel article;
    private WebView articleContentWebView;
    /* access modifiers changed from: private */
    public Long articleId;
    private C9548Wja3o2vx62 articleVotingView;
    /* access modifiers changed from: private */
    public ListView attachmentListView;
    private C9739R7N8DF4OVS attachmentRequestCallback;
    /* access modifiers changed from: private */
    public ArticleUiConfig config;
    private BsUTWEAMAI coordinatorLayout;
    private final Handler handler = new Handler();
    private final C9359Oooo0oO networkConnectionCallbacks = new DxDJysLV5r(this);
    public C9360Oooo0oo o0000o;
    public C9321OooO0O0 o0000o0;
    public o00000O o0000o0O;
    public C9473OooO0oo o0000o0o;
    public OkHttpClient o0000oO0;
    public C9539o0ooOoO o0000oOO;
    private ProgressBar progressView;
    private final C9465HISPj7KHQ7 settingsAggregatedCallback = new C9465HISPj7KHQ7();
    private cWbN6pumKk snackbar;

    public enum LoadingState {
        LOADING,
        DISPLAYING,
        ERRORED,
        ERRORED_ATTACHMENT
    }

    public static void OooO0O0(ViewArticleActivity viewArticleActivity, long j) {
        viewArticleActivity.getClass();
        viewArticleActivity.OooO0oo(LoadingState.LOADING);
        ((C9526o00000oO) viewArticleActivity.o0000o0o).DxDJysLV5r(Long.valueOf(j), AttachmentType.BLOCK, viewArticleActivity.attachmentRequestCallback);
    }

    public final void OooO0Oo() {
        if (this.settingsAggregatedCallback.eyd3OXAZgV(new C9547SJowARcXwM(this, 0))) {
            ((C9528o0000OOo) this.o0000oOO).eyd3OXAZgV(this.settingsAggregatedCallback);
        }
    }

    public final void OooO0o(long j) {
        OooO0oo(LoadingState.LOADING);
        ((C9526o00000oO) this.o0000o0o).eyd3OXAZgV(Long.valueOf(j), new Wja3o2vx62(this, 0));
    }

    public final void OooO0o0() {
        cWbN6pumKk cwbn6pumkk = this.snackbar;
        if (cwbn6pumkk != null) {
            OooO0O0.HISPj7KHQ7().R7N8DF4OVS(cwbn6pumkk.HISPj7KHQ7);
            this.snackbar = null;
        }
    }

    public final void OooO0oO() {
        String str;
        String str2;
        int size;
        setTitle(getString(2131624504, new Object[]{this.article.getTitle()}));
        OooO0oo(LoadingState.DISPLAYING);
        DxDJysLV5r();
        String authorName = this.article.getAuthorName();
        if (this.article.getCreatedAt() != null) {
            LocaleList locales = getResources().getConfiguration().getLocales();
            if ((locales instanceof LocaleList) && (size = locales.size()) > 0) {
                Locale[] localeArr = new Locale[size];
                for (int i = 0; i < size; i++) {
                    localeArr[i] = locales.get(i);
                }
                oOOO0O0O.OooOOo.BsUTWEAMAI.HISPj7KHQ7.eyd3OXAZgV(localeArr);
            }
            str = DateFormat.getDateInstance(1, oOOO0O0O.OooOOo.BsUTWEAMAI.HISPj7KHQ7.HISPj7KHQ7()).format(this.article.getCreatedAt());
        } else {
            str = null;
        }
        if (str == null || authorName == null) {
            str2 = "";
        } else {
            Locale locale = Locale.US;
            str2 = authorName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(2131624471) + " <span dir=\"auto\">" + str + "</span>";
        }
        this.articleContentWebView.loadDataWithBaseURL(this.o0000o0.eyd3OXAZgV(), getString(2131624470, new Object[]{"file:///android_asset/help_center_article_style.css", this.article.getTitle(), this.article.getBody(), str2}), "text/html", C.UTF8_NAME, (String) null);
        this.handler.postDelayed(new eyd3OXAZgV(this), 250);
    }

    public final void OooO0oo(LoadingState loadingState) {
        if (loadingState == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB("ViewArticleActivity", "LoadingState was null, nothing to do", new Object[0]);
            return;
        }
        int i = BsUTWEAMAI.HISPj7KHQ7[loadingState.ordinal()];
        if (i == 1) {
            o0OO00O.HISPj7KHQ7(0, this.progressView);
            o0OO00O.HISPj7KHQ7(8, this.attachmentListView);
        } else if (i == 2) {
            o0OO00O.HISPj7KHQ7(8, this.progressView);
            o0OO00O.HISPj7KHQ7(0, this.attachmentListView);
        } else if (i == 3 || i == 4) {
            o0OO00O.HISPj7KHQ7(8, this.progressView);
            o0OO00O.HISPj7KHQ7(8, this.attachmentListView);
            OooO0o0();
            int i2 = cWbN6pumKk.eyd3OXAZgV;
            throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v15, types: [android.widget.ArrayAdapter, android.widget.ListAdapter, oOOO0O0O.oOOOOooo.OyIbF7L6XB] */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getTheme().applyStyle(2131689983, true);
        setContentView(2131493038);
        SdkDependencyProvider sdkDependencyProvider = SdkDependencyProvider.INSTANCE;
        if (!sdkDependencyProvider.isInitialized()) {
            C7543eyd3OXAZgV.DxDJysLV5r("ViewArticleActivity", "Zendesk is not initialized or no identity was set. Make sure Zendesk.INSTANCE.init(...), Zendesk.INSTANCE.setIdentity(...), Support.INSTANCE.init(...) was called ", new Object[0]);
            finish();
            return;
        }
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296962));
        findViewById(2131296959).setVisibility(8);
        BsUTWEAMAI();
        DxDJysLV5r();
        ArticleUiConfig articleUiConfig = (ArticleUiConfig) C9462HISPj7KHQ7.Wja3o2vx62(getIntent().getExtras(), ArticleUiConfig.class);
        this.config = articleUiConfig;
        if (articleUiConfig == null || articleUiConfig.getConfigurationState() == -1) {
            C7543eyd3OXAZgV.DxDJysLV5r("ViewArticleActivity", "No configuration found. Please use ViewArticleActivity.builder()", new Object[0]);
            finish();
            return;
        }
        this.attachmentListView = (ListView) findViewById(2131296958);
        ? arrayAdapter = new ArrayAdapter(this, 2131493056);
        this.adapter = arrayAdapter;
        this.attachmentListView.setAdapter(arrayAdapter);
        this.attachmentListView.setOnItemClickListener(this);
        ((HISPj7KHQ7) sdkDependencyProvider.provideSupportSdkComponent()).OooO0Oo(this);
        WebView webView = (WebView) findViewById(2131296960);
        this.articleContentWebView = webView;
        webView.setWebChromeClient(new WebChromeClient());
        this.articleContentWebView.getSettings().setJavaScriptEnabled(true);
        WebView webView2 = this.articleContentWebView;
        if (webView2 == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB("ViewArticleActivity", "The webview is null. Make sure you initialise it before trying to add the interceptor", new Object[0]);
        } else {
            webView2.setWebViewClient(new C3571OooOOoo(this, 2));
        }
        this.articleContentWebView.getSettings().setMixedContentMode(0);
        WebView.setWebContentsDebuggingEnabled(true);
        this.progressView = (ProgressBar) findViewById(2131296961);
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296957));
        if (this.config.getConfigurationState() == 2) {
            ArticleViewModel article2 = this.config.getArticle();
            this.article = article2;
            if (article2 != null) {
                this.articleId = Long.valueOf(article2.getId());
            }
            OooO0oO();
        } else {
            OooO0o(this.config.getArticleId());
            this.articleId = Long.valueOf(this.config.getArticleId());
        }
        if (this.config.isContactUsButtonVisible()) {
            C2371HISPj7KHQ7.OooOOo(findViewById(2131296399));
            throw null;
        } else {
            C2371HISPj7KHQ7.OooOOo(findViewById(2131296320));
            throw null;
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        this.settingsAggregatedCallback.DxDJysLV5r();
        WebView webView = this.articleContentWebView;
        if (webView != null) {
            webView.destroy();
        }
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        adapterView.getItemAtPosition(i);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public final void onStart() {
        super.onStart();
        this.attachmentRequestCallback = new C9739R7N8DF4OVS(new Wja3o2vx62(this, 1));
        ((zendesk.core.HISPj7KHQ7) this.o0000o).eyd3OXAZgV(NETWORK_AWARE_ID, this.networkConnectionCallbacks);
        ((zendesk.core.HISPj7KHQ7) this.o0000o).BsUTWEAMAI();
    }

    public final void onStop() {
        super.onStop();
        C9739R7N8DF4OVS r7n8df4ovs = this.attachmentRequestCallback;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.eyd3OXAZgV();
            this.attachmentRequestCallback = null;
        }
        ((zendesk.core.HISPj7KHQ7) this.o0000o).R7N8DF4OVS(NETWORK_AWARE_ID);
        ((zendesk.core.HISPj7KHQ7) this.o0000o).cWbN6pumKk();
    }
}
