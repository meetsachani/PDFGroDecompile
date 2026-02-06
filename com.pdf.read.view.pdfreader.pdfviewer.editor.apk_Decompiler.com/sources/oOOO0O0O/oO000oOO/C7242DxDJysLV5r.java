package oOOO0O0O.oO000oOo;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.ironsource.a4;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO000oOo.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C7242DxDJysLV5r implements MediaScannerConnection.OnScanCompletedListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Context Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ C7242DxDJysLV5r(int i, Context context, Object obj) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = context;
        this.eyd3OXAZgV = obj;
    }

    public final void onScanCompleted(String str, Uri uri) {
        ContentResolver contentResolver;
        Cursor query;
        Context context = this.Wja3o2vx62;
        Object obj = this.eyd3OXAZgV;
        switch (this.HISPj7KHQ7) {
            case 0:
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("application/*");
                intent.putExtra("android.intent.extra.SUBJECT", context.getString(R.string.app_name));
                intent.putExtra("android.intent.extra.STREAM", uri);
                intent.putExtra("android.intent.extra.TEXT", (String) obj);
                intent.addFlags(1);
                context.startActivity(Intent.createChooser(intent, "Share File using"));
                return;
            default:
                Function1 function1 = (Function1) obj;
                if (uri != null) {
                    try {
                        long parseId = ContentUris.parseId(uri);
                        Log.d("MediaScanner", "Media ID: " + parseId);
                        function1.invoke(Long.valueOf(parseId));
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        function1.invoke(null);
                        return;
                    }
                } else {
                    String[] strArr = {"_id"};
                    String[] strArr2 = {str};
                    if (context != null && (contentResolver = context.getContentResolver()) != null && (query = contentResolver.query(MediaStore.Files.getContentUri(a4.e), strArr, "_data=?", strArr2, (String) null)) != null) {
                        Closeable closeable = query;
                        try {
                            Cursor cursor = (Cursor) closeable;
                            if (cursor.moveToFirst()) {
                                function1.invoke(Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("_id"))));
                            } else {
                                function1.invoke(null);
                            }
                            Unit unit = Unit.INSTANCE;
                            C8255OooO0o0.OooOOo0(closeable, (Throwable) null);
                            return;
                        } catch (Throwable th) {
                            C8255OooO0o0.OooOOo0(closeable, th);
                            throw th;
                        }
                    } else {
                        return;
                    }
                }
        }
    }
}
