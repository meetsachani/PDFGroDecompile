package androidx.media3.datasource;

import java.io.IOException;

public final class AssetDataSource$AssetDataSourceException extends DataSourceException {
    @Deprecated
    public AssetDataSource$AssetDataSourceException(IOException iOException) {
        super((Throwable) iOException, 2000);
    }

    public AssetDataSource$AssetDataSourceException(Throwable th, int i) {
        super(th, i);
    }
}
