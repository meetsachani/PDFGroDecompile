package oOOO0O0O.oOo00o0o;

import java.io.File;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OO00O.C7758OooOOo0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00o0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9883BsUTWEAMAI implements C7758OooOOo0 {
    final /* synthetic */ List<String> $existingPaths;

    public C9883BsUTWEAMAI(List<String> list) {
        this.$existingPaths = list;
    }

    public boolean matches(@Nullable String str) {
        if (!(str == null || str.length() == 0)) {
            File file = new File(str);
            for (String file2 : this.$existingPaths) {
                File file3 = new File(file2);
                if (file3.equals(file)) {
                    return false;
                }
                String path = file.getPath();
                StringBuilder OooO0oO = OooOOO0.OooO0oO(path, "toExtract.path");
                OooO0oO.append(file3.getPath());
                OooO0oO.append(File.separator);
                if (C8337OooOOo0.o0ooOOo(path, OooO0oO.toString(), false)) {
                    return false;
                }
            }
        }
        return true;
    }
}
