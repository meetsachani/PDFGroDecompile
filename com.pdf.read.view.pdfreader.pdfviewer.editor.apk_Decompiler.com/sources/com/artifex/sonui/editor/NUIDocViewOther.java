package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.artifex.solib.a;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.BottomBtn;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class NUIDocViewOther extends NUIDocView {
    private BottomBtn btnPrintTab;

    public NUIDocViewOther(Context context) {
        super(context);
        a();
    }

    private void a() {
    }

    private String getFileExtension() {
        String str;
        if (this.mStartUri != null) {
            return a.a(getContext(), this.mStartUri);
        }
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null) {
            str = sODocSession.getUserPath();
        } else {
            SOFileState sOFileState = this.mState;
            str = sOFileState != null ? sOFileState.getInternalPath() : "";
        }
        return a.g(str);
    }

    public void afterFirstLayoutComplete() {
        super.afterFirstLayoutComplete();
        this.btnPrintTab = (BottomBtn) createToolbarButton(R.id.btnPrintTab);
    }

    public PageAdapter createAdapter() {
        return new PageAdapter(activity(), this, 1);
    }

    public void createEditButtons() {
    }

    public void createEditButtons2() {
    }

    public void createInputView() {
    }

    public void createInsertButtons() {
    }

    public DocView createMainView(Activity activity) {
        return new DocView(activity);
    }

    public void createRecyclerColor() {
    }

    public DocumentType documentType() {
        return DocumentType.OTHER;
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.app_color, getContext());
    }

    public int getLayoutId() {
        return R.layout.document_view_other;
    }

    public boolean hasRedo() {
        return false;
    }

    public boolean hasSearch() {
        String fileExtension = getFileExtension();
        return fileExtension != null && fileExtension.compareToIgnoreCase("txt") == 0;
    }

    public boolean hasUndo() {
        return false;
    }

    public boolean inputViewHasFocus() {
        return false;
    }

    public void onClick(View view) {
        super.onClick(view);
        if (view == this.btnPrintTab) {
            onPrintButton();
        }
    }

    public void onFullScreenHide() {
        layoutNow();
    }

    public void onPause() {
        onPauseCommon();
    }

    public void onRedoButton(View view) {
        super.onRedoButton(view);
    }

    public void onResume() {
        onResumeCommon();
    }

    public void onUndoButton(View view) {
        super.onUndoButton(view);
    }

    public void scaleHeader() {
        scaleToolbar();
    }

    public void showUI(boolean z) {
        layoutNow();
    }

    public void updateUIAppearance() {
        updateUndoUIAppearance();
    }

    public void updateUndoUIAppearance() {
        this.btnUndo.setVisibility(8);
        this.btnRedo.setVisibility(8);
    }

    public boolean usePagesView() {
        return false;
    }

    public NUIDocViewOther(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public NUIDocViewOther(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
