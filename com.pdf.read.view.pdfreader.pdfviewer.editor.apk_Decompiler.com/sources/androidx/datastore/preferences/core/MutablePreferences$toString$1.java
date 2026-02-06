package androidx.datastore.preferences.core;

import com.ironsource.d9;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class MutablePreferences$toString$1 extends Lambda implements Function1<Map.Entry<C1646Wja3o2vx62, Object>, CharSequence> {
    public static final MutablePreferences$toString$1 INSTANCE = new MutablePreferences$toString$1();

    public MutablePreferences$toString$1() {
        super(1);
    }

    public final CharSequence invoke(Map.Entry<C1646Wja3o2vx62, Object> entry) {
        String str;
        C8255OooO0o0.OooOOO0(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            str = C8179OooO0oO.o0ooOoO((byte[]) value, ", ", d9.i.d, d9.i.e, (C7098Wja3o2vx62) null, 56);
        } else {
            str = String.valueOf(entry.getValue());
        }
        return "  " + entry.getKey().HISPj7KHQ7() + " = " + str;
    }
}
