package com.inmobi.media;

import com.ironsource.vc;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

public abstract class N6 {
    public static final boolean a(String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "data");
        C8255OooO0o0.OooOOO0(str3, vc.c.c);
        try {
            a(str3);
            File file = new File(str3);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bytes = str2.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
            return true;
        } catch (IOException | RuntimeException unused) {
            return false;
        }
    }

    public static final void a(String str) {
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        File file = new File(str);
        if (file.exists() && file.delete()) {
            file.getName();
        }
    }
}
