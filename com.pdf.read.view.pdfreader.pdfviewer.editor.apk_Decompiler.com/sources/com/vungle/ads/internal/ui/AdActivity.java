package com.vungle.ads.internal.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.view.View;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.ironsource.d9;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.signals.SignalManager;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000OOO;
import oOOO0O0O.oO00oO0O.C7504DxDJysLV5r;
import oOOO0O0O.oO00oO0o.C7512Wja3o2vx62;
import oOOO0O0O.oO00oO0o.OooO0OO;
import oOOO0O0O.oO00oOo.C7533R7N8DF4OVS;
import oOOO0O0O.oO00oOo0.C7538HISPj7KHQ7;
import oOOO0O0O.oO00oOo0.C7539Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.DxDJysLV5r;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOOO0;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AdActivity extends Activity {
    @NotNull
    public static final String AD_INVISIBLE_LOGGED_KEY = "ad_invisible_logged";
    @NotNull
    public static final C7538HISPj7KHQ7 Companion = new C7538HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String REQUEST_KEY_EVENT_ID_EXTRA = "request_eventId";
    @NotNull
    public static final String REQUEST_KEY_EXTRA = "request";
    @NotNull
    private static final String TAG = "AdActivity";
    /* access modifiers changed from: private */
    @Nullable
    public static C7449OooOo0 advertisement;
    /* access modifiers changed from: private */
    @Nullable
    public static BidPayload bidPayload;
    /* access modifiers changed from: private */
    @Nullable
    public static C7512Wja3o2vx62 eventListener;
    /* access modifiers changed from: private */
    @Nullable
    public static OooO0OO presenterDelegate;
    private boolean isReceiverRegistered;
    @NotNull
    private final C7539Wja3o2vx62 lifeCycleCallback = new C7539Wja3o2vx62(this);
    @Nullable
    private C7533R7N8DF4OVS mraidAdWidget;
    @Nullable
    private MRAIDPresenter mraidPresenter;
    @NotNull
    private String placementRefId = "";
    @NotNull
    private final OooOOO0 ringerModeReceiver = new OooOOO0();
    /* access modifiers changed from: private */
    @Nullable
    public o0000OOO unclosedAd;

    public static /* synthetic */ void getMraidAdWidget$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMraidPresenter$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPlacementRefId$vungle_ads_release$annotations() {
    }

    private final void hideSystemUi() {
        o00000 o00000 = new o00000(getWindow().getDecorView(), getWindow());
        o00000.BsUTWEAMAI();
        o00000.HISPj7KHQ7(7);
    }

    private final void onConcurrentPlaybackError(String str) {
        ConcurrentPlaybackUnsupported concurrentPlaybackUnsupported = new ConcurrentPlaybackUnsupported(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOOO0("Trying to show ", str, " but "), this.placementRefId, " is already showing"));
        C7449OooOo0 oooOo0 = advertisement;
        VungleError logError$vungle_ads_release = concurrentPlaybackUnsupported.setLogEntry$vungle_ads_release(oooOo0 != null ? oooOo0.getLogEntry$vungle_ads_release() : null).logError$vungle_ads_release();
        C7512Wja3o2vx62 wja3o2vx62 = eventListener;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onError(logError$vungle_ads_release, str);
        }
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.e(TAG, "onConcurrentPlaybackError: " + logError$vungle_ads_release.getLocalizedMessage());
    }

    /* access modifiers changed from: private */
    /* renamed from: onCreate$lambda-0  reason: not valid java name */
    public static final SignalManager m4385onCreate$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (SignalManager) sJowARcXwM.getValue();
    }

    /* renamed from: onCreate$lambda-4  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4386onCreate$lambda4(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    /* renamed from: onCreate$lambda-5  reason: not valid java name */
    private static final C9918DxDJysLV5r m4387onCreate$lambda5(C8218SJowARcXwM sJowARcXwM) {
        return (C9918DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* renamed from: onCreate$lambda-6  reason: not valid java name */
    private static final C7504DxDJysLV5r m4388onCreate$lambda6(C8218SJowARcXwM sJowARcXwM) {
        return (C7504DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: onCreate$lambda-7  reason: not valid java name */
    public static final oo0o0Oo m4389onCreate$lambda7(View view, oo0o0Oo oo0o0oo) {
        C8255OooO0o0.OooOOO0(view, "v");
        C8255OooO0o0.OooOOO0(oo0o0oo, "insets");
        eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(135);
        C8255OooO0o0.OooOO0o(R7N8DF4OVS, "insets.getInsets(\n      …utout()\n                )");
        if (oo0o0oo.OooO(1)) {
            view.setPadding(R7N8DF4OVS.HISPj7KHQ7, R7N8DF4OVS.Wja3o2vx62, R7N8DF4OVS.eyd3OXAZgV, R7N8DF4OVS.DxDJysLV5r);
        }
        return oo0o0oo;
    }

    public boolean canRotate$vungle_ads_release() {
        return false;
    }

    @Nullable
    public final C7533R7N8DF4OVS getMraidAdWidget$vungle_ads_release() {
        return this.mraidAdWidget;
    }

    @Nullable
    public final MRAIDPresenter getMraidPresenter$vungle_ads_release() {
        return this.mraidPresenter;
    }

    @NotNull
    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    public void onBackPressed() {
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.handleExit();
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        try {
            super.onConfigurationChanged(configuration);
            int i = configuration.orientation;
            if (i == 2) {
                OooO.Companion.d(TAG, d9.h.C);
            } else if (i == 1) {
                OooO.Companion.d(TAG, d9.h.D);
            }
            MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
            if (mRAIDPresenter != null) {
                mRAIDPresenter.onViewConfigurationChanged();
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "onConfigurationChanged: " + e.getLocalizedMessage());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: oOOO0O0O.oO0OO00O.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: oOOO0O0O.oO00oO0.o0000OOO} */
    /* JADX WARNING: type inference failed for: r2v1 */
    /* JADX WARNING: type inference failed for: r2v13 */
    /* JADX WARNING: type inference failed for: r2v14 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(@org.jetbrains.annotations.Nullable android.os.Bundle r14) {
        /*
            r13 = this;
            super.onCreate(r14)
            r14 = 1
            r13.requestWindowFeature(r14)
            android.view.Window r14 = r13.getWindow()
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            r14.setFlags(r0, r0)
            oOOO0O0O.oO00oOo0.HISPj7KHQ7 r14 = Companion
            android.content.Intent r0 = r13.getIntent()
            java.lang.String r1 = "intent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r0 = r14.getPlacement(r0)
            if (r0 != 0) goto L_0x0023
            java.lang.String r0 = ""
        L_0x0023:
            r13.placementRefId = r0
            oOOO0O0O.oO00oO0.OooOo0 r11 = advertisement
            com.vungle.ads.internal.ConfigManager r2 = com.vungle.ads.internal.ConfigManager.INSTANCE
            oOOO0O0O.oO00oO0.o0000O00 r0 = r2.getPlacement(r0)
            r2 = 0
            if (r0 == 0) goto L_0x018f
            if (r11 != 0) goto L_0x0034
            goto L_0x018f
        L_0x0034:
            android.view.Window r3 = r13.getWindow()
            android.view.View r3 = r3.getDecorView()
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3.setBackgroundColor(r4)
            oOOO0O0O.oO00oOo.R7N8DF4OVS r12 = new oOOO0O0O.oO00oOo.R7N8DF4OVS     // Catch:{ InstantiationException -> 0x0171 }
            r12.<init>(r13)     // Catch:{ InstantiationException -> 0x0171 }
            android.content.Intent r3 = r13.getIntent()
            java.lang.String r4 = "ad_invisible_logged"
            r5 = 0
            boolean r3 = r3.getBooleanExtra(r4, r5)
            if (r3 == 0) goto L_0x0056
            java.lang.String r3 = "3"
            goto L_0x0058
        L_0x0056:
            java.lang.String r3 = "2"
        L_0x0058:
            oOOO0O0O.oO0OOOo0.SJowARcXwM r4 = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE
            oOOO0O0O.oO0OOOo0.OoooO r5 = new oOOO0O0O.oO0OOOo0.OoooO
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r6 = com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY
            r5.<init>(r6)
            oOOO0O0O.oO0OO00O.OooO0oO r6 = r11.getLogEntry$vungle_ads_release()
            r4.logMetric$vungle_ads_release((oOOO0O0O.oO0OOOo0.C7843OoooO) r5, (oOOO0O0O.oO0OO00O.C7753OooO0oO) r6, (java.lang.String) r3)
            oOOO0O0O.oO0OO00O.OooO0oo r4 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.String r5 = "Log metric AD_VISIBILITY: "
            java.lang.String r3 = r5.concat(r3)
            java.lang.String r5 = "AdActivity"
            r4.d(r5, r3)
            com.vungle.ads.ServiceLocator$Companion r3 = oOOO0O0O.oO0OOOo0.C7846OoooO0O.Companion
            kotlin.LazyThreadSafetyMode r8 = kotlin.LazyThreadSafetyMode.SYNCHRONIZED
            com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$1 r3 = new com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$1
            r3.<init>(r13)
            oOOO0O0O.oO0oO00o.SJowARcXwM r3 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r8, r3)
            android.content.Intent r4 = r13.getIntent()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r1)
            java.lang.String r14 = r14.getEventId(r4)
            if (r14 == 0) goto L_0x0096
            oOOO0O0O.oO00oO0.o0000OOO r1 = new oOOO0O0O.oO00oO0.o0000OOO
            r4 = 2
            r1.<init>((java.lang.String) r14, (java.lang.String) r2, (int) r4, (oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB) r2)
            r2 = r1
        L_0x0096:
            r13.unclosedAd = r2
            if (r2 == 0) goto L_0x00a1
            com.vungle.ads.internal.signals.SignalManager r14 = m4385onCreate$lambda0(r3)
            r14.recordUnclosedAd(r2)
        L_0x00a1:
            oOOO0O0O.oO00oOo0.eyd3OXAZgV r14 = new oOOO0O0O.oO00oOo0.eyd3OXAZgV
            r14.<init>(r13, r3)
            r12.setCloseDelegate(r14)
            oOOO0O0O.oO00oOo0.DxDJysLV5r r14 = new oOOO0O0O.oO00oOo0.DxDJysLV5r
            r14.<init>(r13)
            r12.setOnViewTouchListener(r14)
            oOOO0O0O.oO00oOo0.BsUTWEAMAI r14 = new oOOO0O0O.oO00oOo0.BsUTWEAMAI
            r14.<init>(r13)
            r12.setOrientationDelegate(r14)
            com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$2 r14 = new com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$2
            r14.<init>(r13)
            oOOO0O0O.oO0oO00o.SJowARcXwM r14 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r8, r14)
            com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$3 r1 = new com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$3
            r1.<init>(r13)
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r8, r1)
            oOOO0O0O.oO0OO0oO.HISPj7KHQ7 r2 = m4386onCreate$lambda4(r14)
            oOOO0O0O.oO0OO0oO.R7N8DF4OVS r2 = (oOOO0O0O.oO0OO0oO.R7N8DF4OVS) r2
            com.vungle.ads.internal.executor.VungleThreadPoolExecutor r5 = r2.getOffloadExecutor()
            oOOO0O0O.oO00oOo0.OyIbF7L6XB r9 = new oOOO0O0O.oO00oOo0.OyIbF7L6XB
            com.vungle.ads.internal.signals.SignalManager r6 = m4385onCreate$lambda0(r3)
            oOOO0O0O.oOo00ooo.DxDJysLV5r r7 = m4387onCreate$lambda5(r1)
            r2 = r9
            r3 = r11
            r4 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$4 r2 = new com.vungle.ads.internal.ui.AdActivity$onCreate$$inlined$inject$4
            r2.<init>(r13)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r8, r2)
            oOOO0O0O.oO00oO0O.DxDJysLV5r r2 = m4388onCreate$lambda6(r2)
            boolean r3 = r11.omEnabled()
            oOOO0O0O.oO00oO0O.BsUTWEAMAI r8 = r2.make(r3)
            oOOO0O0O.oO0OO0oO.HISPj7KHQ7 r14 = m4386onCreate$lambda4(r14)
            oOOO0O0O.oO0OO0oO.R7N8DF4OVS r14 = (oOOO0O0O.oO0OO0oO.R7N8DF4OVS) r14
            com.vungle.ads.internal.executor.VungleThreadPoolExecutor r7 = r14.getJobExecutor()
            r9.setWebViewObserver(r8)
            oOOO0O0O.oO0OO00O.OooOOO0 r14 = r13.ringerModeReceiver
            r14.setWebClient(r9)
            com.vungle.ads.internal.presenter.MRAIDPresenter r14 = new com.vungle.ads.internal.presenter.MRAIDPresenter
            com.vungle.ads.internal.model.BidPayload r10 = bidPayload
            oOOO0O0O.oOo00ooo.DxDJysLV5r r1 = m4387onCreate$lambda5(r1)
            r2 = r14
            r3 = r12
            r4 = r11
            r5 = r0
            r6 = r9
            r9 = r10
            r10 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r0 = eventListener
            r14.setEventListener(r0)
            oOOO0O0O.oO00oO0o.OooO0OO r0 = presenterDelegate
            r14.setPresenterDelegate$vungle_ads_release(r0)
            r14.prepare()
            android.view.ViewGroup$LayoutParams r0 = r12.getLayoutParams()
            r13.setContentView(r12, r0)
            oOOO0O0O.o0oooOoO.OooO0o r0 = new oOOO0O0O.o0oooOoO.OooO0o
            r1 = 4
            r0.<init>(r1)
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0Oo(r12, r0)
            oOOO0O0O.oO0OOOo0.eyd3OXAZgV r0 = r11.getAdConfig()
            if (r0 == 0) goto L_0x0165
            java.lang.String r0 = r0.getWatermark$vungle_ads_release()
            if (r0 == 0) goto L_0x0165
            oOOO0O0O.oO00oOo0.OooO00o r1 = new oOOO0O0O.oO00oOo0.OooO00o
            r1.<init>(r13, r0)
            android.view.Window r0 = r13.getWindow()
            android.view.View r0 = r0.getDecorView()
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r0.addView(r1)
            r1.bringToFront()
        L_0x0165:
            r13.mraidAdWidget = r12
            r13.mraidPresenter = r14
            oOOO0O0O.oO0OO00O.HISPj7KHQ7 r14 = oOOO0O0O.oO0OO00O.DxDJysLV5r.Companion
            oOOO0O0O.oO00oOo0.Wja3o2vx62 r0 = r13.lifeCycleCallback
            r14.addLifecycleListener(r0)
            return
        L_0x0171:
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r14 = eventListener
            if (r14 == 0) goto L_0x018b
            com.vungle.ads.AdCantPlayWithoutWebView r0 = new com.vungle.ads.AdCantPlayWithoutWebView
            r0.<init>()
            oOOO0O0O.oO0OO00O.OooO0oO r1 = r11.getLogEntry$vungle_ads_release()
            com.vungle.ads.VungleError r0 = r0.setLogEntry$vungle_ads_release(r1)
            com.vungle.ads.VungleError r0 = r0.logError$vungle_ads_release()
            java.lang.String r1 = r13.placementRefId
            r14.onError(r0, r1)
        L_0x018b:
            r13.finish()
            return
        L_0x018f:
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r14 = eventListener
            if (r14 == 0) goto L_0x01c1
            com.vungle.ads.AdNotLoadedCantPlay r1 = new com.vungle.ads.AdNotLoadedCantPlay
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Can not play fullscreen ad. placement="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = " adv="
            r3.append(r0)
            r3.append(r11)
            java.lang.String r0 = r3.toString()
            r1.<init>(r0)
            if (r11 == 0) goto L_0x01b4
            oOOO0O0O.oO0OO00O.OooO0oO r2 = r11.getLogEntry$vungle_ads_release()
        L_0x01b4:
            com.vungle.ads.VungleError r0 = r1.setLogEntry$vungle_ads_release(r2)
            com.vungle.ads.VungleError r0 = r0.logError$vungle_ads_release()
            java.lang.String r1 = r13.placementRefId
            r14.onError(r0, r1)
        L_0x01c1:
            r13.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ui.AdActivity.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.detach(isChangingConfigurations() | true ? 1 : 0);
        }
        DxDJysLV5r.Companion.removeLifecycleListener(this.lifeCycleCallback);
        super.onDestroy();
    }

    public void onNewIntent(@NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.onNewIntent(intent);
        C7538HISPj7KHQ7 hISPj7KHQ7 = Companion;
        Intent intent2 = getIntent();
        C8255OooO0o0.OooOO0o(intent2, "getIntent()");
        String access$getPlacement = hISPj7KHQ7.getPlacement(intent2);
        String access$getPlacement2 = hISPj7KHQ7.getPlacement(intent);
        Intent intent3 = getIntent();
        C8255OooO0o0.OooOO0o(intent3, "getIntent()");
        String access$getEventId = hISPj7KHQ7.getEventId(intent3);
        String access$getEventId2 = hISPj7KHQ7.getEventId(intent);
        if ((access$getPlacement != null && access$getPlacement2 != null && !access$getPlacement.equals(access$getPlacement2)) || (access$getEventId != null && access$getEventId2 != null && !access$getEventId.equals(access$getEventId2))) {
            OooO.Companion.d(TAG, oOOO0O0O.o000ooo0.OooOOO0.OooO0O0("Tried to play another placement ", access$getPlacement2, " while playing ", access$getPlacement));
            onConcurrentPlaybackError(access$getPlacement2);
        }
    }

    public void onPause() {
        super.onPause();
        try {
            if (this.isReceiverRegistered) {
                unregisterReceiver(this.ringerModeReceiver);
                this.isReceiverRegistered = false;
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.d(TAG, "unregisterReceiver(): " + this.ringerModeReceiver.hashCode());
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            oooO0oo2.e(TAG, "unregisterReceiver error: " + e.getLocalizedMessage());
        }
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.stop();
        }
    }

    public void onResume() {
        super.onResume();
        hideSystemUi();
        try {
            if (!this.isReceiverRegistered) {
                registerReceiver(this.ringerModeReceiver, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                this.isReceiverRegistered = true;
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.d(TAG, "registerReceiver(): " + this.ringerModeReceiver.hashCode());
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            oooO0oo2.e(TAG, "registerReceiver error: " + e.getLocalizedMessage());
        }
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.start();
        }
    }

    public final void setMraidAdWidget$vungle_ads_release(@Nullable C7533R7N8DF4OVS r7n8df4ovs) {
        this.mraidAdWidget = r7n8df4ovs;
    }

    public final void setMraidPresenter$vungle_ads_release(@Nullable MRAIDPresenter mRAIDPresenter) {
        this.mraidPresenter = mRAIDPresenter;
    }

    public final void setPlacementRefId$vungle_ads_release(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.placementRefId = str;
    }

    public void setRequestedOrientation(int i) {
        if (canRotate$vungle_ads_release()) {
            super.setRequestedOrientation(i);
        }
    }
}
