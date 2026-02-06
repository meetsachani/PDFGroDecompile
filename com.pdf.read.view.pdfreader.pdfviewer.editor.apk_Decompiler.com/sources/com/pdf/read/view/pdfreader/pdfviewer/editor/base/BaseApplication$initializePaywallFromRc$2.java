package com.pdf.read.view.pdfreader.pdfviewer.editor.base;

import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOoOo0.C6391HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication$initializePaywallFromRc$2", f = "BaseApplication.kt", l = {}, m = "invokeSuspend")
public final class BaseApplication$initializePaywallFromRc$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    int label;
    final /* synthetic */ BaseApplication this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseApplication$initializePaywallFromRc$2(BaseApplication baseApplication, Function0<Unit> function0, C9872eyd3OXAZgV<? super BaseApplication$initializePaywallFromRc$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = baseApplication;
        this.$callback = function0;
    }

    private static final boolean invokeSuspend$lambda$10$isLifetime(String str) {
        return OooOO0.o0Oo0oo(str, "lifetime", true);
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$10$lambda$9(BaseApplication baseApplication, boolean z) {
        baseApplication.setSubsListInitComplete(z);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BaseApplication$initializePaywallFromRc$2(this.this$0, this.$callback, eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r11v17, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (oOOO0O0O.oO00000.Wja3o2vx62.instance == null) {
                oOOO0O0O.oO00000.Wja3o2vx62.instance = new Object();
            }
            oOOO0O0O.oO00000.Wja3o2vx62 HISPj7KHQ7 = oOOO0O0O.oO00000.Wja3o2vx62.instance;
            C8255OooO0o0.OooOO0(HISPj7KHQ7);
            PaywallAllDataModel.PaywallDetailsModel OooO0o0 = HISPj7KHQ7.OooO0o0(this.this$0);
            if (OooO0o0 != null) {
                this.this$0.setPayWallData(OooO0o0);
            }
            PaywallAllDataModel.PaywallDetailsModel payWallData = this.this$0.getPayWallData();
            if (payWallData != null) {
                BaseApplication baseApplication = this.this$0;
                String key = payWallData.getMainPaywall().getPaywallPlanDetails().getKey();
                String str = null;
                if (!(!invokeSuspend$lambda$10$isLifetime(key))) {
                    key = null;
                }
                String key2 = payWallData.getSubPaywall().getKey();
                if (C8337OooOOo0.o00Oo0(key2, payWallData.getMainPaywall().getPaywallPlanDetails().getKey(), true) || invokeSuspend$lambda$10$isLifetime(payWallData.getSubPaywall().getBasePlan())) {
                    key2 = null;
                }
                String key3 = payWallData.getOnboardingPaywall().getKey();
                if (C8337OooOOo0.o00Oo0(key3, payWallData.getMainPaywall().getPaywallPlanDetails().getKey(), true) || C8337OooOOo0.o00Oo0(key3, payWallData.getSubPaywall().getKey(), true) || invokeSuspend$lambda$10$isLifetime(payWallData.getOnboardingPaywall().getBasePlan())) {
                    key3 = null;
                }
                ArrayList o00o0O = C8179OooO0oO.o00o0O(new String[]{key, key2, key3});
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = o00o0O.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    String lowerCase = ((String) next).toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                    if (hashSet.add(lowerCase)) {
                        arrayList.add(next);
                    }
                }
                String basePlan = payWallData.getMainPaywall().getPaywallPlanDetails().getPaywallOffer().getBasePlan();
                if (!invokeSuspend$lambda$10$isLifetime(basePlan)) {
                    basePlan = null;
                }
                String basePlan2 = payWallData.getSubPaywall().getBasePlan();
                if (C8337OooOOo0.o00Oo0(basePlan2, payWallData.getMainPaywall().getPaywallPlanDetails().getPaywallOffer().getBasePlan(), true) || !invokeSuspend$lambda$10$isLifetime(basePlan2)) {
                    basePlan2 = null;
                }
                String basePlan3 = payWallData.getOnboardingPaywall().getBasePlan();
                if (!C8337OooOOo0.o00Oo0(basePlan3, payWallData.getMainPaywall().getPaywallPlanDetails().getPaywallOffer().getBasePlan(), true) && !C8337OooOOo0.o00Oo0(basePlan3, payWallData.getSubPaywall().getBasePlan(), true) && invokeSuspend$lambda$10$isLifetime(basePlan3)) {
                    str = basePlan3;
                }
                ArrayList o00o0O2 = C8179OooO0oO.o00o0O(new String[]{basePlan, basePlan2, str});
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = o00o0O2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    String lowerCase2 = ((String) next2).toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
                    if (hashSet2.add(lowerCase2)) {
                        arrayList2.add(next2);
                    }
                }
                C6391HISPj7KHQ7.HISPj7KHQ7(baseApplication, arrayList, arrayList2, new HISPj7KHQ7(baseApplication));
            }
            this.$callback.invoke();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BaseApplication$initializePaywallFromRc$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
