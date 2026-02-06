package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;

public class FileDataSource$FileDataSourceException extends DataSourceException {
    @Deprecated
    public FileDataSource$FileDataSourceException(Exception exc) {
        super((Throwable) exc, 2000);
    }

    @Deprecated
    public FileDataSource$FileDataSourceException(String str, IOException iOException) {
        super(str, iOException, 2000);
    }

    public FileDataSource$FileDataSourceException(Throwable th, int i) {
        super(th, i);
    }

    public FileDataSource$FileDataSourceException(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th, i);
    }
}
