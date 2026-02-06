package oOOO0O0O.o0oo00o;

import android.os.AsyncTask;
import android.util.Log;
import com.artifex.mupdfdemo.MuPDFAlert;
import com.artifex.mupdfdemo.MuPDFCore;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o extends AsyncTask {
    public final /* synthetic */ PdfViewActivity HISPj7KHQ7;

    public OooO00o(PdfViewActivity pdfViewActivity) {
        this.HISPj7KHQ7 = pdfViewActivity;
    }

    public final Object doInBackground(Object[] objArr) {
        MuPDFCore OooOo;
        C8255OooO0o0.OooOOO0((Void[]) objArr, "voidArr");
        Log.d("entertainx", "mAlertTask background");
        PdfViewActivity pdfViewActivity = this.HISPj7KHQ7;
        if (pdfViewActivity.mAlertsActive && (OooOo = pdfViewActivity.OooOo()) != null) {
            return OooOo.waitForAlert();
        }
        return null;
    }

    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        MuPDFAlert muPDFAlert = (MuPDFAlert) obj;
    }
}
