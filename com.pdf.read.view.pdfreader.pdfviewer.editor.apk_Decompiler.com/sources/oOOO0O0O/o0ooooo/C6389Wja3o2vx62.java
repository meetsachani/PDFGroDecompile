package oOOO0O0O.o0oOoOo;

import android.content.Context;
import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6389Wja3o2vx62 extends PrintDocumentAdapter {
    @NotNull
    private final Context context;
    @Nullable
    private final String pdfFilePath;
    /* access modifiers changed from: private */
    @Nullable
    public PdfRenderer pdfRenderer;

    public C6389Wja3o2vx62(Context context2, String str) {
        this.context = context2;
        this.pdfFilePath = str;
    }

    public final void onFinish() {
        super.onFinish();
        PdfRenderer pdfRenderer2 = this.pdfRenderer;
        if (pdfRenderer2 != null) {
            pdfRenderer2.close();
        }
    }

    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        C8255OooO0o0.OooOOO0(printAttributes2, "newAttributes");
        C8255OooO0o0.OooOOO0(layoutResultCallback, "callback");
        if (this.pdfRenderer == null) {
            layoutResultCallback.onLayoutFailed("Could not create PdfRenderer");
            return;
        }
        PrintDocumentInfo.Builder builder = new PrintDocumentInfo.Builder("document.pdf");
        PdfRenderer pdfRenderer2 = this.pdfRenderer;
        if (pdfRenderer2 != null) {
            builder.setContentType(0).setPageCount(pdfRenderer2.getPageCount());
        }
        PrintDocumentInfo build = builder.build();
        C8255OooO0o0.OooOO0o(build, "build(...)");
        layoutResultCallback.onLayoutFinished(build, !printAttributes2.equals(printAttributes));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0007, code lost:
        r0 = android.net.Uri.parse(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onStart() {
        /*
            r3 = this;
            super.onStart()
            java.lang.String r0 = r3.pdfFilePath     // Catch:{ IOException -> 0x0025 }
            if (r0 == 0) goto L_0x001a
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch:{ IOException -> 0x0025 }
            if (r0 == 0) goto L_0x001a
            android.content.Context r1 = r3.context     // Catch:{ IOException -> 0x0025 }
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch:{ IOException -> 0x0025 }
            java.lang.String r2 = "r"
            android.os.ParcelFileDescriptor r0 = r1.openFileDescriptor(r0, r2)     // Catch:{ IOException -> 0x0025 }
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            if (r0 == 0) goto L_0x0029
            android.graphics.pdf.PdfRenderer r1 = new android.graphics.pdf.PdfRenderer     // Catch:{ IOException -> 0x0025 }
            r1.<init>(r0)     // Catch:{ IOException -> 0x0025 }
            r3.pdfRenderer = r1     // Catch:{ IOException -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoOo.C6389Wja3o2vx62.onStart():void");
    }

    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        C8255OooO0o0.OooOOO0(pageRangeArr, "pages");
        C8255OooO0o0.OooOOO0(parcelFileDescriptor, "destination");
        C8255OooO0o0.OooOOO0(cancellationSignal, "cancellationSignal");
        C8255OooO0o0.OooOOO0(writeResultCallback, "callback");
        if (this.pdfRenderer == null) {
            writeResultCallback.onWriteFailed("No PdfRenderer");
        } else {
            new C6387HISPj7KHQ7(pageRangeArr, this, parcelFileDescriptor, cancellationSignal, writeResultCallback).execute((Params[]) new Void[0]);
        }
    }
}
