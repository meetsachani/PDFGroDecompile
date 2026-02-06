package com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0ooooO0.C7140HISPj7KHQ7;
import oOOO0O0O.o0ooooo0.C7145Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7157OooO0o0;
import oOOO0O0O.oO0000O.Wja3o2vx62;
import oOOO0O0O.oO0000o.C7189HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends Dialog {
    public static final /* synthetic */ int o0000OO0 = 0;
    @NotNull
    private final Activity activity;
    @Nullable
    private AnimatorSet animatorSet;
    @Nullable
    private C7157OooO0o0 mBinding;
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Unit> onPurchased;
    @NotNull
    private PaywallAllDataModel paywallAllDataModel;
    @Nullable
    private oOOO0O0O.oO0000O.HISPj7KHQ7 paywallManager = new oOOO0O0O.oO0000O.HISPj7KHQ7();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Activity activity2, PaywallAllDataModel paywallAllDataModel2, C7140HISPj7KHQ7 hISPj7KHQ7) {
        super(activity2, R.style.applicationDialog);
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(paywallAllDataModel2, "paywallAllDataModel");
        this.activity = activity2;
        this.paywallAllDataModel = paywallAllDataModel2;
        this.onPurchased = hISPj7KHQ7;
    }

    public static Unit BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(new Bundle(), C3607eyd3OXAZgV.OooOo0o(R.string.sub_paywall_dismiss, hISPj7KHQ7.activity));
        AnimatorSet animatorSet2 = hISPj7KHQ7.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        hISPj7KHQ7.animatorSet = null;
        if (hISPj7KHQ7.isShowing()) {
            hISPj7KHQ7.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, C7157OooO0o0 oooO0o0) {
        Activity activity2 = hISPj7KHQ7.activity;
        RoundCornerConstraintLayout roundCornerConstraintLayout = oooO0o0.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(roundCornerConstraintLayout, "conSlideEffect");
        ConstraintLayout constraintLayout = oooO0o0.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(constraintLayout, "conPaywall");
        hISPj7KHQ7.animatorSet = Wja3o2vx62.OooO00o(activity2, roundCornerConstraintLayout, constraintLayout);
    }

    public static Unit HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, boolean z) {
        C7145Wja3o2vx62 subscriptionCallback;
        BaseApplication baseApplication = null;
        if (z) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62.eyd3OXAZgV(), (C9869SJowARcXwM) null, (CoroutineStart) null, new DialogPaywallPurchase$initializeClickListener$1$2$1$1(hISPj7KHQ7, (C9872eyd3OXAZgV<? super DialogPaywallPurchase$initializeClickListener$1$2$1$1>) null), 3);
        } else {
            Activity activity2 = hISPj7KHQ7.activity;
            Context application = activity2 != null ? activity2.getApplication() : null;
            if (application instanceof BaseApplication) {
                baseApplication = (BaseApplication) application;
            }
            if (!(baseApplication == null || (subscriptionCallback = baseApplication.getSubscriptionCallback()) == null)) {
                subscriptionCallback.onFailed();
            }
        }
        return Unit.INSTANCE;
    }

    public static void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        C7157OooO0o0 oooO0o0 = hISPj7KHQ7.mBinding;
        if (oooO0o0 != null) {
            Activity activity2 = hISPj7KHQ7.activity;
            RoundCornerConstraintLayout roundCornerConstraintLayout = oooO0o0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(roundCornerConstraintLayout, "conSlideEffect");
            ConstraintLayout constraintLayout = oooO0o0.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "conPaywall");
            hISPj7KHQ7.animatorSet = Wja3o2vx62.OooO00o(activity2, roundCornerConstraintLayout, constraintLayout);
        }
    }

    public static Unit eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(hISPj7KHQ7.activity)) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(new Bundle(), C3607eyd3OXAZgV.OooOo0o(R.string.sub_paywall_purchase_click, hISPj7KHQ7.activity));
            oOOO0O0O.oO0000O.HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7.paywallManager;
            if (hISPj7KHQ72 != null) {
                hISPj7KHQ72.BsUTWEAMAI(hISPj7KHQ7.activity, hISPj7KHQ7.paywallAllDataModel.getPaywallDataModel(), new C7189HISPj7KHQ7(hISPj7KHQ7, 2));
            }
        } else {
            Activity activity2 = hISPj7KHQ7.activity;
            C4651Wja3o2vx62.OoooOOo(activity2, C3607eyd3OXAZgV.OooOo0o(R.string.no_internet_connection, activity2));
        }
        return Unit.INSTANCE;
    }

    public final SpannableStringBuilder OyIbF7L6XB(C7157OooO0o0 oooO0o0, String str, int i, boolean z) {
        oooO0o0.cWbN6pumKk.setVisibility(0);
        AppCompatTextView appCompatTextView = oooO0o0.cWbN6pumKk;
        appCompatTextView.setHighlightColor(0);
        appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.paywall_off, this.activity);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + ' ' + OooOo0o);
        if (z) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        r2 = r2.getSubPaywall();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.text.SpannableStringBuilder SJowARcXwM(java.lang.String r2, java.lang.String r3, boolean r4) {
        /*
            r1 = this;
            if (r3 == 0) goto L_0x0010
            int r0 = r3.length()
            if (r0 != 0) goto L_0x0009
            goto L_0x0010
        L_0x0009:
            java.lang.String r4 = " / "
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r2, r4, r3)
            goto L_0x003e
        L_0x0010:
            if (r4 == 0) goto L_0x003e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r2 = 32
            r3.append(r2)
            oOOO0O0O.oO00000.Wja3o2vx62 r2 = oOOO0O0O.o.eyd3OXAZgV.BsUTWEAMAI()
            android.app.Activity r4 = r1.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r2 = r2.OooO0o0(r4)
            if (r2 == 0) goto L_0x0036
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r2 = r2.getSubPaywall()
            if (r2 == 0) goto L_0x0036
            java.lang.String r2 = r2.getLifetimePlanText()
            goto L_0x0037
        L_0x0036:
            r2 = 0
        L_0x0037:
            r3.append(r2)
            java.lang.String r2 = r3.toString()
        L_0x003e:
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            r3.<init>(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.HISPj7KHQ7.SJowARcXwM(java.lang.String, java.lang.String, boolean):android.text.SpannableStringBuilder");
    }

    public final void cWbN6pumKk() {
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        if (isShowing()) {
            dismiss();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:112:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x03a4  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0316  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0332  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0373  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 1
            r2 = 0
            super.onCreate(r22)
            android.view.LayoutInflater r3 = r21.getLayoutInflater()
            r4 = 2131558537(0x7f0d0089, float:1.8742393E38)
            r5 = 0
            android.view.View r3 = r3.inflate(r4, r5, r2)
            r4 = 2131362243(0x7f0a01c3, float:1.8344261E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r9 = r6
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto L_0x0454
            r4 = 2131362250(0x7f0a01ca, float:1.8344275E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto L_0x0454
            r4 = 2131362251(0x7f0a01cb, float:1.8344277E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r10 = r6
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x0454
            r4 = 2131362254(0x7f0a01ce, float:1.8344283E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto L_0x0454
            r4 = 2131362266(0x7f0a01da, float:1.8344308E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r11 = r6
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout r11 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout) r11
            if (r11 == 0) goto L_0x0454
            r4 = 2131362692(0x7f0a0384, float:1.8345172E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r12 = r6
            androidx.appcompat.widget.AppCompatImageView r12 = (androidx.appcompat.widget.AppCompatImageView) r12
            if (r12 == 0) goto L_0x0454
            r4 = 2131362704(0x7f0a0390, float:1.8345196E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r13 = r6
            androidx.appcompat.widget.AppCompatImageView r13 = (androidx.appcompat.widget.AppCompatImageView) r13
            if (r13 == 0) goto L_0x0454
            r4 = 2131362707(0x7f0a0393, float:1.8345202E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r14 = r6
            androidx.appcompat.widget.AppCompatImageView r14 = (androidx.appcompat.widget.AppCompatImageView) r14
            if (r14 == 0) goto L_0x0454
            r4 = 2131362726(0x7f0a03a6, float:1.834524E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            if (r6 == 0) goto L_0x0454
            r4 = 2131363625(0x7f0a0729, float:1.8347064E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r15 = r6
            androidx.appcompat.widget.AppCompatTextView r15 = (androidx.appcompat.widget.AppCompatTextView) r15
            if (r15 == 0) goto L_0x0454
            r4 = 2131363626(0x7f0a072a, float:1.8347066E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r16 = r6
            androidx.appcompat.widget.AppCompatTextView r16 = (androidx.appcompat.widget.AppCompatTextView) r16
            if (r16 == 0) goto L_0x0454
            r4 = 2131363627(0x7f0a072b, float:1.8347068E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r17 = r6
            androidx.appcompat.widget.AppCompatTextView r17 = (androidx.appcompat.widget.AppCompatTextView) r17
            if (r17 == 0) goto L_0x0454
            r4 = 2131363628(0x7f0a072c, float:1.834707E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r18 = r6
            androidx.appcompat.widget.AppCompatTextView r18 = (androidx.appcompat.widget.AppCompatTextView) r18
            if (r18 == 0) goto L_0x0454
            r4 = 2131363629(0x7f0a072d, float:1.8347072E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r19 = r6
            androidx.appcompat.widget.AppCompatTextView r19 = (androidx.appcompat.widget.AppCompatTextView) r19
            if (r19 == 0) goto L_0x0454
            r4 = 2131363641(0x7f0a0739, float:1.8347097E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r3)
            r20 = r6
            androidx.appcompat.widget.AppCompatTextView r20 = (androidx.appcompat.widget.AppCompatTextView) r20
            if (r20 == 0) goto L_0x0454
            oOOO0O0O.o0oooooo.OooO0o0 r4 = new oOOO0O0O.o0oooooo.OooO0o0
            r8 = r3
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r7 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0.mBinding = r4
            androidx.constraintlayout.widget.ConstraintLayout r3 = r4.HISPj7KHQ7()
            if (r3 == 0) goto L_0x00dd
            r0.setContentView(r3)
        L_0x00dd:
            android.view.Window r3 = r21.getWindow()
            r4 = 16
            if (r3 == 0) goto L_0x0137
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x00f1
            r6 = 2131101308(0x7f06067c, float:1.7815022E38)
            r3.setBackgroundDrawableResource(r6)
        L_0x00f1:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x00fc
            r6 = 17
            r3.setGravity(r6)
        L_0x00fc:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x0107
            r6 = -1
            r7 = -2
            r3.setLayout(r6, r7)
        L_0x0107:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x0113
            r6 = 131080(0x20008, float:1.83682E-40)
            r3.clearFlags(r6)
        L_0x0113:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x011d
            r6 = 5
            r3.setSoftInputMode(r6)
        L_0x011d:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x0128
            r6 = 32
            r3.setSoftInputMode(r6)
        L_0x0128:
            android.view.Window r3 = r21.getWindow()
            if (r3 == 0) goto L_0x0131
            r3.setSoftInputMode(r4)
        L_0x0131:
            r0.setCanceledOnTouchOutside(r2)
            r0.setCancelable(r2)
        L_0x0137:
            oOOO0O0O.o0oooooo.OooO0o0 r3 = r0.mBinding
            java.lang.String r6 = "ivClose"
            if (r3 == 0) goto L_0x0433
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r7 = r0.paywallAllDataModel
            androidx.appcompat.widget.AppCompatImageView r8 = r3.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r6)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r8)
            int r8 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r8 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r8 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r8)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.DialogPaywallPurchase$initializeView$1$1$1 r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.DialogPaywallPurchase$initializeView$1$1$1
            r9.<init>(r7, r3, r5)
            r10 = 3
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r8, r5, r5, r9, r10)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r8 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r8 = r8.getSubPaywall()
            java.lang.String r8 = r8.getMainBg()
            java.lang.String r9 = "ivMainBackground"
            androidx.appcompat.widget.AppCompatImageView r10 = r3.BsUTWEAMAI
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            java.lang.String r9 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r9)
            android.content.Context r9 = r10.getContext()
            oOOO0O0O.o0O000oo.OooO0o0 r9 = com.bumptech.glide.HISPj7KHQ7.OooO0OO(r9)
            java.lang.Class<android.graphics.drawable.Drawable> r11 = android.graphics.drawable.Drawable.class
            oOOO0O0O.o0O000oo.OooO0OO r9 = r9.Wja3o2vx62(r11)
            oOOO0O0O.o0O000oo.OooO0OO r8 = r9.OooooO0(r8)
            r9 = 2131232014(0x7f08050e, float:1.8080125E38)
            oOOO0O0O.o0O0O0oO.HISPj7KHQ7 r8 = r8.OooOooO(r9)
            oOOO0O0O.o0O000oo.OooO0OO r8 = (oOOO0O0O.o0O000oo.C3599OooO0OO) r8
            r8.OoooOoo(r10)
            android.app.Activity r8 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getMainBgColor()
            r10 = 2131100900(0x7f0604e4, float:1.7814195E38)
            int r8 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r8, r10, r9)
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r8)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r3.HISPj7KHQ7
            r9.setBackgroundTintList(r8)
            androidx.appcompat.widget.AppCompatTextView r8 = r3.OooO0O0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getTitleTextVisibility()
            android.app.Activity r10 = r0.activity
            r11 = 2131951674(0x7f13003a, float:1.953977E38)
            java.lang.String r10 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r11, r10)
            boolean r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r9, r10, r1)
            com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(r8, r9)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getTitleText()
            r8.setText(r9)
            android.app.Activity r9 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getTitleTextColor()
            r12 = 2131100907(0x7f0604eb, float:1.7814209E38)
            int r9 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r9, r12, r10)
            r8.setTextColor(r9)
            androidx.appcompat.widget.AppCompatTextView r8 = r3.SJowARcXwM
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getSubTextVisibility()
            android.app.Activity r10 = r0.activity
            java.lang.String r10 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r11, r10)
            boolean r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r9, r10, r1)
            com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(r8, r9)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getSubText()
            r8.setText(r9)
            android.app.Activity r9 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getSubTextColor()
            r11 = 2131100906(0x7f0604ea, float:1.7814207E38)
            int r9 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r9, r11, r10)
            r8.setTextColor(r9)
            android.app.Activity r8 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getOfferTextColor()
            r10 = 2131100902(0x7f0604e6, float:1.7814199E38)
            int r8 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r8, r10, r9)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getOfferPercentageText()
            android.text.SpannableStringBuilder r9 = r0.OyIbF7L6XB(r3, r9, r8, r1)
            androidx.appcompat.widget.AppCompatTextView r10 = r3.cWbN6pumKk
            r10.setText(r9)
            androidx.appcompat.widget.AppCompatTextView r9 = r3.OooO00o
            int r10 = r9.getPaintFlags()
            r4 = r4 | r10
            r9.setPaintFlags(r4)
            boolean r4 = oOOO0O0O.oO0000O.Wja3o2vx62.cWbN6pumKk(r7)
            if (r4 == 0) goto L_0x0298
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = r0.paywallAllDataModel
            com.grow.common.utilities.subscription_module.data.PaywallModel r4 = r4.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel r4 = r4.getOneTimePurchaseOfferDetails()
            if (r4 == 0) goto L_0x0296
            java.lang.String r4 = r4.getFormattedPrice()
            if (r4 == 0) goto L_0x0296
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getOfferPercentageText()
            java.lang.String r4 = oOOO0O0O.oO0000O.Wja3o2vx62.HISPj7KHQ7(r4, r10)
            goto L_0x02ba
        L_0x0296:
            r4 = r5
            goto L_0x02ba
        L_0x0298:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = r0.paywallAllDataModel
            com.grow.common.utilities.subscription_module.data.PaywallModel r4 = r4.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r4 = r4.getSubscriptionOfferDetailsModel()
            if (r4 == 0) goto L_0x0296
            java.lang.String r4 = r4.getFormattedPrice()
            if (r4 == 0) goto L_0x0296
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getOfferPercentageText()
            java.lang.String r4 = oOOO0O0O.oO0000O.Wja3o2vx62.HISPj7KHQ7(r4, r10)
        L_0x02ba:
            r9.setText(r4)
            android.app.Activity r4 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getOffTextColor()
            r11 = 2131100901(0x7f0604e5, float:1.7814197E38)
            int r4 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r4, r11, r10)
            r9.setTextColor(r4)
            java.lang.String r4 = "ivPaywallArrow"
            androidx.appcompat.widget.AppCompatImageView r9 = r3.R7N8DF4OVS
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r4)
            android.app.Activity r4 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r10 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r10 = r10.getSubPaywall()
            java.lang.String r10 = r10.getPriceTextColor()
            r11 = 2131100905(0x7f0604e9, float:1.7814205E38)
            int r4 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r4, r11, r10)
            r9.setColorFilter(r4)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = r0.paywallAllDataModel
            java.lang.String r9 = "toLowerCase(...)"
            if (r4 == 0) goto L_0x032f
            com.grow.common.utilities.subscription_module.data.PaywallModel r10 = r4.getPaywallDataModel()
            if (r10 == 0) goto L_0x032f
            com.grow.common.utilities.subscription_module.data.BillingDataModel r10 = r10.getBillingDataModel()
            if (r10 == 0) goto L_0x032f
            java.lang.String r10 = r10.getBillingPeriod()
            if (r10 == 0) goto L_0x032f
            java.lang.CharSequence r10 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r10)
            java.lang.String r10 = r10.toString()
            if (r10 == 0) goto L_0x032f
            java.lang.String r12 = " "
            java.lang.String r13 = "_"
            java.lang.String r10 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r10, r12, r13, r2)
            java.util.Locale r12 = java.util.Locale.getDefault()
            java.lang.String r13 = "getDefault(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r12, r13)
            java.lang.String r10 = r10.toLowerCase(r12)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            goto L_0x0330
        L_0x032f:
            r10 = r5
        L_0x0330:
            if (r10 == 0) goto L_0x0360
            java.util.Locale r12 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toLowerCase(r12)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r9)
            java.lang.String r9 = "one_time"
            boolean r9 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r10, r9, r1)
            if (r9 != r1) goto L_0x0360
            com.grow.common.utilities.subscription_module.data.PaywallModel r9 = r4.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel r9 = r9.getOneTimePurchaseOfferDetails()
            if (r9 == 0) goto L_0x0352
            java.lang.String r9 = r9.getFormattedPrice()
            goto L_0x0353
        L_0x0352:
            r9 = r5
        L_0x0353:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            boolean r4 = oOOO0O0O.oO0000O.Wja3o2vx62.cWbN6pumKk(r4)
            android.text.SpannableStringBuilder r4 = r0.SJowARcXwM(r9, r5, r4)
            goto L_0x03a9
        L_0x0360:
            if (r4 == 0) goto L_0x0373
            com.grow.common.utilities.subscription_module.data.PaywallModel r9 = r4.getPaywallDataModel()
            if (r9 == 0) goto L_0x0373
            com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r9 = r9.getSubscriptionOfferDetailsModel()
            if (r9 == 0) goto L_0x0373
            java.lang.String r9 = r9.getFormattedPrice()
            goto L_0x0374
        L_0x0373:
            r9 = r5
        L_0x0374:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            android.app.Activity r10 = r0.activity
            if (r4 == 0) goto L_0x0396
            com.grow.common.utilities.subscription_module.data.PaywallModel r12 = r4.getPaywallDataModel()
            if (r12 == 0) goto L_0x0396
            com.grow.common.utilities.subscription_module.data.BillingDataModel r12 = r12.getBillingDataModel()
            if (r12 == 0) goto L_0x0396
            java.lang.String r12 = r12.getBillingPeriod()
            if (r12 == 0) goto L_0x0396
            java.lang.CharSequence r5 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r12)
            java.lang.String r5 = r5.toString()
        L_0x0396:
            java.lang.String r5 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r10, r5)
            if (r4 == 0) goto L_0x03a4
            boolean r4 = oOOO0O0O.oO0000O.Wja3o2vx62.cWbN6pumKk(r4)
            if (r4 != r1) goto L_0x03a4
            r4 = r1
            goto L_0x03a5
        L_0x03a4:
            r4 = r2
        L_0x03a5:
            android.text.SpannableStringBuilder r4 = r0.SJowARcXwM(r9, r5, r4)
        L_0x03a9:
            androidx.appcompat.widget.AppCompatTextView r5 = r3.OyIbF7L6XB
            r5.setText(r4)
            android.app.Activity r4 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getPriceTextColor()
            int r4 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r4, r11, r9)
            r5.setTextColor(r4)
            android.app.Activity r4 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r5 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r5 = r5.getSubPaywall()
            java.lang.String r5 = r5.getPaywallButtonColor()
            r9 = 2131100903(0x7f0604e7, float:1.78142E38)
            int r4 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r4, r9, r5)
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            androidx.appcompat.widget.AppCompatTextView r5 = r3.OooO0OO
            r5.setBackgroundTintList(r4)
            oOOO0O0O.o0oo0OoO.OooO0o0 r4 = new oOOO0O0O.o0oo0OoO.OooO0o0
            r9 = 28
            r4.<init>(r9, r0, r3)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout r9 = r3.eyd3OXAZgV
            r9.post(r4)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r4 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r4 = r4.getSubPaywall()
            java.lang.String r4 = r4.getPaywallButtonTxt()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r9 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r9 = r9.getSubPaywall()
            java.lang.String r9 = r9.getOfferPercentageText()
            android.text.SpannableStringBuilder r3 = r0.OyIbF7L6XB(r3, r9, r8, r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r8 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r8)
            java.lang.String r8 = "$"
            java.lang.String r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r4, r8, r3, r2)
            r5.setText(r3)
            android.app.Activity r3 = r0.activity
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r4 = r7.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$SubPaywall r4 = r4.getSubPaywall()
            java.lang.String r4 = r4.getPaywallButtonTxtColor()
            r7 = 2131100904(0x7f0604e8, float:1.7814203E38)
            int r3 = oOOO0O0O.oO0Ooooo.C8064SJowARcXwM.HISPj7KHQ7(r3, r7, r4)
            r5.setTextColor(r3)
        L_0x0433:
            oOOO0O0O.o0oooooo.OooO0o0 r3 = r0.mBinding
            if (r3 == 0) goto L_0x0453
            androidx.appcompat.widget.AppCompatImageView r4 = r3.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)
            oOOO0O0O.oO0000o.HISPj7KHQ7 r5 = new oOOO0O0O.oO0000o.HISPj7KHQ7
            r5.<init>(r0, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r4, r5)
            java.lang.String r2 = "tvPaywallPurchase"
            androidx.appcompat.widget.AppCompatTextView r3 = r3.OooO0OO
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            oOOO0O0O.oO0000o.HISPj7KHQ7 r2 = new oOOO0O0O.oO0000o.HISPj7KHQ7
            r2.<init>(r0, r1)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r2)
        L_0x0453:
            return
        L_0x0454:
            android.content.res.Resources r1 = r3.getResources()
            java.lang.String r1 = r1.getResourceName(r4)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Missing required view with ID: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.HISPj7KHQ7.onCreate(android.os.Bundle):void");
    }

    public final void onDetachedFromWindow() {
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        super.onDetachedFromWindow();
    }

    public final void show() {
        RoundCornerConstraintLayout roundCornerConstraintLayout;
        super.show();
        C7157OooO0o0 oooO0o0 = this.mBinding;
        if (oooO0o0 != null && (roundCornerConstraintLayout = oooO0o0.eyd3OXAZgV) != null) {
            roundCornerConstraintLayout.post(new C6600OooOo00((Object) this, 13));
        }
    }
}
