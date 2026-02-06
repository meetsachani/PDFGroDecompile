package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0O.C8729OooOOO;

public abstract class BsUTWEAMAI {
    public static final Wja3o2vx62 HISPj7KHQ7(C8639Wja3o2vx62 wja3o2vx62, Object obj, KSerializer kSerializer) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        new C8729OooOOO(wja3o2vx62, new TreeJsonEncoderKt$writeJson$encoder$1(ref$ObjectRef)).OooO0Oo(kSerializer, obj);
        T t = ref$ObjectRef.element;
        if (t != null) {
            return (Wja3o2vx62) t;
        }
        C8255OooO0o0.Ooooo00("result");
        throw null;
    }
}
