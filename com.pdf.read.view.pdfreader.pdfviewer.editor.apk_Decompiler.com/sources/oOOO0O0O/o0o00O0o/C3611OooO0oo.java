package oOOO0O0O.o0O00O0o;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: oOOO0O0O.o0O00O0o.OooO0oo  reason: case insensitive filesystem */
public abstract class C3611OooO0oo implements BsUTWEAMAI {
    private static final String TAG = "LocalUriFetcher";
    private final ContentResolver contentResolver;
    private Object data;
    private final Uri uri;

    public C3611OooO0oo(ContentResolver contentResolver2, Uri uri2) {
        this.contentResolver = contentResolver2;
        this.uri = uri2;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public abstract void DxDJysLV5r(Object obj);

    public abstract Object R7N8DF4OVS(ContentResolver contentResolver2, Uri uri2);

    public final void Wja3o2vx62() {
        Object obj = this.data;
        if (obj != null) {
            try {
                DxDJysLV5r(obj);
            } catch (IOException unused) {
            }
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            Object R7N8DF4OVS = R7N8DF4OVS(this.contentResolver, this.uri);
            this.data = R7N8DF4OVS;
            dxDJysLV5r.OyIbF7L6XB(R7N8DF4OVS);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to open Uri", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
