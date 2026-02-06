package okhttp3.internal.io;

import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.Oooo000;
import org.jetbrains.annotations.NotNull;

public interface FileSystem {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    @NotNull
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class SystemFileSystem implements FileSystem {
            @NotNull
            public C8797OooOooO appendingSink(@NotNull File file) throws FileNotFoundException {
                C8255OooO0o0.OooOOO0(file, "file");
                try {
                    return SJowARcXwM.OooO0O0(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return SJowARcXwM.OooO0O0(file);
                }
            }

            public void delete(@NotNull File file) throws IOException {
                C8255OooO0o0.OooOOO0(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(C8255OooO0o0.OoooOoO(file, "failed to delete "));
                }
            }

            public void deleteContents(@NotNull File file) throws IOException {
                C8255OooO0o0.OooOOO0(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file2 = listFiles[i];
                        i++;
                        if (file2.isDirectory()) {
                            deleteContents(file2);
                        }
                        if (!file2.delete()) {
                            throw new IOException(C8255OooO0o0.OoooOoO(file2, "failed to delete "));
                        }
                    }
                    return;
                }
                throw new IOException(C8255OooO0o0.OoooOoO(file, "not a readable directory: "));
            }

            public boolean exists(@NotNull File file) {
                C8255OooO0o0.OooOOO0(file, "file");
                return file.exists();
            }

            public void rename(@NotNull File file, @NotNull File file2) throws IOException {
                C8255OooO0o0.OooOOO0(file, Constants.MessagePayloadKeys.FROM);
                C8255OooO0o0.OooOOO0(file2, "to");
                delete(file2);
                if (!file.renameTo(file2)) {
                    throw new IOException("failed to rename " + file + " to " + file2);
                }
            }

            @NotNull
            public C8797OooOooO sink(@NotNull File file) throws FileNotFoundException {
                C8255OooO0o0.OooOOO0(file, "file");
                try {
                    return SJowARcXwM.OooOoo(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return SJowARcXwM.OooOoo(file);
                }
            }

            public long size(@NotNull File file) {
                C8255OooO0o0.OooOOO0(file, "file");
                return file.length();
            }

            @NotNull
            public Oooo000 source(@NotNull File file) throws FileNotFoundException {
                C8255OooO0o0.OooOOO0(file, "file");
                return SJowARcXwM.OooOooO(file);
            }

            @NotNull
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private Companion() {
        }
    }

    @NotNull
    C8797OooOooO appendingSink(@NotNull File file) throws FileNotFoundException;

    void delete(@NotNull File file) throws IOException;

    void deleteContents(@NotNull File file) throws IOException;

    boolean exists(@NotNull File file);

    void rename(@NotNull File file, @NotNull File file2) throws IOException;

    @NotNull
    C8797OooOooO sink(@NotNull File file) throws FileNotFoundException;

    long size(@NotNull File file);

    @NotNull
    Oooo000 source(@NotNull File file) throws FileNotFoundException;
}
