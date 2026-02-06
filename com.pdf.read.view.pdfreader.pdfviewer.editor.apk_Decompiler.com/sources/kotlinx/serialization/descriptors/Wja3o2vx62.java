package kotlinx.serialization.descriptors;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO00.C8695OooooO0;
import oOOO0O0O.oO0ooO00.C8696OooooOO;

public abstract class Wja3o2vx62 {
    public static final C8695OooooO0 HISPj7KHQ7(String str) {
        if (!OooOO0.o0000Ooo(str)) {
            return C8696OooooOO.HISPj7KHQ7(str);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final HISPj7KHQ7 Wja3o2vx62(String str, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        if (!OooOO0.o0000Ooo(str)) {
            C8605HISPj7KHQ7 hISPj7KHQ7 = new C8605HISPj7KHQ7(str);
            function1.invoke(hISPj7KHQ7);
            return new HISPj7KHQ7(str, OooO0OO.HISPj7KHQ7, hISPj7KHQ7.BsUTWEAMAI().size(), C8179OooO0oO.o000000(serialDescriptorArr), hISPj7KHQ7);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final HISPj7KHQ7 eyd3OXAZgV(String str, C8607OooO0O0 oooO0O0, SerialDescriptor[] serialDescriptorArr, Function1 function1) {
        C8255OooO0o0.OooOOO0(str, "serialName");
        C8255OooO0o0.OooOOO0(function1, "builder");
        if (!(!OooOO0.o0000Ooo(str))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        } else if (!oooO0O0.equals(OooO0OO.HISPj7KHQ7)) {
            C8605HISPj7KHQ7 hISPj7KHQ7 = new C8605HISPj7KHQ7(str);
            function1.invoke(hISPj7KHQ7);
            return new HISPj7KHQ7(str, oooO0O0, hISPj7KHQ7.BsUTWEAMAI().size(), C8179OooO0oO.o000000(serialDescriptorArr), hISPj7KHQ7);
        } else {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
    }
}
