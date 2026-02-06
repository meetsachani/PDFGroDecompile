package oOOO0O0O.o0O00Ooo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;

public final class OooOo implements BsUTWEAMAI {
    private static final String[] PROJECTION = {"_data"};
    private final Context context;
    private final Uri uri;

    public OooOo(Context context2, Uri uri2) {
        this.context = context2;
        this.uri = uri2;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        return File.class;
    }

    public final void Wja3o2vx62() {
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        Cursor query = this.context.getContentResolver().query(this.uri, PROJECTION, (String) null, (String[]) null, (String) null);
        String str = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    str = query.getString(query.getColumnIndexOrThrow("_data"));
                }
            } finally {
                query.close();
            }
        }
        if (TextUtils.isEmpty(str)) {
            dxDJysLV5r.DxDJysLV5r(new FileNotFoundException("Failed to find file path for: " + this.uri));
            return;
        }
        dxDJysLV5r.OyIbF7L6XB(new File(str));
    }
}
