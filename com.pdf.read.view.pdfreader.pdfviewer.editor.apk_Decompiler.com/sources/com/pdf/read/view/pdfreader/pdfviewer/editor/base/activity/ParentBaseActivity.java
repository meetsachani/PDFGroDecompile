package com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0oooo0.C7102DxDJysLV5r;
import oOOO0O0O.o0oooo0O.C7130BsUTWEAMAI;
import oOOO0O0O.o0oooo0O.C7135cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ParentBaseActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private Map<String, Dialog> autoClosableDialogsMap;
    @Nullable
    private ConnectivityManager connectivityManager;
    @Nullable
    private ParentBaseActivity context;
    /* access modifiers changed from: private */
    public boolean ignoreNetwork = true;
    @NotNull
    private final C7135cWbN6pumKk networkCallback = new C7135cWbN6pumKk(this);

    public static void OooO0Oo(ParentBaseActivity parentBaseActivity, String str) {
        Map<String, Dialog> map = parentBaseActivity.autoClosableDialogsMap;
        if (map != null) {
            Dialog remove = map.remove(str);
        }
    }

    public static final void access$preLoadAdmobAds(ParentBaseActivity parentBaseActivity) {
        parentBaseActivity.getClass();
        int i = HISPj7KHQ7.HISPj7KHQ7;
        HISPj7KHQ7.OooO0o(false);
        parentBaseActivity.loadAutoInterstitialAds();
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        int i2 = (PreferenceHolder.INSTANCE.getSessionCount(parentBaseActivity) > 1 ? 1 : (PreferenceHolder.INSTANCE.getSessionCount(parentBaseActivity) == 1 ? 0 : -1));
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
        if (i2 > 0) {
            String string = parentBaseActivity.getResources().getString(R.string.screen_home);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity, string, EventKeys.homeList, "small_native", true, HISPj7KHQ7.getControl().getHomeScreen().getShowNativeAdInList(), PsExtractor.AUDIO_STREAM);
            if (HISPj7KHQ7.getControl().getHomeScreen().getExitAdEnabled()) {
                if (C8255OooO0o0.OooO0o(HISPj7KHQ7.getType().getHomeExitAdType(), "interstitial")) {
                    String string2 = parentBaseActivity.getResources().getString(R.string.screen_home);
                    C8255OooO0o0.OooOO0o(string2, "getString(...)");
                    eyd3oxazgv.SJowARcXwM(parentBaseActivity, string2, EventKeys.homeExit, true, new C7098Wja3o2vx62(9));
                } else {
                    String string3 = parentBaseActivity.getResources().getString(R.string.screen_home);
                    C8255OooO0o0.OooOO0o(string3, "getString(...)");
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity, string3, EventKeys.homeExit, "big_native", false, true, PsExtractor.AUDIO_STREAM);
                }
            }
        }
        String string4 = parentBaseActivity.getResources().getString(R.string.screen_home);
        C8255OooO0o0.OooOO0o(string4, "getString(...)");
        ParentBaseActivity parentBaseActivity2 = parentBaseActivity;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity2, string4, "gen", "small_native", true, true, PsExtractor.AUDIO_STREAM);
        String string5 = parentBaseActivity.getResources().getString(R.string.screen_home);
        C8255OooO0o0.OooOO0o(string5, "getString(...)");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity2, string5, "gen", "adaptive_banner", true, true, PsExtractor.AUDIO_STREAM);
        String string6 = parentBaseActivity.getResources().getString(R.string.screen_home);
        C8255OooO0o0.OooOO0o(string6, "getString(...)");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity2, string6, "gen", "square_banner", true, true, PsExtractor.AUDIO_STREAM);
        String string7 = parentBaseActivity.getResources().getString(R.string.screen_home);
        C8255OooO0o0.OooOO0o(string7, "getString(...)");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(parentBaseActivity2, string7, "gen", "large_banner", true, true, PsExtractor.AUDIO_STREAM);
        parentBaseActivity.onNetworkAvailable();
    }

    public static /* synthetic */ void onBackPressedCallback$default(ParentBaseActivity parentBaseActivity, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            parentBaseActivity.onBackPressedCallback(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBackPressedCallback");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        r0 = r0.getWindow();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void StatusbarColorUpdate(int r4) {
        /*
            r3 = this;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity r0 = r3.context
            if (r0 == 0) goto L_0x000d
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x000d
            r0.setStatusBarColor(r4)
        L_0x000d:
            boolean r4 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.DxDJysLV5r(r4)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity r0 = r3.context
            r1 = 0
            if (r0 == 0) goto L_0x0021
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L_0x0021
            android.view.View r0 = r0.getDecorView()
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            if (r0 == 0) goto L_0x002d
            int r2 = r0.getSystemUiVisibility()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            if (r4 == 0) goto L_0x003d
            if (r2 == 0) goto L_0x0049
            int r4 = r2.intValue()
            r4 = r4 | 8192(0x2000, float:1.14794E-41)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            goto L_0x0049
        L_0x003d:
            if (r2 == 0) goto L_0x0049
            int r4 = r2.intValue()
            r4 = r4 & -8193(0xffffffffffffdfff, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L_0x0049:
            if (r1 == 0) goto L_0x0054
            if (r0 == 0) goto L_0x0054
            int r4 = r1.intValue()
            r0.setSystemUiVisibility(r4)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity.StatusbarColorUpdate(int):void");
    }

    public final void addDialogToAutoCloseable(@NotNull Activity activity, @NotNull String str, @Nullable Dialog dialog) {
        C8255OooO0o0.OooOOO0(activity, "activityOwner");
        C8255OooO0o0.OooOOO0(str, "key");
        if (this.autoClosableDialogsMap == null) {
            this.autoClosableDialogsMap = new LinkedHashMap();
        }
        if (dialog != null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(activity)) {
            Map<String, Dialog> map = this.autoClosableDialogsMap;
            if (map != null) {
                map.put(str, dialog);
            }
            dialog.setOnDismissListener(new C7130BsUTWEAMAI(this, str));
        }
    }

    public final boolean checkRuntimePermission(@Nullable String str) {
        return (str == null || str.length() == 0 || Wja3o2vx62.checkSelfPermission(this, str) != 0) ? false : true;
    }

    public final boolean getCanDrawOverlays() {
        return Settings.canDrawOverlays(this);
    }

    @Nullable
    public final ParentBaseActivity getContext() {
        return this.context;
    }

    public final void hideKeyboard(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "context");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            Object systemService = activity.getSystemService("input_method");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public final void loadAutoInterstitialAds() {
        if (wantToLoadAutoInterstitial()) {
            int i = HISPj7KHQ7.HISPj7KHQ7;
            if (!HISPj7KHQ7.OooO00o()) {
                HISPj7KHQ7.OooO0o(true);
                HISPj7KHQ7.OooO0Oo(this);
                HISPj7KHQ7.OooO0o0(this, PreferenceHolder.INSTANCE.getSessionCount(this), new Oooo000(this, 15));
            }
        }
    }

    public void onBackPressedCallback(boolean z) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.context = this;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.Wja3o2vx62(new HISPj7KHQ7(this));
        Application application = getApplication();
        BaseApplication baseApplication = application instanceof BaseApplication ? (BaseApplication) application : null;
        if (baseApplication != null) {
            baseApplication.sendRcLoadEvent();
        }
        if (C7102DxDJysLV5r.baseModuleBuilder == null) {
            C7102DxDJysLV5r.baseModuleBuilder = new C7102DxDJysLV5r();
        }
        C8255OooO0o0.OooOO0(C7102DxDJysLV5r.baseModuleBuilder);
        ParentBaseActivity parentBaseActivity = this.context;
        C8255OooO0o0.OooOO0(parentBaseActivity);
        StatusbarColorUpdate(parentBaseActivity.getColor(R.color.app_color));
        if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this)) {
            this.ignoreNetwork = false;
        }
        Object systemService = getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
        ConnectivityManager connectivityManager2 = this.connectivityManager;
        if (connectivityManager2 != null) {
            connectivityManager2.registerNetworkCallback(build, this.networkCallback);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        r0 = r0.values();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDestroy() {
        /*
            r3 = this;
            android.net.ConnectivityManager r0 = r3.connectivityManager
            if (r0 == 0) goto L_0x0009
            oOOO0O0O.o0oooo0O.cWbN6pumKk r1 = r3.networkCallback
            r0.unregisterNetworkCallback(r1)
        L_0x0009:
            java.util.Map<java.lang.String, android.app.Dialog> r0 = r3.autoClosableDialogsMap
            if (r0 == 0) goto L_0x001a
            java.util.Collection r0 = r0.values()
            if (r0 == 0) goto L_0x001a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(r0)
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            if (r0 == 0) goto L_0x0059
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0023:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0059
            java.lang.Object r1 = r0.next()
            android.app.Dialog r1 = (android.app.Dialog) r1
            if (r1 == 0) goto L_0x0023
            boolean r2 = r1.isShowing()
            if (r2 == 0) goto L_0x0023
            boolean r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(r3)
            if (r2 == 0) goto L_0x0023
            boolean r2 = r1 instanceof com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.HISPj7KHQ7
            if (r2 == 0) goto L_0x0047
            r2 = r1
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.HISPj7KHQ7 r2 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.HISPj7KHQ7) r2
            r2.cWbN6pumKk()
        L_0x0047:
            r1.dismiss()     // Catch:{ all -> 0x0050 }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0050 }
            kotlin.Result.m4391constructorimpl(r1)     // Catch:{ all -> 0x0050 }
            goto L_0x0023
        L_0x0050:
            r1 = move-exception
            kotlin.Result$Failure r1 = kotlin.Wja3o2vx62.HISPj7KHQ7(r1)
            kotlin.Result.m4391constructorimpl(r1)
            goto L_0x0023
        L_0x0059:
            java.util.Map<java.lang.String, android.app.Dialog> r0 = r3.autoClosableDialogsMap
            if (r0 == 0) goto L_0x0060
            r0.clear()
        L_0x0060:
            super.onDestroy()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity.onDestroy():void");
    }

    public void onNetworkAvailable() {
    }

    public final void setContext(@Nullable ParentBaseActivity parentBaseActivity) {
        this.context = parentBaseActivity;
    }

    public final boolean shouldRationalPermission(@Nullable String str) {
        return (str == null || str.length() == 0 || !shouldShowRequestPermissionRationale(str)) ? false : true;
    }

    public final void showKeyboard(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        view.requestFocus();
        Object systemService = view.getContext().getSystemService("input_method");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, 1);
    }

    public boolean wantToLoadAutoInterstitial() {
        return false;
    }
}
