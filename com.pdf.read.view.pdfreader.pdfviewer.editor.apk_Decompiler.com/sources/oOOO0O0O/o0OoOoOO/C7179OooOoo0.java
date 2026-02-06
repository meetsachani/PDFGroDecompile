package oOOO0O0O.o0oooooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooooo.OooOoo0  reason: case insensitive filesystem */
public final class C7179OooOoo0 implements C2695HISPj7KHQ7 {
    public final AppCompatImageView BsUTWEAMAI;
    public final AppCompatImageView DxDJysLV5r;
    public final AppCompatCheckBox HISPj7KHQ7;
    public final ConstraintLayout R7N8DF4OVS;
    public final TextView Wja3o2vx62;
    public final TextView cWbN6pumKk;
    public final TextView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public C7179OooOoo0(ConstraintLayout constraintLayout, AppCompatCheckBox appCompatCheckBox, TextView textView, TextView textView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout2, TextView textView3) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = appCompatCheckBox;
        this.Wja3o2vx62 = textView;
        this.eyd3OXAZgV = textView2;
        this.DxDJysLV5r = appCompatImageView;
        this.BsUTWEAMAI = appCompatImageView2;
        this.R7N8DF4OVS = constraintLayout2;
        this.cWbN6pumKk = textView3;
    }

    public static C7179OooOoo0 eyd3OXAZgV(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.item_file_list, viewGroup, false);
        int i = R.id.cb_selection;
        if (((AppCompatCheckBox) HISPj7KHQ7.OooOO0o(R.id.cb_selection, inflate)) != null) {
            i = R.id.checkboxSelect;
            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) HISPj7KHQ7.OooOO0o(R.id.checkboxSelect, inflate);
            if (appCompatCheckBox != null) {
                i = R.id.clMainContent;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clMainContent, inflate)) != null) {
                    i = R.id.fileNameTv;
                    TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.fileNameTv, inflate);
                    if (textView != null) {
                        i = R.id.fileSizeTv;
                        TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.fileSizeTv, inflate);
                        if (textView2 != null) {
                            i = R.id.imgFile;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgFile, inflate);
                            if (appCompatImageView != null) {
                                i = R.id.ivDot;
                                if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.ivDot, inflate)) != null) {
                                    i = R.id.llText;
                                    if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.llText, inflate)) != null) {
                                        i = R.id.optionMenu;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.optionMenu, inflate);
                                        if (appCompatImageView2 != null) {
                                            i = R.id.selectionRl;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.selectionRl, inflate);
                                            if (constraintLayout != null) {
                                                i = R.id.tvFileModified;
                                                TextView textView3 = (TextView) HISPj7KHQ7.OooOO0o(R.id.tvFileModified, inflate);
                                                if (textView3 != null) {
                                                    i = R.id.view_edit;
                                                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.view_edit, inflate)) != null) {
                                                        return new C7179OooOoo0((ConstraintLayout) inflate, appCompatCheckBox, textView, textView2, appCompatImageView, appCompatImageView2, constraintLayout, textView3);
                                                    }
                                                }
                                            }
                                        }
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
