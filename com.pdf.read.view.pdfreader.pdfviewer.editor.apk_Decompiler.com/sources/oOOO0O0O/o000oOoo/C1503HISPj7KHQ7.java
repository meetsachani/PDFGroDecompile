package oOOO0O0O.o000OooO;

import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: oOOO0O0O.o000OooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1503HISPj7KHQ7 {
    private static final String LOG_TAG = "AtomicFile";
    private final File mBaseName;
    private final File mLegacyBackupName;
    private final File mNewName;

    public C1503HISPj7KHQ7(File file) {
        this.mBaseName = file;
        this.mNewName = new File(file.getPath() + ".new");
        this.mLegacyBackupName = new File(file.getPath() + ".bak");
    }

    public static void eyd3OXAZgV(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e(LOG_TAG, "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e(LOG_TAG, "Failed to rename " + file + " to " + file2);
        }
    }

    public final FileOutputStream DxDJysLV5r() {
        if (this.mLegacyBackupName.exists()) {
            eyd3OXAZgV(this.mLegacyBackupName, this.mBaseName);
        }
        try {
            return new FileOutputStream(this.mNewName);
        } catch (FileNotFoundException unused) {
            if (this.mNewName.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.mNewName);
                } catch (FileNotFoundException e) {
                    throw new IOException("Failed to create new file " + this.mNewName, e);
                }
            } else {
                throw new IOException("Failed to create directory for " + this.mNewName);
            }
        }
    }

    public final void HISPj7KHQ7(FileOutputStream fileOutputStream) {
        boolean z;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.getFD().sync();
                z = true;
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                Log.e(LOG_TAG, "Failed to sync file output stream");
            }
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                Log.e(LOG_TAG, "Failed to close file output stream", e);
            }
            if (!this.mNewName.delete()) {
                Log.e(LOG_TAG, "Failed to delete new file " + this.mNewName);
            }
        }
    }

    public final void Wja3o2vx62(FileOutputStream fileOutputStream) {
        boolean z;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.getFD().sync();
                z = true;
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                Log.e(LOG_TAG, "Failed to sync file output stream");
            }
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                Log.e(LOG_TAG, "Failed to close file output stream", e);
            }
            eyd3OXAZgV(this.mNewName, this.mBaseName);
        }
    }
}
