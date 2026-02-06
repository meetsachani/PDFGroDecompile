package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.preferences.core.eyd3OXAZgV;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import oOOO0O0O.o000o0OO.C1606BsUTWEAMAI;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.o000o0Oo.C1627HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOOO.C8278Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public final class Wja3o2vx62 implements C8278Wja3o2vx62 {
    private volatile C1625cWbN6pumKk INSTANCE;
    private final C1627HISPj7KHQ7 corruptionHandler;
    private final Object lock = new Object();
    /* access modifiers changed from: private */
    public final String name;
    private final Function1<Context, List<C1606BsUTWEAMAI>> produceMigrations;
    private final C8365OooOo0 scope;

    public Wja3o2vx62(String str, C1627HISPj7KHQ7 hISPj7KHQ7, Function1 function1, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(function1, "produceMigrations");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.name = str;
        this.corruptionHandler = hISPj7KHQ7;
        this.produceMigrations = function1;
        this.scope = oooOo0;
    }

    public final Object getValue(Object obj, KProperty kProperty) {
        C1625cWbN6pumKk cwbn6pumkk;
        Context context = (Context) obj;
        C8255OooO0o0.OooOOO0(context, "thisRef");
        C8255OooO0o0.OooOOO0(kProperty, "property");
        C1625cWbN6pumKk cwbn6pumkk2 = this.INSTANCE;
        if (cwbn6pumkk2 != null) {
            return cwbn6pumkk2;
        }
        synchronized (this.lock) {
            try {
                if (this.INSTANCE == null) {
                    Context applicationContext = context.getApplicationContext();
                    C1627HISPj7KHQ7 hISPj7KHQ7 = this.corruptionHandler;
                    Function1<Context, List<C1606BsUTWEAMAI>> function1 = this.produceMigrations;
                    C8255OooO0o0.OooOO0o(applicationContext, "applicationContext");
                    this.INSTANCE = eyd3OXAZgV.HISPj7KHQ7(hISPj7KHQ7, function1.invoke(applicationContext), this.scope, new PreferenceDataStoreSingletonDelegate$getValue$1$1(applicationContext, this));
                }
                cwbn6pumkk = this.INSTANCE;
                C8255OooO0o0.OooOO0(cwbn6pumkk);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cwbn6pumkk;
    }
}
