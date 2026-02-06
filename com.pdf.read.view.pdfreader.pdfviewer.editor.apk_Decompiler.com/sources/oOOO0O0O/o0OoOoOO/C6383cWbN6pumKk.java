package oOOO0O0O.o0oOoOOo;

import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o0oOoOOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6383cWbN6pumKk implements MediaScannerConnection.OnScanCompletedListener {
    public final /* synthetic */ Context HISPj7KHQ7;

    public C6383cWbN6pumKk(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final void onScanCompleted(String str, Uri uri) {
        StringBuilder sb = new StringBuilder("https://play.google.com/store/apps/details?id=");
        Context context = this.HISPj7KHQ7;
        sb.append(context.getPackageName());
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/*");
        intent.putExtra("android.intent.extra.SUBJECT", context.getString(R.string.app_name));
        intent.putExtra("android.intent.extra.TITLE", context.getString(R.string.app_name));
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("android.intent.extra.TEXT", context.getString(R.string.sharecontent) + sb.toString());
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_file_using)));
    }
}
