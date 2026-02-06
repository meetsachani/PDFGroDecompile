package oOOO0O0O.o00O00OO;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.datasource.AssetDataSource$AssetDataSourceException;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class HISPj7KHQ7 extends Wja3o2vx62 {
    private final AssetManager assetManager;
    private long bytesRemaining;
    private InputStream inputStream;
    private boolean opened;
    private Uri uri;

    public HISPj7KHQ7(Context context) {
        super(false);
        this.assetManager = context.getAssets();
    }

    public final void close() {
        this.uri = null;
        try {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
        } catch (IOException e) {
            throw new AssetDataSource$AssetDataSourceException(e, 2000);
        } catch (Throwable th) {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
            throw th;
        }
    }

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        try {
            Uri uri2 = oyIbF7L6XB.HISPj7KHQ7;
            long j = oyIbF7L6XB.R7N8DF4OVS;
            this.uri = uri2;
            String path = uri2.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            R7N8DF4OVS();
            InputStream open = this.assetManager.open(path, 1);
            this.inputStream = open;
            if (open.skip(j) >= j) {
                long j2 = oyIbF7L6XB.cWbN6pumKk;
                if (j2 != -1) {
                    this.bytesRemaining = j2;
                } else {
                    long available = (long) this.inputStream.available();
                    this.bytesRemaining = available;
                    if (available == 2147483647L) {
                        this.bytesRemaining = -1;
                    }
                }
                this.opened = true;
                cWbN6pumKk(oyIbF7L6XB);
                return this.bytesRemaining;
            }
            throw new AssetDataSource$AssetDataSourceException((Throwable) null, 2008);
        } catch (AssetDataSource$AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSource$AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, (long) i2);
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        }
        InputStream inputStream2 = this.inputStream;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        int read = inputStream2.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.bytesRemaining;
        if (j2 != -1) {
            this.bytesRemaining = j2 - ((long) read);
        }
        DxDJysLV5r(read);
        return read;
    }
}
