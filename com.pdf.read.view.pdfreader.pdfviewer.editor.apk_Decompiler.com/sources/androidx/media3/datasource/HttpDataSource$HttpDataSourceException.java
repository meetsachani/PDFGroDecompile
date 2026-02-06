package androidx.media3.datasource;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final OyIbF7L6XB dataSpec;
    public final int type;

    @Deprecated
    public HttpDataSource$HttpDataSourceException(OyIbF7L6XB oyIbF7L6XB, int i) {
        this(oyIbF7L6XB, 2000, i);
    }

    private static int assignErrorCode(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public static HttpDataSource$HttpDataSourceException createForIOException(IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !C5362HISPj7KHQ7.eyd3OXAZgV(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new HttpDataSource$CleartextNotPermittedException(iOException, oyIbF7L6XB) : new HttpDataSource$HttpDataSourceException(iOException, oyIbF7L6XB, i2, i);
    }

    public HttpDataSource$HttpDataSourceException(OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(assignErrorCode(i, i2));
        this.dataSpec = oyIbF7L6XB;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, OyIbF7L6XB oyIbF7L6XB, int i) {
        this(str, oyIbF7L6XB, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(str, assignErrorCode(i, i2));
        this.dataSpec = oyIbF7L6XB;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i) {
        this(iOException, oyIbF7L6XB, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super((Throwable) iOException, assignErrorCode(i, i2));
        this.dataSpec = oyIbF7L6XB;
        this.type = i2;
    }

    @Deprecated
    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i) {
        this(str, iOException, oyIbF7L6XB, 2000, i);
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(str, iOException, assignErrorCode(i, i2));
        this.dataSpec = oyIbF7L6XB;
        this.type = i2;
    }
}
