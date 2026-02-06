package com.artifex.sonui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class NUIDocViewDoc extends NUIDocView {
    public NUIDocViewDoc(Context context) {
        super(context);
        a();
    }

    private void a() {
    }

    public DocumentType documentType() {
        return DocumentType.WORD;
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.app_color, getContext());
    }

    public int getLayoutId() {
        return R.layout.document_view_doc;
    }

    public void onClick(View view) {
        super.onClick(view);
    }

    public void prepareToGoBack() {
        DocView docView = getDocView();
        if (docView != null) {
            docView.preNextPrevTrackedChange();
        }
    }

    public void updateReviewUIAppearance() {
        getDocView().getDoc().selectionIsReviewable();
    }

    public NUIDocViewDoc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public NUIDocViewDoc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
