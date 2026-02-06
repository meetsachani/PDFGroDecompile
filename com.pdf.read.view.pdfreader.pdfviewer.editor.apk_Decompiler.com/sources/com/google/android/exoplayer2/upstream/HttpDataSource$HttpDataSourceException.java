package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final C4658OooO0oO dataSpec;
    public final int type;

    @Deprecated
    public HttpDataSource$HttpDataSourceException(C4658OooO0oO oooO0oO, int i) {
        this(oooO0oO, 2000, i);
    }

    private static int assignErrorCode(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(IOException iOException, C4658OooO0oO oooO0oO, int i) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !C5362HISPj7KHQ7.eyd3OXAZgV(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new HttpDataSource$CleartextNotPermittedException(iOException, oooO0oO) : new HttpDataSource$HttpDataSourceException(iOException, oooO0oO, i2, i);
    }

    public HttpDataSource$HttpDataSourceException(C4658OooO0oO oooO0oO, int i, int i2) {
        super(assignErrorCode(i, i2));
        this.dataSpec = oooO0oO;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, C4658OooO0oO oooO0oO, int i) {
        this(str, oooO0oO, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, C4658OooO0oO oooO0oO, int i, int i2) {
        super(str, assignErrorCode(i, i2));
        this.dataSpec = oooO0oO;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, C4658OooO0oO oooO0oO, int i) {
        this(iOException, oooO0oO, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, C4658OooO0oO oooO0oO, int i, int i2) {
        super((Throwable) iOException, assignErrorCode(i, i2));
        this.dataSpec = oooO0oO;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, C4658OooO0oO oooO0oO, int i) {
        this(str, iOException, oooO0oO, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, @Nullable IOException iOException, C4658OooO0oO oooO0oO, int i, int i2) {
        super(str, iOException, assignErrorCode(i, i2));
        this.dataSpec = oooO0oO;
        this.type = i2;
    }
}
