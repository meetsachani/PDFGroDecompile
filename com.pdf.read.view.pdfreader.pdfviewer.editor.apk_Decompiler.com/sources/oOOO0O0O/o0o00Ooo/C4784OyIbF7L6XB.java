package oOOO0O0O.o0o00OOO;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.inappmessaging.internal.InstallationIdResult;
import com.google.firebase.inappmessaging.internal.RateLimitProto;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import com.google.firebase.inappmessaging.model.RateLimit;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3340OooOOOo;
import oOOO0O0O.o0OOOo00.C4052DxDJysLV5r;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OoOO.C6315DxDJysLV5r;
import oOOO0O0O.o0oOO0Oo.C5588OooO00o;
import oOOO0O0O.o0oOO0Oo.C5592OooO0o;
import oOOO0O0O.o0oOoO.C6366BsUTWEAMAI;
import oOOO0O0O.o0oOoo00.OooO0OO;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o00OOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C4784OyIbF7L6XB implements C7867SJowARcXwM, OnCompleteListener, Continuation, OnPaidEventListener, C5592OooO0o, C3340OooOOOo, OooO0OO, C4052DxDJysLV5r, ConsentInformation.OnConsentInfoUpdateFailureListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C4784OyIbF7L6XB(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public void DxDJysLV5r(C3336OooO0o0 oooO0o0) {
        C6366BsUTWEAMAI.cWbN6pumKk((C6366BsUTWEAMAI) this.o0000OO, (Purchase) this.o0000OOO, oooO0o0);
    }

    public void HISPj7KHQ7(C3336OooO0o0 oooO0o0, List list) {
        C6366BsUTWEAMAI.BsUTWEAMAI((C6366BsUTWEAMAI) this.o0000OO, (Context) this.o0000OOO, oooO0o0, list);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.collect.ImmutableList Wja3o2vx62(int r17, oOOO0O0O.o0Oo0.C4552Ooooooo r18, int[] r19) {
        /*
            r16 = this;
            r0 = r16
            r9 = r18
            int r1 = r0.o0000OO0
            switch(r1) {
                case 11: goto L_0x0035;
                default: goto L_0x0009;
            }
        L_0x0009:
            oOOO0O0O.o0Ooo.o00O0O r8 = com.google.common.collect.ImmutableList.builder()
            r1 = 0
            r10 = r1
        L_0x000f:
            int r1 = r9.o0000OO0
            if (r10 >= r1) goto L_0x0030
            oOOO0O0O.o0oOoo00.OooO0O0 r11 = new oOOO0O0O.o0oOoo00.OooO0O0
            r6 = r19[r10]
            java.lang.Object r1 = r0.o0000OO
            r5 = r1
            oOOO0O0O.o0oOoo00.SJowARcXwM r5 = (oOOO0O0O.o0oOoo00.C4858SJowARcXwM) r5
            java.lang.Object r1 = r0.o0000OOO
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
            r1 = r11
            r2 = r17
            r3 = r18
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.Ooooo0o(r11)
            int r10 = r10 + 1
            goto L_0x000f
        L_0x0030:
            com.google.common.collect.ImmutableList r1 = r8.OoooooO()
            return r1
        L_0x0035:
            java.lang.Object r1 = r0.o0000OOO
            int[] r1 = (int[]) r1
            r10 = r1[r17]
            java.lang.Object r1 = r0.o0000OO
            r11 = r1
            oOOO0O0O.o0oOoo00.SJowARcXwM r11 = (oOOO0O0O.o0oOoo00.C4858SJowARcXwM) r11
            int r1 = r11.o0000o0O
            r13 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r13) goto L_0x00ab
            int r2 = r11.o0000o0o
            if (r2 != r13) goto L_0x004d
            goto L_0x00ab
        L_0x004d:
            r4 = r13
            r3 = 0
        L_0x004f:
            int r5 = r9.o0000OO0
            if (r3 >= r5) goto L_0x00a9
            oOOO0O0O.o0OOo0O.Oooo000 r5 = r9.Wja3o2vx62(r3)
            int r6 = r5.o000
            if (r6 <= 0) goto L_0x00a6
            int r7 = r5.o000O000
            if (r7 <= 0) goto L_0x00a6
            boolean r8 = r11.o0000o
            if (r8 == 0) goto L_0x0072
            if (r6 <= r7) goto L_0x0067
            r8 = 1
            goto L_0x0068
        L_0x0067:
            r8 = 0
        L_0x0068:
            if (r1 <= r2) goto L_0x006c
            r15 = 1
            goto L_0x006d
        L_0x006c:
            r15 = 0
        L_0x006d:
            if (r8 == r15) goto L_0x0072
            r8 = r1
            r15 = r2
            goto L_0x0074
        L_0x0072:
            r15 = r1
            r8 = r2
        L_0x0074:
            int r12 = r6 * r8
            int r14 = r7 * r15
            if (r12 < r14) goto L_0x0084
            android.graphics.Point r8 = new android.graphics.Point
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r14, r6)
            r8.<init>(r15, r6)
            goto L_0x008e
        L_0x0084:
            android.graphics.Point r6 = new android.graphics.Point
            int r12 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r12, r7)
            r6.<init>(r12, r8)
            r8 = r6
        L_0x008e:
            int r5 = r5.o000
            int r6 = r5 * r7
            int r12 = r8.x
            float r12 = (float) r12
            r14 = 1065017672(0x3f7ae148, float:0.98)
            float r12 = r12 * r14
            int r12 = (int) r12
            if (r5 < r12) goto L_0x00a6
            int r5 = r8.y
            float r5 = (float) r5
            float r5 = r5 * r14
            int r5 = (int) r5
            if (r7 < r5) goto L_0x00a6
            if (r6 >= r4) goto L_0x00a6
            r4 = r6
        L_0x00a6:
            int r3 = r3 + 1
            goto L_0x004f
        L_0x00a9:
            r12 = r4
            goto L_0x00ac
        L_0x00ab:
            r12 = r13
        L_0x00ac:
            oOOO0O0O.o0Ooo.o00O0O r14 = com.google.common.collect.ImmutableList.builder()
            r15 = 0
        L_0x00b1:
            int r1 = r9.o0000OO0
            if (r15 >= r1) goto L_0x00e1
            oOOO0O0O.o0OOo0O.Oooo000 r1 = r9.Wja3o2vx62(r15)
            int r1 = r1.Wja3o2vx62()
            if (r12 == r13) goto L_0x00c7
            r2 = -1
            if (r1 == r2) goto L_0x00c5
            if (r1 > r12) goto L_0x00c5
            goto L_0x00c7
        L_0x00c5:
            r8 = 0
            goto L_0x00c8
        L_0x00c7:
            r8 = 1
        L_0x00c8:
            oOOO0O0O.o0oOoo00.OooO0o0 r7 = new oOOO0O0O.o0oOoo00.OooO0o0
            r6 = r19[r15]
            r1 = r7
            r2 = r17
            r3 = r18
            r4 = r15
            r5 = r11
            r13 = r7
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r14.Ooooo0o(r13)
            int r15 = r15 + 1
            r13 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x00b1
        L_0x00e1:
            com.google.common.collect.ImmutableList r1 = r14.OoooooO()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB.Wja3o2vx62(int, oOOO0O0O.o0Oo0.Ooooooo, int[]):com.google.common.collect.ImmutableList");
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((InAppMessageStreamManager) this.o0000OO).lambda$createFirebaseInAppMessageStream$16((C5572R7N8DF4OVS) this.o0000OOO, (InstallationIdResult) obj);
            default:
                return RateLimiterClient.lambda$increment$1((RateLimitProto.RateLimit) this.o0000OO, (RateLimit) this.o0000OOO, (RateLimitProto.Counter) obj);
        }
    }

    public void eyd3OXAZgV(C5588OooO00o oooO00o, int i) {
        int i2 = CallEndActivity.o0000OO;
        CallEndActivity callEndActivity = (CallEndActivity) this.o0000OO;
        View inflate = LayoutInflater.from(callEndActivity).inflate(R.layout.custom_tab_item, (ViewGroup) null);
        C6315DxDJysLV5r HISPj7KHQ7 = C6315DxDJysLV5r.HISPj7KHQ7(inflate);
        HISPj7KHQ7.HISPj7KHQ7.setImageResource(((Number) ((List) this.o0000OOO).get(i)).intValue());
        oooO00o.OooO0OO(inflate);
        if (i == 0) {
            callEndActivity.OooOO0O(HISPj7KHQ7, true);
        } else {
            callEndActivity.OooOO0O(HISPj7KHQ7, false);
        }
    }

    public void onComplete(Task task) {
        ((EnhancedIntentService) this.o0000OO).lambda$onStartCommand$1((Intent) this.o0000OOO, task);
    }

    public void onConsentInfoUpdateFailure(FormError formError) {
        Activity activity = (Activity) this.o0000OO;
        HISPj7KHQ7.OooO0o((Bundle) null, activity.getResources().getString(R.string.event_key_consent_gather_fail_load_i_true));
        PreferenceHolder.INSTANCE.setGdprProcessCompleted(activity, true);
        C4784OyIbF7L6XB oyIbF7L6XB = (C4784OyIbF7L6XB) this.o0000OOO;
        SplashActivity.OooO0o0((SplashActivity) oyIbF7L6XB.o0000OO, (Function1) oyIbF7L6XB.o0000OOO, formError);
    }

    public void onPaidEvent(AdValue adValue) {
        C8255OooO0o0.OooOOO0(adValue, "adValue");
        Function6 eyd3OXAZgV = C6287DxDJysLV5r.eyd3OXAZgV();
        InterstitialAdDataModel interstitialAdDataModel = (InterstitialAdDataModel) this.o0000OO;
        String eventName = interstitialAdDataModel.getEventName();
        String string = ((Activity) this.o0000OOO).getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        Long valueOf = Long.valueOf(adValue.getValueMicros());
        String currencyCode = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode, "getCurrencyCode(...)");
        Integer valueOf2 = Integer.valueOf(adValue.getPrecisionType());
        InterstitialAd mAdInterstitialAd = interstitialAdDataModel.getMAdInterstitialAd();
        String adUnitId = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
        if (adUnitId == null) {
            adUnitId = "";
        }
        eyd3OXAZgV.invoke(eventName, string, valueOf, currencyCode, valueOf2, adUnitId);
        C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
        Function2 BsUTWEAMAI = C6287DxDJysLV5r.BsUTWEAMAI();
        String currencyCode2 = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode2, "getCurrencyCode(...)");
        BsUTWEAMAI.invoke(currencyCode2, Long.valueOf(adValue.getValueMicros()));
    }

    public Object then(Task task) {
        switch (this.o0000OO0) {
            case 3:
                return ((ConfigFetchHandler) this.o0000OO).lambda$fetchIfCacheExpiredAndNotThrottled$3((Date) this.o0000OOO, task);
            case 4:
                return ((ConfigFetchHandler) this.o0000OO).lambda$fetchNowWithTypeAndAttemptNumber$1((HashMap) ((Map) this.o0000OOO), task);
            default:
                return ((ConfigRealtimeHttpClient) this.o0000OO).lambda$beginRealtimeHttpStream$1((Task) this.o0000OOO, task);
        }
    }
}
