package oOOO0O0O.oO000o0;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import com.pdf.read.view.pdfreader.pdfviewer.editor.model.SortOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oOo0Oo.C6358HISPj7KHQ7;
import oOOO0O0O.o0oooo00.C7109OooO;
import oOOO0O0O.o0oooo00.C7117OooO0oo;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO000Ooo.OooOOO;
import oOOO0O0O.oO000Ooo.OooOo;
import oOOO0O0O.oO0Ooo0O.C8007eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000o0.OooO0Oo  reason: case insensitive filesystem */
public final class C7237OooO0Oo extends C7134Wja3o2vx62 {
    private final int currentSelectedIndex;
    @Nullable
    private final C8007eyd3OXAZgV listener;
    @NotNull
    private final List<OooOo> optionBindings = new ArrayList();
    private int selectedPosition;

    public C7237OooO0Oo(FragmentActivity fragmentActivity, C8007eyd3OXAZgV eyd3oxazgv, int i) {
        super(fragmentActivity);
        this.listener = eyd3oxazgv;
        this.currentSelectedIndex = i;
        this.selectedPosition = i;
    }

    public static Unit OooO(int i, C7237OooO0Oo oooO0Oo, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (i == 0) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_n_o_lm");
            C8007eyd3OXAZgV eyd3oxazgv = oooO0Oo.listener;
            if (eyd3oxazgv != null) {
                ((MasterDocsFragment) eyd3oxazgv).OooOOOO();
            }
        } else if (i == 1) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_o_n_lm");
            C8007eyd3OXAZgV eyd3oxazgv2 = oooO0Oo.listener;
            if (eyd3oxazgv2 != null) {
                ((MasterDocsFragment) eyd3oxazgv2).OooOOO();
            }
        } else if (i == 2) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_a_z_name");
            C8007eyd3OXAZgV eyd3oxazgv3 = oooO0Oo.listener;
            if (eyd3oxazgv3 != null) {
                ((MasterDocsFragment) eyd3oxazgv3).OooOOO0();
            }
        } else if (i == 3) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_z_a_name");
            C8007eyd3OXAZgV eyd3oxazgv4 = oooO0Oo.listener;
            if (eyd3oxazgv4 != null) {
                ((MasterDocsFragment) eyd3oxazgv4).OooOOo();
            }
        } else if (i == 4) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_l_s_fsz");
            C8007eyd3OXAZgV eyd3oxazgv5 = oooO0Oo.listener;
            if (eyd3oxazgv5 != null) {
                ((MasterDocsFragment) eyd3oxazgv5).OooOOo0();
            }
        } else if (i == 5) {
            HISPj7KHQ7.OooO0o((Bundle) null, "home_doc_sort_s_l_fsz");
            C8007eyd3OXAZgV eyd3oxazgv6 = oooO0Oo.listener;
            if (eyd3oxazgv6 != null) {
                ((MasterDocsFragment) eyd3oxazgv6).OooOOOo();
            }
        }
        oooO0Oo.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(C7237OooO0Oo oooO0Oo, OooOo oooOo, int i, OooOOO oooOOO, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        for (OooOo oooOo2 : oooO0Oo.optionBindings) {
            oooOo2.HISPj7KHQ7.setImageResource(R.drawable.radio_button_off);
        }
        oooOo.HISPj7KHQ7.setImageResource(R.drawable.radio_button_on);
        oooO0Oo.selectedPosition = i;
        AppCompatTextView appCompatTextView = oooOOO.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(appCompatTextView, "tvApply");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C6358HISPj7KHQ7(i, oooO0Oo));
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(C7237OooO0Oo oooO0Oo, OooOo oooOo, int i, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        for (OooOo oooOo2 : oooO0Oo.optionBindings) {
            oooOo2.HISPj7KHQ7.setImageResource(R.drawable.radio_button_off);
        }
        oooOo.HISPj7KHQ7.setImageResource(R.drawable.radio_button_on);
        oooO0Oo.selectedPosition = i;
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_sort_by, (ViewGroup) null, false);
        int i = R.id.imgDialogLine;
        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
        if (OooOO0o != null) {
            i = R.id.layoutContainer;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutContainer, inflate);
            if (linearLayoutCompat != null) {
                i = R.id.scroll;
                if (((ScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.scroll, inflate)) != null) {
                    i = R.id.tv_apply;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_apply, inflate);
                    if (appCompatTextView != null) {
                        i = R.id.tvTitleDialog;
                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                            return new OooOOO((ConstraintLayout) inflate, OooOO0o, linearLayoutCompat, appCompatTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OooOOO oooOOO = (OooOOO) OooO0o();
        if (oooOOO != null) {
            String string = getContext().getString(R.string.last_modified_new_old);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            String string2 = getContext().getString(R.string.last_modified_new_old_hint);
            C8255OooO0o0.OooOO0o(string2, "getString(...)");
            SortOption sortOption = new SortOption(string, string2, R.drawable.frame_sort_by_dailog, 0, 8, (C8263OyIbF7L6XB) null);
            String string3 = getContext().getString(R.string.last_modified_old_new);
            C8255OooO0o0.OooOO0o(string3, "getString(...)");
            String string4 = getContext().getString(R.string.last_modified_old_new_hint);
            C8255OooO0o0.OooOO0o(string4, "getString(...)");
            SortOption sortOption2 = new SortOption(string3, string4, R.drawable.frame_old_to_new, 0, 8, (C8263OyIbF7L6XB) null);
            String string5 = getContext().getString(R.string.name_a_z);
            C8255OooO0o0.OooOO0o(string5, "getString(...)");
            String string6 = getContext().getString(R.string.name_a_z_hint);
            C8255OooO0o0.OooOO0o(string6, "getString(...)");
            SortOption sortOption3 = new SortOption(string5, string6, R.drawable.frame_a_z, 0, 8, (C8263OyIbF7L6XB) null);
            String string7 = getContext().getString(R.string.name_z_a);
            C8255OooO0o0.OooOO0o(string7, "getString(...)");
            String string8 = getContext().getString(R.string.name_z_a_hint);
            C8255OooO0o0.OooOO0o(string8, "getString(...)");
            SortOption sortOption4 = new SortOption(string7, string8, R.drawable.frame_z_a, 0, 8, (C8263OyIbF7L6XB) null);
            String string9 = getContext().getString(R.string.file_size_large_small);
            C8255OooO0o0.OooOO0o(string9, "getString(...)");
            String string10 = getContext().getString(R.string.file_size_large_small_hint);
            C8255OooO0o0.OooOO0o(string10, "getString(...)");
            SortOption sortOption5 = new SortOption(string9, string10, R.drawable.frame_large_small, 0, 8, (C8263OyIbF7L6XB) null);
            String string11 = getContext().getString(R.string.file_size_small_large);
            C8255OooO0o0.OooOO0o(string11, "getString(...)");
            String string12 = getContext().getString(R.string.file_size_small_large_hint);
            C8255OooO0o0.OooOO0o(string12, "getString(...)");
            boolean z = false;
            int i = 0;
            for (Object next : OooOO0O.o00Ooo(sortOption, sortOption2, sortOption3, sortOption4, sortOption5, new SortOption(string11, string12, R.drawable.frame_small_large, 0, 8, (C8263OyIbF7L6XB) null))) {
                int i2 = i + 1;
                if (i >= 0) {
                    SortOption sortOption6 = (SortOption) next;
                    LayoutInflater from = LayoutInflater.from(getContext());
                    LinearLayoutCompat linearLayoutCompat = oooOOO.Wja3o2vx62;
                    View inflate = from.inflate(R.layout.item_sort_option, linearLayoutCompat, z);
                    int i3 = R.id.imgIcon;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgIcon, inflate);
                    if (appCompatImageView != null) {
                        i3 = R.id.imgRadio;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgRadio, inflate);
                        if (appCompatImageView2 != null) {
                            i3 = R.id.tvOptionText;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvOptionText, inflate);
                            if (appCompatTextView != null) {
                                i3 = R.id.tvOptionTextHint;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvOptionTextHint, inflate);
                                if (appCompatTextView2 != null) {
                                    AppCompatTextView appCompatTextView3 = appCompatTextView2;
                                    AppCompatTextView appCompatTextView4 = appCompatTextView;
                                    AppCompatImageView appCompatImageView3 = appCompatImageView2;
                                    OooOo oooOo = new OooOo((ConstraintLayout) inflate, appCompatImageView, appCompatImageView2, appCompatTextView4, appCompatTextView3);
                                    appCompatTextView4.setText(sortOption6.getLabel());
                                    appCompatTextView3.setText(sortOption6.getHint());
                                    appCompatImageView.setImageResource(sortOption6.getIconRes());
                                    int i4 = R.drawable.radio_button_off;
                                    appCompatImageView3.setImageResource(R.drawable.radio_button_off);
                                    ConstraintLayout HISPj7KHQ7 = oooOo.HISPj7KHQ7();
                                    C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ7, new C7117OooO0oo(this, oooOo, i, 1));
                                    this.optionBindings.add(oooOo);
                                    linearLayoutCompat.addView(oooOo.HISPj7KHQ7());
                                    if (i == this.selectedPosition) {
                                        i4 = R.drawable.radio_button_on;
                                    }
                                    appCompatImageView3.setImageResource(i4);
                                    ConstraintLayout HISPj7KHQ72 = oooOo.HISPj7KHQ7();
                                    C8255OooO0o0.OooOO0o(HISPj7KHQ72, "getRoot(...)");
                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(HISPj7KHQ72, new C7109OooO(this, oooOo, i, oooOOO));
                                    i = i2;
                                    z = false;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i3)));
                }
                OooOO0O.o00oO0O();
                throw null;
            }
        }
        OooOOO oooOOO2 = (OooOOO) OooO0o();
    }
}
