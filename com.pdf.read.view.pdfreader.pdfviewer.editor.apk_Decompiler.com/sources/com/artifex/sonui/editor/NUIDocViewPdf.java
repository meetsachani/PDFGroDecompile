package com.artifex.sonui.editor;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.solib.a;
import com.artifex.solib.c;
import com.artifex.solib.k;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.o0oooo00.C7106BsUTWEAMAI;
import oOOO0O0O.o0oooo00.C7129eyd3OXAZgV;
import oOOO0O0O.oO0OOo0O.C7872HISPj7KHQ7;

public class NUIDocViewPdf extends NUIDocView {
    private EditBtn btnDeleteNote;
    private EditBtn btnDrawNew;
    private EditBtn btnHighLight;
    View drawSizeIn;
    FrameLayout drawSizeOut;
    private LinearLayout llBottomDraw;
    private boolean q = false;
    private RecyclerView recyclerViewColor;
    private RangeSeekBar seekBarThickness;
    /* access modifiers changed from: private */
    public TextView tvSize;

    public NUIDocViewPdf(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
    }

    private void b() {
        ImageView imageView = this.btnSaveAsPdf;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void afterFirstLayoutComplete() {
        super.afterFirstLayoutComplete();
        this.btnHighLight = (EditBtn) createToolbarButton(R.id.btnHighlight);
        this.drawSizeOut = (FrameLayout) findViewById(R.id.paint_size_container);
        this.drawSizeIn = findViewById(R.id.paint_size);
        this.btnDeleteNote = (EditBtn) createToolbarButton(R.id.btnDelete);
        this.btnDrawNew = (EditBtn) createToolbarButton(R.id.btnDrawNew);
        this.llBottomDraw = (LinearLayout) findViewById(R.id.pdf_bottom_draw);
        this.recyclerViewColor = (RecyclerView) findViewById(R.id.recyclerColor);
        getContext();
        this.recyclerViewColor.setLayoutManager(new LinearLayoutManager(0, false));
        this.recyclerViewColor.setHasFixedSize(true);
        this.tvSize = (TextView) findViewById(R.id.sizeTv);
        this.recyclerViewColor.setAdapter(new C7106BsUTWEAMAI(C7033HISPj7KHQ7.HISPj7KHQ7(), 3, new C7129eyd3OXAZgV() {
            public void onColorChanged(String str) {
                NUIDocViewPdf.this.getPdfDocView().setInkLineColor(Color.parseColor(str));
            }
        }));
        b();
        this.btnFontUp = (EditBtn) createToolbarButton(R.id.btn_text_size_up);
        this.btnFontDown = (EditBtn) createToolbarButton(R.id.btn_text_size_down);
        this.btnTextColor = (EditBtn) createToolbarButton(R.id.btn_text_color);
        this.btnTextBg = (EditBtn) createToolbarButton(R.id.btn_text_bg);
        this.btnCut = (EditBtn) createToolbarButton(R.id.btn_cut);
        this.btnCopy = (EditBtn) createToolbarButton(R.id.btn_copy);
        this.btnPaste = (EditBtn) createToolbarButton(R.id.btn_paste);
        this.btnTextBold = (EditBtn) createToolbarButton(R.id.btn_text_bold);
        this.btnTextItalic = (EditBtn) createToolbarButton(R.id.btn_text_italic);
        this.btnTextUnder = (EditBtn) createToolbarButton(R.id.btn_text_under);
        this.btnTextStrikeTrough = (EditBtn) createToolbarButton(R.id.btn_striketrough);
        RangeSeekBar rangeSeekBar = (RangeSeekBar) findViewById(R.id.thickness_seekBar);
        this.seekBarThickness = rangeSeekBar;
        rangeSeekBar.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    NUIDocViewPdf.this.drawSizeOut.setVisibility(0);
                } else if (motionEvent.getAction() == 1) {
                    NUIDocViewPdf.this.drawSizeOut.setVisibility(8);
                }
                return false;
            }
        });
        this.seekBarThickness.setOnRangeChangedListener(new C7872HISPj7KHQ7() {
            public void onRangeChanged(RangeSeekBar rangeSeekBar, final float f, float f2, boolean z) {
                NUIDocViewPdf.this.activity().runOnUiThread(new Runnable() {
                    public void run() {
                        int i = (int) f;
                        NUIDocViewPdf.this.tvSize.setText(String.valueOf(i));
                        DocPdfView pdfDocView = NUIDocViewPdf.this.getPdfDocView();
                        if (pdfDocView.getDrawMode()) {
                            pdfDocView.getInkLineThickness();
                            pdfDocView.setInkLineThickness((float) i);
                        }
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) NUIDocViewPdf.this.drawSizeIn.getLayoutParams();
                        layoutParams.width = i;
                        layoutParams.height = i;
                        layoutParams.gravity = 17;
                        NUIDocViewPdf.this.drawSizeIn.setLayoutParams(layoutParams);
                    }
                });
            }

            public void onStartTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
            }

            public void onStopTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
            }
        });
    }

    public void checkXFA() {
        if (ConfigOptions.a().x() && this.mPageCount == 0) {
            boolean x = getDoc().x();
            boolean y = getDoc().y();
            if (x && !y) {
                Utilities.showMessage((Activity) getContext(), getContext().getString(R.string.sodk_editor_xfa_title), getContext().getString(R.string.sodk_editor_xfa_body));
            }
        }
    }

    public PageAdapter createAdapter() {
        return new PageAdapter(activity(), this, 2);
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
        return new DocPdfView(activity);
    }

    public void createRecyclerColor() {
    }

    public DocumentType documentType() {
        return DocumentType.PDF;
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.app_color, getContext());
    }

    public InputView getInputView() {
        return null;
    }

    public int getLayoutId() {
        return R.layout.document_view_pdf;
    }

    public DocPdfView getPdfDocView() {
        return (DocPdfView) getDocView();
    }

    public void goBack() {
        super.goBack(true);
    }

    public boolean inputViewHasFocus() {
        return false;
    }

    public void layoutAfterPageLoad() {
    }

    public void onClick(View view) {
        super.onClick(view);
        if (view == this.btnFontDown) {
            onFontDownButton();
        }
        if (view == this.btnEditTab) {
            if (getPdfDocView().getDrawMode()) {
                getPdfDocView().onDrawMode();
            }
            getDoc().clearSelection();
        }
        if (view == this.btnDrawNew) {
            if (this.llBottomDraw.getVisibility() == 0) {
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, false, R.dimen.cm_dp_102);
                onDrawButton();
                this.btnDrawNew.setChoose(false);
            } else if (this.llBottomDraw.getVisibility() == 8) {
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, true, R.dimen.cm_dp_102);
                onDrawButton();
                this.btnDrawNew.setChoose(true);
            }
        }
        if (view == this.btnHighLight) {
            onHighlightButton();
        }
        if (view == this.btnDeleteNote) {
            onDeleteButton();
        }
        if (view == this.btnCloseEdit) {
            getPdfDocView().saveNoteData();
            if (this.llBottomDraw.getVisibility() == 0) {
                onDrawButton();
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, false, R.dimen.cm_dp_102);
            }
        }
        if (view == this.btnEditTab) {
            if (getPdfDocView().getDrawMode()) {
                getPdfDocView().onDrawMode();
            }
            getDoc().clearSelection();
        }
        if (view == this.btnDrawNew) {
            if (this.llBottomDraw.getVisibility() == 0) {
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, false, R.dimen.cm_dp_102);
                onDrawButton();
                this.btnDrawNew.setChoose(false);
            } else if (this.llBottomDraw.getVisibility() == 8) {
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, true, R.dimen.cm_dp_102);
                onDrawButton();
                this.btnDrawNew.setChoose(true);
            }
        }
        if (view == this.btnHighLight) {
            onHighlightButton();
        }
        if (view == this.btnDeleteNote) {
            onDeleteButton();
        }
        if (view == this.btnCloseEdit) {
            getPdfDocView().saveNoteData();
            if (this.llBottomDraw.getVisibility() == 0) {
                onDrawButton();
                eyd3OXAZgV.OooO0o0(getContext(), this.llBottomDraw, false, R.dimen.cm_dp_102);
            }
        }
    }

    public void onDeleteButton() {
        DocPdfView pdfDocView = getPdfDocView();
        if (getDoc().getSelectionCanBeDeleted()) {
            getDoc().selectionDelete();
        } else if (pdfDocView.getDrawMode()) {
            pdfDocView.clearInk();
        } else {
            return;
        }
        updateUIAppearance();
    }

    public void onDeviceSizeChange() {
        super.onDeviceSizeChange();
        a.b();
    }

    public void onDocCompleted() {
        if (!this.mFinished) {
            if (!this.q) {
                this.mSession.getDoc().clearSelection();
                this.q = true;
            }
            int r = this.mSession.getDoc().r();
            this.mPageCount = r;
            if (r <= 0) {
                Utilities.showMessage((Activity) getContext(), getContext().getString(R.string.sodk_editor_error), Utilities.getOpenErrorDescription(getContext(), 17));
                return;
            }
            this.mAdapter.setCount(r);
            layoutNow();
            k.a(getDoc(), (k.a) new k.a() {
                public void a(int i, int i2, int i3, String str, String str2, float f, float f2) {
                }
            });
            if (this.mSession.getDoc().getAuthor() == null) {
                this.mSession.getDoc().setAuthor(Utilities.getStringPreference(Utilities.getPreferencesObject(activity(), Utilities.generalStore), "DocAuthKey", Utilities.getApplicationName(activity())));
            }
        }
    }

    public void onDrawButton() {
        getPdfDocView().onDrawMode();
        updateUIAppearance();
    }

    public void onHighlightButton() {
        getDoc().addHighlightAnnotation();
        getDoc().clearSelection();
    }

    public void onPageLoaded(int i) {
        checkXFA();
        super.onPageLoaded(i);
    }

    public void onRedoButton(View view) {
        super.onRedoButton(view);
    }

    public void onSearch() {
        super.onSearch();
    }

    public void onUndoButton(View view) {
        super.onUndoButton(view);
    }

    public void preSaveQuestion(final Runnable runnable, final Runnable runnable2) {
        if (((c) getDoc()).t()) {
            Utilities.yesNoMessage((Activity) getContext(), "", getContext().getString(R.string.sodk_editor_redact_confirm_save), getContext().getString(R.string.sodk_editor_yes), getContext().getString(R.string.sodk_editor_no), new Runnable() {
                public void run() {
                    Runnable runnable = runnable;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }, new Runnable() {
                public void run() {
                    Runnable runnable = runnable2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public void prepareToGoBack() {
        SODocSession sODocSession = this.mSession;
        if ((sODocSession == null || sODocSession.getDoc() != null) && getPdfDocView() != null) {
            getPdfDocView().resetModes();
        }
    }

    public void reloadFile() {
        c cVar = (c) getDoc();
        String openedPath = this.mSession.getFileState().getOpenedPath();
        if (cVar.h() || (!cVar.f() && a.a(openedPath) >= cVar.a())) {
            cVar.a(false);
            cVar.a(openedPath);
            final ProgressDialog createAndShowWaitSpinner = Utilities.createAndShowWaitSpinner(getContext());
            cVar.a((c.C0026c) new c.C0026c() {
                public void a() {
                    if (NUIDocViewPdf.this.getDocView() != null) {
                        NUIDocViewPdf.this.getDocView().onReloadFile();
                    }
                    if (NUIDocViewPdf.this.usePagesView() && NUIDocViewPdf.this.getDocListPagesView() != null) {
                        NUIDocViewPdf.this.getDocListPagesView().onReloadFile();
                    }
                    createAndShowWaitSpinner.dismiss();
                }
            });
        }
    }

    public void setConfigurableButtons() {
        super.setConfigurableButtons();
        b();
    }

    public boolean shouldConfigureSaveAsPDFButton() {
        return false;
    }

    public void updateUIAppearance() {
        DocPdfView pdfDocView = getPdfDocView();
        updateSaveUIAppearance();
        updateUndoUIAppearance();
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        if (selectionLimits != null && selectionLimits.getIsActive()) {
            selectionLimits.getIsCaret();
        }
        boolean selectionCanBeDeleted = getDoc().getSelectionCanBeDeleted();
        this.btnHighLight.setEnable(getDoc().getSelectionIsAlterableTextSelection());
        boolean drawMode = pdfDocView.getDrawMode();
        this.btnDrawNew.setChoose(drawMode);
        boolean hasNotSavedInk = ((DocPdfView) getDocView()).hasNotSavedInk();
        EditBtn editBtn = this.btnDeleteNote;
        editBtn.setEnable((drawMode && hasNotSavedInk) || selectionCanBeDeleted);
        boolean z = !drawMode;
        editBtn.setEnable(z);
        this.btnHighLight.setEnable(z);
        c cVar = (c) getDoc();
        if (selectionCanBeDeleted) {
            cVar.n();
        }
        getPdfDocView().onSelectionChanged();
    }

    public void updateUndoUIAppearance() {
        this.btnUndo.setVisibility(8);
        this.btnRedo.setVisibility(8);
    }

    public NUIDocViewPdf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public NUIDocViewPdf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
