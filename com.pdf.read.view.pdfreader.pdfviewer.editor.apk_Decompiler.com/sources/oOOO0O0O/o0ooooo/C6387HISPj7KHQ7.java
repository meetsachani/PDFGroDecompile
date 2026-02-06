package oOOO0O0O.o0oOoOo;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.pdf.PdfRenderer;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintDocumentAdapter;
import com.artifex.mupdfdemo.AsyncTask;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6387HISPj7KHQ7 extends AsyncTask {
    public final /* synthetic */ PrintDocumentAdapter.WriteResultCallback BsUTWEAMAI;
    public final /* synthetic */ CancellationSignal DxDJysLV5r;
    public final /* synthetic */ PageRange[] HISPj7KHQ7;
    public final /* synthetic */ C6389Wja3o2vx62 Wja3o2vx62;
    public final /* synthetic */ ParcelFileDescriptor eyd3OXAZgV;

    public C6387HISPj7KHQ7(PageRange[] pageRangeArr, C6389Wja3o2vx62 wja3o2vx62, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        this.HISPj7KHQ7 = pageRangeArr;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = parcelFileDescriptor;
        this.DxDJysLV5r = cancellationSignal;
        this.BsUTWEAMAI = writeResultCallback;
    }

    public final Object doInBackground(Object[] objArr) {
        C6389Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        C8255OooO0o0.OooOOO0((Void[]) objArr, "voids");
        PageRange[] pageRangeArr = this.HISPj7KHQ7;
        int length = pageRangeArr.length;
        int i = 0;
        while (true) {
            PrintDocumentAdapter.WriteResultCallback writeResultCallback = this.BsUTWEAMAI;
            if (i >= length) {
                writeResultCallback.onWriteFinished(pageRangeArr);
                break;
            }
            try {
                PageRange pageRange = pageRangeArr[i];
                C8255OooO0o0.OooOO0(pageRange);
                int start = pageRange.getStart();
                PdfRenderer HISPj7KHQ72 = wja3o2vx62.pdfRenderer;
                C8255OooO0o0.OooOO0(HISPj7KHQ72);
                PdfRenderer.Page openPage = HISPj7KHQ72.openPage(start);
                C8255OooO0o0.OooOO0o(openPage, "openPage(...)");
                Bitmap createBitmap = Bitmap.createBitmap(openPage.getWidth(), openPage.getHeight(), Bitmap.Config.ARGB_8888);
                openPage.render(createBitmap, (Rect) null, (Matrix) null, 2);
                FileOutputStream fileOutputStream = new FileOutputStream(this.eyd3OXAZgV.getFileDescriptor());
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                openPage.close();
                if (this.DxDJysLV5r.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                    PdfRenderer HISPj7KHQ73 = wja3o2vx62.pdfRenderer;
                    if (HISPj7KHQ73 != null) {
                        HISPj7KHQ73.close();
                    }
                } else {
                    i++;
                }
            } catch (IOException e) {
                e.printStackTrace();
                writeResultCallback.onWriteFailed(e.getMessage());
            }
        }
        return null;
    }
}
