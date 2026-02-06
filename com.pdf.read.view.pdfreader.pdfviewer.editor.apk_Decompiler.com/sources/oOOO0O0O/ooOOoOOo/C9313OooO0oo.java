package oOOO0O0O.oOOOOoOO;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import zendesk.belvedere.q;

/* renamed from: oOOO0O0O.oOOOOoOO.OooO0oo  reason: case insensitive filesystem */
public final class C9313OooO0oo {
    public static q HISPj7KHQ7(Context context, Uri uri) {
        String str;
        String str2;
        String str3 = "";
        long j = -1;
        if ("content".equals(uri.getScheme())) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri2 = uri;
            Cursor query = contentResolver.query(uri2, new String[]{"_size", "_display_name"}, (String) null, (String[]) null, (String) null);
            String type = contentResolver.getType(uri2);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        j = query.getLong(query.getColumnIndex("_size"));
                        str3 = query.getString(query.getColumnIndex("_display_name"));
                    }
                } finally {
                    query.close();
                }
            }
            str2 = type;
            str = str3;
        } else {
            Uri uri3 = uri;
            str = str3;
            str2 = str;
        }
        return new q((File) null, uri, uri, str, str2, j, -1, -1);
    }
}
