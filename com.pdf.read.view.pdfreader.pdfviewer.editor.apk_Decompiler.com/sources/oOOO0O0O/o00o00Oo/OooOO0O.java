package oOOO0O0O.o00O00OO;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.RawResourceDataSource$RawResourceDataSourceException;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class OooOO0O extends Wja3o2vx62 {
    private final Context applicationContext;
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private OyIbF7L6XB dataSpec;
    private InputStream inputStream;
    private boolean opened;

    public OooOO0O(Context context) {
        super(false);
        this.applicationContext = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public final void close() {
        this.dataSpec = null;
        try {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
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
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e, 2000);
            } catch (Throwable th) {
                this.assetFileDescriptor = null;
                if (this.opened) {
                    this.opened = false;
                    BsUTWEAMAI();
                }
                throw th;
            }
        } catch (IOException e2) {
            throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e2, 2000);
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
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e3, 2000);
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

    public final long eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        int i;
        Resources resources;
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        this.dataSpec = oyIbF7L6XB2;
        R7N8DF4OVS();
        Context context = this.applicationContext;
        Uri normalizeScheme = oyIbF7L6XB2.HISPj7KHQ7.normalizeScheme();
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, normalizeScheme.getScheme())) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() == 1) {
                try {
                    i = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Resource identifier must be an integer.", (Throwable) null, 1004);
                }
            } else {
                throw new RawResourceDataSource$RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
        } else if (TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resources = context.getResources();
            } else {
                try {
                    resources = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    i = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Resource identifier must be an integer.", (Throwable) null, 1004);
                }
            } else {
                i = resources.getIdentifier(C0810OooO0o.OooO0oo(packageName, ":", path), "raw", (String) null);
                if (i == 0) {
                    throw new RawResourceDataSource$RawResourceDataSourceException("Resource not found.", (Throwable) null, 2005);
                }
            }
        } else {
            throw new RawResourceDataSource$RawResourceDataSourceException("Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", (Throwable) null, 1004);
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i);
            if (openRawResourceFd != null) {
                this.assetFileDescriptor = openRawResourceFd;
                long length = openRawResourceFd.getLength();
                FileInputStream fileInputStream = new FileInputStream(this.assetFileDescriptor.getFileDescriptor());
                this.inputStream = fileInputStream;
                int i2 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
                long j = oyIbF7L6XB2.R7N8DF4OVS;
                if (i2 == 0 || j <= length) {
                    long startOffset = this.assetFileDescriptor.getStartOffset();
                    long skip = fileInputStream.skip(startOffset + j) - startOffset;
                    if (skip == j) {
                        if (i2 == 0) {
                            FileChannel channel = fileInputStream.getChannel();
                            if (channel.size() == 0) {
                                this.bytesRemaining = -1;
                            } else {
                                long size = channel.size() - channel.position();
                                this.bytesRemaining = size;
                                if (size < 0) {
                                    throw new RawResourceDataSource$RawResourceDataSourceException((String) null, (Throwable) null, 2008);
                                }
                            }
                        } else {
                            long j2 = length - skip;
                            this.bytesRemaining = j2;
                            if (j2 < 0) {
                                throw new DataSourceException(2008);
                            }
                        }
                        long j3 = oyIbF7L6XB2.cWbN6pumKk;
                        int i3 = (j3 > -1 ? 1 : (j3 == -1 ? 0 : -1));
                        if (i3 != 0) {
                            long j4 = this.bytesRemaining;
                            this.bytesRemaining = j4 == -1 ? j3 : Math.min(j4, j3);
                        }
                        this.opened = true;
                        cWbN6pumKk(oyIbF7L6XB);
                        return i3 != 0 ? j3 : this.bytesRemaining;
                    }
                    throw new RawResourceDataSource$RawResourceDataSourceException((String) null, (Throwable) null, 2008);
                }
                try {
                    throw new RawResourceDataSource$RawResourceDataSourceException((String) null, (Throwable) null, 2008);
                } catch (RawResourceDataSource$RawResourceDataSourceException e2) {
                    throw e2;
                } catch (IOException e3) {
                    throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e3, 2000);
                }
            } else {
                throw new RawResourceDataSource$RawResourceDataSourceException("Resource is compressed: " + normalizeScheme, (Throwable) null, 2000);
            }
        } catch (Resources.NotFoundException e4) {
            throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e4, 2005);
        }
    }

    public final Uri getUri() {
        OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.HISPj7KHQ7;
        }
        return null;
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
                throw new RawResourceDataSource$RawResourceDataSourceException((String) null, e, 2000);
            }
        }
        InputStream inputStream2 = this.inputStream;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        int read = inputStream2.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.bytesRemaining;
            if (j2 != -1) {
                this.bytesRemaining = j2 - ((long) read);
            }
            DxDJysLV5r(read);
            return read;
        } else if (this.bytesRemaining == -1) {
            return -1;
        } else {
            throw new RawResourceDataSource$RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
    }
}
