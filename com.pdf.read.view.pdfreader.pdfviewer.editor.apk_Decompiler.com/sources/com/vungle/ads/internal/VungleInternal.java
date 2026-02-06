package com.vungle.ads.internal;

import android.content.Context;
import com.facebook.OooO0O0;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.bidding.BidTokenEncoder;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00o0oo.C7437Wja3o2vx62;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7759OooOOoo;
import oOOO0O0O.oO0OO00O.cWbN6pumKk;
import oOOO0O0O.oO0OO0oO.C7770eyd3OXAZgV;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.C7850OoooOo0;
import oOOO0O0O.oO0OOOo0.OooOO0;
import oOOO0O0O.oO0OOOo0.OooOO0O;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VungleInternal {
    /* renamed from: getAvailableBidTokens$lambda-0  reason: not valid java name */
    private static final cWbN6pumKk m4351getAvailableBidTokens$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (cWbN6pumKk) sJowARcXwM.getValue();
    }

    /* renamed from: getAvailableBidTokens$lambda-1  reason: not valid java name */
    private static final R7N8DF4OVS m4352getAvailableBidTokens$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (R7N8DF4OVS) sJowARcXwM.getValue();
    }

    /* renamed from: getAvailableBidTokens$lambda-2  reason: not valid java name */
    private static final BidTokenEncoder m4353getAvailableBidTokens$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (BidTokenEncoder) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: getAvailableBidTokens$lambda-3  reason: not valid java name */
    public static final String m4354getAvailableBidTokens$lambda3(C8218SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$bidTokenEncoder$delegate");
        return m4353getAvailableBidTokens$lambda2(sJowARcXwM).encode().getBidToken();
    }

    /* renamed from: getAvailableBidTokensAsync$lambda-4  reason: not valid java name */
    private static final BidTokenEncoder m4355getAvailableBidTokensAsync$lambda4(C8218SJowARcXwM sJowARcXwM) {
        return (BidTokenEncoder) sJowARcXwM.getValue();
    }

    /* renamed from: getAvailableBidTokensAsync$lambda-5  reason: not valid java name */
    private static final R7N8DF4OVS m4356getAvailableBidTokensAsync$lambda5(C8218SJowARcXwM sJowARcXwM) {
        return (R7N8DF4OVS) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: getAvailableBidTokensAsync$lambda-6  reason: not valid java name */
    public static final void m4357getAvailableBidTokensAsync$lambda6(OooOO0 oooOO0, C8218SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(oooOO0, "$callback");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$bidTokenEncoder$delegate");
        C7847OoooOO0 ooooOO0 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        ooooOO0.markStart();
        C7437Wja3o2vx62 encode = m4355getAvailableBidTokensAsync$lambda4(sJowARcXwM).encode();
        ooooOO0.markEnd();
        if (encode.getBidToken().length() > 0) {
            encode.getBidToken();
            oooOO0.HISPj7KHQ7();
        } else {
            ooooOO0.setMetricType(Sdk$SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            ooooOO0.setMeta(encode.getErrorMessage());
            encode.getErrorMessage();
            oooOO0.Wja3o2vx62();
        }
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, ooooOO0, (C7753OooO0oO) null, (String) null, 6, (Object) null);
    }

    @Nullable
    public final String getAvailableBidTokens(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (C7759OooOOoo.INSTANCE.isOSVersionInvalid()) {
            new SdkVersionTooLow("Deprecated RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        C7847OoooOO0 ooooOO0 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        ooooOO0.markStart();
        if (!C7850OoooOo0.Companion.isInitialized()) {
            C7519Wja3o2vx62 wja3o2vx62 = C7519Wja3o2vx62.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
            wja3o2vx62.init(applicationContext);
        }
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInternal$getAvailableBidTokens$$inlined$inject$1(context));
        String str = (String) new C7770eyd3OXAZgV(m4352getAvailableBidTokens$lambda1(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInternal$getAvailableBidTokens$$inlined$inject$2(context))).getApiExecutor().submit(new OooO0O0(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInternal$getAvailableBidTokens$$inlined$inject$3(context)), 9))).get(m4351getAvailableBidTokens$lambda0(HISPj7KHQ7).getTimeout(), TimeUnit.MILLISECONDS);
        if (str == null || str.length() == 0) {
            ooooOO0.setMetricType(Sdk$SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            ooooOO0.setMeta("Bid token is null or empty");
        }
        ooooOO0.markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, ooooOO0, (C7753OooO0oO) null, (String) null, 6, (Object) null);
        return str;
    }

    public final void getAvailableBidTokensAsync(@NotNull Context context, @NotNull OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOO0, "callback");
        if (C7759OooOOoo.INSTANCE.isOSVersionInvalid()) {
            new SdkVersionTooLow("RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            oooOO0.Wja3o2vx62();
            return;
        }
        if (!C7850OoooOo0.Companion.isInitialized()) {
            C7519Wja3o2vx62 wja3o2vx62 = C7519Wja3o2vx62.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
            wja3o2vx62.init(applicationContext);
        }
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        m4356getAvailableBidTokensAsync$lambda5(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInternal$getAvailableBidTokensAsync$$inlined$inject$2(context))).getApiExecutor().execute(new C6600OooOo00((Object) HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInternal$getAvailableBidTokensAsync$$inlined$inject$1(context)), 22));
    }

    @NotNull
    public final String getSdkVersion() {
        return OooOO0O.VERSION_NAME;
    }
}
