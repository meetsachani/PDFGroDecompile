package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.login.eyd3OXAZgV;
import com.ironsource.ne;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.omsdk.NativeOMTracker;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3380OooO0OO;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.SJowARcXwM;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO00oO0o.C7512Wja3o2vx62;
import oOOO0O0O.oO00oO0o.OooO00o;
import oOOO0O0O.oO00oO0o.OooO0O0;
import oOOO0O0O.oO00oO0o.OyIbF7L6XB;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0OoooO.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeAdPresenter {
    @NotNull
    public static final OyIbF7L6XB Companion = new OyIbF7L6XB((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String DOWNLOAD = "download";
    @NotNull
    public static final String OPEN_PRIVACY = "openPrivacy";
    @NotNull
    private static final String TAG = "NativeAdPresenter";
    @NotNull
    public static final String TPAT = "tpat";
    @NotNull
    public static final String VIDEO_VIEWED = "videoViewed";
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<String, Sdk$SDKMetric.SDKMetricType> eventMap = HISPj7KHQ7.SJowARcXwM(new Pair(C7804OooO0Oo.CHECKPOINT_0, Sdk$SDKMetric.SDKMetricType.AD_START_EVENT), new Pair(C7804OooO0Oo.CLICK_URL, Sdk$SDKMetric.SDKMetricType.AD_CLICK_EVENT));
    @Nullable
    private Long adStartTime;
    private boolean adViewed;
    /* access modifiers changed from: private */
    @Nullable
    public final C7449OooOo0 advertisement;
    @Nullable
    private C7512Wja3o2vx62 bus;
    @NotNull
    private final Context context;
    @Nullable
    private Dialog currentDialog;
    @NotNull
    private final OooO0O0 delegate;
    @NotNull
    private final C8218SJowARcXwM logEntry$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new NativeAdPresenter$logEntry$2(this));
    @Nullable
    private NativeOMTracker omTracker;
    @NotNull
    private final C9918DxDJysLV5r platform;
    @NotNull
    private final C8218SJowARcXwM tpatSender$delegate;

    public NativeAdPresenter(@NotNull Context context2, @NotNull OooO0O0 oooO0O0, @Nullable C7449OooOo0 oooOo0, @NotNull C9918DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooO0O0, "delegate");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ne.G);
        this.context = context2;
        this.delegate = oooO0O0;
        this.advertisement = oooOo0;
        this.platform = dxDJysLV5r;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        this.tpatSender$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAdPresenter$special$$inlined$inject$1(context2));
    }

    /* access modifiers changed from: private */
    public final C7753OooO0oO getLogEntry() {
        return (C7753OooO0oO) this.logEntry$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final OooOO0O getTpatSender() {
        return (OooOO0O) this.tpatSender$delegate.getValue();
    }

    /* renamed from: initOMTracker$lambda-10  reason: not valid java name */
    private static final C7506Wja3o2vx62 m4374initOMTracker$lambda10(C8218SJowARcXwM sJowARcXwM) {
        return (C7506Wja3o2vx62) sJowARcXwM.getValue();
    }

    private final boolean needShowGdpr() {
        return ConfigManager.INSTANCE.getGDPRIsCountryDataProtected() && "unknown".equals(C7519Wja3o2vx62.INSTANCE.getConsentStatus());
    }

    private final void onDownload(String str) {
        C7512Wja3o2vx62 wja3o2vx62;
        SJowARcXwM adUnit;
        C7449OooOo0 oooOo0 = this.advertisement;
        String str2 = null;
        List<String> tpatUrls$default = oooOo0 != null ? C7449OooOo0.getTpatUrls$default(oooOo0, C7804OooO0Oo.CLICK_URL, (String) null, (String) null, 6, (Object) null) : null;
        Collection collection = tpatUrls$default;
        if (collection == null || collection.isEmpty()) {
            new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key: clickUrl").setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        } else {
            for (String oooO0oO : tpatUrls$default) {
                OooOO0O.sendTpat$default(getTpatSender(), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.CLICK_URL).withLogEntry(getLogEntry()).build(), false, 2, (Object) null);
            }
        }
        if (str != null) {
            OooOO0O.sendTpat$default(getTpatSender(), new C8044OooO0oO(str).tpatKey(C7804OooO0Oo.CTA_URL).withLogEntry(getLogEntry()).build(), false, 2, (Object) null);
        }
        C7449OooOo0 oooOo02 = this.advertisement;
        if (!(oooOo02 == null || (adUnit = oooOo02.adUnit()) == null)) {
            str2 = adUnit.getDeeplinkUrl();
        }
        boolean launch = oOOO0O0O.oO0OO00O.SJowARcXwM.launch(str2, str, this.context, getLogEntry(), new OooO00o(str2, this));
        C7512Wja3o2vx62 wja3o2vx622 = this.bus;
        if (wja3o2vx622 != null) {
            wja3o2vx622.onNext(MRAIDPresenter.OPEN, "adClick", ((com.vungle.ads.internal.HISPj7KHQ7) this.delegate).getPlacementRefId());
        }
        if (launch && (wja3o2vx62 = this.bus) != null) {
            wja3o2vx62.onNext(MRAIDPresenter.OPEN, "adLeftApplication", ((com.vungle.ads.internal.HISPj7KHQ7) this.delegate).getPlacementRefId());
        }
    }

    private final void onPrivacy(String str) {
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), getLogEntry(), (String) null, 4, (Object) null);
        if (str == null) {
            return;
        }
        if (!oOOO0O0O.oO0OO00O.OooO00o.INSTANCE.isValidUrl(str)) {
            new PrivacyUrlError(str).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        if (oOOO0O0O.oO0OO00O.SJowARcXwM.launch$default((String) null, str, this.context, getLogEntry(), (R7N8DF4OVS) null, 16, (Object) null)) {
            C7512Wja3o2vx62 wja3o2vx62 = this.bus;
            if (wja3o2vx62 != null) {
                wja3o2vx62.onNext(MRAIDPresenter.OPEN, "adLeftApplication", ((com.vungle.ads.internal.HISPj7KHQ7) this.delegate).getPlacementRefId());
                return;
            }
            return;
        }
        new PrivacyUrlError(str).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
    }

    public static /* synthetic */ void processCommand$default(NativeAdPresenter nativeAdPresenter, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        nativeAdPresenter.processCommand(str, str2);
    }

    private final void showGdpr() {
        C7519Wja3o2vx62.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", (String) null);
        if (!(this.context instanceof Activity)) {
            OooO.Companion.w(TAG, "We can not show GDPR dialog with application context.");
            return;
        }
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this, 4);
        ConfigManager configManager = ConfigManager.INSTANCE;
        String gDPRConsentTitle = configManager.getGDPRConsentTitle();
        String gDPRConsentMessage = configManager.getGDPRConsentMessage();
        String gDPRButtonAccept = configManager.getGDPRButtonAccept();
        String gDPRButtonDeny = configManager.getGDPRButtonDeny();
        Context context2 = this.context;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context2, ((Activity) context2).getApplicationInfo().theme));
        if (!(gDPRConsentTitle == null || gDPRConsentTitle.length() == 0)) {
            builder.setTitle(gDPRConsentTitle);
        }
        if (!(gDPRConsentMessage == null || gDPRConsentMessage.length() == 0)) {
            builder.setMessage(gDPRConsentMessage);
        }
        builder.setPositiveButton(gDPRButtonAccept, eyd3oxazgv);
        builder.setNegativeButton(gDPRButtonDeny, eyd3oxazgv);
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        create.setOnDismissListener(new C3380OooO0OO(this, 5));
        this.currentDialog = create;
        create.show();
    }

    /* access modifiers changed from: private */
    /* renamed from: showGdpr$lambda-8  reason: not valid java name */
    public static final void m4375showGdpr$lambda8(NativeAdPresenter nativeAdPresenter, DialogInterface dialogInterface, int i) {
        C8255OooO0o0.OooOOO0(nativeAdPresenter, "this$0");
        C7519Wja3o2vx62.INSTANCE.updateGdprConsent(i != -2 ? i != -1 ? "opted_out_by_timeout" : PrivacyConsent.OPT_IN.getValue() : PrivacyConsent.OPT_OUT.getValue(), "vungle_modal", (String) null);
        nativeAdPresenter.start();
    }

    /* access modifiers changed from: private */
    /* renamed from: showGdpr$lambda-9  reason: not valid java name */
    public static final void m4376showGdpr$lambda9(NativeAdPresenter nativeAdPresenter, DialogInterface dialogInterface) {
        C8255OooO0o0.OooOOO0(nativeAdPresenter, "this$0");
        nativeAdPresenter.currentDialog = null;
    }

    private final void start() {
        if (needShowGdpr()) {
            showGdpr();
        }
    }

    private final void triggerEventMetricForTpat(String str) {
        Sdk$SDKMetric.SDKMetricType sDKMetricType = eventMap.get(str);
        if (sDKMetricType != null) {
            oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, new C7843OoooO(sDKMetricType), getLogEntry(), (String) null, 4, (Object) null);
        }
    }

    public final void detach() {
        List<String> tpatUrls;
        NativeOMTracker nativeOMTracker = this.omTracker;
        if (nativeOMTracker != null) {
            nativeOMTracker.stop();
        }
        Dialog dialog = this.currentDialog;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        Long l = this.adStartTime;
        if (l != null) {
            long currentTimeMillis = System.currentTimeMillis() - l.longValue();
            C7449OooOo0 oooOo0 = this.advertisement;
            if (!(oooOo0 == null || (tpatUrls = oooOo0.getTpatUrls(C7804OooO0Oo.AD_CLOSE, String.valueOf(currentTimeMillis), String.valueOf(((C9920Wja3o2vx62) this.platform).getVolumeLevel()))) == null)) {
                for (String oooO0oO : tpatUrls) {
                    OooOO0O.sendTpat$default(getTpatSender(), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.AD_CLOSE).withLogEntry(getLogEntry()).build(), false, 2, (Object) null);
                }
            }
        }
        C7512Wja3o2vx62 wja3o2vx62 = this.bus;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onNext(TtmlNode.END, (String) null, ((com.vungle.ads.internal.HISPj7KHQ7) this.delegate).getPlacementRefId());
        }
    }

    public final void initOMTracker(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "omSdkData");
        C7449OooOo0 oooOo0 = this.advertisement;
        boolean omEnabled = oooOo0 != null ? oooOo0.omEnabled() : false;
        if (str.length() > 0 && omEnabled) {
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            C8218SJowARcXwM HISPj7KHQ7 = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAdPresenter$initOMTracker$$inlined$inject$1(this.context));
            m4374initOMTracker$lambda10(HISPj7KHQ7).init();
            String oMSDKJS$vungle_ads_release = m4374initOMTracker$lambda10(HISPj7KHQ7).getOMSDKJS$vungle_ads_release();
            if (oMSDKJS$vungle_ads_release != null) {
                this.omTracker = new NativeOMTracker(str, oMSDKJS$vungle_ads_release);
            }
        }
    }

    public final void onImpression() {
        NativeOMTracker nativeOMTracker = this.omTracker;
        if (nativeOMTracker != null) {
            nativeOMTracker.impressionOccurred();
        }
    }

    public final void prepare() {
        start();
        C7512Wja3o2vx62 wja3o2vx62 = this.bus;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onNext("start", (String) null, ((com.vungle.ads.internal.HISPj7KHQ7) this.delegate).getPlacementRefId());
        }
        this.adStartTime = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void processCommand(@org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "action"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            int r0 = r11.hashCode()
            r1 = 2
            r2 = 0
            r3 = 0
            switch(r0) {
                case -511324706: goto L_0x0134;
                case 3566511: goto L_0x0080;
                case 1118284383: goto L_0x001f;
                case 1427818632: goto L_0x0011;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x013c
        L_0x0011:
            java.lang.String r0 = "download"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L_0x001b
            goto L_0x013c
        L_0x001b:
            r10.onDownload(r12)
            return
        L_0x001f:
            java.lang.String r12 = "videoViewed"
            boolean r12 = r11.equals(r12)
            if (r12 != 0) goto L_0x0029
            goto L_0x013c
        L_0x0029:
            oOOO0O0O.oO00oO0o.Wja3o2vx62 r11 = r10.bus
            if (r11 == 0) goto L_0x007f
            boolean r12 = r10.adViewed
            if (r12 == 0) goto L_0x0032
            goto L_0x007f
        L_0x0032:
            r12 = 1
            r10.adViewed = r12
            if (r11 == 0) goto L_0x0044
            oOOO0O0O.oO00oO0o.OooO0O0 r12 = r10.delegate
            com.vungle.ads.internal.HISPj7KHQ7 r12 = (com.vungle.ads.internal.HISPj7KHQ7) r12
            java.lang.String r12 = r12.getPlacementRefId()
            java.lang.String r0 = "adViewed"
            r11.onNext(r0, r3, r12)
        L_0x0044:
            oOOO0O0O.oO00oO0o.OooO0O0 r11 = r10.delegate
            com.vungle.ads.internal.HISPj7KHQ7 r11 = (com.vungle.ads.internal.HISPj7KHQ7) r11
            java.util.List r11 = r11.getImpressionUrls()
            if (r11 == 0) goto L_0x007f
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L_0x0054:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x007f
            java.lang.Object r12 = r11.next()
            java.lang.String r12 = (java.lang.String) r12
            oOOO0O0O.oO0OoooO.OooO0oO r0 = new oOOO0O0O.oO0OoooO.OooO0oO
            r0.<init>(r12)
            java.lang.String r12 = "impression"
            oOOO0O0O.oO0OoooO.OooO0oO r12 = r0.tpatKey(r12)
            oOOO0O0O.oO0OO00O.OooO0oO r0 = r10.getLogEntry()
            oOOO0O0O.oO0OoooO.OooO0oO r12 = r12.withLogEntry(r0)
            oOOO0O0O.oO0OoooO.OooO r12 = r12.build()
            oOOO0O0O.oO0OoooO.OooOO0O r0 = r10.getTpatSender()
            oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(r0, r12, r2, r1, r3)
            goto L_0x0054
        L_0x007f:
            return
        L_0x0080:
            java.lang.String r0 = "tpat"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L_0x008a
            goto L_0x013c
        L_0x008a:
            if (r12 == 0) goto L_0x011f
            int r11 = r12.length()
            if (r11 != 0) goto L_0x0094
            goto L_0x011f
        L_0x0094:
            r10.triggerEventMetricForTpat(r12)
            java.lang.String r11 = "checkpoint.0"
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r12, r11)
            if (r11 == 0) goto L_0x00be
            oOOO0O0O.oO00oO0.OooOo0 r11 = r10.advertisement
            if (r11 == 0) goto L_0x00bc
            oOOO0O0O.oOo00ooo.DxDJysLV5r r0 = r10.platform
            oOOO0O0O.oOo00ooo.Wja3o2vx62 r0 = (oOOO0O0O.oOo00ooo.C9920Wja3o2vx62) r0
            java.lang.String r0 = r0.getCarrierName()
            oOOO0O0O.oOo00ooo.DxDJysLV5r r4 = r10.platform
            oOOO0O0O.oOo00ooo.Wja3o2vx62 r4 = (oOOO0O0O.oOo00ooo.C9920Wja3o2vx62) r4
            float r4 = r4.getVolumeLevel()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.util.List r11 = r11.getTpatUrls(r12, r0, r4)
            goto L_0x00cb
        L_0x00bc:
            r11 = r3
            goto L_0x00cb
        L_0x00be:
            oOOO0O0O.oO00oO0.OooOo0 r4 = r10.advertisement
            if (r4 == 0) goto L_0x00bc
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r5 = r12
            java.util.List r11 = oOOO0O0O.oO00oO0.C7449OooOo0.getTpatUrls$default(r4, r5, r6, r7, r8, r9)
        L_0x00cb:
            r0 = r11
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0106
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00d7
            goto L_0x0106
        L_0x00d7:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L_0x00dd:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x011e
            java.lang.Object r0 = r11.next()
            java.lang.String r0 = (java.lang.String) r0
            oOOO0O0O.oO0OoooO.OooO0oO r4 = new oOOO0O0O.oO0OoooO.OooO0oO
            r4.<init>(r0)
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r4.tpatKey(r12)
            oOOO0O0O.oO0OO00O.OooO0oO r4 = r10.getLogEntry()
            oOOO0O0O.oO0OoooO.OooO0oO r0 = r0.withLogEntry(r4)
            oOOO0O0O.oO0OoooO.OooO r0 = r0.build()
            oOOO0O0O.oO0OoooO.OooOO0O r4 = r10.getTpatSender()
            oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(r4, r0, r2, r1, r3)
            goto L_0x00dd
        L_0x0106:
            com.vungle.ads.TpatError r11 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r0 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.INVALID_TPAT_KEY
            java.lang.String r1 = "Empty urls for tpat: "
            java.lang.String r12 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r1, r12)
            r11.<init>(r0, r12)
            oOOO0O0O.oO0OO00O.OooO0oO r12 = r10.getLogEntry()
            com.vungle.ads.VungleError r11 = r11.setLogEntry$vungle_ads_release(r12)
            r11.logErrorNoReturnValue$vungle_ads_release()
        L_0x011e:
            return
        L_0x011f:
            com.vungle.ads.TpatError r11 = new com.vungle.ads.TpatError
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r12 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.EMPTY_TPAT_ERROR
            java.lang.String r0 = "Empty tpat key"
            r11.<init>(r12, r0)
            oOOO0O0O.oO0OO00O.OooO0oO r12 = r10.getLogEntry()
            com.vungle.ads.VungleError r11 = r11.setLogEntry$vungle_ads_release(r12)
            r11.logErrorNoReturnValue$vungle_ads_release()
            return
        L_0x0134:
            java.lang.String r0 = "openPrivacy"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L_0x014a
        L_0x013c:
            oOOO0O0O.oO0OO00O.OooO0oo r12 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.String r0 = "Unknown native ad action: "
            java.lang.String r11 = r0.concat(r11)
            java.lang.String r0 = "NativeAdPresenter"
            r12.w(r0, r11)
            return
        L_0x014a:
            r10.onPrivacy(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.NativeAdPresenter.processCommand(java.lang.String, java.lang.String):void");
    }

    public final void setEventListener(@Nullable C7512Wja3o2vx62 wja3o2vx62) {
        this.bus = wja3o2vx62;
    }

    public final void startTracking(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "rootView");
        NativeOMTracker nativeOMTracker = this.omTracker;
        if (nativeOMTracker != null) {
            nativeOMTracker.start(view);
        }
    }
}
