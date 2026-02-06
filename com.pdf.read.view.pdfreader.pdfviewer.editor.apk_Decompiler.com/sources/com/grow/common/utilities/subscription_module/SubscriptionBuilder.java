package com.grow.common.utilities.subscription_module;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.Task;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.helper.ProductBillingClientListener;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseHandleListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.o00O0O.Wja3o2vx62;
import oOOO0O0O.o00ooO0O.C3328DxDJysLV5r;
import oOOO0O0O.o0o0O.C6215R7N8DF4OVS;
import oOOO0O0O.o0o0OoO.C6308Wja3o2vx62;
import oOOO0O0O.o0oOoO.C6366BsUTWEAMAI;
import oOOO0O0O.o0oOoO.C6370Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class SubscriptionBuilder {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final SubscriptionBuilder instance = new SubscriptionBuilder();
    @NotNull
    private final C6366BsUTWEAMAI productPurchaseHelper = ((C6366BsUTWEAMAI) C6366BsUTWEAMAI.instance$delegate.getValue());

    @Keep
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final SubscriptionBuilder getInstance() {
            return SubscriptionBuilder.instance;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    private SubscriptionBuilder() {
        int i = C6366BsUTWEAMAI.HISPj7KHQ7;
    }

    public static /* synthetic */ boolean checkPlayServices$default(SubscriptionBuilder subscriptionBuilder, Activity activity, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new HISPj7KHQ7(19);
        }
        return subscriptionBuilder.checkPlayServices(activity, function1);
    }

    /* access modifiers changed from: private */
    public static final Unit checkPlayServices$lambda$0(String str) {
        C8255OooO0o0.OooOOO0(str, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ SubscriptionBuilder checkUserHaveAlreadyPurchased$default(SubscriptionBuilder subscriptionBuilder, Context context, ProductPurchaseFoundListener productPurchaseFoundListener, int i, Object obj) {
        if ((i & 2) != 0) {
            productPurchaseFoundListener = null;
        }
        return subscriptionBuilder.checkUserHaveAlreadyPurchased(context, productPurchaseFoundListener);
    }

    public static /* synthetic */ SubscriptionBuilder getAllPurchaseData$default(SubscriptionBuilder subscriptionBuilder, Context context, List list, List list2, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            list2 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        return subscriptionBuilder.getAllPurchaseData(context, list, list2, function1);
    }

    private final String handleBillingFeatureNotAvailable(int i) {
        String lowerCase = (i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 18 ? i != 20 ? "Your device not support for this feature at the moment." : "Your profile is restricted for this feature, please contact through mail." : "Your google play service is updating, please try after some time." : "Your google play service account is invalid, please try using valid account" : "Please sign in into google play service" : "Please enable your google play service" : "Please update your google play service" : "Please download the google play service.").toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final boolean checkPlayServices(@NotNull Activity activity, @NotNull Function1<? super String, Unit> function1) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(function1, "callbackForEvents");
        GoogleApiAvailability instance2 = GoogleApiAvailability.getInstance();
        C8255OooO0o0.OooOO0o(instance2, "getInstance(...)");
        int isGooglePlayServicesAvailable = instance2.isGooglePlayServicesAvailable(activity);
        Task<Void> makeGooglePlayServicesAvailable = instance2.makeGooglePlayServicesAvailable(activity);
        C8255OooO0o0.OooOO0o(makeGooglePlayServicesAvailable, "makeGooglePlayServicesAvailable(...)");
        if (isGooglePlayServicesAvailable != 0) {
            Log.e("TAG", "handleBillingFeatureNotAvailable: " + instance2.getErrorString(isGooglePlayServicesAvailable));
            function1.invoke(handleBillingFeatureNotAvailable(isGooglePlayServicesAvailable));
            return false;
        } else if (makeGooglePlayServicesAvailable.isSuccessful()) {
            function1.invoke("");
            return true;
        } else {
            function1.invoke("google play service is success but play store or billing service is older version");
            return false;
        }
    }

    public final boolean checkPro() {
        return this.productPurchaseHelper.OooO0oo();
    }

    @NotNull
    public final SubscriptionBuilder checkUserHaveAlreadyPurchased(@NotNull Context context, @Nullable ProductPurchaseFoundListener productPurchaseFoundListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C6366BsUTWEAMAI bsUTWEAMAI = this.productPurchaseHelper;
        bsUTWEAMAI.getClass();
        bsUTWEAMAI.OooOO0O(context, new C6370Wja3o2vx62(bsUTWEAMAI, context, productPurchaseFoundListener, 0));
        return this;
    }

    public final void clearPurchaseList() {
        this.productPurchaseHelper.OyIbF7L6XB();
    }

    @NotNull
    public final SubscriptionBuilder getAllPurchaseData(@Nullable Context context, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Function1<? super Boolean, Unit> function1) {
        if (context != null) {
            try {
                C6366BsUTWEAMAI bsUTWEAMAI = this.productPurchaseHelper;
                bsUTWEAMAI.getClass();
                bsUTWEAMAI.OooOO0O(context, new C6215R7N8DF4OVS(bsUTWEAMAI, list2, list, context, function1, 1));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    @Nullable
    public final ArrayList<PaywallModel> getAllPurchaseDataList() {
        return this.productPurchaseHelper.OooO0o();
    }

    public final void getPurchaseFromSelectItem(@NotNull Activity activity, @NotNull PaywallModel paywallModel) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(paywallModel, "it");
        C6366BsUTWEAMAI bsUTWEAMAI = this.productPurchaseHelper;
        bsUTWEAMAI.getClass();
        ProductDetailsModel productDetailsModel = paywallModel.getProductDetailsModel();
        String str = null;
        String purchaseType = productDetailsModel != null ? productDetailsModel.getPurchaseType() : null;
        ProductDetailsModel productDetailsModel2 = paywallModel.getProductDetailsModel();
        if (productDetailsModel2 != null) {
            str = productDetailsModel2.getPurchaseProductId();
        }
        bsUTWEAMAI.OooO0oO(activity, purchaseType, str, new C6308Wja3o2vx62(paywallModel, 1, bsUTWEAMAI, activity));
    }

    public final boolean isProductTypeInApp(@Nullable String str) {
        return C8255OooO0o0.OooO0o(str, "inapp");
    }

    public final boolean isProductTypeSubscription(@Nullable String str) {
        return C8255OooO0o0.OooO0o(str, "subs");
    }

    public final void isSubscriptionAvailable(@NotNull Context context, @NotNull Function1<? super Boolean, Unit> function1) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(function1, "onCallback");
        C6366BsUTWEAMAI bsUTWEAMAI = this.productPurchaseHelper;
        bsUTWEAMAI.getClass();
        try {
            C3328DxDJysLV5r OooO0OO = bsUTWEAMAI.OooO0OO(context);
            if (OooO0OO != null) {
                OooO0OO.cWbN6pumKk(new Wja3o2vx62(function1, 1));
            }
        } catch (Exception unused) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final boolean isUserCancel(int i) {
        return i == 1;
    }

    @NotNull
    public final SubscriptionBuilder setProductBillingClientListener(@NotNull ProductBillingClientListener productBillingClientListener) {
        C8255OooO0o0.OooOOO0(productBillingClientListener, "value");
        this.productPurchaseHelper.OooO(productBillingClientListener);
        return this;
    }

    @NotNull
    public final SubscriptionBuilder setProductPurchaseListener(@NotNull ProductPurchaseHandleListener productPurchaseHandleListener) {
        C8255OooO0o0.OooOOO0(productPurchaseHandleListener, "value");
        this.productPurchaseHelper.OooOO0(productPurchaseHandleListener);
        return this;
    }
}
