package oOOO0O0O.oO0ooO0O;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOO  reason: case insensitive filesystem */
public class C8729OooOOO extends HISPj7KHQ7 {
    @NotNull
    private final Map<String, Wja3o2vx62> content = new LinkedHashMap();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8729OooOOO(C8639Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(wja3o2vx62, function1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(function1, "nodeConsumer");
    }

    public Wja3o2vx62 Oooo00o() {
        return new DxDJysLV5r(this.content);
    }

    public void Oooo0O0(String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        this.content.put(str, wja3o2vx62);
    }

    public final Map Oooo0OO() {
        return this.content;
    }

    public final void OyIbF7L6XB(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        if (obj != null || this.HISPj7KHQ7.OyIbF7L6XB()) {
            super.OyIbF7L6XB(serialDescriptor, i, kSerializer, obj);
        }
    }
}
