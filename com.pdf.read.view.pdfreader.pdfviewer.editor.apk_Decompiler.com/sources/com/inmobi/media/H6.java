package com.inmobi.media;

import com.ironsource.dc;
import com.ironsource.ko;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

public final class H6 extends C5904l9 {
    public final C6101z6 y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H6(String str, C6101z6 z6Var) {
        super(ko.f4878b, str, (Kc) null, true, (C5810f5) null, dc.L, 64);
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(z6Var, "data");
        this.y = z6Var;
    }

    public static String a(String str) {
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append(10);
            }
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public final void f() {
        super.f();
        this.t = false;
        this.u = false;
        this.x = false;
        try {
            this.l = new JSONObject(a(this.y.a));
        } catch (FileNotFoundException unused) {
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder("File - "), this.y.a, " not found");
            C5919m9 m9Var = new C5919m9();
            m9Var.c = new C5859i9(C5764c4.s, OooO0oO);
            this.n = m9Var;
        } catch (IOException unused2) {
            C5919m9 m9Var2 = new C5919m9();
            m9Var2.c = new C5859i9(C5764c4.s, "IOException while reading file - " + this.y.a);
            this.n = m9Var2;
        } catch (JSONException unused3) {
            C5919m9 m9Var3 = new C5919m9();
            m9Var3.c = new C5859i9(C5764c4.s, "JSON exception while parsing file - " + this.y.a);
            this.n = m9Var3;
        }
    }
}
