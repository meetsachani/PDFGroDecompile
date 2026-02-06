package oOOO0O0O.o0oooooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooooo.OooO0O0  reason: case insensitive filesystem */
public final class C7153OooO0O0 implements C2695HISPj7KHQ7 {
    public final View HISPj7KHQ7;
    public final AppCompatTextView Wja3o2vx62;
    @NonNull
    private final ConstraintLayout rootView;

    public C7153OooO0O0(ConstraintLayout constraintLayout, View view, AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = view;
        this.Wja3o2vx62 = appCompatTextView;
    }

    public static C7153OooO0O0 eyd3OXAZgV(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.dialog_no_internet, (ViewGroup) null, false);
        int i = R.id.imgDialogLine;
        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
        if (OooOO0o != null) {
            i = R.id.imgNoInternet;
            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgNoInternet, inflate)) != null) {
                i = R.id.tv_apply;
                AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_apply, inflate);
                if (appCompatTextView != null) {
                    i = R.id.txtNoInternet;
                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtNoInternet, inflate)) != null) {
                        i = R.id.txtNoInternetDes;
                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.txtNoInternetDes, inflate)) != null) {
                            return new C7153OooO0O0((ConstraintLayout) inflate, OooOO0o, appCompatTextView);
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
