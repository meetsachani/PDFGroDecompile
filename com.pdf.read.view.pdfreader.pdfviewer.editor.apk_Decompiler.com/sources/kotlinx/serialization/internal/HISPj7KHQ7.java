package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO0.C8180OooO0oo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8611SJowARcXwM;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends PluginGeneratedSerialDescriptor {
    @NotNull
    private final C8218SJowARcXwM elementDescriptors$delegate;
    @NotNull
    private final C8607OooO0O0 kind = C8606OooO00o.HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(String str, int i) {
        super(str, (OooOo) null, i);
        C8255OooO0o0.OooOOO0(str, "name");
        this.elementDescriptors$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new EnumDescriptor$elementDescriptors$2(i, str, this));
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        return ((SerialDescriptor[]) this.elementDescriptors$delegate.getValue())[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.getKind() == C8606OooO00o.HISPj7KHQ7 && C8255OooO0o0.OooO0o(SJowARcXwM(), serialDescriptor.SJowARcXwM()) && C8255OooO0o0.OooO0o(C8690OoooOo0.HISPj7KHQ7(this), C8690OoooOo0.HISPj7KHQ7(serialDescriptor));
    }

    public final C8607OooO0O0 getKind() {
        return this.kind;
    }

    public final int hashCode() {
        int hashCode = SJowARcXwM().hashCode();
        C8611SJowARcXwM sJowARcXwM = new C8611SJowARcXwM(this);
        int i = 1;
        while (sJowARcXwM.hasNext()) {
            int i2 = i * 31;
            String str = (String) sJowARcXwM.next();
            i = i2 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i;
    }

    public final String toString() {
        C8180OooO0oo oooO0oo = new C8180OooO0oo(this, 6);
        return OooOO0.o0000O0O(oooO0oo, ", ", SJowARcXwM() + '(', ")", (Function1) null, 56);
    }
}
