package oOOO0O0O.o0O00O;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.HISPj7KHQ7;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O00O0o.OooO0O0;

public final class BsUTWEAMAI implements oOOO0O0O.o0O00O0o.BsUTWEAMAI {
    private static final String TAG = "MediaStoreThumbFetcher";
    private InputStream inputStream;
    private final Uri mediaStoreImageUri;
    private final cWbN6pumKk opener;

    public BsUTWEAMAI(Uri uri, cWbN6pumKk cwbn6pumkk) {
        this.mediaStoreImageUri = uri;
        this.opener = cwbn6pumkk;
    }

    public static BsUTWEAMAI DxDJysLV5r(Context context, Uri uri, R7N8DF4OVS r7n8df4ovs) {
        return new BsUTWEAMAI(uri, new cWbN6pumKk(HISPj7KHQ7.HISPj7KHQ7(context).cWbN6pumKk().BsUTWEAMAI(), r7n8df4ovs, HISPj7KHQ7.HISPj7KHQ7(context).Wja3o2vx62(), context.getContentResolver()));
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    public final Class HISPj7KHQ7() {
        return InputStream.class;
    }

    public final void Wja3o2vx62() {
        InputStream inputStream2 = this.inputStream;
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException unused) {
            }
        }
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            InputStream Wja3o2vx62 = this.opener.Wja3o2vx62(this.mediaStoreImageUri);
            int HISPj7KHQ7 = Wja3o2vx62 != null ? this.opener.HISPj7KHQ7(this.mediaStoreImageUri) : -1;
            if (HISPj7KHQ7 != -1) {
                Wja3o2vx62 = new OooO0O0(Wja3o2vx62, HISPj7KHQ7);
            }
            this.inputStream = Wja3o2vx62;
            dxDJysLV5r.OyIbF7L6XB(Wja3o2vx62);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to find thumbnail file", e);
            }
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
