package com.pdf.read.view.pdfreader.pdfviewer.editor.base;

import android.content.Context;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import com.grow.common.utilities.ads.AdModuleApplication;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.BaseVariableHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooo0.C7103HISPj7KHQ7;
import oOOO0O0O.o0oooo0.C7105eyd3OXAZgV;
import oOOO0O0O.o0ooooo0.C7144HISPj7KHQ7;
import oOOO0O0O.o0ooooo0.C7145Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BaseApplication extends AdModuleApplication {
    @NotNull
    public static final C7105eyd3OXAZgV Companion = new Object();
    /* access modifiers changed from: private */
    @Nullable
    public static BaseApplication baseInstance;
    /* access modifiers changed from: private */
    public static boolean isRcEventSent;
    @Nullable
    private C7144HISPj7KHQ7 executingSuccessCallback;
    private boolean isSubsListInitComplete;
    @Nullable
    private PaywallAllDataModel.PaywallDetailsModel payWallData;
    @Nullable
    private C7145Wja3o2vx62 paywallCallback;
    @NotNull
    private final PaywallAllDataModel.PaywallDetailsModel paywallUIDummyModel = new PaywallAllDataModel.PaywallDetailsModel(new PaywallAllDataModel.PaywallDetailsModel.MainPaywall(0, "https://appspecials.blogspot.com/2018/04/at-app-specials-we-recognize-that.html", "https://appspecials.blogspot.com/2023/08/apps-specials-terms-conditions.html", new PaywallAllDataModel.PaywallDetailsModel.MainPaywall.PaywallPlanDetails(new PaywallAllDataModel.PaywallDetailsModel.MainPaywall.PaywallPlanDetails.PaywallOfferItem("Continues at $", "Free % trial, then $", "p1m"), "pdf_premium"), 1, (C8263OyIbF7L6XB) null), new PaywallAllDataModel.PaywallDetailsModel.SubPaywall("true", "pdf_premium", "p1m", "once", 1, "", "#1E1E1E", "Final Chance for Newcomers!", "#FFFFFF", "true", "50%", "#E3342C", "Offer expires soon. Grab it before it’s gone!", "#787878", "true", "#E3342C", "#FFFFFF", "Unlock $", "#E3342C", "#FFFFFF"), (PaywallAllDataModel.PaywallDetailsModel.OnboardingPaywall) null, 4, (C8263OyIbF7L6XB) null);

    public static /* synthetic */ void initializePaywallFromRc$default(BaseApplication baseApplication, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function0 = new C7053OooOOOO(29);
            }
            baseApplication.initializePaywallFromRc(function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializePaywallFromRc");
    }

    public abstract String getClassNameInShortForm(Context context);

    @Nullable
    public final C7144HISPj7KHQ7 getExecutingSuccessCallback() {
        return this.executingSuccessCallback;
    }

    @Nullable
    public final PaywallAllDataModel.PaywallDetailsModel getPayWallData() {
        return this.payWallData;
    }

    @NotNull
    public final PaywallAllDataModel.PaywallDetailsModel getPaywallUIDummyModel() {
        return this.paywallUIDummyModel;
    }

    @Nullable
    public final C7145Wja3o2vx62 getSubscriptionCallback() {
        return this.paywallCallback;
    }

    public final void initializeAdmobMediation() {
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseApplication$initializeAdmobMediation$1(this, (C9872eyd3OXAZgV<? super BaseApplication$initializeAdmobMediation$1>) null), 3);
    }

    public final void initializeMobileAdsInBackground(@NotNull Function1<? super Boolean, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "callback");
        if (DeviceExtKt.OooO0OO(this)) {
            AdModuleApplication.initializeMobileAds$default(this, this, PreferenceHolder.INSTANCE.isSubscribed(this), (ArrayList) null, new C2516DxDJysLV5r(22, this, function1), 4, (Object) null);
            return;
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.DxDJysLV5r(new C7103HISPj7KHQ7(function1, 0));
    }

    public final void initializePaywallFromRc(@NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(function0, "callback");
        HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseApplication$initializePaywallFromRc$2(this, function0, (C9872eyd3OXAZgV<? super BaseApplication$initializePaywallFromRc$2>) null), 3);
    }

    public final boolean isAppRunInProductionDebug() {
        return false;
    }

    public final boolean isSubsListInitComplete() {
        return this.isSubsListInitComplete;
    }

    public void onCreate() {
        baseInstance = this;
        super.onCreate();
        BaseVariableHolder HISPj7KHQ7 = BaseVariableHolder.Companion.HISPj7KHQ7();
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this;
        }
        HISPj7KHQ7.setAppContext(applicationContext);
        FirebaseKt.initialize(Firebase.INSTANCE, this);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().DxDJysLV5r(true);
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseApplication$initialiseRcVariablesInBackground$1((C9872eyd3OXAZgV<? super BaseApplication$initialiseRcVariablesInBackground$1>) null), 3);
    }

    public final void sendRcLoadEvent() {
        if (!isRcEventSent) {
            HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new BaseApplication$sendRcLoadEvent$1(this, (C9872eyd3OXAZgV<? super BaseApplication$sendRcLoadEvent$1>) null), 3);
        }
    }

    public final void setExecutingSuccessCallback(@NotNull C7144HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "executingSuccessCallback");
        this.executingSuccessCallback = hISPj7KHQ7;
    }

    public final void setPayWallData(@NotNull PaywallAllDataModel.PaywallDetailsModel paywallDetailsModel) {
        C8255OooO0o0.OooOOO0(paywallDetailsModel, "payWallData");
        this.payWallData = paywallDetailsModel;
    }

    public final void setSubsListInitComplete(boolean z) {
        this.isSubsListInitComplete = z;
    }

    public final void setSubscriptionCallback(@NotNull C7145Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "callback");
        this.paywallCallback = wja3o2vx62;
    }
}
