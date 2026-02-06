package oOOO0O0O.o0o0OoOO;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0OoOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6315DxDJysLV5r implements C2695HISPj7KHQ7 {
    public final AppCompatImageView HISPj7KHQ7;
    public final View Wja3o2vx62;
    @NonNull
    private final ConstraintLayout rootView;

    public C6315DxDJysLV5r(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = appCompatImageView;
        this.Wja3o2vx62 = view;
    }

    public static C6315DxDJysLV5r HISPj7KHQ7(View view) {
        int i = R.id.tabIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.tabIcon, view);
        if (appCompatImageView != null) {
            i = R.id.tabIndicator;
            View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.tabIndicator, view);
            if (OooOO0o != null) {
                return new C6315DxDJysLV5r((ConstraintLayout) view, appCompatImageView, OooOO0o);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
