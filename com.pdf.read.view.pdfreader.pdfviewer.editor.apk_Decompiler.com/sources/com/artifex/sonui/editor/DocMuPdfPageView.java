package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.Toast;
import com.artifex.mupdf.fitz.PKCS7Signer;
import com.artifex.mupdf.fitz.PKCS7Verifier;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SODoc;
import com.artifex.solib.c;
import com.artifex.solib.e;
import com.artifex.solib.h;
import com.artifex.sonui.editor.DocPageView;
import com.artifex.sonui.editor.DocView;
import com.artifex.sonui.editor.ListWheelDialog;
import com.artifex.sonui.editor.NUIPKCS7Signer;
import com.artifex.sonui.editor.NUIPKCS7Verifier;
import com.artifex.sonui.editor.PDFFormEditor;
import java.util.HashMap;
import java.util.Map;

public class DocMuPdfPageView extends DocPdfPageView {

    /* renamed from: b  reason: collision with root package name */
    private final String f3791b = "DocPdfPageView";
    private Rect c = new Rect();
    private Paint d = null;
    private Paint e = null;
    private h[] f;
    private Rect[] g;
    private PDFFormEditor h = null;
    /* access modifiers changed from: private */
    public h i = null;
    private int j = -1;
    protected boolean mFullscreen = false;

    public DocMuPdfPageView(Context context, SODoc sODoc) {
        super(context, sODoc);
        Paint paint = new Paint();
        this.d = paint;
        paint.setColor(context.getColor(R.color.sodk_editor_text_highlight_color));
        Paint paint2 = this.d;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.d.setAlpha(getContext().getResources().getInteger(R.integer.sodk_editor_text_highlight_alpha));
        Paint paint3 = new Paint();
        this.e = paint3;
        paint3.setColor(context.getColor(R.color.sodk_editor_form_field_color));
        this.e.setStyle(style);
        this.e.setAlpha(getContext().getResources().getInteger(R.integer.sodk_editor_form_field_alpha));
    }

    private h a(int i2, int i3) {
        this.i = null;
        this.j = -1;
        h[] hVarArr = this.f;
        if (hVarArr != null && hVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                h[] hVarArr2 = this.f;
                if (i4 >= hVarArr2.length) {
                    break;
                }
                h hVar = hVarArr2[i4];
                if (this.g[i4].contains(i2, i3)) {
                    if (hVar.a() != 1) {
                        this.i = hVar;
                        this.j = i4;
                    }
                    return hVar;
                }
                i4++;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void b() {
        h[] hVarArr;
        int i2;
        int i3 = this.j;
        if (i3 >= 0) {
            do {
                int i4 = this.j + 1;
                this.j = i4;
                hVarArr = this.f;
                if (i4 >= hVarArr.length) {
                    this.j = 0;
                }
                i2 = this.j;
                if (i2 == i3) {
                    return;
                }
            } while (hVarArr[i2].a() == 1);
            this.i = this.f[this.j];
            new Handler().post(new Runnable() {
                public void run() {
                    DocMuPdfPageView docMuPdfPageView = DocMuPdfPageView.this;
                    docMuPdfPageView.a(docMuPdfPageView.i, false, (Point) null);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        PDFFormEditor pDFFormEditor = this.h;
        if (pDFFormEditor != null) {
            pDFFormEditor.scrollIntoView();
        }
    }

    public boolean canDoubleTap(int i2, int i3) {
        return ((e) this.mPage).a(screenToPage(new Point(i2, i3)), 12) == -1;
    }

    public void changePage(int i2) {
        super.changePage(i2);
        collectFormFields();
    }

    public void collectFormFields() {
        e eVar = (e) getPage();
        c cVar = (c) getDoc();
        if (eVar != null && cVar != null) {
            h[] o = eVar.o();
            this.f = o;
            if (o != null && o.length > 0) {
                this.g = new Rect[o.length];
                int i2 = 0;
                for (h c2 : o) {
                    this.g[i2] = c2.c();
                    i2++;
                }
            }
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PDFFormEditor pDFFormEditor = this.h;
        if (pDFFormEditor != null && pDFFormEditor.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        a();
        this.i = null;
        this.j = -1;
        return super.dispatchTouchEvent(motionEvent);
    }

    public void drawSearchHighlight(Canvas canvas) {
        Rect a;
        e eVar = (e) getPage();
        if (eVar != null && (a = eVar.a()) != null) {
            Rect pageToView = pageToView(new RectF((float) a.left, (float) a.top, (float) a.right, (float) a.bottom));
            this.c.set(pageToView.left, pageToView.top, pageToView.right, pageToView.bottom);
            canvas.drawRect(this.c, this.d);
        }
    }

    public void drawSelection(Canvas canvas) {
        e eVar;
        h[] hVarArr;
        if (this.mPage != null && (eVar = (e) getPage()) != null) {
            Rect e2 = eVar.e();
            if (e2 != null) {
                Rect pageToView = pageToView(new RectF((float) e2.left, (float) e2.top, (float) e2.right, (float) e2.bottom));
                this.c.set(pageToView.left, pageToView.top, pageToView.right, pageToView.bottom);
                canvas.drawRect(this.c, this.d);
            }
            Rect[] f2 = eVar.f();
            int i2 = 0;
            if (f2 != null && f2.length > 0) {
                for (Rect rect : f2) {
                    this.c.set(rect);
                    Rect rect2 = this.c;
                    pageToView(rect2, rect2);
                    canvas.drawRect(this.c, this.d);
                }
            }
            if (ConfigOptions.a().x() && !this.mFullscreen && (hVarArr = this.f) != null && hVarArr.length > 0) {
                while (true) {
                    h[] hVarArr2 = this.f;
                    if (i2 < hVarArr2.length) {
                        if (!hVarArr2[i2].a(this.i)) {
                            this.c.set(this.g[i2]);
                            Rect rect3 = this.c;
                            pageToView(rect3, rect3);
                            canvas.drawRect(this.c, this.e);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void endRenderPass() {
        super.endRenderPass();
        PDFFormEditor pDFFormEditor = this.h;
        if (pDFFormEditor != null) {
            pDFFormEditor.onRenderComplete();
        }
    }

    public void onFullscreen(boolean z) {
        this.mFullscreen = z;
        if (z) {
            ConfigOptions a = ConfigOptions.a();
            if (a.x() && a.c()) {
                a();
                invalidate();
            }
        }
    }

    public void onReloadFile() {
        dropPage();
        changePage(getPageNumber());
    }

    public boolean onSingleTap(int i2, int i3, boolean z, DocPageView.ExternalLinkListener externalLinkListener) {
        boolean z2;
        int i4;
        ConfigOptions a = ConfigOptions.a();
        ((c) getDoc()).a(-1, -1);
        Point screenToPage = screenToPage(i2, i3);
        if (!a.x() || !a.c()) {
            z2 = true;
        } else {
            z2 = a();
            invalidate();
        }
        if (tryHyperlink(screenToPage, externalLinkListener)) {
            return true;
        }
        if (a.x() && a.c() && z2) {
            h a2 = a(screenToPage.x, screenToPage.y);
            if (a2 != null) {
                a(a2, true, screenToPage);
                return true;
            }
            Utilities.hideKeyboard(getContext());
        }
        if (a.c()) {
            e eVar = (e) this.mPage;
            if (!NUIDocView.currentNUIDocView().isRedactionMode() || !a.z()) {
                int a3 = eVar.a(screenToPage, 0);
                if (a3 < 0) {
                    a3 = eVar.a(screenToPage, 8);
                }
                i4 = a3 < 0 ? eVar.a(screenToPage, -1) : a3;
            } else {
                i4 = eVar.a(screenToPage, 12);
            }
            if (i4 >= 0) {
                eVar.b(i4);
                return true;
            }
        }
        return false;
    }

    public void setOrigin() {
        Rect rect = new Rect();
        rect.set(this.mPageRect);
        int[] iArr = new int[2];
        ((Activity) getContext()).getWindow().getDecorView().getLocationOnScreen(iArr);
        rect.offset(-iArr[0], -iArr[1]);
        this.mRenderOrigin.set((float) rect.left, (float) rect.top);
    }

    public void update(RectF rectF) {
        if (!isFinished() && isShown()) {
            invalidate();
        }
    }

    private void b(h hVar) {
        if (a()) {
            final DocView docView = getDocView();
            docView.setShowKeyboardListener(new DocView.a() {
                public void a(boolean z) {
                    if (z) {
                        DocMuPdfPageView.this.c();
                    }
                }
            });
            PDFFormEditor pDFFormEditor = (PDFFormEditor) ((Activity) getContext()).findViewById(R.id.pdf_form_text_editor_layout);
            this.h = pDFFormEditor;
            pDFFormEditor.start(this, getPageNumber(), (c) getDoc(), docView, hVar, this.g[this.j], new PDFFormEditor.EditorListener() {
                public void onStopped() {
                    docView.setShowKeyboardListener((DocView.a) null);
                    if (DocMuPdfPageView.this.a()) {
                        DocMuPdfPageView.this.b();
                    }
                }
            });
            if (d()) {
                c();
            }
            invalidate();
        }
    }

    private boolean d() {
        return NUIDocView.currentNUIDocView().isKeyboardVisible();
    }

    private void a(final h hVar) {
        String[] d2 = hVar.d();
        String b2 = hVar.b();
        if (d2 != null && d2.length > 0) {
            ListWheelDialog.show(getContext(), d2, b2, new ListWheelDialog.a() {
                public void a() {
                    DocMuPdfPageView.this.invalidate();
                    if (!ListWheelDialog.wasDismissedWithButton() && DocMuPdfPageView.this.a()) {
                        DocMuPdfPageView.this.b();
                    }
                }

                public void a(String str) {
                    hVar.a(str);
                    ((c) DocMuPdfPageView.this.getDoc()).a(DocMuPdfPageView.this.getPageNumber());
                    DocMuPdfPageView.this.invalidate();
                    if (!ListWheelDialog.wasDismissedWithButton() && DocMuPdfPageView.this.a()) {
                        DocMuPdfPageView.this.b();
                    }
                }
            });
            if (d()) {
                c();
            }
            invalidate();
        }
    }

    private void b(h hVar, boolean z) {
        if (a()) {
            final DocView docView = getDocView();
            docView.setShowKeyboardListener(new DocView.a() {
                public void a(boolean z) {
                    if (z) {
                        DocMuPdfPageView.this.c();
                    }
                }
            });
            PDFFormEditor pDFFormEditor = (PDFFormEditor) ((Activity) getContext()).findViewById(R.id.pdf_form_checkbox_editor_layout);
            this.h = pDFFormEditor;
            pDFFormEditor.start(this, getPageNumber(), (c) getDoc(), docView, hVar, this.g[this.j], new PDFFormEditor.EditorListener() {
                public void onStopped() {
                    docView.setShowKeyboardListener((DocView.a) null);
                    if (DocMuPdfPageView.this.a()) {
                        DocMuPdfPageView.this.b();
                    }
                }
            });
            if (z) {
                ((PDFFormCheckboxEditor) this.h).toggle();
            }
            c();
            invalidate();
        }
    }

    private void a(final h hVar, boolean z) {
        if (a()) {
            if (z && ConfigOptions.a().y()) {
                if (!hVar.j()) {
                    final NUIPKCS7Signer signer = Utilities.getSigner((Activity) getContext());
                    if (signer != null) {
                        signer.doSign(new NUIPKCS7Signer.NUIPKCS7SignerListener() {
                            public void onCancel() {
                            }

                            public void onSignatureReady() {
                                boolean a2 = hVar.a((PKCS7Signer) signer);
                                ((c) DocMuPdfPageView.this.getDoc()).a(true);
                                if (!a2) {
                                    onCancel();
                                }
                            }
                        });
                    }
                } else {
                    final NUIPKCS7Verifier verifier = Utilities.getVerifier((Activity) getContext());
                    if (verifier != null) {
                        AnonymousClass4 r0 = new NUIPKCS7Verifier.NUIPKCS7VerifierListener() {
                            public void onInitComplete() {
                                if (!hVar.a((PKCS7Verifier) verifier)) {
                                    onVerifyResult(new HashMap(), -1, 0);
                                }
                            }

                            public void onVerifyResult(Map<String, String> map, int i, int i2) {
                            }
                        };
                        if (hVar.k() > ((c) getDoc()).g()) {
                            Toast.makeText(getContext(), R.string.sodk_editor_unsaved_signatures, 1).show();
                        } else {
                            verifier.doVerify(r0);
                        }
                    }
                }
            }
            c();
            invalidate();
        }
    }

    /* access modifiers changed from: private */
    public void a(h hVar, boolean z, Point point) {
        c cVar = (c) getDoc();
        int a = hVar.a();
        switch (a) {
            case 1:
                if (a() && z && point != null) {
                    ((e) this.mPage).a(point.x, point.y);
                    break;
                }
            case 2:
            case 5:
                b(hVar, z);
                break;
            case 3:
            case 4:
                a(hVar);
                break;
            case 6:
                a(hVar, z);
                break;
            case 7:
                b(hVar);
                break;
            default:
                a();
                Log.i("DocPdfPageView", "editWidget() unsupported widget type: " + a);
                break;
        }
        cVar.a(getPageNumber());
    }

    /* access modifiers changed from: private */
    public boolean a() {
        PDFFormEditor pDFFormEditor = this.h;
        if (pDFFormEditor == null) {
            return true;
        }
        boolean stop = pDFFormEditor.stop();
        if (stop) {
            this.h = null;
            invalidate();
        }
        return stop;
    }
}
