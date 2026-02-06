package oOOO0O0O.oO0ooO0O;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOOo  reason: case insensitive filesystem */
public final class C8732OooOOOo extends HISPj7KHQ7 {
    @NotNull
    private final ArrayList<Wja3o2vx62> array = new ArrayList<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8732OooOOOo(C8639Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(wja3o2vx62, function1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(function1, "nodeConsumer");
    }

    public final String Oooo00O(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return String.valueOf(i);
    }

    public final Wja3o2vx62 Oooo00o() {
        return new kotlinx.serialization.json.HISPj7KHQ7(this.array);
    }

    public final void Oooo0O0(String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        this.array.add(Integer.parseInt(str), wja3o2vx62);
    }
}
