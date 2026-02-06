package oOOO0O0O.oO0ooO00;

import java.util.ArrayList;
import java.util.Collection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8643DxDJysLV5r extends C8656OooOO0o {
    @NotNull
    private final SerialDescriptor descriptor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8643DxDJysLV5r(KSerializer kSerializer) {
        super(kSerializer);
        C8255OooO0o0.OooOOO0(kSerializer, "element");
        SerialDescriptor descriptor2 = kSerializer.getDescriptor();
        C8255OooO0o0.OooOOO0(descriptor2, "elementDesc");
        this.descriptor = new C8707eyd3OXAZgV(descriptor2, 1);
    }

    public final Object HISPj7KHQ7() {
        return new ArrayList();
    }

    public final void OyIbF7L6XB(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        arrayList.add(i, obj2);
    }

    public final Object SJowARcXwM(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        return arrayList;
    }

    public final int Wja3o2vx62(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        return arrayList.size();
    }

    public final Object cWbN6pumKk(Object obj) {
        C8255OooO0o0.OooOOO0((Object) null, "<this>");
        return new ArrayList((Collection) null);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
