package oOOO0O0O.o0O00o00;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0O00Ooo.C3682OooOooo;
import oOOO0O0O.o0O00Ooo.C3690Oooo0oO;

public abstract class cWbN6pumKk implements C3682OooOooo {
    private final Context context;
    private final Class<Object> dataClass;

    public cWbN6pumKk(Context context2, Class cls) {
        this.context = context2;
        this.dataClass = cls;
    }

    public final C3681OooOooO OooO00o(C3690Oooo0oO oooo0oO) {
        return new OooO00o(this.context, oooo0oO.eyd3OXAZgV(File.class, this.dataClass), oooo0oO.eyd3OXAZgV(Uri.class, this.dataClass), this.dataClass);
    }
}
