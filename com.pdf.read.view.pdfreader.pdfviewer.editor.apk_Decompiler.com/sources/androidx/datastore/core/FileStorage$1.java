package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FileStorage$1 extends Lambda implements Function1<File, OooO0o> {
    public static final FileStorage$1 INSTANCE = new FileStorage$1();

    public FileStorage$1() {
        super(1);
    }

    public final OooO0o invoke(File file) {
        C8255OooO0o0.OooOOO0(file, "it");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        C8255OooO0o0.OooOO0o(absolutePath, "file.canonicalFile.absolutePath");
        return new OooO0O0(absolutePath);
    }
}
