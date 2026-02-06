package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPage;
import com.artifex.solib.SOPageListener;
import com.artifex.solib.SORender;
import com.artifex.solib.a;
import com.artifex.solib.o;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

public class PrintHelper2 {
    PrintAttributes a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f3865b;
    /* access modifiers changed from: private */
    public int c;

    public void print(final Context context, final SODoc sODoc) {
        final String str = context.getExternalCacheDir() + "/print/" + UUID.randomUUID() + ".pdf";
        ((PrintManager) context.getSystemService("print")).print(Utilities.getApplicationName(context) + " Document", new PrintDocumentAdapter() {
            public void onFinish() {
                try {
                    new File(str).delete();
                } catch (NullPointerException unused) {
                }
            }

            public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
                if (cancellationSignal.isCanceled()) {
                    layoutResultCallback.onLayoutCancelled();
                    return;
                }
                PrintHelper2.this.a = printAttributes2;
                float max = (float) Math.max(printAttributes2.getResolution().getHorizontalDpi(), printAttributes2.getResolution().getVerticalDpi());
                int widthMils = (((int) ((((float) printAttributes2.getMediaSize().getWidthMils()) * max) / 1000.0f)) - ((int) ((((float) printAttributes2.getMinMargins().getLeftMils()) * max) / 1000.0f))) - ((int) ((((float) printAttributes2.getMinMargins().getRightMils()) * max) / 1000.0f));
                if (PrintHelper2.this.f3865b != widthMils) {
                    int unused = PrintHelper2.this.f3865b = widthMils;
                }
                int heightMils = (((int) ((max * ((float) printAttributes2.getMediaSize().getHeightMils())) / 1000.0f)) - ((int) ((((float) printAttributes2.getMinMargins().getTopMils()) * max) / 1000.0f))) - ((int) ((((float) printAttributes2.getMinMargins().getBottomMils()) * max) / 1000.0f));
                if (PrintHelper2.this.c != heightMils) {
                    int unused2 = PrintHelper2.this.c = heightMils;
                }
                new File(str).mkdirs();
                a.e(str);
                PrintHelper2.this.a(context, sODoc, str);
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder("Name of file").setContentType(0).build(), true);
            }

            /* JADX WARNING: type inference failed for: r0v0, types: [java.io.OutputStream] */
            /* JADX WARNING: type inference failed for: r0v1 */
            /* JADX WARNING: type inference failed for: r5v3, types: [java.io.OutputStream] */
            /* JADX WARNING: type inference failed for: r5v5 */
            /* JADX WARNING: type inference failed for: r5v8 */
            /* JADX WARNING: type inference failed for: r0v3, types: [java.io.OutputStream, java.io.FileOutputStream] */
            /* JADX WARNING: type inference failed for: r0v4 */
            /* JADX WARNING: Multi-variable type inference failed */
            /* JADX WARNING: Unknown variable types count: 3 */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onWrite(android.print.PageRange[] r4, android.os.ParcelFileDescriptor r5, android.os.CancellationSignal r6, android.print.PrintDocumentAdapter.WriteResultCallback r7) {
                /*
                    r3 = this;
                    r4 = 0
                    java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ FileNotFoundException | Exception -> 0x004e, all -> 0x003f }
                    java.lang.String r0 = r0     // Catch:{ FileNotFoundException | Exception -> 0x004e, all -> 0x003f }
                    r6.<init>(r0)     // Catch:{ FileNotFoundException | Exception -> 0x004e, all -> 0x003f }
                    java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException | Exception -> 0x003c, all -> 0x0036 }
                    java.io.FileDescriptor r5 = r5.getFileDescriptor()     // Catch:{ FileNotFoundException | Exception -> 0x003c, all -> 0x0036 }
                    r0.<init>(r5)     // Catch:{ FileNotFoundException | Exception -> 0x003c, all -> 0x0036 }
                    r4 = 1024(0x400, float:1.435E-42)
                    byte[] r4 = new byte[r4]     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                L_0x0015:
                    int r5 = r6.read(r4)     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                    if (r5 <= 0) goto L_0x0022
                    r1 = 0
                    r0.write(r4, r1, r5)     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                    goto L_0x0015
                L_0x0020:
                    r4 = move-exception
                    goto L_0x0031
                L_0x0022:
                    android.print.PageRange r4 = android.print.PageRange.ALL_PAGES     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                    android.print.PageRange[] r4 = new android.print.PageRange[]{r4}     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                    r7.onWriteFinished(r4)     // Catch:{ FileNotFoundException | Exception -> 0x0034, all -> 0x0020 }
                    r6.close()     // Catch:{ IOException -> 0x002f }
                    goto L_0x0053
                L_0x002f:
                    r4 = move-exception
                    goto L_0x0057
                L_0x0031:
                    r5 = r4
                    r4 = r0
                    goto L_0x0037
                L_0x0034:
                    r4 = r0
                    goto L_0x003c
                L_0x0036:
                    r5 = move-exception
                L_0x0037:
                    r2 = r5
                    r5 = r4
                    r4 = r6
                    r6 = r2
                    goto L_0x0042
                L_0x003c:
                    r5 = r4
                    r4 = r6
                    goto L_0x004f
                L_0x003f:
                    r5 = move-exception
                    r6 = r5
                    r5 = r4
                L_0x0042:
                    r4.close()     // Catch:{ IOException -> 0x0049 }
                    r5.close()     // Catch:{ IOException -> 0x0049 }
                    goto L_0x004d
                L_0x0049:
                    r4 = move-exception
                    r4.printStackTrace()
                L_0x004d:
                    throw r6
                L_0x004e:
                    r5 = r4
                L_0x004f:
                    r4.close()     // Catch:{ IOException -> 0x002f }
                    r0 = r5
                L_0x0053:
                    r0.close()     // Catch:{ IOException -> 0x002f }
                    goto L_0x005a
                L_0x0057:
                    r4.printStackTrace()
                L_0x005a:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.PrintHelper2.AnonymousClass1.onWrite(android.print.PageRange[], android.os.ParcelFileDescriptor, android.os.CancellationSignal, android.print.PrintDocumentAdapter$WriteResultCallback):void");
            }
        }, (PrintAttributes) null);
    }

    /* access modifiers changed from: private */
    public void a(Context context, SODoc sODoc, String str) {
        PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(context, this.a);
        float min = Math.min(((float) printedPdfDocument.getPageContentRect().width()) / ((float) this.f3865b), ((float) printedPdfDocument.getPageContentRect().height()) / ((float) this.c));
        int r = sODoc.r();
        for (int i = 0; i < r; i++) {
            PdfDocument.Page startPage = printedPdfDocument.startPage(i);
            a(sODoc, i, min, startPage);
            printedPdfDocument.finishPage(startPage);
        }
        try {
            printedPdfDocument.writeTo(new FileOutputStream(new File(str)));
        } catch (IOException unused) {
        } catch (Throwable th) {
            printedPdfDocument.close();
            throw th;
        }
        printedPdfDocument.close();
    }

    private void a(SODoc sODoc, int i, float f, PdfDocument.Page page) {
        Canvas canvas = page.getCanvas();
        float f2 = f * 1.0f;
        canvas.scale(f2, f2);
        SOPage page2 = sODoc.getPage(i, new SOPageListener() {
            public void update(RectF rectF) {
            }
        });
        PointF zoomToFitRect = page2.zoomToFitRect(this.f3865b, this.c);
        double max = (double) Math.max(zoomToFitRect.x, zoomToFitRect.y);
        Point sizeAtZoom = page2.sizeAtZoom(max);
        Rect rect = new Rect(0, 0, sizeAtZoom.x, sizeAtZoom.y);
        SOBitmap sOBitmap = new SOBitmap(sizeAtZoom.x, sizeAtZoom.y);
        PointF pointF = new PointF(0.0f, 0.0f);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        double d = (double) 1.0f;
        Double.isNaN(max);
        Double.isNaN(d);
        Double.isNaN(max);
        Double.isNaN(d);
        Double.isNaN(max);
        Double.isNaN(d);
        SORender a2 = page2.a(max / d, pointF, sOBitmap, new o() {
            public void a(int i) {
                countDownLatch.countDown();
            }
        }, false);
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        canvas.drawBitmap(sOBitmap.a(), (Rect) null, rect, (Paint) null);
        a2.destroy();
        page2.m();
    }
}
