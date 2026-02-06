package androidx.media3.datasource;

import java.io.IOException;

public class ContentDataSource$ContentDataSourceException extends DataSourceException {
    @Deprecated
    public ContentDataSource$ContentDataSourceException(IOException iOException) {
        this(iOException, 2000);
    }

    public ContentDataSource$ContentDataSourceException(IOException iOException, int i) {
        super((Throwable) iOException, i);
    }
}
