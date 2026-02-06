package oOOO0O0O.oO000o0;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7043OooO0Oo;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO000Ooo.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI extends Dialog {
    @NotNull
    private final Activity context;
    @NotNull
    private final Function1<FrameLayout, Unit> loadAds;
    @Nullable
    private OooOO0O mBinding;
    @NotNull
    private final Function0<Unit> wantsToExit;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(Activity activity, HISPj7KHQ7 hISPj7KHQ7, C7043OooO0Oo oooO0Oo) {
        super(activity, R.style.applicationDialog);
        C8255OooO0o0.OooOOO0(activity, "context");
        this.context = activity;
        this.loadAds = hISPj7KHQ7;
        this.wantsToExit = oooO0Oo;
    }

    public static Unit HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        bsUTWEAMAI.wantsToExit.invoke();
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        OooOO0O oooOO0O;
        FrameLayout frameLayout;
        OooOO0O oooOO0O2;
        FrameLayout frameLayout2;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            C3038OoooO.OooOO0o(window, 0);
        }
        if (window != null) {
            window.setGravity(80);
        }
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        FrameLayout frameLayout3 = null;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_exit_rating_new, (ViewGroup) null, false);
        int i = R.id.flAdView;
        FrameLayout frameLayout4 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flAdView, inflate);
        if (frameLayout4 != null) {
            i = R.id.text_title;
            AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.text_title, inflate);
            if (appCompatTextView != null) {
                OooOO0O oooOO0O3 = new OooOO0O((ConstraintLayout) inflate, frameLayout4, appCompatTextView);
                this.mBinding = oooOO0O3;
                setContentView(oooOO0O3.HISPj7KHQ7());
                OooOO0O oooOO0O4 = this.mBinding;
                if (oooOO0O4 != null) {
                    AppCompatTextView appCompatTextView2 = oooOO0O4.Wja3o2vx62;
                    C8255OooO0o0.OooOO0o(appCompatTextView2, "textTitle");
                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new eyd3OXAZgV(this, 25));
                }
                AdsControlModel HISPj7KHQ7 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7();
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
                Activity activity = this.context;
                String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.activity_home, activity);
                String homeExitAdType = HISPj7KHQ7.getType().getHomeExitAdType();
                boolean exitNativeAdEnabled = HISPj7KHQ7.getControl().getHomeScreen().getExitNativeAdEnabled();
                ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this.context, HISPj7KHQ7.getType().getHomeExitAdType(), (String) null, 6);
                OooOO0O oooOO0O5 = this.mBinding;
                if (oooOO0O5 != null) {
                    frameLayout3 = oooOO0O5.HISPj7KHQ7;
                }
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0o0(eyd3oxazgv, activity, OooOo0o, homeExitAdType, exitNativeAdEnabled, false, true, Wja3o2vx62, frameLayout3, false, false, EventKeys.homeExit, EventKeys.homeExit, true, false, new C7139DxDJysLV5r(13), new C7139DxDJysLV5r(14), 789712);
                if (PreferenceHolder.INSTANCE.isSubscribed(this.context) && (oooOO0O = this.mBinding) != null && (frameLayout = oooOO0O.HISPj7KHQ7) != null && frameLayout.getVisibility() == 0 && (oooOO0O2 = this.mBinding) != null && (frameLayout2 = oooOO0O2.HISPj7KHQ7) != null) {
                    com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
