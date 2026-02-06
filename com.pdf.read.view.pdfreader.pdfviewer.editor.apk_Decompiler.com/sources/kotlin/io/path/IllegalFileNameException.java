package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IllegalFileNameException extends FileSystemException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IllegalFileNameException(@NotNull Path path, @Nullable Path path2, @Nullable String str) {
        super(path.toString(), path2 != null ? path2.toString() : null, str);
        C8255OooO0o0.OooOOO0(path, "file");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public IllegalFileNameException(@NotNull Path path) {
        this(path, (Path) null, (String) null);
        C8255OooO0o0.OooOOO0(path, "file");
    }
}
