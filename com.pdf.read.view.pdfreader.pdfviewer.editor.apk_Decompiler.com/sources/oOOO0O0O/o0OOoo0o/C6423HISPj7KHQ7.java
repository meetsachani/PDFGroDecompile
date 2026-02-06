package oOOO0O0O.o0oOoo0O;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOoo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6423HISPj7KHQ7 extends PrintDocumentAdapter {
    @NotNull
    private final Activity activity;
    @NotNull
    private final Uri pdfUri;

    public C6423HISPj7KHQ7(Activity activity2, Uri uri) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(uri, "pdfUri");
        this.activity = activity2;
        this.pdfUri = uri;
    }

    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        C8255OooO0o0.OooOOO0(cancellationSignal, "cancellationSignal");
        C8255OooO0o0.OooOOO0(layoutResultCallback, "callback");
        if (cancellationSignal.isCanceled()) {
            layoutResultCallback.onLayoutCancelled();
            return;
        }
        PrintDocumentInfo build = new PrintDocumentInfo.Builder("document.pdf").setContentType(0).setPageCount(-1).build();
        C8255OooO0o0.OooOO0o(build, "build(...)");
        layoutResultCallback.onLayoutFinished(build, true);
    }

    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        C8255OooO0o0.OooOOO0(parcelFileDescriptor, "destination");
        C8255OooO0o0.OooOOO0(writeResultCallback, "callback");
        try {
            ParcelFileDescriptor openFileDescriptor = this.activity.getContentResolver().openFileDescriptor(this.pdfUri, CampaignEx.JSON_KEY_AD_R);
            C8255OooO0o0.OooOO0(openFileDescriptor);
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                        fileOutputStream.close();
                        fileInputStream.close();
                        openFileDescriptor.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            writeResultCallback.onWriteFailed(e.getMessage());
        }
    }
}
