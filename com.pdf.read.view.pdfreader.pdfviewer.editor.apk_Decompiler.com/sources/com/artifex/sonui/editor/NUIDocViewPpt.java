package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.sonui.editor.ShapeDialog;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class NUIDocViewPpt extends NUIDocView {

    /* renamed from: b  reason: collision with root package name */
    boolean f3850b = false;

    public NUIDocViewPpt(Context context) {
        super(context);
        a();
    }

    private void a() {
    }

    public void afterFirstLayoutComplete() {
        super.afterFirstLayoutComplete();
    }

    public boolean canCanManipulatePages() {
        return this.mConfigOptions.c();
    }

    public void createEditButtons() {
        super.createEditButtons();
    }

    public DocView createMainView(Activity activity) {
        DocPowerPointView docPowerPointView = new DocPowerPointView(activity);
        this.btnListBullets.setVisibility(8);
        this.btnListNumbers.setVisibility(8);
        return docPowerPointView;
    }

    public void doInsertImage(String str) {
        String preInsertImage = Utilities.preInsertImage(getContext(), str);
        int targetPageNumber = getTargetPageNumber();
        getDoc().clearSelection();
        getDoc().a(targetPageNumber, preInsertImage);
        getDocView().scrollToPage(targetPageNumber, false);
    }

    public DocumentType documentType() {
        return DocumentType.POWER_POINT;
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.app_color, getContext());
    }

    public int getLayoutId() {
        return R.layout.document_view_ppt;
    }

    public void onClick(View view) {
        super.onClick(view);
    }

    public void onClickSlideshow() {
        getDoc().clearSelection();
        getDoc().o();
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null) {
            SlideShowActivity.setSession(sODocSession);
            Intent intent = new Intent(getContext(), SlideShowActivity.class);
            intent.setAction("android.intent.action.VIEW");
            activity().startActivity(intent);
        }
    }

    public void onDocCompleted() {
        super.onDocCompleted();
    }

    public void onInsertShapeButton(View view) {
        new ShapeDialog(getContext(), view, new ShapeDialog.onSelectShapeListener() {
            public void onSelectShape(ShapeDialog.Shape shape) {
                int targetPageNumber = NUIDocViewPpt.this.getTargetPageNumber();
                NUIDocViewPpt nUIDocViewPpt = NUIDocViewPpt.this;
                nUIDocViewPpt.f3850b = true;
                nUIDocViewPpt.getDoc().clearSelection();
                NUIDocViewPpt.this.getDoc().a(targetPageNumber, shape.shape, shape.properties);
                NUIDocViewPpt.this.getDocView().scrollToPage(targetPageNumber, false);
            }
        }).show();
    }

    public void onSelectionChanged() {
        super.onSelectionChanged();
        updateUIAppearance();
        if (this.f3850b) {
            getDocView().scrollSelectionIntoView();
        }
        this.f3850b = false;
    }

    public void onSlideShowClicked() {
        if (getContext() != null) {
            HISPj7KHQ7.OooO0o(new Bundle(), getContext().getString(R.string.event_key_ppt_slider));
        }
        onClickSlideshow();
    }

    public boolean showKeyboard() {
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        if (selectionLimits == null || !selectionLimits.getIsActive() || getDoc().getSelectionCanBeAbsolutelyPositioned()) {
            return false;
        }
        super.showKeyboard();
        return true;
    }

    public void updateEditUIAppearance() {
        super.updateEditUIAppearance();
    }

    public void updateInsertUIAppearance() {
        if (this.btnInsertImage != null && this.mConfigOptions.k()) {
            this.btnInsertImage.setEnabled(true);
        }
        if (this.btnInsertPhoto != null && this.mConfigOptions.l()) {
            this.btnInsertPhoto.setEnabled(true);
        }
    }

    public void updateReviewUIAppearance() {
    }

    public void updateUIAppearance() {
        super.updateUIAppearance();
        getDoc().selectionIsAutoshapeOrImage();
    }

    public NUIDocViewPpt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public NUIDocViewPpt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
