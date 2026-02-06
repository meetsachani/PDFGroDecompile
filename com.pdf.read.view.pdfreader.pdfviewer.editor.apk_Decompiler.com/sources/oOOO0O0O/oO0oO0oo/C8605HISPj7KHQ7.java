package oOOO0O0O.oO0oo0oo;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8605HISPj7KHQ7 {
    @NotNull
    private List<? extends Annotation> annotations = EmptyList.INSTANCE;
    @NotNull
    private final List<List<Annotation>> elementAnnotations = new ArrayList();
    @NotNull
    private final List<SerialDescriptor> elementDescriptors = new ArrayList();
    @NotNull
    private final List<String> elementNames = new ArrayList();
    @NotNull
    private final List<Boolean> elementOptionality = new ArrayList();
    private boolean isNullable;
    @NotNull
    private final String serialName;
    @NotNull
    private final Set<String> uniqueNames = new HashSet();

    public C8605HISPj7KHQ7(String str) {
        C8255OooO0o0.OooOOO0(str, "serialName");
        this.serialName = str;
    }

    public static void HISPj7KHQ7(C8605HISPj7KHQ7 hISPj7KHQ7, String str, SerialDescriptor serialDescriptor) {
        EmptyList emptyList = EmptyList.INSTANCE;
        hISPj7KHQ7.getClass();
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(emptyList, "annotations");
        if (hISPj7KHQ7.uniqueNames.add(str)) {
            hISPj7KHQ7.elementNames.add(str);
            hISPj7KHQ7.elementDescriptors.add(serialDescriptor);
            hISPj7KHQ7.elementAnnotations.add(emptyList);
            hISPj7KHQ7.elementOptionality.add(false);
            return;
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Element with name '", str, "' is already registered in ");
        OooOOO0.append(hISPj7KHQ7.serialName);
        throw new IllegalArgumentException(OooOOO0.toString().toString());
    }

    public final List BsUTWEAMAI() {
        return this.elementNames;
    }

    public final List DxDJysLV5r() {
        return this.elementDescriptors;
    }

    public final List R7N8DF4OVS() {
        return this.elementOptionality;
    }

    public final List Wja3o2vx62() {
        return this.annotations;
    }

    public final void cWbN6pumKk(List list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.annotations = list;
    }

    public final List eyd3OXAZgV() {
        return this.elementAnnotations;
    }
}
