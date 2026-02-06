package com.artifex.sonui.editor;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.view.WindowManager;
import com.artifex.solib.SODoc;
import com.artifex.solib.SODocSaveListener;
import com.artifex.solib.a;
import java.util.UUID;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class PrintHelperPdf {
    /* access modifiers changed from: private */
    public static boolean a;

    private static ProgressDialog a(Context context) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        try {
            progressDialog.show();
        } catch (WindowManager.BadTokenException unused) {
        }
        progressDialog.setCancelable(false);
        progressDialog.setIndeterminate(true);
        C3038OoooO.OooOO0o(progressDialog.getWindow(), 0);
        progressDialog.setContentView(R.layout.sodk_editor_wait_spinner);
        return progressDialog;
    }

    public static void setPrinting(boolean z) {
        a = z;
    }

    public void print(final Context context, SODoc sODoc) {
        if (!a) {
            a = true;
            final String str = a.c(context) + "/print/" + UUID.randomUUID() + ".pdf";
            a.c(str);
            a.e(str);
            final ProgressDialog a2 = a(context);
            sODoc.b(str, false, new SODocSaveListener() {
                public void onComplete(int i, int i2) {
                    a2.dismiss();
                    if (i == 0) {
                        AnonymousClass1 r3 = new PrintDocumentAdapter() {
                            public void onFinish() {
                                a.e(str);
                                boolean unused = PrintHelperPdf.a = false;
                            }

                            public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
                                if (cancellationSignal.isCanceled()) {
                                    layoutResultCallback.onLayoutCancelled();
                                } else {
                                    layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder("Name of file").setContentType(0).build(), true);
                                }
                            }

                            /* JADX WARNING: Removed duplicated region for block: B:32:0x004e A[SYNTHETIC, Splitter:B:32:0x004e] */
                            /* JADX WARNING: Removed duplicated region for block: B:37:0x0056 A[Catch:{ IOException -> 0x0052 }] */
                            /* JADX WARNING: Removed duplicated region for block: B:43:0x0061 A[SYNTHETIC, Splitter:B:43:0x0061] */
                            /* JADX WARNING: Removed duplicated region for block: B:50:0x006b A[Catch:{ IOException -> 0x0033 }] */
                            /* JADX WARNING: Removed duplicated region for block: B:52:0x0070 A[Catch:{ IOException -> 0x0033 }] */
                            /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
                            /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public void onWrite(android.print.PageRange[] r4, android.os.ParcelFileDescriptor r5, android.os.CancellationSignal r6, android.print.PrintDocumentAdapter.WriteResultCallback r7) {
                                /*
                                    r3 = this;
                                    r4 = 0
                                    com.artifex.sonui.editor.PrintHelperPdf$1 r6 = com.artifex.sonui.editor.PrintHelperPdf.AnonymousClass1.this     // Catch:{ FileNotFoundException -> 0x0068, Exception -> 0x005e, all -> 0x0049 }
                                    java.lang.String r6 = r0     // Catch:{ FileNotFoundException -> 0x0068, Exception -> 0x005e, all -> 0x0049 }
                                    java.lang.Object r6 = com.artifex.solib.a.f(r6)     // Catch:{ FileNotFoundException -> 0x0068, Exception -> 0x005e, all -> 0x0049 }
                                    java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0046, Exception -> 0x0043, all -> 0x003d }
                                    java.io.FileDescriptor r5 = r5.getFileDescriptor()     // Catch:{ FileNotFoundException -> 0x0046, Exception -> 0x0043, all -> 0x003d }
                                    r0.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0046, Exception -> 0x0043, all -> 0x003d }
                                    r4 = 1024(0x400, float:1.435E-42)
                                    byte[] r4 = new byte[r4]     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                L_0x0016:
                                    int r5 = com.artifex.solib.a.a((java.lang.Object) r6, (byte[]) r4)     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                    if (r5 <= 0) goto L_0x0023
                                    r1 = 0
                                    r0.write(r4, r1, r5)     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                    goto L_0x0016
                                L_0x0021:
                                    r4 = move-exception
                                    goto L_0x0036
                                L_0x0023:
                                    android.print.PageRange r4 = android.print.PageRange.ALL_PAGES     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                    android.print.PageRange[] r4 = new android.print.PageRange[]{r4}     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                    r7.onWriteFinished(r4)     // Catch:{ FileNotFoundException -> 0x003b, Exception -> 0x0039, all -> 0x0021 }
                                    if (r6 == 0) goto L_0x0071
                                    com.artifex.solib.a.a((java.lang.Object) r6)     // Catch:{ IOException -> 0x0033 }
                                    goto L_0x0071
                                L_0x0033:
                                    r4 = move-exception
                                    goto L_0x0075
                                L_0x0036:
                                    r5 = r4
                                    r4 = r0
                                    goto L_0x003e
                                L_0x0039:
                                    r4 = r0
                                    goto L_0x0043
                                L_0x003b:
                                    r4 = r0
                                    goto L_0x0046
                                L_0x003d:
                                    r5 = move-exception
                                L_0x003e:
                                    r2 = r5
                                    r5 = r4
                                    r4 = r6
                                    r6 = r2
                                    goto L_0x004c
                                L_0x0043:
                                    r5 = r4
                                    r4 = r6
                                    goto L_0x005f
                                L_0x0046:
                                    r5 = r4
                                    r4 = r6
                                    goto L_0x0069
                                L_0x0049:
                                    r5 = move-exception
                                    r6 = r5
                                    r5 = r4
                                L_0x004c:
                                    if (r4 == 0) goto L_0x0054
                                    com.artifex.solib.a.a((java.lang.Object) r4)     // Catch:{ IOException -> 0x0052 }
                                    goto L_0x0054
                                L_0x0052:
                                    r4 = move-exception
                                    goto L_0x005a
                                L_0x0054:
                                    if (r5 == 0) goto L_0x005d
                                    r5.close()     // Catch:{ IOException -> 0x0052 }
                                    goto L_0x005d
                                L_0x005a:
                                    r4.printStackTrace()
                                L_0x005d:
                                    throw r6
                                L_0x005e:
                                    r5 = r4
                                L_0x005f:
                                    if (r4 == 0) goto L_0x0064
                                    com.artifex.solib.a.a((java.lang.Object) r4)     // Catch:{ IOException -> 0x0033 }
                                L_0x0064:
                                    if (r5 == 0) goto L_0x0078
                                L_0x0066:
                                    r0 = r5
                                    goto L_0x0071
                                L_0x0068:
                                    r5 = r4
                                L_0x0069:
                                    if (r4 == 0) goto L_0x006e
                                    com.artifex.solib.a.a((java.lang.Object) r4)     // Catch:{ IOException -> 0x0033 }
                                L_0x006e:
                                    if (r5 == 0) goto L_0x0078
                                    goto L_0x0066
                                L_0x0071:
                                    r0.close()     // Catch:{ IOException -> 0x0033 }
                                    goto L_0x0078
                                L_0x0075:
                                    r4.printStackTrace()
                                L_0x0078:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.PrintHelperPdf.AnonymousClass1.AnonymousClass1.onWrite(android.print.PageRange[], android.os.ParcelFileDescriptor, android.os.CancellationSignal, android.print.PrintDocumentAdapter$WriteResultCallback):void");
                            }
                        };
                        ((PrintManager) context.getSystemService("print")).print(Utilities.getApplicationName(context) + " Document", r3, (PrintAttributes) null);
                        return;
                    }
                    String format = String.format(context.getString(R.string.sodk_editor_error_saving_document_code), new Object[]{Integer.valueOf(i2)});
                    Context context = context;
                    Utilities.showMessage((Activity) context, context.getString(R.string.sodk_editor_error), format);
                }
            });
        }
    }
}
