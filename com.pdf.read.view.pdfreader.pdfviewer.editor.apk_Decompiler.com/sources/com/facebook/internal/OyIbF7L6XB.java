package com.facebook.internal;

import java.io.File;
import java.io.FilenameFilter;
import org.jetbrains.annotations.NotNull;

public abstract class OyIbF7L6XB {
    @NotNull
    private static final String FILE_NAME_PREFIX = "buffer";
    @NotNull
    private static final FilenameFilter filterExcludeBufferFiles = new SJowARcXwM(0);
    @NotNull
    private static final FilenameFilter filterExcludeNonBufferFiles = new SJowARcXwM(1);

    public static void HISPj7KHQ7(File file) {
        File[] listFiles = file.listFiles(filterExcludeNonBufferFiles);
        if (listFiles != null) {
            for (File delete : listFiles) {
                delete.delete();
            }
        }
    }

    public static FilenameFilter Wja3o2vx62() {
        return filterExcludeBufferFiles;
    }
}
