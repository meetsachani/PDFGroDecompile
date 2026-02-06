package com.artifex.solib;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;

public class SODoc {
    public final int DocType_DOC = 4;
    public final int DocType_DOCX = 5;
    public final int DocType_Error = -1;
    public final int DocType_Other = 7;
    public final int DocType_PDF = 6;
    public final int DocType_PPT = 2;
    public final int DocType_PPTX = 3;
    public final int DocType_XLS = 0;
    public final int DocType_XLSX = 1;
    private final int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final int f3644b = 1;
    protected int c = 0;
    private final int d = 2;
    private final int e = 3;
    private final int f = 4;
    private final int g = 5;
    private final int h = 6;
    /* access modifiers changed from: private */
    public boolean i;
    private long internal;
    private String j;
    private boolean k;
    private boolean l;
    /* access modifiers changed from: private */
    public p m;
    private int n = 0;
    private int o = 1;
    private ArrayList<SOPage> p = new ArrayList<>();
    private int q = 0;
    private int r = 0;

    public SODoc(long j2) {
        this.internal = j2;
    }

    private native void destroy();

    private native String getSelectionNaturalDimensionsInternal();

    private native void insertImageAtSelection(String str);

    private native void insertImageCenterPage(int i2, String str);

    private native void nativeCloseSearch();

    private native void nativeInsertAutoshapeCenterPage(int i2, String str, String str2, boolean z, float f2, float f3);

    private native int nativeSearch(String str, boolean z, boolean z2);

    private native void nativeSetSearchStart(int i2, float f2, float f3);

    private native int saveToInternal(String str, SODocSaveListener sODocSaveListener);

    private native int saveToPDFInternal(String str, boolean z, SODocSaveListener sODocSaveListener);

    private void searchProgress(int i2, int i3, float f2, float f3, float f4, float f5) {
        final int i4 = i2;
        final int i5 = i3;
        final float f6 = f2;
        final float f7 = f3;
        final float f8 = f4;
        final float f9 = f5;
        SOLib.a((Runnable) new Runnable() {
            public void run() {
                if (i4 != 5) {
                    boolean unused = SODoc.this.i = false;
                }
                int i = i4;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (SODoc.this.m != null) {
                                            SODoc.this.m.d();
                                        }
                                    } else if (SODoc.this.m != null) {
                                        SODoc.this.m.e();
                                    }
                                } else if (SODoc.this.m != null) {
                                    SODoc.this.m.a(i5);
                                }
                            } else if (SODoc.this.m != null) {
                                SODoc.this.m.c();
                            }
                        } else if (SODoc.this.m != null) {
                            SODoc.this.m.b();
                        }
                    } else if (SODoc.this.m != null) {
                        SODoc.this.m.a();
                    }
                } else if (SODoc.this.m != null) {
                    SODoc.this.m.a(i5, new RectF(f6, f7, f8, f9));
                }
            }
        });
    }

    private native void setSelectionListStyle(int i2);

    public void A() {
        setSelectionListStyle(0);
    }

    public void B() {
        setSelectionListStyle(1);
    }

    public void C() {
        setSelectionListStyle(2);
    }

    public void D() {
        setSelectionAlignment(0);
    }

    public void E() {
        setSelectionAlignment(1);
    }

    public void F() {
        setSelectionAlignment(2);
    }

    public void G() {
        setSelectionAlignment(3);
    }

    public void H() {
        if (getSelectionCanBeCopied() && getSelectionCanBeDeleted()) {
            selectionCutToClip();
            this.n = k.b() + 1;
            k.a(getClipboardAsText());
        }
    }

    public void I() {
        if (getSelectionCanBeCopied()) {
            selectionCopyToClip();
            this.n = k.b() + 1;
            k.a(getClipboardAsText());
        }
    }

    public boolean J() {
        return clipboardHasData() || k.c();
    }

    public int K() {
        return this.o;
    }

    public PointF L() {
        PointF pointF = new PointF(0.0f, 0.0f);
        String selectionNaturalDimensionsInternal = getSelectionNaturalDimensionsInternal();
        if (selectionNaturalDimensionsInternal != null) {
            String[] split = selectionNaturalDimensionsInternal.split(",");
            if (split.length == 2) {
                pointF.set(Float.parseFloat(split[0]), Float.parseFloat(split[1]));
            }
        }
        return pointF;
    }

    public void M() {
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            this.p.get(i2).m();
        }
        this.p.clear();
    }

    public void N() {
        if (getSelectionCanBeDeleted()) {
            selectionDelete();
        } else {
            deleteChar();
        }
    }

    public int O() {
        return this.q;
    }

    public int P() {
        return this.r;
    }

    public native void abortLoad();

    public native void acceptTrackedChange();

    public native void addBlankPage(int i2);

    public native void addColumnsLeft();

    public native void addColumnsRight();

    public native void addHighlightAnnotation();

    public native void addRowsAbove();

    public native void addRowsBelow();

    public void b(SOPage sOPage) {
        this.p.remove(sOPage);
    }

    public void c(int i2) {
        this.c = i2;
    }

    public native void cancelSearch();

    public native void clearSelection();

    public native boolean clipboardHasData();

    public native void createInkAnnotation(int i2, SOPoint[] sOPointArr, float f2, int i3);

    public native void createTextAnnotationAt(PointF pointF, int i2);

    public void d(int i2) {
        this.q = i2;
    }

    public native void deleteChar();

    public native void deleteColumns();

    public native void deleteHighlightAnnotation();

    public native void deletePage(int i2);

    public native void deleteRows();

    public native boolean docSupportsReview();

    public native void duplicatePage(int i2);

    public void e(int i2) {
        this.r = i2;
    }

    public native int enumerateToc(SOEnumerateTocListener sOEnumerateTocListener);

    public void finalize() throws Throwable {
        try {
            destroy();
        } finally {
            super.finalize();
        }
    }

    public native String getAuthor();

    public native String[] getBgColorList();

    public native String getClipboardAsText();

    public native int getCurrentEdit();

    public native String getFontList();

    public native boolean getHasBeenModified();

    public native int[] getIndentationLevel();

    public native int getNumEdits();

    public native SOPage getPage(int i2, SOPageListener sOPageListener);

    public native String getSelectedCellFormat();

    public native float getSelectedColumnWidth();

    public native float getSelectedRowHeight();

    public native String getSelectedTrackedChangeAuthor();

    public native String getSelectedTrackedChangeComment();

    public native String getSelectedTrackedChangeDate();

    public native int getSelectedTrackedChangeType();

    public native int getSelectionAlignment();

    public native int getSelectionAlignmentV();

    public native String getSelectionAnnotationAuthor();

    public native String getSelectionAnnotationComment();

    public native String getSelectionAnnotationDate();

    public native SOBitmap getSelectionAsBitmap();

    public native String getSelectionAsText();

    public native boolean getSelectionCanBeAbsolutelyPositioned();

    public native boolean getSelectionCanBeCopied();

    public native boolean getSelectionCanBeDeleted();

    public native boolean getSelectionCanBePasteTarget();

    public native boolean getSelectionCanBeResized();

    public native boolean getSelectionCanBeRotated();

    public native boolean getSelectionCanHaveTextAltered();

    public native String getSelectionFontName();

    public native double getSelectionFontSize();

    public native boolean getSelectionHasAssociatedPopup();

    public native boolean getSelectionIsAlignCenter();

    public native boolean getSelectionIsAlignJustify();

    public native boolean getSelectionIsAlignLeft();

    public native boolean getSelectionIsAlignRight();

    public native boolean getSelectionIsAlterableTextSelection();

    public native boolean getSelectionIsBold();

    public native boolean getSelectionIsItalic();

    public native boolean getSelectionIsLinethrough();

    public native boolean getSelectionIsUnderlined();

    public native int getSelectionLineType();

    public native float getSelectionLineWidth();

    public native boolean getSelectionListStyleIsDecimal();

    public native boolean getSelectionListStyleIsDisc();

    public native float getSelectionRotation();

    public native boolean getShowingTrackedChanges();

    public native boolean getTableCellsMerged();

    public native boolean getTrackingChanges();

    public boolean i() {
        return true;
    }

    public boolean j() {
        return true;
    }

    public void k() {
        destroy();
    }

    public native void movePage(int i2, int i3);

    public native boolean nextTrackedChange();

    public void o() {
        nativeCloseSearch();
        this.i = false;
    }

    public boolean p() {
        return this.i;
    }

    public native boolean previousTrackedChange();

    public native void processKeyCommand(int i2);

    public native boolean providePassword(String str);

    public int q() {
        String str = this.j;
        if (str == null) {
            throw new IllegalArgumentException("No Search Text specified");
        } else if (!this.i) {
            this.i = true;
            try {
                int nativeSearch = nativeSearch(str, this.k, this.l);
                if (nativeSearch != 0) {
                }
                return nativeSearch;
            } finally {
                this.i = false;
            }
        } else {
            throw new IllegalArgumentException("Search already in progess");
        }
    }

    public int r() {
        return this.c;
    }

    public native void rejectTrackedChange();

    public native void selectionCopyToClip();

    public native void selectionCutToClip();

    public native void selectionDelete();

    public native boolean selectionIsAutoshapeOrImage();

    public native boolean selectionIsReviewable();

    public native void selectionPaste(int i2);

    public native SOSelectionTableRange selectionTableRange();

    public native boolean setAuthor(String str);

    public native void setCurrentEdit(int i2);

    public native void setFlowModeInternal(int i2, float f2);

    public native void setIndentationLevel(int i2);

    public native void setSelectedCellFormat(String str);

    public native void setSelectedColumnWidth(float f2);

    public native void setSelectedRowHeight(float f2);

    public native void setSelectionAlignment(int i2);

    public native void setSelectionAlignmentV(int i2);

    public native void setSelectionAnnotationComment(String str);

    public native void setSelectionArrangeBack();

    public native void setSelectionArrangeBackwards();

    public native void setSelectionArrangeForwards();

    public native void setSelectionArrangeFront();

    public native void setSelectionBackgroundColor(String str);

    public native void setSelectionBackgroundTransparent();

    public native void setSelectionFillColor(String str);

    public native void setSelectionFontColor(String str);

    public native void setSelectionFontName(String str);

    public native void setSelectionFontSize(double d2);

    public native void setSelectionIsBold(boolean z);

    public native void setSelectionIsItalic(boolean z);

    public native void setSelectionIsLinethrough(boolean z);

    public native void setSelectionIsUnderlined(boolean z);

    public native void setSelectionLineColor(String str);

    public native void setSelectionLineType(int i2);

    public native void setSelectionLineWidth(float f2);

    public native void setSelectionRotation(float f2);

    public native void setSelectionText(String str, int i2, boolean z);

    public native void setShowingTrackedChanges(boolean z);

    public native void setTableCellsMerged(boolean z);

    public native void setTrackingChanges(boolean z);

    public boolean x() {
        return false;
    }

    public boolean y() {
        return false;
    }

    public String z() {
        return "dd/MM/yyyy HH:mm:ss";
    }

    public void a(int i2, float f2) {
        this.o = i2;
        setFlowModeInternal(i2, f2);
    }

    public void b(String str) {
        if (!this.i) {
            this.j = new String(str);
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void c(boolean z) {
        if (!this.i) {
            this.k = z;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void d(String str) {
        insertImageAtSelection(str);
    }

    public void a(int i2, float f2, float f3) {
        if (!this.i) {
            nativeSetSearchStart(i2, f2, f3);
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void b(String str, boolean z, final SODocSaveListener sODocSaveListener) {
        if (saveToPDFInternal(str, z, new SODocSaveListener() {
            public void onComplete(final int i, final int i2) {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        sODocSaveListener.onComplete(i, i2);
                    }
                });
            }
        }) != 0) {
            throw new OutOfMemoryError();
        }
    }

    public void d(boolean z) {
        if (!this.i) {
            this.l = z;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void a(int i2, String str) {
        insertImageCenterPage(i2, str);
    }

    public void a(int i2, String str, String str2) {
        nativeInsertAutoshapeCenterPage(i2, str, str2, true, 0.0f, 0.0f);
    }

    public void a(Context context, int i2) {
        if (getSelectionCanBePasteTarget() && !selectionIsAutoshapeOrImage()) {
            boolean clipboardHasData = clipboardHasData();
            if (!k.c() || (clipboardHasData && (!clipboardHasData || k.b() <= this.n))) {
                selectionPaste(i2);
            } else {
                setSelectionText(k.b(context), 0, true);
            }
        }
    }

    public void a(SOPage sOPage) {
        this.p.add(sOPage);
    }

    public void a(p pVar) {
        if (!this.i) {
            this.m = pVar;
            return;
        }
        throw new IllegalArgumentException("Search already in progess");
    }

    public void a(String str) {
    }

    public void a(String str, final SODocSaveListener sODocSaveListener) {
        if (saveToInternal(str, new SODocSaveListener() {
            public void onComplete(final int i, final int i2) {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        sODocSaveListener.onComplete(i, i2);
                    }
                });
            }
        }) != 0) {
            throw new OutOfMemoryError();
        }
    }

    public void a(boolean z) {
    }
}
