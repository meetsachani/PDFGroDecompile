package oOOO0O0O.o0O00O;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

public final class eyd3OXAZgV implements R7N8DF4OVS {
    private static final String[] PATH_PROJECTION = {"_data"};
    private static final String PATH_SELECTION = "kind = 1 AND image_id = ?";
    private final ContentResolver contentResolver;

    public eyd3OXAZgV(ContentResolver contentResolver2) {
        this.contentResolver = contentResolver2;
    }

    public final Cursor HISPj7KHQ7(Uri uri) {
        return this.contentResolver.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, PATH_PROJECTION, PATH_SELECTION, new String[]{uri.getLastPathSegment()}, (String) null);
    }
}
