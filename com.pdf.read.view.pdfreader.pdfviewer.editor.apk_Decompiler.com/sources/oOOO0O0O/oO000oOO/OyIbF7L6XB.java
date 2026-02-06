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

public final class OyIbF7L6XB implements C2695HISPj7KHQ7 {
    public final AppCompatImageView BsUTWEAMAI;
    public final FrameLayout DxDJysLV5r;
    public final AppCompatTextView HISPj7KHQ7;
    public final AppCompatTextView R7N8DF4OVS;
    public final ConstraintLayout Wja3o2vx62;
    public final AppCompatTextView cWbN6pumKk;
    public final AppCompatTextView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public OyIbF7L6XB(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView2, FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = appCompatTextView;
        this.Wja3o2vx62 = constraintLayout2;
        this.eyd3OXAZgV = appCompatTextView2;
        this.DxDJysLV5r = frameLayout;
        this.BsUTWEAMAI = appCompatImageView;
        this.R7N8DF4OVS = appCompatTextView3;
        this.cWbN6pumKk = appCompatTextView4;
    }

    public static OyIbF7L6XB eyd3OXAZgV(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_on_boarding_acitvity, (ViewGroup) null, false);
        int i = R.id.btnSkip;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnSkip, inflate);
        if (appCompatTextView != null) {
            i = R.id.clViewContainer;
            ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clViewContainer, inflate);
            if (constraintLayout != null) {
                i = R.id.descriptionText;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.descriptionText, inflate);
                if (appCompatTextView2 != null) {
                    i = R.id.fl_native;
                    FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.fl_native, inflate);
                    if (frameLayout != null) {
                        i = R.id.imageView;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imageView, inflate);
                        if (appCompatImageView != null) {
                            i = R.id.nextButton;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.nextButton, inflate);
                            if (appCompatTextView3 != null) {
                                i = R.id.titleText;
                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.titleText, inflate);
                                if (appCompatTextView4 != null) {
                                    return new OyIbF7L6XB((ConstraintLayout) inflate, appCompatTextView, constraintLayout, appCompatTextView2, frameLayout, appCompatImageView, appCompatTextView3, appCompatTextView4);
                                }
                            }
                        }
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
