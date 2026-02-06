package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.print.pdf.PrintedPdfDocument;
import android.util.SparseIntArray;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOPage;
import com.artifex.solib.SOPageListener;
import com.artifex.solib.SORender;
import com.artifex.solib.o;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

public class PrintHelper {
    public void print(final Context context, final SODoc sODoc) {
        ((PrintManager) context.getSystemService("print")).print("Print Job Name", new PrintDocumentAdapter() {
            /* access modifiers changed from: private */
            public int d;
            /* access modifiers changed from: private */
            public int e;
            /* access modifiers changed from: private */
            public PrintAttributes f;
            private PrintDocumentInfo g;
            /* access modifiers changed from: private */
            public PrintedPdfDocument h = null;
            /* access modifiers changed from: private */
            public boolean i;

            public void onFinish() {
            }

            public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
                if (cancellationSignal.isCanceled()) {
                    layoutResultCallback.onLayoutCancelled();
                    return;
                }
                this.i = bundle.getBoolean("EXTRA_PRINT_PREVIEW");
                float max = (float) Math.max(printAttributes2.getResolution().getHorizontalDpi(), printAttributes2.getResolution().getVerticalDpi());
                int widthMils = (((int) ((((float) printAttributes2.getMediaSize().getWidthMils()) * max) / 1000.0f)) - ((int) ((((float) printAttributes2.getMinMargins().getLeftMils()) * max) / 1000.0f))) - ((int) ((((float) printAttributes2.getMinMargins().getRightMils()) * max) / 1000.0f));
                if (this.d != widthMils) {
                    this.d = widthMils;
                }
                int heightMils = (((int) ((max * ((float) printAttributes2.getMediaSize().getHeightMils())) / 1000.0f)) - ((int) ((((float) printAttributes2.getMinMargins().getTopMils()) * max) / 1000.0f))) - ((int) ((((float) printAttributes2.getMinMargins().getBottomMils()) * max) / 1000.0f));
                if (this.e != heightMils) {
                    this.e = heightMils;
                }
                this.f = printAttributes2;
                try {
                    PrintDocumentInfo build = new PrintDocumentInfo.Builder("PrintJob.pdf").setContentType(0).setPageCount(sODoc.r()).build();
                    this.g = build;
                    layoutResultCallback.onLayoutFinished(build, true);
                } catch (Exception e2) {
                    layoutResultCallback.onLayoutFailed((CharSequence) null);
                    throw new RuntimeException(e2);
                }
            }

            public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
                if (cancellationSignal.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                    return;
                }
                final CancellationSignal cancellationSignal2 = cancellationSignal;
                final PageRange[] pageRangeArr2 = pageRangeArr;
                final ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
                final PrintDocumentAdapter.WriteResultCallback writeResultCallback2 = writeResultCallback;
                new AsyncTask<Void, Void, Void>() {
                    private final SparseIntArray f = new SparseIntArray();

                    /* JADX WARNING: Failed to process nested try/catch */
                    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x00a7 */
                    /* renamed from: a */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public java.lang.Void doInBackground(java.lang.Void... r5) {
                        /*
                            r4 = this;
                            com.artifex.sonui.editor.PrintHelper$1 r5 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r0 = new android.print.pdf.PrintedPdfDocument
                            android.content.Context r1 = r3
                            com.artifex.sonui.editor.PrintHelper$1 r2 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.PrintAttributes r2 = r2.f
                            r0.<init>(r1, r2)
                            android.print.pdf.PrintedPdfDocument unused = r5.h = r0
                            com.artifex.sonui.editor.PrintHelper$1 r5 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r5 = r5.h
                            android.graphics.Rect r5 = r5.getPageContentRect()
                            int r5 = r5.width()
                            float r5 = (float) r5
                            com.artifex.sonui.editor.PrintHelper$1 r0 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            int r0 = r0.d
                            float r0 = (float) r0
                            float r5 = r5 / r0
                            com.artifex.sonui.editor.PrintHelper$1 r0 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r0 = r0.h
                            android.graphics.Rect r0 = r0.getPageContentRect()
                            int r0 = r0.height()
                            float r0 = (float) r0
                            com.artifex.sonui.editor.PrintHelper$1 r1 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            int r1 = r1.e
                            float r1 = (float) r1
                            float r0 = r0 / r1
                            float r5 = java.lang.Math.min(r5, r0)
                            com.artifex.sonui.editor.PrintHelper$1 r0 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            com.artifex.solib.SODoc r0 = r4
                            int r0 = r0.r()
                            r1 = 0
                        L_0x004d:
                            r2 = 0
                            if (r1 >= r0) goto L_0x0083
                            boolean r3 = r4.isCancelled()
                            if (r3 == 0) goto L_0x0057
                            return r2
                        L_0x0057:
                            com.artifex.sonui.editor.PrintHelper$1 r2 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.PageRange[] r3 = r4
                            boolean r2 = r2.a((android.print.PageRange[]) r3, (int) r1)
                            if (r2 == 0) goto L_0x0080
                            android.util.SparseIntArray r2 = r4.f
                            int r3 = r2.size()
                            r2.append(r3, r1)
                            com.artifex.sonui.editor.PrintHelper$1 r2 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r2 = r2.h
                            android.graphics.pdf.PdfDocument$Page r2 = r2.startPage(r1)
                            r4.a(r1, r5, r2)
                            com.artifex.sonui.editor.PrintHelper$1 r3 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r3 = r3.h
                            r3.finishPage(r2)
                        L_0x0080:
                            int r1 = r1 + 1
                            goto L_0x004d
                        L_0x0083:
                            com.artifex.sonui.editor.PrintHelper$1 r5 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this     // Catch:{ IOException -> 0x00a7 }
                            android.print.pdf.PrintedPdfDocument r5 = r5.h     // Catch:{ IOException -> 0x00a7 }
                            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x00a7 }
                            android.os.ParcelFileDescriptor r1 = r5     // Catch:{ IOException -> 0x00a7 }
                            java.io.FileDescriptor r1 = r1.getFileDescriptor()     // Catch:{ IOException -> 0x00a7 }
                            r0.<init>(r1)     // Catch:{ IOException -> 0x00a7 }
                            r5.writeTo(r0)     // Catch:{ IOException -> 0x00a7 }
                            com.artifex.sonui.editor.PrintHelper$1 r5 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this     // Catch:{ IOException -> 0x00a7 }
                            android.util.SparseIntArray r0 = r4.f     // Catch:{ IOException -> 0x00a7 }
                            android.print.PageRange[] r5 = r5.a((android.util.SparseIntArray) r0)     // Catch:{ IOException -> 0x00a7 }
                            android.print.PrintDocumentAdapter$WriteResultCallback r0 = r6     // Catch:{ IOException -> 0x00a7 }
                            r0.onWriteFinished(r5)     // Catch:{ IOException -> 0x00a7 }
                            goto L_0x00ac
                        L_0x00a5:
                            r5 = move-exception
                            goto L_0x00b6
                        L_0x00a7:
                            android.print.PrintDocumentAdapter$WriteResultCallback r5 = r6     // Catch:{ all -> 0x00a5 }
                            r5.onWriteFailed(r2)     // Catch:{ all -> 0x00a5 }
                        L_0x00ac:
                            com.artifex.sonui.editor.PrintHelper$1 r5 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r5 = r5.h
                            r5.close()
                            return r2
                        L_0x00b6:
                            com.artifex.sonui.editor.PrintHelper$1 r0 = com.artifex.sonui.editor.PrintHelper.AnonymousClass1.this
                            android.print.pdf.PrintedPdfDocument r0 = r0.h
                            r0.close()
                            throw r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.PrintHelper.AnonymousClass1.AnonymousClass1.doInBackground(java.lang.Void[]):java.lang.Void");
                    }

                    public void onPreExecute() {
                        cancellationSignal2.setOnCancelListener(new CancellationSignal.OnCancelListener() {
                            public void onCancel() {
                                AnonymousClass1.this.cancel(true);
                            }
                        });
                    }

                    private void a(int i, float f2, PdfDocument.Page page) {
                        Canvas canvas = page.getCanvas();
                        SOPage page2 = sODoc.getPage(i, new SOPageListener() {
                            public void update(RectF rectF) {
                            }
                        });
                        PointF zoomToFitRect = page2.zoomToFitRect(AnonymousClass1.this.d, AnonymousClass1.this.e);
                        double max = (double) Math.max(zoomToFitRect.x, zoomToFitRect.y);
                        float f3 = AnonymousClass1.this.i ? 5.0f : 1.0f;
                        double d2 = (double) f3;
                        Double.isNaN(max);
                        Double.isNaN(d2);
                        Double.isNaN(max);
                        Double.isNaN(d2);
                        Double.isNaN(max);
                        Double.isNaN(d2);
                        double d3 = max / d2;
                        Point sizeAtZoom = page2.sizeAtZoom(d3);
                        Rect rect = new Rect(0, 0, sizeAtZoom.x, sizeAtZoom.y);
                        float f4 = f3 * f2;
                        rect.right = (int) (((float) rect.right) * f4);
                        rect.bottom = (int) (((float) rect.bottom) * f4);
                        SOBitmap sOBitmap = new SOBitmap(sizeAtZoom.x, sizeAtZoom.y);
                        PointF pointF = new PointF(0.0f, 0.0f);
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        SORender a2 = page2.a(d3, pointF, sOBitmap, new o() {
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

                    /* renamed from: a */
                    public void onCancelled(Void voidR) {
                        writeResultCallback2.onWriteCancelled();
                        AnonymousClass1.this.h.close();
                    }
                }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Object[]) null);
            }

            /* access modifiers changed from: private */
            public boolean a(PageRange[] pageRangeArr, int i2) {
                int length = pageRangeArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if (pageRangeArr[i3].getStart() <= i2 && pageRangeArr[i3].getEnd() >= i2) {
                        return true;
                    }
                }
                return false;
            }

            /* access modifiers changed from: private */
            public PageRange[] a(SparseIntArray sparseIntArray) {
                ArrayList arrayList = new ArrayList();
                int size = sparseIntArray.size();
                int i2 = 0;
                while (i2 < size) {
                    int valueAt = sparseIntArray.valueAt(i2);
                    int i3 = valueAt;
                    int i4 = i3;
                    while (i2 < size && i3 - i4 <= 1) {
                        int valueAt2 = sparseIntArray.valueAt(i2);
                        i2++;
                        int i5 = valueAt2;
                        i4 = i3;
                        i3 = i5;
                    }
                    arrayList.add(new PageRange(valueAt, i3));
                    i2++;
                }
                PageRange[] pageRangeArr = new PageRange[arrayList.size()];
                arrayList.toArray(pageRangeArr);
                return pageRangeArr;
            }
        }, (PrintAttributes) null);
    }
}
