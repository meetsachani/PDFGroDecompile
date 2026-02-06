package oOOO0O0O.o0oOo0OO;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.artifex.mupdfdemo.MuPDFReaderView;
import com.artifex.mupdfdemo.SearchTaskResult;
import com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackSubCategoryData;
import java.util.ArrayList;
import oOOO0O0O.o0oOo0Oo.C6362eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7183OyIbF7L6XB;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0OO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6349BsUTWEAMAI implements TextWatcher {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6349BsUTWEAMAI(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    private final void BsUTWEAMAI(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void DxDJysLV5r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void HISPj7KHQ7(Editable editable) {
    }

    private final void OyIbF7L6XB(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R7N8DF4OVS(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void SJowARcXwM(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Wja3o2vx62(Editable editable) {
    }

    private final void cWbN6pumKk(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void eyd3OXAZgV(Editable editable) {
    }

    public final void afterTextChanged(Editable editable) {
        switch (this.o0000OO0) {
            case 0:
                FeedBackActivity feedBackActivity = (FeedBackActivity) this.o0000OO;
                C6362eyd3OXAZgV OooOOo = feedBackActivity.mAdapter;
                boolean z = false;
                FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) OooOO0.o0000O00(OooOOo != null ? OooOOo.Wja3o2vx62() : 0, feedBackActivity.feedbackCategories);
                ArrayList<FeedbackSubCategoryData> subCategories = feedbackCategoryData != null ? feedbackCategoryData.getSubCategories() : null;
                if (!(subCategories == null || subCategories.isEmpty())) {
                    feedBackActivity.Oooo000();
                    return;
                }
                if (oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(String.valueOf(editable)).toString().length() > 0) {
                    z = true;
                }
                feedBackActivity.OooOoO(z);
                return;
            case 1:
                C8255OooO0o0.OooOOO0(editable, "editable");
                boolean z2 = editable.toString().length() > 0;
                PdfViewActivity pdfViewActivity = (PdfViewActivity) this.o0000OO;
                AppCompatImageView OooOOO = pdfViewActivity.mSearchBack;
                if (OooOOO != null) {
                    pdfViewActivity.getClass();
                    OooOOO.setEnabled(z2);
                }
                AppCompatImageView OooOOOO = pdfViewActivity.mSearchFwd;
                if (OooOOOO != null) {
                    pdfViewActivity.getClass();
                    OooOOOO.setEnabled(z2);
                }
                if (SearchTaskResult.get() != null) {
                    EditText OooOOOo = pdfViewActivity.mSearchText;
                    if (!String.valueOf(OooOOOo != null ? OooOOOo.getText() : null).equals(SearchTaskResult.get().txt)) {
                        SearchTaskResult.set((SearchTaskResult) null);
                        MuPDFReaderView OooOoO = pdfViewActivity.OooOoO();
                        if (OooOoO != null) {
                            OooOoO.resetupChildren();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.o0000OO0;
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String str = "";
        String str2 = null;
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return;
            case 1:
                C8255OooO0o0.OooOOO0(charSequence, "charSequence");
                PdfViewActivity pdfViewActivity = (PdfViewActivity) obj;
                if (charSequence.length() > 0) {
                    AppCompatImageView OooOO0 = pdfViewActivity.btnClearSearch;
                    if (OooOO0 != null) {
                        OooOO0.setVisibility(0);
                    }
                    ConstraintLayout OooOOo0 = pdfViewActivity.searchButtonContainer;
                    if (OooOOo0 != null) {
                        OooOOo0.setVisibility(0);
                        return;
                    }
                    return;
                } else if (charSequence.length() == 0) {
                    AppCompatImageView OooOO02 = pdfViewActivity.btnClearSearch;
                    if (OooOO02 != null) {
                        OooOO02.setVisibility(8);
                    }
                    ConstraintLayout OooOOo02 = pdfViewActivity.searchButtonContainer;
                    if (OooOOo02 != null) {
                        OooOOo02.setVisibility(8);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 2:
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) obj;
                if (charSequence == null || charSequence.length() != 0) {
                    int i4 = ChooseFileActivity.o0000OOO;
                    chooseFileActivity.OooOOO0().R7N8DF4OVS.R7N8DF4OVS.setImageDrawable(chooseFileActivity.getResources().getDrawable(R.drawable.serch_close));
                } else {
                    int i5 = ChooseFileActivity.o0000OOO;
                    chooseFileActivity.OooOOO0().R7N8DF4OVS.R7N8DF4OVS.setImageDrawable(chooseFileActivity.getResources().getDrawable(R.drawable.img_search_screen));
                }
                if (charSequence != null) {
                    str2 = charSequence.toString();
                }
                if (str2 != null) {
                    str = str2;
                }
                ChooseFileActivity.OooO0oo(chooseFileActivity, str);
                return;
            case 3:
                SearchActivity searchActivity = (SearchActivity) obj;
                if (charSequence == null || charSequence.length() != 0) {
                    int i6 = SearchActivity.o0000OOO;
                    searchActivity.OooOO0O().R7N8DF4OVS.R7N8DF4OVS.setImageDrawable(searchActivity.getResources().getDrawable(R.drawable.serch_close));
                } else {
                    int i7 = SearchActivity.o0000OOO;
                    searchActivity.OooOO0O().R7N8DF4OVS.R7N8DF4OVS.setImageDrawable(searchActivity.getResources().getDrawable(R.drawable.img_search_screen));
                }
                if (charSequence != null) {
                    str2 = charSequence.toString();
                }
                if (str2 != null) {
                    str = str2;
                }
                SearchActivity.OooO0oo(searchActivity, str);
                return;
            default:
                C8255OooO0o0.OooOOO0(charSequence, "charSequence");
                C7183OyIbF7L6XB oyIbF7L6XB = (C7183OyIbF7L6XB) obj;
                if (charSequence.length() > 0) {
                    oyIbF7L6XB.Wja3o2vx62.setVisibility(0);
                    oyIbF7L6XB.BsUTWEAMAI.setVisibility(8);
                    return;
                } else if (charSequence.length() == 0) {
                    oyIbF7L6XB.Wja3o2vx62.setVisibility(8);
                    return;
                } else {
                    return;
                }
        }
    }
}
