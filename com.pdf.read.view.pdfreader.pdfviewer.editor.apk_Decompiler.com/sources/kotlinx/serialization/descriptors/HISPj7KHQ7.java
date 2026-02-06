package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8183OooOOo;
import oOOO0O0O.oO0oO0.C8185OooOOoo;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOo00;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0ooO00.C8648OooO0OO;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements SerialDescriptor, C8648OooO0OO {
    @NotNull
    private final C8218SJowARcXwM _hashCode$delegate;
    @NotNull
    private final List<Annotation> annotations;
    @NotNull
    private final List<Annotation>[] elementAnnotations;
    @NotNull
    private final SerialDescriptor[] elementDescriptors;
    @NotNull
    private final String[] elementNames;
    @NotNull
    private final boolean[] elementOptionality;
    private final int elementsCount;
    @NotNull
    private final C8607OooO0O0 kind;
    @NotNull
    private final Map<String, Integer> name2Index;
    @NotNull
    private final String serialName;
    @NotNull
    private final Set<String> serialNames;
    /* access modifiers changed from: private */
    @NotNull
    public final SerialDescriptor[] typeParametersDescriptors;

    public HISPj7KHQ7(String str, C8607OooO0O0 oooO0O0, int i, List list, C8605HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(str, "serialName");
        C8255OooO0o0.OooOOO0(list, "typeParameters");
        this.serialName = str;
        this.kind = oooO0O0;
        this.elementsCount = i;
        this.annotations = hISPj7KHQ7.Wja3o2vx62();
        Iterable BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
        C8255OooO0o0.OooOOO0(BsUTWEAMAI, "<this>");
        HashSet hashSet = new HashSet(C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(BsUTWEAMAI, 12)));
        OooOO0.o0000oOO(BsUTWEAMAI, hashSet);
        this.serialNames = hashSet;
        String[] strArr = (String[]) hISPj7KHQ7.BsUTWEAMAI().toArray(new String[0]);
        this.elementNames = strArr;
        this.elementDescriptors = C8690OoooOo0.Wja3o2vx62(hISPj7KHQ7.DxDJysLV5r());
        this.elementAnnotations = (List[]) hISPj7KHQ7.eyd3OXAZgV().toArray(new List[0]);
        this.elementOptionality = OooOO0.o0000oO0(hISPj7KHQ7.R7N8DF4OVS());
        C8255OooO0o0.OooOOO0(strArr, "<this>");
        C8185OooOOoo oooOOoo = new C8185OooOOoo(new Oooo000(strArr, 20));
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(oooOOoo, 10));
        Iterator it2 = oooOOoo.iterator();
        while (true) {
            OooOo00 oooOo00 = (OooOo00) it2;
            if (oooOo00.hasNext()) {
                C8183OooOOo oooOOo = (C8183OooOOo) oooOo00.next();
                arrayList.add(new Pair(oooOOo.Wja3o2vx62(), Integer.valueOf(oooOOo.HISPj7KHQ7())));
            } else {
                this.name2Index = kotlin.collections.HISPj7KHQ7.OooO0OO(arrayList);
                this.typeParametersDescriptors = C8690OoooOo0.Wja3o2vx62(list);
                this._hashCode$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new SerialDescriptorImpl$_hashCode$2(this));
                return;
            }
        }
    }

    public final String BsUTWEAMAI(int i) {
        return this.elementNames[i];
    }

    public final int DxDJysLV5r() {
        return this.elementsCount;
    }

    public final Set HISPj7KHQ7() {
        return this.serialNames;
    }

    public final boolean OyIbF7L6XB(int i) {
        return this.elementOptionality[i];
    }

    public final List R7N8DF4OVS(int i) {
        return this.elementAnnotations[i];
    }

    public final String SJowARcXwM() {
        return this.serialName;
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        return this.elementDescriptors[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HISPj7KHQ7) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C8255OooO0o0.OooO0o(SJowARcXwM(), serialDescriptor.SJowARcXwM()) && Arrays.equals(this.typeParametersDescriptors, ((HISPj7KHQ7) obj).typeParametersDescriptors) && DxDJysLV5r() == serialDescriptor.DxDJysLV5r()) {
                int DxDJysLV5r = DxDJysLV5r();
                int i = 0;
                while (i < DxDJysLV5r) {
                    if (C8255OooO0o0.OooO0o(cWbN6pumKk(i).SJowARcXwM(), serialDescriptor.cWbN6pumKk(i).SJowARcXwM()) && C8255OooO0o0.OooO0o(cWbN6pumKk(i).getKind(), serialDescriptor.cWbN6pumKk(i).getKind())) {
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        Integer num = this.name2Index.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final List getAnnotations() {
        return this.annotations;
    }

    public final C8607OooO0O0 getKind() {
        return this.kind;
    }

    public final int hashCode() {
        return ((Number) this._hashCode$delegate.getValue()).intValue();
    }

    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return OooOO0.o0000O0O(C6676OooO0o.o0000oo(0, this.elementsCount), ", ", OooOOO0.OooO0OO(new StringBuilder(), this.serialName, '('), ")", new SerialDescriptorImpl$toString$1(this), 24);
    }
}
