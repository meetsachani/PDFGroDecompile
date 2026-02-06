package kotlin.io;

import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

final class TerminateException extends FileSystemException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TerminateException(@NotNull File file) {
        super(file, (File) null, (String) null, 6, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(file, "file");
    }
}
