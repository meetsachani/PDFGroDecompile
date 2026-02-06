package oOOO0O0O.oO0ooO0;

import com.google.firebase.messaging.Constants;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0O.OooOo00;
import oOOO0O0O.oO0ooO0o.C8749DxDJysLV5r;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C8626OooO0Oo {
    @NotNull
    private static final String defaultDiscriminator = "type";
    @NotNull
    private static final String defaultIndent = "    ";

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0ooO0.Wja3o2vx62, oOOO0O0O.oO0ooO0.OooO0OO] */
    public static C8625OooO0OO HISPj7KHQ7(Function1 function1) {
        C8621HISPj7KHQ7 hISPj7KHQ7 = C8639Wja3o2vx62.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, Constants.MessagePayloadKeys.FROM);
        C8255OooO0o0.OooOOO0(function1, "builderAction");
        C8619BsUTWEAMAI bsUTWEAMAI = new C8619BsUTWEAMAI(hISPj7KHQ7);
        function1.invoke(bsUTWEAMAI);
        C8640cWbN6pumKk HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
        C8752eyd3OXAZgV Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "module");
        ? wja3o2vx62 = new C8639Wja3o2vx62(HISPj7KHQ7, Wja3o2vx62);
        if (!C8255OooO0o0.OooO0o(wja3o2vx62.DxDJysLV5r(), C8749DxDJysLV5r.HISPj7KHQ7())) {
            wja3o2vx62.DxDJysLV5r().HISPj7KHQ7(new OooOo00(wja3o2vx62.eyd3OXAZgV().OooO0o0(), wja3o2vx62.eyd3OXAZgV().DxDJysLV5r()));
        }
        return wja3o2vx62;
    }
}
