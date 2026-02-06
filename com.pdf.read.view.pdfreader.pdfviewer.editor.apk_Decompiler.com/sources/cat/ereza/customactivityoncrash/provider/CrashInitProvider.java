package cat.ereza.customactivityoncrash.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import oOOO0O0O.o00oO00O.C2956Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class CrashInitProvider extends ContentProvider {
    public final int delete(Uri uri, String str, String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }

    public final String getType(Uri uri) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public final Uri insert(Uri uri, ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public final boolean onCreate() {
        C2956Wja3o2vx62.cWbN6pumKk(getContext());
        return false;
    }

    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }
}
