package oOOO0O0O.oO000Ooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

public final class OooO0O0 implements C2695HISPj7KHQ7 {
    public final AppCompatTextView DxDJysLV5r;
    public final ConstraintLayout HISPj7KHQ7;
    public final FrameLayout Wja3o2vx62;
    public final AppCompatImageView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public OooO0O0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = constraintLayout2;
        this.Wja3o2vx62 = frameLayout;
        this.eyd3OXAZgV = appCompatImageView;
        this.DxDJysLV5r = appCompatTextView;
    }

    public static OooO0O0 eyd3OXAZgV(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_on_boarding_full_screen_ad, (ViewGroup) null, false);
        int i = R.id.conSkipLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conSkipLayout, inflate);
        if (constraintLayout != null) {
            i = R.id.flAdView;
            FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flAdView, inflate);
            if (frameLayout != null) {
                i = R.id.ivClose;
                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivClose, inflate);
                if (appCompatImageView != null) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                    i = R.id.tvTimer;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTimer, inflate);
                    if (appCompatTextView != null) {
                        return new OooO0O0(constraintLayout2, constraintLayout, frameLayout, appCompatImageView, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final ConstraintLayout HISPj7KHQ7() {
        return this.rootView;
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
