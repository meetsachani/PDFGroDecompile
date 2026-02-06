package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7060OooOo0O;
import oOOO0O0O.oO000Ooo.OyIbF7L6XB;
import oOOO0O0O.oO0Ooooo.C8067eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class OnBoardingTwoActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    private boolean isRedirectingToNextScreen;
    @Nullable
    private OyIbF7L6XB mBinding;

    public final void OooO0o0(int i) {
        if (!this.isRedirectingToNextScreen) {
            this.isRedirectingToNextScreen = true;
            PreferenceHolder.INSTANCE.setOnboardingProcessDone(this, true);
            HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(i, this));
            SplashAdController.INSTANCE.showSplashInterstitialAd(this, true, getResources().getString(R.string.screen_ob_two), new Oooo000(this, 11));
        }
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HISPj7KHQ7.OooO0Oo(R.string.screen_ob_two, this);
        OyIbF7L6XB eyd3OXAZgV = OyIbF7L6XB.eyd3OXAZgV(getLayoutInflater());
        this.mBinding = eyd3OXAZgV;
        setContentView((View) eyd3OXAZgV.HISPj7KHQ7());
        StatusbarColorUpdate(getColor(R.color.common_background_color));
        OyIbF7L6XB oyIbF7L6XB = this.mBinding;
        if (oyIbF7L6XB != null) {
            C8067eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB.BsUTWEAMAI, R.drawable.ic_onboarding_convert_img_to_pdf);
            oyIbF7L6XB.cWbN6pumKk.setText(getResources().getString(R.string.on_boarding_second_description));
            oyIbF7L6XB.eyd3OXAZgV.setText(getResources().getString(R.string.on_boarding_sub_second_description_new));
        }
        OyIbF7L6XB oyIbF7L6XB2 = this.mBinding;
        if (oyIbF7L6XB2 != null) {
            C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7060OooOo0O(this, 1), 3);
            ConstraintLayout constraintLayout = oyIbF7L6XB2.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "clViewContainer");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C7060OooOo0O(this, 2));
            AppCompatTextView appCompatTextView = oyIbF7L6XB2.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatTextView, "btnSkip");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C7060OooOo0O(this, 3));
            AppCompatTextView appCompatTextView2 = oyIbF7L6XB2.R7N8DF4OVS;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "nextButton");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C7060OooOo0O(this, 4));
        }
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_ob_two, this);
        String onBoarding = HISPj7KHQ7.getType().getOnBoarding();
        boolean nativeBanner02Enabled = HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner02Enabled();
        ViewGroup HISPj7KHQ72 = AdsLocalExtKt.HISPj7KHQ7(this, HISPj7KHQ7.getType().getOnBoarding(), EventKeys.ob2, new C7060OooOo0O(this, 0));
        OyIbF7L6XB oyIbF7L6XB3 = this.mBinding;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(this, OooOo0o, onBoarding, nativeBanner02Enabled, HISPj7KHQ72, oyIbF7L6XB3 != null ? oyIbF7L6XB3.DxDJysLV5r : null, false, EventKeys.ob2, EventKeys.ob2, new C7053OooOOOO(12), new C7053OooOOOO(13), (C7053OooOOOO) null, (Oooo000) null, 819408);
    }

    public final void onDestroy() {
        super.onDestroy();
        this.mBinding = null;
    }

    public final void onResume() {
        OyIbF7L6XB oyIbF7L6XB;
        FrameLayout frameLayout;
        OyIbF7L6XB oyIbF7L6XB2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (oyIbF7L6XB = this.mBinding) != null && (frameLayout = oyIbF7L6XB.DxDJysLV5r) != null && frameLayout.getVisibility() == 0 && (oyIbF7L6XB2 = this.mBinding) != null && (frameLayout2 = oyIbF7L6XB2.DxDJysLV5r) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
