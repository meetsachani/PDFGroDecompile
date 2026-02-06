package com.artifex.sonui.editor;

import android.content.Context;
import android.util.AttributeSet;
import com.artifex.sonui.editor.NUIDocView;

public class NUIDocViewMuPdf extends NUIDocViewPdf {

    /* renamed from: b  reason: collision with root package name */
    private NUIDocView.TabData[] f3849b = null;

    public NUIDocViewMuPdf(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
    }

    public void checkXFA() {
    }

    public NUIDocView.TabData[] getTabData() {
        if (this.f3849b == null) {
            NUIDocView.TabData[] tabDataArr = new NUIDocView.TabData[4];
            this.f3849b = tabDataArr;
            tabDataArr[0] = new NUIDocView.TabData(getContext().getString(R.string.sodk_editor_tab_file), R.id.fileTab, R.layout.sodk_editor_tab_left, 0);
            NUIDocView.TabData[] tabDataArr2 = this.f3849b;
            String string = getContext().getString(R.string.sodk_editor_tab_annotate);
            int i = R.id.annotateTab;
            int i2 = R.layout.sodk_editor_tab;
            tabDataArr2[1] = new NUIDocView.TabData(string, i, i2, 8);
            this.f3849b[2] = new NUIDocView.TabData(getContext().getString(R.string.sodk_editor_tab_redact), R.id.redactTab, i2, 8);
            this.f3849b[3] = new NUIDocView.TabData(getContext().getString(R.string.sodk_editor_tab_pages), R.id.pagesTab, R.layout.sodk_editor_tab_right, 0);
        }
        return this.f3849b;
    }

    public void setConfigurableButtons() {
        super.setConfigurableButtons();
        if (this.mSaveButton != null) {
            this.mSaveButton.setVisibility(8);
        }
        if (this.mSaveAsButton != null) {
            this.mSaveAsButton.setVisibility(8);
        }
        if (this.mOpenPdfInButton != null) {
            this.mOpenPdfInButton.setVisibility(8);
        }
        if (this.mSavePdfButton != null) {
            this.mSavePdfButton.setVisibility(8);
        }
        if (this.mPrintButton != null) {
            this.mPrintButton.setVisibility(8);
        }
        if (this.mOpenInButton != null) {
            this.mOpenInButton.setVisibility(8);
        }
    }

    public NUIDocViewMuPdf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public NUIDocViewMuPdf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
