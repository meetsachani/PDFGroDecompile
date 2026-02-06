package oOOO0O0O.oO000Ooo;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO000Ooo.OooOo0O  reason: case insensitive filesystem */
public final class C7225OooOo0O implements C2695HISPj7KHQ7 {
    public final TextView DxDJysLV5r;
    public final AppCompatImageView HISPj7KHQ7;
    public final ConstraintLayout Wja3o2vx62;
    public final TextView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public C7225OooOo0O(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = appCompatImageView;
        this.Wja3o2vx62 = constraintLayout2;
        this.eyd3OXAZgV = textView;
        this.DxDJysLV5r = textView2;
    }

    public static C7225OooOo0O HISPj7KHQ7(View view) {
        int i = R.id.imgNoItems;
        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgNoItems, view);
        if (appCompatImageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.tvDescription;
            TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, view);
            if (textView != null) {
                i = R.id.tvTitle;
                TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, view);
                if (textView2 != null) {
                    return new C7225OooOo0O(constraintLayout, appCompatImageView, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
