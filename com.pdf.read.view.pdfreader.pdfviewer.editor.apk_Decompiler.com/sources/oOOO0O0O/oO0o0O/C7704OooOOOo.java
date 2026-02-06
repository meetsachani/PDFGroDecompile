package oOOO0O0O.oO0O0O;

import com.ironsource.d9;
import java.util.LinkedHashMap;
import kotlin.text.Regex;
import oOOO0O0O.oO0O0Oo0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.ooOOOoOo.C9958HISPj7KHQ7;
import oOOO0O0O.ooOOOoOo.C9959OooO00o;
import oOOO0O0O.ooOOOoOo.C9961OooO0OO;
import oOOO0O0O.ooOOOoOo.C9962OyIbF7L6XB;
import oOOO0O0O.ooOOOoOo.C9963R7N8DF4OVS;
import oOOO0O0O.ooOOOoOo.C9964SJowARcXwM;
import oOOO0O0O.ooOOOoOo.C9966cWbN6pumKk;
import oOOO0O0O.ooOOOoOo.C9967eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0O.OooOOOo  reason: case insensitive filesystem */
public abstract class C7704OooOOOo {
    @NotNull
    private static final C9966cWbN6pumKk IP_PARSER;
    @NotNull
    private static final C9967eyd3OXAZgV IPv4address;
    @NotNull
    private static final C9967eyd3OXAZgV IPv6address;

    static {
        C9959OooO00o o00oO0o = C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(new C9958HISPj7KHQ7(new C9962OyIbF7L6XB()), new C9961OooO0OO(".")), new C9958HISPj7KHQ7(new C9962OyIbF7L6XB())), new C9961OooO0OO(".")), new C9958HISPj7KHQ7(new C9962OyIbF7L6XB())), new C9961OooO0OO(".")), new C9958HISPj7KHQ7(new C9962OyIbF7L6XB()));
        IPv4address = o00oO0o;
        C9959OooO00o o00oO0o2 = C8259OooOO0O.o00oO0o(C8259OooOO0O.o00oO0o(new C9961OooO0OO(d9.i.d), new C9958HISPj7KHQ7(C8259OooOO0O.OooooOO(C8259OooOO0O.OooooOO(C8259OooOO0O.OooooOO(new C9962OyIbF7L6XB(), new C9964SJowARcXwM('A', 'F')), new C9964SJowARcXwM('a', 'f')), new C9961OooO0OO(":")))), new C9961OooO0OO(d9.i.e));
        IPv6address = o00oO0o2;
        C9963R7N8DF4OVS OooooOO = C8259OooOO0O.OooooOO(o00oO0o, o00oO0o2);
        IP_PARSER = new Wja3o2vx62(new Regex(oOOO0O0O.oOOO0OO0.Wja3o2vx62.o000oOoO(OooooOO, 1, false).Wja3o2vx62()), new LinkedHashMap());
    }

    public static final boolean HISPj7KHQ7(String str) {
        return ((Wja3o2vx62) IP_PARSER).HISPj7KHQ7(str);
    }
}
