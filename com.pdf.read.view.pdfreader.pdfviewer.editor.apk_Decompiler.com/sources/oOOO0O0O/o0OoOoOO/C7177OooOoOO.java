package oOOO0O0O.o0oooooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooooo.OooOoOO  reason: case insensitive filesystem */
public final class C7177OooOoOO implements C2695HISPj7KHQ7 {
    public final LottieAnimationView HISPj7KHQ7;
    @NonNull
    private final ConstraintLayout rootView;

    public C7177OooOoOO(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = lottieAnimationView;
    }

    public static C7177OooOoOO HISPj7KHQ7(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.interstitial_ad_loading, (ViewGroup) null, false);
        int i = R.id.dialogTitle;
        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.dialogTitle, inflate)) != null) {
            i = R.id.lottie_animation;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.lottie_animation, inflate);
            if (lottieAnimationView != null) {
                return new C7177OooOoOO((ConstraintLayout) inflate, lottieAnimationView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
