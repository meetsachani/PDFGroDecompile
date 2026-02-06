package oOOO0O0O.o00o0000;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.d2;
import com.applovin.impl.g4;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.m;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.applovin.impl.o;
import com.applovin.impl.p;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.k;
import com.artifex.sonui.editor.NUIDocView;
import com.five_corp.ad.AdReportDialogActivity;
import com.five_corp.ad.internal.ad_report.c;
import com.five_corp.ad.internal.adselector.b;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.internal.MetricsLoggerClient;
import com.google.firebase.inappmessaging.model.InAppMessage;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o000OoOO.C1462Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO.BsUTWEAMAI;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3973BsUTWEAMAI;
import oOOO0O0O.o0OOOOo.C4036eyd3OXAZgV;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOoOo.OooO00o;
import oOOO0O0O.o0OOOoOo.OooOO0;
import oOOO0O0O.o0OOo000.HISPj7KHQ7;
import oOOO0O0O.o0OOo00O.C4133OooO0oO;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00O.eyd3OXAZgV;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4501DxDJysLV5r;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO000O0O.cWbN6pumKk;
import oOOO0O0O.oO000oOo.C7247Wja3o2vx62;
import oOOO0O0O.oO000oOo.C7249eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OyIbF7L6XB implements C1462Wja3o2vx62, k2.a, g4.a, ConsentInformation.OnConsentInfoUpdateSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener, cWbN6pumKk, c, C4136HISPj7KHQ7, C4133OooO0oO, com.five_corp.ad.internal.ad_check.c, Continuation, OnSuccessListener, OnPaidEventListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ OyIbF7L6XB(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    public void HISPj7KHQ7() {
        ((NUIDocView) this.o0000OO).lambda$onSavePDFButtonWithRewardAd$21((Activity) this.o0000OOO, (AdsControlModel) this.o0000OOo);
    }

    public void a(d2 d2Var, j2 j2Var) {
        switch (this.o0000OO0) {
            case 1:
                ((o) this.o0000OO).a((k) this.o0000OOO, (m) this.o0000OOo, d2Var, j2Var);
                return;
            default:
                ((p) this.o0000OO).a((List) this.o0000OOO, (k) this.o0000OOo, d2Var, j2Var);
                return;
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r8v0, types: [oOOO0O0O.o0OOOoOo.OyIbF7L6XB, java.lang.Object] */
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        OooO oooO = (OooO) this.o0000OO;
        oooO.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            ? obj2 = new Object();
            obj2.DxDJysLV5r(new HashMap());
            obj2.OooO0OO(cursor.getString(1));
            obj2.cWbN6pumKk(cursor.getLong(2));
            obj2.OooO0Oo(cursor.getLong(3));
            if (z) {
                obj2.R7N8DF4OVS(new oOOO0O0O.o0OOOoOo.OooO(OooO.Oooo00O(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                C4049eyd3OXAZgV Oooo00O = OooO.Oooo00O(cursor.getString(4));
                Cursor query = oooO.OooO0oo().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, (String) null, (String) null, "sequence_num");
                try {
                    Cursor cursor2 = query;
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (cursor2.moveToNext()) {
                        byte[] blob = cursor2.getBlob(0);
                        arrayList.add(blob);
                        i += blob.length;
                    }
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        byte[] bArr2 = (byte[]) arrayList.get(i3);
                        System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                        i2 += bArr2.length;
                    }
                    query.close();
                    obj2.R7N8DF4OVS(new oOOO0O0O.o0OOOoOo.OooO(Oooo00O, bArr));
                } catch (Throwable th) {
                    query.close();
                    throw th;
                }
            }
            if (!cursor.isNull(6)) {
                obj2.BsUTWEAMAI(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                obj2.OooO00o(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                obj2.OooO0O0(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                obj2.SJowARcXwM(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                obj2.OyIbF7L6XB(cursor.getBlob(11));
            }
            ((List) this.o0000OOO).add(new eyd3OXAZgV(j, (C4099OooOOOo) this.o0000OOo, obj2.Wja3o2vx62()));
        }
        return null;
    }

    public Object execute() {
        HISPj7KHQ7.HISPj7KHQ7((HISPj7KHQ7) this.o0000OO, (C4095OooO0o0) ((C4099OooOOOo) this.o0000OOO), (OooO00o) ((OooOO0) this.o0000OOo));
        return null;
    }

    public void onCancel() {
        Runnable runnable = (Runnable) this.o0000OO;
        if (runnable == null) {
            ((OooOOO) this.o0000OOo).cancel();
            ((Runnable) this.o0000OOO).run();
            return;
        }
        runnable.run();
    }

    public void onConsentFormLoadFailure(FormError formError) {
        ((a) this.o0000OO).a((a.C0015a) this.o0000OOO, (FormError) this.o0000OOo, formError);
    }

    public void onConsentInfoUpdateSuccess() {
        switch (this.o0000OO0) {
            case 5:
                ((a) this.o0000OO).a((Activity) this.o0000OOO, (a.C0015a) this.o0000OOo);
                return;
            default:
                PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                Activity activity = (Activity) this.o0000OO;
                preferenceHolder.setGdprProcessCompleted(activity, true);
                ((C7249eyd3OXAZgV) this.o0000OOO).getClass();
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity, new C7247Wja3o2vx62(activity, (C4784OyIbF7L6XB) this.o0000OOo));
                return;
        }
    }

    public void onPaidEvent(AdValue adValue) {
        switch (this.o0000OO0) {
            case 18:
                AppOpenAdManager.logOpenAdImpressionData$lambda$13((String) this.o0000OO, (Context) this.o0000OOO, (AppOpenAd) this.o0000OOo, adValue);
                return;
            case 19:
                C8255OooO0o0.OooOOO0(adValue, "adValue");
                Function6 eyd3OXAZgV = C6287DxDJysLV5r.eyd3OXAZgV();
                String string = ((Activity) this.o0000OOO).getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                Long valueOf = Long.valueOf(adValue.getValueMicros());
                String currencyCode = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode, "getCurrencyCode(...)");
                Integer valueOf2 = Integer.valueOf(adValue.getPrecisionType());
                String adUnitId = ((InterstitialAd) this.o0000OOo).getAdUnitId();
                C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
                eyd3OXAZgV.invoke((String) this.o0000OO, string, valueOf, currencyCode, valueOf2, adUnitId);
                C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
                Function2 BsUTWEAMAI = C6287DxDJysLV5r.BsUTWEAMAI();
                String currencyCode2 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode2, "getCurrencyCode(...)");
                BsUTWEAMAI.invoke(currencyCode2, Long.valueOf(adValue.getValueMicros()));
                return;
            default:
                C8255OooO0o0.OooOOO0(adValue, "adValue");
                Function6 eyd3OXAZgV2 = C6287DxDJysLV5r.eyd3OXAZgV();
                String string2 = ((Activity) this.o0000OOO).getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                Long valueOf3 = Long.valueOf(adValue.getValueMicros());
                String currencyCode3 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode3, "getCurrencyCode(...)");
                Integer valueOf4 = Integer.valueOf(adValue.getPrecisionType());
                String adUnitId2 = ((RewardedAd) this.o0000OOo).getAdUnitId();
                C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
                eyd3OXAZgV2.invoke((String) this.o0000OO, string2, valueOf3, currencyCode3, valueOf4, adUnitId2);
                C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
                Function2 BsUTWEAMAI2 = C6287DxDJysLV5r.BsUTWEAMAI();
                String currencyCode4 = adValue.getCurrencyCode();
                C8255OooO0o0.OooOO0o(currencyCode4, "getCurrencyCode(...)");
                BsUTWEAMAI2.invoke(currencyCode4, Long.valueOf(adValue.getValueMicros()));
                return;
        }
    }

    public void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 13:
                ((MetricsLoggerClient) this.o0000OO).lambda$logRenderError$2((InAppMessage) this.o0000OOO, (FirebaseInAppMessagingDisplayCallbacks.InAppMessagingErrorReason) this.o0000OOo, (String) obj);
                return;
            case 14:
                ((MetricsLoggerClient) this.o0000OO).lambda$logDismiss$3((InAppMessage) this.o0000OOO, (FirebaseInAppMessagingDisplayCallbacks.InAppMessagingDismissType) this.o0000OOo, (String) obj);
                return;
            default:
                ((RolloutsStateSubscriptionsHandler) this.o0000OO).lambda$registerRolloutsStateSubscriber$1((Task) this.o0000OOO, (RolloutsStateSubscriber) this.o0000OOo, (ConfigContainer) obj);
                return;
        }
    }

    public Object then(Task task) {
        switch (this.o0000OO0) {
            case 12:
                return CrashlyticsTasks.lambda$race$0((TaskCompletionSource) this.o0000OO, (AtomicBoolean) this.o0000OOO, (CancellationTokenSource) this.o0000OOo, task);
            case 15:
                return ((FirebaseRemoteConfig) this.o0000OO).lambda$activate$2((Task) this.o0000OOO, (Task) this.o0000OOo, task);
            default:
                return ((ConfigRealtimeHttpClient) this.o0000OO).lambda$createRealtimeConnection$0((Task) this.o0000OOO, (Task) this.o0000OOo, task);
        }
    }

    public /* synthetic */ OyIbF7L6XB(OooOOO oooOOO, com.facebook.HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 0;
        this.o0000OO = null;
        this.o0000OOo = oooOOO;
        this.o0000OOO = hISPj7KHQ7;
    }

    public void a(Object obj) {
        switch (this.o0000OO0) {
            case 3:
                ((MediationServiceImpl) this.o0000OO).a((h) this.o0000OOO, (g4) this.o0000OOo, (String) obj);
                return;
            default:
                ((MediationServiceImpl) this.o0000OO).a((q2) this.o0000OOO, (a.C0012a) this.o0000OOo, (String) obj);
                return;
        }
    }

    public void a(AdReportDialogActivity adReportDialogActivity) {
        Object obj;
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OO;
        wja3o2vx62.getClass();
        SJowARcXwM sJowARcXwM = new SJowARcXwM(adReportDialogActivity, 8);
        ArrayList arrayList = new ArrayList();
        for (C3973BsUTWEAMAI bsUTWEAMAI : (List) this.o0000OOO) {
            String str = bsUTWEAMAI.HISPj7KHQ7;
            int HISPj7KHQ7 = C3968OooO0oO.HISPj7KHQ7(bsUTWEAMAI.Wja3o2vx62);
            if (HISPj7KHQ7 == 0) {
                obj = new C3419BsUTWEAMAI(22, wja3o2vx62, sJowARcXwM);
            } else if (HISPj7KHQ7 == 1) {
                obj = new C3377HISPj7KHQ7((Object) wja3o2vx62, (Activity) adReportDialogActivity, (Object) sJowARcXwM, (Object) (String) this.o0000OOo, 17);
            } else if (HISPj7KHQ7 == 2) {
                obj = new C3429HISPj7KHQ7(wja3o2vx62, 9, bsUTWEAMAI, sJowARcXwM);
            } else {
                throw new RuntimeException();
            }
            arrayList.add(new Pair(str, obj));
        }
        C3648OyIbF7L6XB oyIbF7L6XB = (C3648OyIbF7L6XB) wja3o2vx62.BsUTWEAMAI;
        Objects.requireNonNull(oyIbF7L6XB);
        C4036eyd3OXAZgV eyd3oxazgv = new C4036eyd3OXAZgV(adReportDialogActivity, arrayList, new R7N8DF4OVS(oyIbF7L6XB, 7), new R7N8DF4OVS(sJowARcXwM, 8));
        AdReportDialogActivity adReportDialogActivity2 = (AdReportDialogActivity) sJowARcXwM.o0000OO;
        FrameLayout frameLayout = new FrameLayout(adReportDialogActivity2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        frameLayout.setLayoutParams(layoutParams);
        if (Build.VERSION.SDK_INT >= 35) {
            C3962HISPj7KHQ7 hISPj7KHQ7 = new C3962HISPj7KHQ7(3);
            int i = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0Oo(frameLayout, hISPj7KHQ7);
        }
        frameLayout.addView(eyd3oxazgv);
        frameLayout.setOnClickListener((View.OnClickListener) null);
        ViewGroup viewGroup = (ViewGroup) adReportDialogActivity2.findViewById(16908290);
        viewGroup.setBackgroundColor(0);
        viewGroup.setOnClickListener(new com.facebook.cWbN6pumKk(sJowARcXwM, 12));
        viewGroup.addView(frameLayout);
    }

    public void a(List list) {
        C4501DxDJysLV5r dxDJysLV5r = (C4501DxDJysLV5r) this.o0000OO;
        dxDJysLV5r.DxDJysLV5r.post(new C3377HISPj7KHQ7((Object) dxDJysLV5r, (Object) list, (Object) (BsUTWEAMAI) this.o0000OOO, (Object) (b) this.o0000OOo, 21));
    }
}
