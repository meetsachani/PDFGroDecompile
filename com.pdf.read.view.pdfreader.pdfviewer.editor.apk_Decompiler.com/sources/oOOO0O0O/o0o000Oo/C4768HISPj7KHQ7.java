package oOOO0O0O.o0o000oo;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: oOOO0O0O.o0o000oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4768HISPj7KHQ7 implements FilenameFilter {
    public final /* synthetic */ String HISPj7KHQ7;

    public /* synthetic */ C4768HISPj7KHQ7(String str) {
        this.HISPj7KHQ7 = str;
    }

    public final boolean accept(File file, String str) {
        return str.startsWith(this.HISPj7KHQ7);
    }
}
