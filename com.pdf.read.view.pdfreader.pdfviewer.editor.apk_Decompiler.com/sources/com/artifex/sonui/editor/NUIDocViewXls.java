package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListPopupWindow;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.solib.SOSelectionTableRange;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public class NUIDocViewXls extends NUIDocView {
    /* access modifiers changed from: private */
    public int E = -1;
    /* access modifiers changed from: private */
    public boolean G = false;
    /* access modifiers changed from: private */
    public boolean H = false;
    /* access modifiers changed from: private */
    public ListPopupWindow I = null;
    /* access modifiers changed from: private */
    public String J = null;
    private boolean K = false;
    private SOTextView btnFx;

    public NUIDocViewXls(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        final ListPopupWindow listPopupWindow = new ListPopupWindow(activity());
        listPopupWindow.setBackgroundDrawable(activity().getDrawable(R.drawable.sodk_editor_formula_popup));
        listPopupWindow.setModal(true);
        listPopupWindow.setAnchorView(this.btnFx);
        listPopupWindow.setHorizontalOffset(30);
        listPopupWindow.setVerticalOffset(30);
        final ChooseFormulaAdapter chooseFormulaAdapter = new ChooseFormulaAdapter(activity(), str);
        listPopupWindow.setAdapter(chooseFormulaAdapter);
        Point screenSize = Utilities.getScreenSize(getContext());
        listPopupWindow.setContentWidth(screenSize.x / 2);
        int[] iArr = new int[2];
        this.btnFx.getLocationOnScreen(iArr);
        listPopupWindow.setHeight(Math.min(((screenSize.y - Utilities.screenToWindow(iArr, getContext())[1]) - this.btnFx.getHeight()) - 60, a((ListAdapter) chooseFormulaAdapter)));
        listPopupWindow.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                listPopupWindow.dismiss();
                DocExcelView docExcelView = (DocExcelView) NUIDocViewXls.this.getDocView();
                String editText = docExcelView.getEditText();
                String item = chooseFormulaAdapter.getItem(i);
                if (editText == null || editText.isEmpty()) {
                    item = C0810OooO0o.OooO0o(d9.i.f4696b, item);
                }
                docExcelView.insertEditText(item);
                docExcelView.copyEditTextToCell();
            }
        });
        listPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            public void onDismiss() {
                NUIDocViewXls.this.I = null;
                NUIDocViewXls.this.J = null;
            }
        });
        listPopupWindow.show();
        this.I = listPopupWindow;
        this.J = str;
        listPopupWindow.getListView().setDivider((Drawable) null);
        listPopupWindow.getListView().setVerticalScrollBarEnabled(true);
    }

    private void d() {
        ListPopupWindow listPopupWindow = this.I;
        if (listPopupWindow != null) {
            String str = this.J;
            listPopupWindow.dismiss();
            a(str);
        }
    }

    private void e() {
        SOSelectionTableRange selectionTableRange;
        String selectionAsText;
        DocView docView;
        SODoc doc = getDoc();
        if (doc != null && (selectionTableRange = doc.selectionTableRange()) != null && selectionTableRange.rowCount() == 1 && selectionTableRange.columnCount() == 1 && (selectionAsText = doc.getSelectionAsText()) != null && (docView = getDocView()) != null && (docView instanceof DocExcelView)) {
            ((DocExcelView) docView).setEditText(selectionAsText);
        }
    }

    private int getCurrentSheet() {
        DocExcelView docExcelView = (DocExcelView) getDocView();
        if (docExcelView != null) {
            return docExcelView.getCurrentSheet();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void setCurrentSheet(int i) {
        DocExcelView docExcelView;
        if (!(i == getCurrentSheet() || (docExcelView = (DocExcelView) getDocView()) == null)) {
            docExcelView.copyEditTextToCell();
            getDoc().clearSelection();
            docExcelView.setEditText("");
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.excel_sheets_bar);
        int r = getDoc().r();
        int i2 = 0;
        while (i2 < r) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt != null) {
                childAt.setSelected(i2 == i);
                if (r == 1) {
                    ((SheetTab2) childAt).showXView(false);
                }
            }
            i2++;
        }
        ((DocExcelView) getDocView()).setCurrentSheet(i);
        onSelectionChanged();
        setPageNumberText();
    }

    /* access modifiers changed from: private */
    public void setUpSheetBar() {
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.excel_sheets_bar);
        linearLayout.removeAllViews();
        SheetTab2.setEditingEbabled(this.mConfigOptions.c());
        int r = getDoc().r();
        final Activity activity = activity();
        int i = 1;
        while (true) {
            boolean z = false;
            if (i > r) {
                break;
            }
            int i2 = i - 1;
            final String pageTitle = ((DocExcelView) getDocView()).getPageTitle(i2);
            SheetTab2 sheetTab2 = new SheetTab2(activity);
            sheetTab2.setText(pageTitle);
            sheetTab2.setSheetNumber(i2);
            sheetTab2.setOnClickTab(new View.OnClickListener() {
                public void onClick(View view) {
                    NUIDocViewXls.this.a(((SheetTab2) view).getSheetNumber());
                }
            });
            sheetTab2.setOnLongClickTab(new View.OnLongClickListener() {
                public boolean onLongClick(View view) {
                    int sheetNumber = ((SheetTab2) view).getSheetNumber();
                    View childAt = linearLayout.getChildAt(sheetNumber);
                    NUIDocViewXls.this.E = sheetNumber;
                    String str = pageTitle;
                    view.startDragAndDrop(ClipData.newPlainText(str, str), new View.DragShadowBuilder(childAt), (Object) null, 0);
                    return true;
                }
            });
            linearLayout.setOnDragListener(new View.OnDragListener() {
                private int c = -1;

                private void a(int i) {
                    this.c = i;
                    int i2 = 0;
                    while (true) {
                        boolean z = true;
                        if (i2 < linearLayout.getChildCount() - 1) {
                            SheetTab2 sheetTab2 = (SheetTab2) linearLayout.getChildAt(i2);
                            if (i2 != this.c || i2 == NUIDocViewXls.this.E) {
                                z = false;
                            }
                            sheetTab2.setHighlight(z);
                            i2++;
                        } else {
                            return;
                        }
                    }
                }

                public boolean onDrag(View view, DragEvent dragEvent) {
                    int action = dragEvent.getAction();
                    int i = -1;
                    if (action == 2) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < linearLayout.getChildCount() - 1) {
                                SheetTab2 sheetTab2 = (SheetTab2) linearLayout.getChildAt(i2);
                                if (dragEvent.getX() > ((float) sheetTab2.getLeft()) && dragEvent.getX() < ((float) sheetTab2.getRight())) {
                                    i = i2;
                                    break;
                                }
                                i2++;
                            } else {
                                break;
                            }
                        }
                    } else {
                        if (action == 3) {
                            int i3 = this.c;
                            if (!(i3 == -1 || i3 == NUIDocViewXls.this.E)) {
                                NUIDocViewXls.this.getDoc().movePage(NUIDocViewXls.this.E, this.c);
                                NUIDocViewXls.this.setUpSheetBar();
                                NUIDocViewXls.this.setCurrentSheet(this.c);
                                NUIDocViewXls.this.setSearchStart();
                            }
                        } else if (action != 4) {
                            if (!(action == 5 || action == 6)) {
                                return true;
                            }
                        }
                        NUIDocViewXls.this.E = -1;
                    }
                    a(i);
                    return true;
                }
            });
            if (this.mConfigOptions.c()) {
                sheetTab2.setOnClickDelete(new View.OnClickListener() {
                    public void onClick(View view) {
                        SheetTab2 sheetTab2 = (SheetTab2) view;
                        String text = sheetTab2.getText();
                        final int sheetNumber = sheetTab2.getSheetNumber();
                        String string = NUIDocViewXls.this.getContext().getString(R.string.sodk_editor_delete_worksheet_q);
                        Utilities.yesNoMessage(activity, string, NUIDocViewXls.this.getContext().getString(R.string.sodk_editor_do_you_want_to_delete_the_sheet) + text + "\" ?", NUIDocViewXls.this.getContext().getString(R.string.sodk_editor_yes), NUIDocViewXls.this.getContext().getString(R.string.sodk_editor_no), new Runnable() {
                            public void run() {
                                NUIDocViewXls.this.H = true;
                                NUIDocViewXls.this.getDoc().clearSelection();
                                NUIDocViewXls.this.getDoc().deletePage(sheetNumber);
                            }
                        }, (Runnable) null);
                    }
                });
            }
            linearLayout.addView(sheetTab2);
            if (getCurrentSheet() == i2) {
                z = true;
            }
            sheetTab2.setSelected(z);
            i++;
        }
        if (this.mConfigOptions.c()) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) activity().getLayoutInflater().inflate(R.layout.sodk_editor_sheet_tab_plus, linearLayout, false);
            appCompatImageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    NUIDocViewXls.this.G = true;
                    NUIDocViewXls.this.getDoc().addBlankPage(NUIDocViewXls.this.getDoc().r());
                }
            });
            linearLayout.addView(appCompatImageView);
        }
    }

    public void afterFirstLayoutComplete() {
        super.afterFirstLayoutComplete();
        this.btnFx = (SOTextView) createToolbarButton(R.id.fx_button);
    }

    public void clickSheetButton(int i, boolean z) {
        SheetTab2 sheetTab2;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.excel_sheets_bar);
        if (!(linearLayout == null || (sheetTab2 = (SheetTab2) linearLayout.getChildAt(i)) == null)) {
            sheetTab2.performClick();
        }
        if (!z) {
            setSearchStart();
        }
    }

    public void createEditButtons2() {
    }

    public void createInputView() {
    }

    public void createInsertButtons() {
    }

    public DocView createMainView(Activity activity) {
        DocExcelView docExcelView = new DocExcelView(activity);
        if (Utilities.isPhoneDevice(activity)) {
            docExcelView.setScale(1.5f);
        }
        return docExcelView;
    }

    public void doCut() {
        super.doCut();
        ((DocExcelView) getDocView()).setEditText("");
    }

    public void doPaste() {
        super.doPaste();
        SODoc doc = getDoc();
        DocView docView = getDocView();
        if (doc != null && (docView instanceof DocExcelView)) {
            String selectionAsText = doc.getSelectionAsText();
            if (selectionAsText != null) {
                ((DocExcelView) docView).setEditText(selectionAsText);
            } else {
                ((DocExcelView) docView).setEditText("");
            }
        }
    }

    public void doRedo() {
        super.doRedo();
        e();
        this.K = true;
    }

    public void doUndo() {
        super.doUndo();
        e();
        this.K = true;
    }

    public DocumentType documentType() {
        return DocumentType.EXCEL;
    }

    public void focusInputView() {
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.app_color, getContext());
    }

    public int getLayoutId() {
        return R.layout.document_view_excel;
    }

    public String getPageNumberText() {
        return String.format(getContext().getString(R.string.sodk_editor_sheet_d_of_d), new Object[]{Integer.valueOf(getCurrentSheet() + 1), Integer.valueOf(getPageCount())});
    }

    public void handleStartPage() {
        if (getStartPage() > 0 && getPageCount() >= getStartPage()) {
            setCurrentSheet(getStartPage() - 1);
            setStartPage(0);
        }
    }

    public void onAlignOptionsButton(View view) {
        new AlignmentDialog(getContext(), getDoc(), view).show();
    }

    public void onClick(View view) {
        super.onClick(view);
        if (view == this.btnFx) {
            onClickFunctionButton(view);
        }
    }

    public void onClickFunctionButton(View view) {
        Utilities.hideKeyboard(getContext());
        View inflate = View.inflate(getContext(), R.layout.sodk_editor_formula_categories, (ViewGroup) null);
        GridView gridView = (GridView) inflate.findViewById(R.id.grid);
        final ChooseFormulaCategoryAdapter chooseFormulaCategoryAdapter = new ChooseFormulaCategoryAdapter(activity());
        gridView.setAdapter(chooseFormulaCategoryAdapter);
        final NUIPopupWindow nUIPopupWindow = new NUIPopupWindow(inflate, -2, -2);
        nUIPopupWindow.setFocusable(true);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                nUIPopupWindow.dismiss();
                NUIDocViewXls.this.a(chooseFormulaCategoryAdapter.getItem(i));
            }
        });
        nUIPopupWindow.showAsDropDown(view, 30, 30);
    }

    public void onCreatedView(ViewGroup viewGroup) {
        super.onCreatedView(viewGroup);
    }

    public void onDocCompleted() {
        int i;
        int i2;
        super.onDocCompleted();
        setPageCount(getPageCount());
        setUpSheetBar();
        if (this.G) {
            i2 = getDoc().r();
        } else if (!this.H) {
            i2 = getPageCount();
            if (i2 <= 0 || getCurrentSheet() < i2) {
                i = getCurrentSheet();
                setCurrentSheet(i);
                this.G = false;
                this.H = false;
            }
        } else if (getCurrentSheet() == 0) {
            setCurrentSheet(0);
            this.G = false;
            this.H = false;
        } else {
            i2 = getCurrentSheet();
        }
        i = i2 - 1;
        setCurrentSheet(i);
        this.G = false;
        this.H = false;
    }

    public void onFullScreenHide() {
        if (findViewById(R.id.fx_bar) != null) {
            findViewById(R.id.fx_bar).setVisibility(8);
            super.onFullScreenHide();
        }
    }

    public void onOrientationChange() {
        super.onOrientationChange();
        d();
    }

    public void onPageLoaded(int i) {
        setUpSheetBar();
        super.onPageLoaded(i);
    }

    public void onSelectionChanged() {
        super.onSelectionChanged();
        setPageCount(getPageCount());
        if (this.K) {
            setUpSheetBar();
            this.K = false;
        }
    }

    public void onShowKeyboard(final boolean z) {
        DocExcelView docExcelView;
        if (isActivityActive() && getPageCount() > 0) {
            this.keyboardShown = z;
            onShowKeyboardPreventPush();
            DocView docView = getDocView();
            if (docView != null) {
                docView.onShowKeyboard(z);
            }
            if (isLandscapePhone()) {
                showUI(!z);
                if (z) {
                    requestLayout();
                    final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                    viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {
                            viewTreeObserver.removeOnGlobalLayoutListener(this);
                            ((DocExcelView) NUIDocViewXls.this.getDocView()).scrollSelectedCellAboveKeyboard();
                        }
                    });
                }
            } else if (z && (docExcelView = (DocExcelView) getDocView()) != null) {
                docExcelView.scrollSelectedCellAboveKeyboard();
            }
            d();
            final ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
            viewTreeObserver2.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    DocView docView = NUIDocViewXls.this.getDocView();
                    if (docView != null) {
                        docView.onShowKeyboard(z);
                    }
                    NUIDocViewXls.this.layoutNow();
                }
            });
        }
    }

    public void preSave() {
        Log.e(getClass().getSimpleName(), "BANSARI: preSave: ");
        DocExcelView docExcelView = (DocExcelView) getDocView();
        if (docExcelView != null) {
            docExcelView.copyEditTextToCell();
        }
    }

    public void prepareToGoBack() {
        SODocSession session;
        SOFileState fileState;
        Log.e(getClass().getSimpleName(), "BANSARI: prepareToGoBack: ");
        DocView docView = getDocView();
        if (docView != null && ((DocExcelView) docView).copyEditTextToCell() && (session = getSession()) != null && (fileState = session.getFileState()) != null) {
            fileState.setHasChanges(true);
        }
    }

    public void resetInputView() {
    }

    public void setSearchStart() {
        int currentSheet = getCurrentSheet();
        if (currentSheet >= 0) {
            getDoc().a(currentSheet, 0.0f, 0.0f);
        }
    }

    public boolean showKeyboard() {
        return false;
    }

    public void showUI(boolean z) {
        super.showUI(z);
        if (this.mConfigOptions.A() && z && this.mConfigOptions.c() && findViewById(R.id.fx_bar) != null) {
            findViewById(R.id.fx_bar).setVisibility(0);
        }
    }

    public void updateEditUIAppearance() {
        boolean z;
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        boolean z2 = false;
        if (selectionLimits != null) {
            boolean isActive = selectionLimits.getIsActive();
            z = isActive && !selectionLimits.getIsCaret();
            if (isActive) {
                selectionLimits.getIsCaret();
            }
        } else {
            z = false;
        }
        SODoc doc = this.mSession.getDoc();
        Log.e(getClass().getSimpleName(), "BANSARI: updateEditUIAppearance: ");
        if (doc != null) {
            Log.e(getClass().getSimpleName(), "BANSARI: var8: ");
            String selectionAsText = doc.getSelectionAsText();
            Log.e(getClass().getSimpleName(), "BANSARI: selectedText: " + selectionAsText);
            if (TextUtils.isEmpty(doc.getSelectionAsText())) {
                closeEditClick();
            }
        }
        this.btnTextBold.setEnabled(z);
        this.btnTextBold.setSelected(z && doc.getSelectionIsBold());
        this.btnTextItalic.setEnabled(z);
        this.btnTextItalic.setSelected(z && doc.getSelectionIsItalic());
        this.btnTextUnder.setEnabled(z);
        this.btnTextUnder.setSelected(z && doc.getSelectionIsUnderlined());
        this.btnTextStrikeTrough.setEnabled(z);
        EditBtn editBtn = this.btnTextStrikeTrough;
        if (z && doc.getSelectionIsLinethrough()) {
            z2 = true;
        }
        editBtn.setSelected(z2);
    }

    public void updateReviewUIAppearance() {
    }

    public void updateUIAppearance() {
        super.updateUIAppearance();
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        if (selectionLimits != null) {
            boolean isActive = selectionLimits.getIsActive();
            if (!isActive || selectionLimits.getIsCaret()) {
            }
            if (isActive && selectionLimits.getIsCaret()) {
            }
        }
        getDocView().onSelectionChanged();
    }

    public boolean usePagesView() {
        return false;
    }

    private int a(ListAdapter listAdapter) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i = 0;
        int i2 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i3 = 0; i3 < count; i3++) {
            int itemViewType = listAdapter.getItemViewType(i3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(getContext());
            }
            view = listAdapter.getView(i3, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i += view.getMeasuredHeight();
        }
        return i;
    }

    public NUIDocViewXls(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    /* access modifiers changed from: private */
    public void a(int i) {
        setCurrentSheet(i);
    }

    /* access modifiers changed from: private */
    public void a(final String str) {
        ListPopupWindow listPopupWindow = this.I;
        if (listPopupWindow != null) {
            listPopupWindow.dismiss();
        }
        if (getKeyboardHeight() > 0) {
            Utilities.hideKeyboard(getContext());
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    NUIDocViewXls.this.b(str);
                }
            });
            return;
        }
        b(str);
    }

    public NUIDocViewXls(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
