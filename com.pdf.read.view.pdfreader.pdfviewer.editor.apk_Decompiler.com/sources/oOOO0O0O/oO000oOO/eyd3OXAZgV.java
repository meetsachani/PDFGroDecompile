package oOOO0O0O.oO000Ooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7164OooOOO0;

public final class eyd3OXAZgV implements C2695HISPj7KHQ7 {
    public final RecyclerView BsUTWEAMAI;
    public final ProgressBar DxDJysLV5r;
    public final FrameLayout HISPj7KHQ7;
    public final C7164OooOOO0 R7N8DF4OVS;
    public final C7225OooOo0O Wja3o2vx62;
    public final View cWbN6pumKk;
    public final LottieAnimationView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public eyd3OXAZgV(ConstraintLayout constraintLayout, FrameLayout frameLayout, C7225OooOo0O oooOo0O, LottieAnimationView lottieAnimationView, ProgressBar progressBar, RecyclerView recyclerView, C7164OooOOO0 oooOOO0, View view) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = frameLayout;
        this.Wja3o2vx62 = oooOo0O;
        this.eyd3OXAZgV = lottieAnimationView;
        this.DxDJysLV5r = progressBar;
        this.BsUTWEAMAI = recyclerView;
        this.R7N8DF4OVS = oooOOO0;
        this.cWbN6pumKk = view;
    }

    public static eyd3OXAZgV eyd3OXAZgV(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_choose_file, (ViewGroup) null, false);
        int i = R.id.flNative;
        FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
        if (frameLayout != null) {
            i = R.id.includeLayoutNoFile;
            View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.includeLayoutNoFile, inflate);
            if (OooOO0o != null) {
                C7225OooOo0O HISPj7KHQ72 = C7225OooOo0O.HISPj7KHQ7(OooOO0o);
                i = R.id.loadingViewFile;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.loadingViewFile, inflate);
                if (lottieAnimationView != null) {
                    i = R.id.progress_bar;
                    ProgressBar progressBar = (ProgressBar) HISPj7KHQ7.OooOO0o(R.id.progress_bar, inflate);
                    if (progressBar != null) {
                        i = R.id.recycler;
                        RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.recycler, inflate);
                        if (recyclerView != null) {
                            i = R.id.toolbar_container;
                            View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate);
                            if (OooOO0o2 != null) {
                                C7164OooOOO0 HISPj7KHQ73 = C7164OooOOO0.HISPj7KHQ7(OooOO0o2);
                                i = R.id.tv_empty_title;
                                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tv_empty_title, inflate)) != null) {
                                    i = R.id.view;
                                    View OooOO0o3 = HISPj7KHQ7.OooOO0o(R.id.view, inflate);
                                    if (OooOO0o3 != null) {
                                        return new eyd3OXAZgV((ConstraintLayout) inflate, frameLayout, HISPj7KHQ72, lottieAnimationView, progressBar, recyclerView, HISPj7KHQ73, OooOO0o3);
                                    }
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
