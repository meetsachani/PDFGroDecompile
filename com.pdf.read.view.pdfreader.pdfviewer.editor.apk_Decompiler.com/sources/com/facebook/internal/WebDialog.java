package com.facebook.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookSdk;
import com.facebook.cWbN6pumKk;
import com.facebook.common.R;
import com.facebook.login.LoginTargetApp;
import com.google.logging.type.LogSeverity;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class WebDialog extends Dialog {
    private static final int API_EC_DIALOG_CANCEL = 4201;
    private static final int BACKGROUND_GRAY = -872415232;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static final int DEFAULT_THEME = R.style.com_facebook_activity_theme;
    public static final boolean DISABLE_SSL_CHECK_FOR_TESTING = false;
    @NotNull
    private static final String DISPLAY_TOUCH = "touch";
    @NotNull
    private static final String LOG_TAG = "FacebookSDK.WebDialog";
    private static final int MAX_PADDING_SCREEN_HEIGHT = 1280;
    private static final int MAX_PADDING_SCREEN_WIDTH = 800;
    private static final double MIN_SCALE_FACTOR = 0.5d;
    private static final int NO_PADDING_SCREEN_HEIGHT = 800;
    private static final int NO_PADDING_SCREEN_WIDTH = 480;
    @NotNull
    private static final String PLATFORM_DIALOG_PATH_REGEX = "^/(v\\d+\\.\\d+/)??dialog/.*";
    /* access modifiers changed from: private */
    @Nullable
    public static InitCallback initCallback;
    /* access modifiers changed from: private */
    public static volatile int webDialogTheme;
    /* access modifiers changed from: private */
    @Nullable
    public FrameLayout contentFrameLayout;
    /* access modifiers changed from: private */
    @Nullable
    public ImageView crossImageView;
    /* access modifiers changed from: private */
    @NotNull
    public String expectedRedirectUrl;
    /* access modifiers changed from: private */
    public boolean isDetached;
    private boolean isListenerCalled;
    /* access modifiers changed from: private */
    public boolean isPageFinished;
    @Nullable
    private OnCompleteListener onCompleteListener;
    /* access modifiers changed from: private */
    @Nullable
    public ProgressDialog spinner;
    @Nullable
    private C3572OooOo0 uploadTask;
    /* access modifiers changed from: private */
    @Nullable
    public String url;
    @Nullable
    private WebView webView;
    @Nullable
    private WindowManager.LayoutParams windowParams;

    public interface InitCallback {
        void onInit(@Nullable WebView webView);
    }

    public interface OnCompleteListener {
        void onComplete(@Nullable Bundle bundle, @Nullable FacebookException facebookException);
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public WebDialog(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            com.facebook.internal.WebDialog$Companion r0 = Companion
            int r1 = r0.getWebDialogTheme()
            if (r1 != 0) goto L_0x0016
            int r1 = r0.getWebDialogTheme()
        L_0x0016:
            r2.<init>(r3, r1)
            java.lang.String r3 = "fbconnect://success"
            r2.expectedRedirectUrl = r3
            r2.url = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.WebDialog.<init>(android.content.Context, java.lang.String):void");
    }

    public static int HISPj7KHQ7(int i, float f, int i2, int i3) {
        int i4 = (int) (((float) i) / f);
        return (int) (((double) i) * (i4 <= i2 ? 1.0d : i4 >= i3 ? 0.5d : ((((double) (i3 - i4)) / ((double) (i3 - i2))) * MIN_SCALE_FACTOR) + MIN_SCALE_FACTOR));
    }

    public static final void eyd3OXAZgV(Context context) {
        Companion companion = Companion;
        companion.getClass();
        if (context != null) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo != null ? applicationInfo.metaData : null) != null && webDialogTheme == 0) {
                    companion.setWebDialogTheme(applicationInfo.metaData.getInt(FacebookSdk.WEB_DIALOG_THEME));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public static final int getWebDialogTheme() {
        return Companion.getWebDialogTheme();
    }

    @NotNull
    public static final WebDialog newInstance(@NotNull Context context, @Nullable String str, @Nullable Bundle bundle, int i, @Nullable OnCompleteListener onCompleteListener2) {
        return Companion.newInstance(context, str, bundle, i, onCompleteListener2);
    }

    public static final void setInitCallback(@Nullable InitCallback initCallback2) {
        Companion.setInitCallback(initCallback2);
    }

    public static final void setWebDialogTheme(int i) {
        Companion.setWebDialogTheme(i);
    }

    public final boolean BsUTWEAMAI() {
        return this.isPageFinished;
    }

    public final boolean DxDJysLV5r() {
        return this.isListenerCalled;
    }

    public final void OyIbF7L6XB(int i) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        WebView webView2 = new WebView(getContext());
        this.webView = webView2;
        InitCallback initCallback2 = initCallback;
        if (initCallback2 != null) {
            initCallback2.onInit(webView2);
        }
        WebView webView3 = this.webView;
        if (webView3 != null) {
            webView3.setVerticalScrollBarEnabled(false);
        }
        WebView webView4 = this.webView;
        if (webView4 != null) {
            webView4.setHorizontalScrollBarEnabled(false);
        }
        WebView webView5 = this.webView;
        if (webView5 != null) {
            webView5.setWebViewClient(new C3571OooOOoo(this, 0));
        }
        WebView webView6 = this.webView;
        WebSettings webSettings = null;
        WebSettings settings = webView6 != null ? webView6.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView7 = this.webView;
        if (webView7 != null) {
            String str = this.url;
            if (str != null) {
                webView7.loadUrl(str);
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        WebView webView8 = this.webView;
        if (webView8 != null) {
            webView8.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView9 = this.webView;
        if (webView9 != null) {
            webView9.setVisibility(4);
        }
        WebView webView10 = this.webView;
        WebSettings settings2 = webView10 != null ? webView10.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView11 = this.webView;
        if (webView11 != null) {
            webSettings = webView11.getSettings();
        }
        if (webSettings != null) {
            webSettings.setSaveFormData(false);
        }
        WebView webView12 = this.webView;
        if (webView12 != null) {
            webView12.setFocusable(true);
        }
        WebView webView13 = this.webView;
        if (webView13 != null) {
            webView13.setFocusableInTouchMode(true);
        }
        WebView webView14 = this.webView;
        if (webView14 != null) {
            webView14.setOnTouchListener(new C3570OooOOo0(0));
        }
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addView(this.webView);
        linearLayout.setBackgroundColor(BACKGROUND_GRAY);
        FrameLayout frameLayout = this.contentFrameLayout;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    public final void R7N8DF4OVS(Exception exc) {
        if (this.onCompleteListener != null && !this.isListenerCalled) {
            this.isListenerCalled = true;
            FacebookException facebookException = exc instanceof FacebookException ? (FacebookException) exc : new FacebookException((Throwable) exc);
            OnCompleteListener onCompleteListener2 = this.onCompleteListener;
            if (onCompleteListener2 != null) {
                onCompleteListener2.onComplete((Bundle) null, facebookException);
            }
            dismiss();
        }
    }

    public final void SJowARcXwM(String str) {
        C8255OooO0o0.OooOOO0(str, "expectedRedirectUrl");
        this.expectedRedirectUrl = str;
    }

    public final WebView Wja3o2vx62() {
        return this.webView;
    }

    public final void cWbN6pumKk(Bundle bundle) {
        OnCompleteListener onCompleteListener2 = this.onCompleteListener;
        if (onCompleteListener2 != null && !this.isListenerCalled) {
            this.isListenerCalled = true;
            onCompleteListener2.onComplete(bundle, (FacebookException) null);
            dismiss();
        }
    }

    public void cancel() {
        if (this.onCompleteListener != null && !this.isListenerCalled) {
            R7N8DF4OVS(new FacebookOperationCanceledException());
        }
    }

    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.stopLoading();
        }
        if (!this.isDetached && (progressDialog = this.spinner) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    @Nullable
    public final OnCompleteListener getOnCompleteListener() {
        return this.onCompleteListener;
    }

    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.isDetached = false;
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "context");
        if (Utility.mustFixWindowParamsForAutofill(context) && (layoutParams = this.windowParams) != null) {
            IBinder iBinder = null;
            if ((layoutParams != null ? layoutParams.token : null) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                StringBuilder sb = new StringBuilder("Set token on onAttachedToWindow(): ");
                WindowManager.LayoutParams layoutParams2 = this.windowParams;
                if (layoutParams2 != null) {
                    iBinder = layoutParams2.token;
                }
                sb.append(iBinder);
                Utility.logd(LOG_TAG, sb.toString());
            }
        }
        super.onAttachedToWindow();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.spinner = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.spinner;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.spinner;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.spinner;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new C3569OooOOo(this));
        }
        requestWindowFeature(1);
        this.contentFrameLayout = new FrameLayout(getContext());
        resize();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.crossImageView = imageView;
        imageView.setOnClickListener(new cWbN6pumKk(this, 1));
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.com_facebook_close);
        ImageView imageView2 = this.crossImageView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.crossImageView;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.url != null) {
            ImageView imageView4 = this.crossImageView;
            if (imageView4 != null) {
                OyIbF7L6XB((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        FrameLayout frameLayout = this.contentFrameLayout;
        if (frameLayout != null) {
            frameLayout.addView(this.crossImageView, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.contentFrameLayout;
        if (frameLayout2 != null) {
            setContentView(frameLayout2);
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public void onDetachedFromWindow() {
        this.isDetached = true;
        super.onDetachedFromWindow();
    }

    public boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (i == 4) {
            WebView webView2 = this.webView;
            if (webView2 == null || webView2 == null || !webView2.canGoBack()) {
                cancel();
            } else {
                WebView webView3 = this.webView;
                if (webView3 != null) {
                    webView3.goBack();
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void onStart() {
        super.onStart();
        C3572OooOo0 oooOo0 = this.uploadTask;
        if (oooOo0 != null) {
            if ((oooOo0 != null ? oooOo0.getStatus() : null) == AsyncTask.Status.PENDING) {
                C3572OooOo0 oooOo02 = this.uploadTask;
                if (oooOo02 != null) {
                    oooOo02.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.spinner;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        resize();
    }

    public final void onStop() {
        C3572OooOo0 oooOo0 = this.uploadTask;
        if (oooOo0 != null) {
            oooOo0.cancel(true);
            ProgressDialog progressDialog = this.spinner;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    public void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(layoutParams, "params");
        if (layoutParams.token == null) {
            this.windowParams = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }

    @NotNull
    public Bundle parseResponseUri(@Nullable String str) {
        Uri parse = Uri.parse(str);
        Bundle parseUrlQueryString = Utility.parseUrlQueryString(parse.getQuery());
        parseUrlQueryString.putAll(Utility.parseUrlQueryString(parse.getFragment()));
        return parseUrlQueryString;
    }

    public final void resize() {
        Object systemService = getContext().getSystemService("window");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = i < i2 ? i : i2;
        if (i < i2) {
            i = i2;
        }
        int min = Math.min(HISPj7KHQ7(i3, displayMetrics.density, NO_PADDING_SCREEN_WIDTH, LogSeverity.EMERGENCY_VALUE), displayMetrics.widthPixels);
        int min2 = Math.min(HISPj7KHQ7(i, displayMetrics.density, LogSeverity.EMERGENCY_VALUE, MAX_PADDING_SCREEN_HEIGHT), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(min, min2);
        }
    }

    public final void setOnCompleteListener(@Nullable OnCompleteListener onCompleteListener2) {
        this.onCompleteListener = onCompleteListener2;
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public final int getWebDialogTheme() {
            Validate.sdkInitialized();
            return WebDialog.webDialogTheme;
        }

        @NotNull
        public final WebDialog newInstance(@NotNull Context context, @Nullable String str, @Nullable Bundle bundle, int i, @Nullable OnCompleteListener onCompleteListener) {
            C8255OooO0o0.OooOOO0(context, "context");
            WebDialog.eyd3OXAZgV(context);
            return new WebDialog(context, str, bundle, i, LoginTargetApp.FACEBOOK, onCompleteListener, (C8263OyIbF7L6XB) null);
        }

        public final void setInitCallback(@Nullable InitCallback initCallback) {
            WebDialog.initCallback = initCallback;
        }

        public final void setWebDialogTheme(int i) {
            if (i == 0) {
                i = WebDialog.DEFAULT_THEME;
            }
            WebDialog.webDialogTheme = i;
        }

        @NotNull
        public final WebDialog newInstance(@NotNull Context context, @Nullable String str, @Nullable Bundle bundle, int i, @NotNull LoginTargetApp loginTargetApp, @Nullable OnCompleteListener onCompleteListener) {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(loginTargetApp, "targetApp");
            WebDialog.eyd3OXAZgV(context);
            return new WebDialog(context, str, bundle, i, loginTargetApp, onCompleteListener, (C8263OyIbF7L6XB) null);
        }
    }

    @NotNull
    public static final WebDialog newInstance(@NotNull Context context, @Nullable String str, @Nullable Bundle bundle, int i, @NotNull LoginTargetApp loginTargetApp, @Nullable OnCompleteListener onCompleteListener2) {
        return Companion.newInstance(context, str, bundle, i, loginTargetApp, onCompleteListener2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebDialog(Context context, String str, Bundle bundle, int i, LoginTargetApp loginTargetApp, OnCompleteListener onCompleteListener2, C8263OyIbF7L6XB oyIbF7L6XB) {
        super(context, i == 0 ? Companion.getWebDialogTheme() : i);
        Uri uri;
        String str2 = ServerProtocol.DIALOG_REDIRECT_URI;
        this.expectedRedirectUrl = str2;
        bundle = bundle == null ? new Bundle() : bundle;
        str2 = Utility.isChromeOS(context) ? ServerProtocol.DIALOG_REDIRECT_CHROME_OS_URI : str2;
        this.expectedRedirectUrl = str2;
        bundle.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", FacebookSdk.getApplicationId());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{FacebookSdk.getSdkVersion()}, 1)));
        this.onCompleteListener = onCompleteListener2;
        if (!C8255OooO0o0.OooO0o(str, "share") || !bundle.containsKey("media")) {
            if (WhenMappings.$EnumSwitchMapping$0[loginTargetApp.ordinal()] == 1) {
                uri = Utility.buildUri(ServerProtocol.getInstagramDialogAuthority(), ServerProtocol.INSTAGRAM_OAUTH_PATH, bundle);
            } else {
                String dialogAuthority = ServerProtocol.getDialogAuthority();
                uri = Utility.buildUri(dialogAuthority, FacebookSdk.getGraphApiVersion() + "/dialog/" + str, bundle);
            }
            this.url = uri.toString();
            return;
        }
        this.uploadTask = new C3572OooOo0(this, str, bundle);
    }

    public static class Builder {
        @Nullable
        private AccessToken accessToken;
        @Nullable
        private String action;
        @Nullable
        private String applicationId;
        @Nullable
        private Context context;
        @Nullable
        private OnCompleteListener listener;
        @Nullable
        private Bundle parameters;
        private int theme;

        public Builder(@NotNull Context context2, @NotNull String str, @Nullable Bundle bundle) {
            C8255OooO0o0.OooOOO0(context2, "context");
            C8255OooO0o0.OooOOO0(str, "action");
            AccessToken.Companion companion = AccessToken.Companion;
            this.accessToken = companion.getCurrentAccessToken();
            if (!companion.isCurrentAccessTokenActive()) {
                String metadataApplicationId = Utility.getMetadataApplicationId(context2);
                if (metadataApplicationId != null) {
                    this.applicationId = metadataApplicationId;
                } else {
                    throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
            }
            this.context = context2;
            this.action = str;
            if (bundle != null) {
                this.parameters = bundle;
            } else {
                this.parameters = new Bundle();
            }
        }

        @Nullable
        public WebDialog build() {
            AccessToken accessToken2 = this.accessToken;
            if (accessToken2 != null) {
                Bundle bundle = this.parameters;
                String str = null;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken2 != null ? accessToken2.getApplicationId() : null);
                }
                Bundle bundle2 = this.parameters;
                if (bundle2 != null) {
                    AccessToken accessToken3 = this.accessToken;
                    if (accessToken3 != null) {
                        str = accessToken3.getToken();
                    }
                    bundle2.putString("access_token", str);
                }
            } else {
                Bundle bundle3 = this.parameters;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.applicationId);
                }
            }
            Companion companion = WebDialog.Companion;
            Context context2 = this.context;
            if (context2 != null) {
                return companion.newInstance(context2, this.action, this.parameters, this.theme, this.listener);
            }
            throw new IllegalStateException("Required value was null.".toString());
        }

        @Nullable
        public final String getApplicationId() {
            return this.applicationId;
        }

        @Nullable
        public final Context getContext() {
            return this.context;
        }

        @Nullable
        public final OnCompleteListener getListener() {
            return this.listener;
        }

        @Nullable
        public final Bundle getParameters() {
            return this.parameters;
        }

        public final int getTheme() {
            return this.theme;
        }

        @NotNull
        public final Builder setOnCompleteListener(@Nullable OnCompleteListener onCompleteListener) {
            this.listener = onCompleteListener;
            return this;
        }

        @NotNull
        public final Builder setTheme(int i) {
            this.theme = i;
            return this;
        }

        public Builder(@NotNull Context context2, @Nullable String str, @NotNull String str2, @Nullable Bundle bundle) {
            C8255OooO0o0.OooOOO0(context2, "context");
            C8255OooO0o0.OooOOO0(str2, "action");
            this.applicationId = Validate.notNullOrEmpty(str == null ? Utility.getMetadataApplicationId(context2) : str, "applicationId");
            this.context = context2;
            this.action = str2;
            if (bundle != null) {
                this.parameters = bundle;
            } else {
                this.parameters = new Bundle();
            }
        }
    }
}
