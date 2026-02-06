package oOOO0O0O.o0Oo0Oo0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OyIbF7L6XB extends SJowARcXwM {
    @Nullable
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    @Nullable
    private FileInputStream inputStream;
    private boolean opened;
    private final ContentResolver resolver;
    @Nullable
    private Uri uri;

    public OyIbF7L6XB(Context context) {
        super(false);
        this.resolver = context.getContentResolver();
    }

    public final void close() {
        this.uri = null;
        try {
            FileInputStream fileInputStream = this.inputStream;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.inputStream = null;
            try {
                AssetFileDescriptor assetFileDescriptor2 = this.assetFileDescriptor;
                if (assetFileDescriptor2 != null) {
                    assetFileDescriptor2.close();
                }
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
            } catch (IOException e) {
                throw new ContentDataSource$ContentDataSourceException(e, 2000);
            } catch (Throwable th) {
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th;
            }
        } catch (IOException e2) {
            throw new ContentDataSource$ContentDataSourceException(e2, 2000);
        } catch (Throwable th2) {
            this.inputStream = null;
            try {
                AssetFileDescriptor assetFileDescriptor3 = this.assetFileDescriptor;
                if (assetFileDescriptor3 != null) {
                    assetFileDescriptor3.close();
                }
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th2;
            } catch (IOException e3) {
                throw new ContentDataSource$ContentDataSourceException(e3, 2000);
            } catch (Throwable th3) {
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th3;
            }
        }
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        AssetFileDescriptor assetFileDescriptor2;
        C4658OooO0oO oooO0oO2 = oooO0oO;
        int i = 2000;
        try {
            Uri uri2 = oooO0oO2.HISPj7KHQ7;
            this.uri = uri2;
            R7N8DF4OVS();
            if ("content".equals(oooO0oO2.HISPj7KHQ7.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptor2 = this.resolver.openTypedAssetFileDescriptor(uri2, "*/*", bundle);
            } else {
                assetFileDescriptor2 = this.resolver.openAssetFileDescriptor(uri2, CampaignEx.JSON_KEY_AD_R);
            }
            this.assetFileDescriptor = assetFileDescriptor2;
            if (assetFileDescriptor2 != null) {
                long length = assetFileDescriptor2.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptor2.getFileDescriptor());
                this.inputStream = fileInputStream;
                int i2 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
                long j = oooO0oO2.R7N8DF4OVS;
                if (i2 == 0 || j <= length) {
                    long startOffset = assetFileDescriptor2.getStartOffset();
                    long j2 = length;
                    long skip = fileInputStream.skip(startOffset + j) - startOffset;
                    if (skip == j) {
                        if (i2 == 0) {
                            FileChannel channel = fileInputStream.getChannel();
                            long size = channel.size();
                            if (size == 0) {
                                this.bytesRemaining = -1;
                            } else {
                                long position = size - channel.position();
                                this.bytesRemaining = position;
                                if (position < 0) {
                                    throw new ContentDataSource$ContentDataSourceException((IOException) null, 2008);
                                }
                            }
                        } else {
                            long j3 = j2 - skip;
                            this.bytesRemaining = j3;
                            if (j3 < 0) {
                                throw new ContentDataSource$ContentDataSourceException((IOException) null, 2008);
                            }
                        }
                        long j4 = oooO0oO2.cWbN6pumKk;
                        int i3 = (j4 > -1 ? 1 : (j4 == -1 ? 0 : -1));
                        if (i3 != 0) {
                            long j5 = this.bytesRemaining;
                            this.bytesRemaining = j5 == -1 ? j4 : Math.min(j5, j4);
                        }
                        this.opened = true;
                        cWbN6pumKk(oooO0oO);
                        return i3 != 0 ? j4 : this.bytesRemaining;
                    }
                    throw new ContentDataSource$ContentDataSourceException((IOException) null, 2008);
                }
                throw new ContentDataSource$ContentDataSourceException((IOException) null, 2008);
            }
            throw new ContentDataSource$ContentDataSourceException(new IOException("Could not open file descriptor for: " + uri2), 2000);
        } catch (ContentDataSource$ContentDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            if (e2 instanceof FileNotFoundException) {
                i = 2005;
            }
            throw new ContentDataSource$ContentDataSourceException(e2, i);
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
                throw new ContentDataSource$ContentDataSourceException(e, 2000);
            }
        }
        FileInputStream fileInputStream = this.inputStream;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        int read = fileInputStream.read(bArr, i, i2);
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
