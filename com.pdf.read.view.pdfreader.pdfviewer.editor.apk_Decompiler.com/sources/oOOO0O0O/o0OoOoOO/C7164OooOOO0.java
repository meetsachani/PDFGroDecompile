package oOOO0O0O.o0oooooo;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooooo.OooOOO0  reason: case insensitive filesystem */
public final class C7164OooOOO0 implements C2695HISPj7KHQ7 {
    public final EditText BsUTWEAMAI;
    public final ConstraintLayout DxDJysLV5r;
    public final AppCompatTextView HISPj7KHQ7;
    public final ImageView R7N8DF4OVS;
    public final AppCompatImageView Wja3o2vx62;
    public final TextView cWbN6pumKk;
    public final AppCompatImageView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public C7164OooOOO0(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout2, EditText editText, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = appCompatTextView;
        this.Wja3o2vx62 = appCompatImageView;
        this.eyd3OXAZgV = appCompatImageView2;
        this.DxDJysLV5r = constraintLayout2;
        this.BsUTWEAMAI = editText;
        this.R7N8DF4OVS = imageView;
        this.cWbN6pumKk = textView;
    }

    public static C7164OooOOO0 HISPj7KHQ7(View view) {
        int i = R.id.btnAddMore;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnAddMore, view);
        if (appCompatTextView != null) {
            i = R.id.btnBack;
            AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.btnBack, view);
            if (appCompatImageView != null) {
                i = R.id.btnSearch;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.btnSearch, view);
                if (appCompatImageView2 != null) {
                    i = R.id.container_serchview;
                    ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.container_serchview, view);
                    if (constraintLayout != null) {
                        i = R.id.et_search_text;
                        EditText editText = (EditText) HISPj7KHQ7.OooOO0o(R.id.et_search_text, view);
                        if (editText != null) {
                            i = R.id.iv_clear_search;
                            ImageView imageView = (ImageView) HISPj7KHQ7.OooOO0o(R.id.iv_clear_search, view);
                            if (imageView != null) {
                                i = R.id.llMenus;
                                if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.llMenus, view)) != null) {
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                    i = R.id.tvTitle;
                                    TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, view);
                                    if (textView != null) {
                                        return new C7164OooOOO0(constraintLayout2, appCompatTextView, appCompatImageView, appCompatImageView2, constraintLayout, editText, imageView, textView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
