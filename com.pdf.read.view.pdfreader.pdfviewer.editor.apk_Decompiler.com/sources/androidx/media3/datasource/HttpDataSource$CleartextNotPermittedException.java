package androidx.media3.datasource;

import java.io.IOException;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;

public final class HttpDataSource$CleartextNotPermittedException extends HttpDataSource$HttpDataSourceException {
    public HttpDataSource$CleartextNotPermittedException(IOException iOException, OyIbF7L6XB oyIbF7L6XB) {
        super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, oyIbF7L6XB, 2007, 1);
    }
}
