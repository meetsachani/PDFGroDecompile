package oOOO0O0O.o0Oo0Oo0;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOOoo  reason: case insensitive filesystem */
public final class C4664OooOOoo extends SJowARcXwM {
    private long bytesRemaining;
    @Nullable
    private RandomAccessFile file;
    private boolean opened;
    @Nullable
    private Uri uri;

    public final void close() {
        this.uri = null;
        try {
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.file = null;
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
        } catch (IOException e) {
            throw new FileDataSource$FileDataSourceException((Throwable) e, 2000);
        } catch (Throwable th) {
            this.file = null;
            if (this.opened) {
                this.opened = false;
                BsUTWEAMAI();
            }
            throw th;
        }
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        Uri uri2 = oooO0oO.HISPj7KHQ7;
        long j = oooO0oO.R7N8DF4OVS;
        this.uri = uri2;
        R7N8DF4OVS();
        int i = 2006;
        try {
            String path = uri2.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, CampaignEx.JSON_KEY_AD_R);
            this.file = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long j2 = oooO0oO.cWbN6pumKk;
                if (j2 == -1) {
                    j2 = this.file.length() - j;
                }
                this.bytesRemaining = j2;
                if (j2 >= 0) {
                    this.opened = true;
                    cWbN6pumKk(oooO0oO);
                    return this.bytesRemaining;
                }
                throw new FileDataSource$FileDataSourceException((String) null, (Throwable) null, 2008);
            } catch (IOException e) {
                throw new FileDataSource$FileDataSourceException((Throwable) e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (!TextUtils.isEmpty(uri2.getQuery()) || !TextUtils.isEmpty(uri2.getFragment())) {
                String path2 = uri2.getPath();
                String query = uri2.getQuery();
                String fragment = uri2.getFragment();
                StringBuilder OooO0oo = OooOOO0.OooO0oo("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
                OooO0oo.append(fragment);
                throw new FileDataSource$FileDataSourceException(OooO0oo.toString(), e2, 1004);
            }
            if (C4650Oooo0o0.HISPj7KHQ7 < 21 || !C4662OooOOo.Wja3o2vx62(e2.getCause())) {
                i = 2005;
            }
            throw new FileDataSource$FileDataSourceException((Throwable) e2, i);
        } catch (SecurityException e3) {
            throw new FileDataSource$FileDataSourceException((Throwable) e3, 2006);
        } catch (RuntimeException e4) {
            throw new FileDataSource$FileDataSourceException((Throwable) e4, 2000);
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
        try {
            RandomAccessFile randomAccessFile = this.file;
            int i3 = C4650Oooo0o0.HISPj7KHQ7;
            int read = randomAccessFile.read(bArr, i, (int) Math.min(j, (long) i2));
            if (read > 0) {
                this.bytesRemaining -= (long) read;
                DxDJysLV5r(read);
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSource$FileDataSourceException((Throwable) e, 2000);
        }
    }
}
