package androidx.media3.datasource;

import java.io.IOException;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;

public final class HttpEngineDataSource$OpenException extends HttpDataSource$HttpDataSourceException {
    public final int httpEngineConnectionStatus;

    public HttpEngineDataSource$OpenException(IOException iOException, OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(iOException, oyIbF7L6XB, i, 1);
        this.httpEngineConnectionStatus = i2;
    }

    public HttpEngineDataSource$OpenException(String str, OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(str, oyIbF7L6XB, i, 1);
        this.httpEngineConnectionStatus = i2;
    }

    public HttpEngineDataSource$OpenException(OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        super(oyIbF7L6XB, i, 1);
        this.httpEngineConnectionStatus = i2;
    }
}
