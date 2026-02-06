package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7058OooOo0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.OyIbF7L6XB;
import oOOO0O0O.oO0Ooooo.C8067eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class OnBoardingThreeActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private OyIbF7L6XB mBinding;
    @Nullable
    private cWbN6pumKk permissionManager;

    public final void OooO0o0(int i) {
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(i, this));
        PreferenceHolder.INSTANCE.setOnboardingProcessDone(this, true);
        if (this.permissionManager == null || cWbN6pumKk.OooO00o(this, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS) || !DeviceExtKt.BsUTWEAMAI()) {
            Intent intent = new Intent(this, HomeActivity.class);
            Unit unit = Unit.INSTANCE;
            startActivity(intent, (Bundle) null);
            finish();
            return;
        }
        Intent intent2 = new Intent(this, PermissionActivity.class);
        intent2.addFlags(268468224);
        Unit unit2 = Unit.INSTANCE;
        startActivity(intent2, (Bundle) null);
        finish();
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HISPj7KHQ7.OooO0Oo(R.string.screen_ob_three, this);
        OyIbF7L6XB eyd3OXAZgV = OyIbF7L6XB.eyd3OXAZgV(getLayoutInflater());
        this.mBinding = eyd3OXAZgV;
        setContentView((View) eyd3OXAZgV.HISPj7KHQ7());
        StatusbarColorUpdate(getColor(R.color.common_background_color));
        ? obj = new Object();
        this.permissionManager = obj;
        obj.cWbN6pumKk(this);
        OyIbF7L6XB oyIbF7L6XB = this.mBinding;
        if (oyIbF7L6XB != null) {
            C8067eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB.BsUTWEAMAI, R.drawable.ic_onboarding_compress_pdf);
            oyIbF7L6XB.cWbN6pumKk.setText(getResources().getString(R.string.on_boarding_third_tittle));
            oyIbF7L6XB.eyd3OXAZgV.setText(getResources().getString(R.string.on_boarding_sub_third_description));
        }
        OyIbF7L6XB oyIbF7L6XB2 = this.mBinding;
        if (oyIbF7L6XB2 != null) {
            C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7058OooOo0(this, 0), 3);
            ConstraintLayout constraintLayout = oyIbF7L6XB2.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "clViewContainer");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C7058OooOo0(this, 1));
            AppCompatTextView appCompatTextView = oyIbF7L6XB2.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatTextView, "btnSkip");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C7058OooOo0(this, 2));
            AppCompatTextView appCompatTextView2 = oyIbF7L6XB2.R7N8DF4OVS;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "nextButton");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C7058OooOo0(this, 3));
        }
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_ob_three, this);
        String onBoarding = HISPj7KHQ7.getType().getOnBoarding();
        boolean nativeBanner03Enabled = HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner03Enabled();
        ViewGroup HISPj7KHQ72 = AdsLocalExtKt.HISPj7KHQ7(this, HISPj7KHQ7.getType().getOnBoarding(), EventKeys.ob3, new C7058OooOo0(this, 4));
        OyIbF7L6XB oyIbF7L6XB3 = this.mBinding;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(this, OooOo0o, onBoarding, nativeBanner03Enabled, HISPj7KHQ72, oyIbF7L6XB3 != null ? oyIbF7L6XB3.DxDJysLV5r : null, false, EventKeys.ob3, EventKeys.ob3, new C7053OooOOOO(10), new C7053OooOOOO(11), (C7053OooOOOO) null, (Oooo000) null, 819408);
        String string = getResources().getString(R.string.screen_ob_three);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        AdsControlModel HISPj7KHQ73 = eyd3OXAZgV.HISPj7KHQ7();
        String str = string;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.home, HISPj7KHQ73.getType().getHomeScreen(), false, HISPj7KHQ73.getControl().getHomeScreen().getNativeBannerEnabled(), PsExtractor.AUDIO_STREAM);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(this, str, EventKeys.homeList, "small_native", true, HISPj7KHQ73.getControl().getHomeScreen().getShowNativeAdInList(), PsExtractor.AUDIO_STREAM);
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
