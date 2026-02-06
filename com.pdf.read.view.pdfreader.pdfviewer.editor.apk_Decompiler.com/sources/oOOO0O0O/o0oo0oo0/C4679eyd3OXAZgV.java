package oOOO0O0O.o0Oo0Oo0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0Oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4679eyd3OXAZgV extends SJowARcXwM {
    private final AssetManager assetManager;
    private long bytesRemaining;
    @Nullable
    private InputStream inputStream;
    private boolean opened;
    @Nullable
    private Uri uri;

    public C4679eyd3OXAZgV(Context context) {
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

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        try {
            Uri uri2 = oooO0oO.HISPj7KHQ7;
            long j = oooO0oO.R7N8DF4OVS;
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
                long j2 = oooO0oO.cWbN6pumKk;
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
                cWbN6pumKk(oooO0oO);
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
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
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
