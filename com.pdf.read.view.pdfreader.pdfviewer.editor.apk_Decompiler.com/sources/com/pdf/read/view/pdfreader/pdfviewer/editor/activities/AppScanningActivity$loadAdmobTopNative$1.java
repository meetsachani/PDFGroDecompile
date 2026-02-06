package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO000Ooo.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity$loadAdmobTopNative$1", f = "AppScanningActivity.kt", l = {}, m = "invokeSuspend")
final class AppScanningActivity$loadAdmobTopNative$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $isAdFrom;
    int label;
    final /* synthetic */ AppScanningActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppScanningActivity$loadAdmobTopNative$1(Activity activity, AppScanningActivity appScanningActivity, String str, C9872eyd3OXAZgV<? super AppScanningActivity$loadAdmobTopNative$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$activity = activity;
        this.this$0 = appScanningActivity;
        this.$isAdFrom = str;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$0(AppScanningActivity appScanningActivity) {
        CardView cardView;
        Wja3o2vx62 OooO0oo = appScanningActivity.mBinding;
        if (!(OooO0oo == null || (cardView = OooO0oo.eyd3OXAZgV) == null)) {
            cardView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3(AppScanningActivity appScanningActivity) {
        CardView cardView;
        CardView cardView2;
        CardView cardView3;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Wja3o2vx62 OooO0oo = appScanningActivity.mBinding;
        if (!(OooO0oo == null || (cardView = OooO0oo.eyd3OXAZgV) == null || cardView.getVisibility() == 0)) {
            Wja3o2vx62 OooO0oo2 = appScanningActivity.mBinding;
            if (!(OooO0oo2 == null || (frameLayout2 = OooO0oo2.DxDJysLV5r) == null)) {
                frameLayout2.removeAllViews();
            }
            Wja3o2vx62 OooO0oo3 = appScanningActivity.mBinding;
            if (!(OooO0oo3 == null || (frameLayout = OooO0oo3.DxDJysLV5r) == null)) {
                frameLayout.setVisibility(8);
            }
            Wja3o2vx62 OooO0oo4 = appScanningActivity.mBinding;
            if (!(OooO0oo4 == null || (cardView3 = OooO0oo4.eyd3OXAZgV) == null)) {
                cardView3.setVisibility(0);
            }
            Wja3o2vx62 OooO0oo5 = appScanningActivity.mBinding;
            if (!(OooO0oo5 == null || (cardView2 = OooO0oo5.eyd3OXAZgV) == null)) {
                HISPj7KHQ7.eyd3OXAZgV(cardView2, new eyd3OXAZgV(appScanningActivity, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3$lambda$2(AppScanningActivity appScanningActivity, View view) {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(appScanningActivity, 1);
        Intent intent = new Intent(appScanningActivity, SplashActivity.class);
        eyd3oxazgv.invoke(intent);
        appScanningActivity.startActivity(intent, (Bundle) null);
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$3$lambda$2$lambda$1(AppScanningActivity appScanningActivity, Intent intent) {
        RedirectionUtilsKt.HISPj7KHQ7(intent, appScanningActivity, (String) null, "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_home, appScanningActivity), 18);
        return Unit.INSTANCE;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AppScanningActivity$loadAdmobTopNative$1(this.$activity, this.this$0, this.$isAdFrom, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x003d, code lost:
        r3 = r3.getAppScanScreen();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = 1
            r2 = 0
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r0.label
            if (r3 != 0) goto L_0x0086
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r3 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            android.app.Activity r5 = r0.$activity
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity r4 = r0.this$0
            java.lang.String r15 = r0.$isAdFrom
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7
            android.content.res.Resources r7 = r4.getResources()
            r8 = 2131953132(0x7f1305ec, float:1.9542726E38)
            java.lang.String r7 = r7.getString(r8)
            java.lang.String r8 = "getString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            android.content.res.Resources r9 = r4.getResources()
            r10 = 2131951633(0x7f130011, float:1.9539686E38)
            java.lang.String r11 = r9.getString(r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r8)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r3 = r3.getControl()
            if (r3 == 0) goto L_0x004b
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppScanScreen r3 = r3.getAppScanScreen()
            if (r3 == 0) goto L_0x004b
            boolean r3 = r3.getNativeBannerEnabled()
            if (r3 != r1) goto L_0x004b
            r8 = r1
            goto L_0x004c
        L_0x004b:
            r8 = r2
        L_0x004c:
            java.lang.String r3 = "medium_native"
            java.lang.String r9 = "iu_screen"
            r10 = 4
            android.view.ViewGroup r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt.Wja3o2vx62(r4, r3, r9, r10)
            oOOO0O0O.oO000Ooo.Wja3o2vx62 r9 = r4.mBinding
            if (r9 == 0) goto L_0x005f
            android.widget.FrameLayout r9 = r9.BsUTWEAMAI
        L_0x005d:
            r12 = r9
            goto L_0x0061
        L_0x005f:
            r9 = 0
            goto L_0x005d
        L_0x0061:
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.Wja3o2vx62 r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.activities.Wja3o2vx62
            r19 = r9
            r9.<init>(r4, r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.Wja3o2vx62 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.activities.Wja3o2vx62
            r20 = r2
            r2.<init>(r4, r1)
            r17 = 1
            r18 = 0
            r9 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            java.lang.String r16 = ""
            r21 = 789696(0xc0cc0, float:1.1066E-39)
            r4 = r6
            r6 = r7
            r7 = r11
            r11 = r3
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0o0(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0086:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity$loadAdmobTopNative$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AppScanningActivity$loadAdmobTopNative$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
