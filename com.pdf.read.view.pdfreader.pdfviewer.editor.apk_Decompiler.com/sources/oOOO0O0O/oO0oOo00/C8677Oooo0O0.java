package oOOO0O0O.oO0ooO00;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo0O0  reason: case insensitive filesystem */
public final class C8677Oooo0O0 extends C8656OooOO0o {
    @NotNull
    private final SerialDescriptor descriptor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8677Oooo0O0(KSerializer kSerializer) {
        super(kSerializer);
        C8255OooO0o0.OooOOO0(kSerializer, "eSerializer");
        SerialDescriptor descriptor2 = kSerializer.getDescriptor();
        C8255OooO0o0.OooOOO0(descriptor2, "elementDesc");
        this.descriptor = new C8707eyd3OXAZgV(descriptor2, 3);
    }

    public final Object HISPj7KHQ7() {
        return new LinkedHashSet();
    }

    public final void OyIbF7L6XB(int i, Object obj, Object obj2) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C8255OooO0o0.OooOOO0(linkedHashSet, "<this>");
        linkedHashSet.add(obj2);
    }

    public final Object SJowARcXwM(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C8255OooO0o0.OooOOO0(linkedHashSet, "<this>");
        return linkedHashSet;
    }

    public final int Wja3o2vx62(Object obj) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
        C8255OooO0o0.OooOOO0(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    public final Object cWbN6pumKk(Object obj) {
        C8255OooO0o0.OooOOO0((Object) null, "<this>");
        return new LinkedHashSet((Collection) null);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
