package oOOO0O0O.o00OoOo;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import oOOO0O0O.o00Ooo0o.C2621BsUTWEAMAI;
import oOOO0O0O.o00Ooo0o.C2626R7N8DF4OVS;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;

/* renamed from: oOOO0O0O.o00OoOo.OooO0O0  reason: case insensitive filesystem */
public final class C2519OooO0O0 implements C2626R7N8DF4OVS {
    private final String copyFromAssetPath;
    private final File copyFromFile;
    private final Callable<InputStream> copyFromInputStream;
    private final C2626R7N8DF4OVS delegate;

    public C2519OooO0O0(String str, File file, Callable callable, C2626R7N8DF4OVS r7n8df4ovs) {
        this.copyFromAssetPath = str;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.delegate = r7n8df4ovs;
    }

    public final C2629cWbN6pumKk OooOOOO(C2621BsUTWEAMAI bsUTWEAMAI) {
        return new C2518OooO00o(bsUTWEAMAI.HISPj7KHQ7, this.copyFromAssetPath, this.copyFromFile, this.copyFromInputStream, bsUTWEAMAI.eyd3OXAZgV.HISPj7KHQ7, this.delegate.OooOOOO(bsUTWEAMAI));
    }
}
