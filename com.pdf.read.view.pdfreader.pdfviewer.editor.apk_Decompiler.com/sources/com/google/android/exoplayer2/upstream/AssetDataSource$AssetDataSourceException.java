package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;

public final class AssetDataSource$AssetDataSourceException extends DataSourceException {
    @Deprecated
    public AssetDataSource$AssetDataSourceException(IOException iOException) {
        super((Throwable) iOException, 2000);
    }

    public AssetDataSource$AssetDataSourceException(@Nullable Throwable th, int i) {
        super(th, i);
    }
}
