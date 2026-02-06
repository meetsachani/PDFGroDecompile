package androidx.datastore.core;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.C1609OooO00o;

final class FileStorage$createConnection$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ File $file;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileStorage$createConnection$2(File file) {
        super(0);
        this.$file = file;
    }

    public final void invoke() {
        int i = C1609OooO00o.HISPj7KHQ7;
        Object Wja3o2vx62 = C1609OooO00o.activeFilesLock;
        File file = this.$file;
        synchronized (Wja3o2vx62) {
            C1609OooO00o.activeFiles.remove(file.getAbsolutePath());
            Unit unit = Unit.INSTANCE;
        }
    }
}
