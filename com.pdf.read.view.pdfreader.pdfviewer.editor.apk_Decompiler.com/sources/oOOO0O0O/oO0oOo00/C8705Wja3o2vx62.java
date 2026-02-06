package oOOO0O0O.oO0ooO00;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.Wja3o2vx62;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0ooO00.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8705Wja3o2vx62 implements KSerializer {
    public abstract KClass HISPj7KHQ7();

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this;
        SerialDescriptor descriptor = wja3o2vx62.getDescriptor();
        C8534HISPj7KHQ7 Wja3o2vx62 = decoder.Wja3o2vx62(descriptor);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object obj = null;
        while (true) {
            int OooO0Oo = Wja3o2vx62.OooO0Oo(wja3o2vx62.getDescriptor());
            if (OooO0Oo != -1) {
                if (OooO0Oo == 0) {
                    ref$ObjectRef.element = Wja3o2vx62.OooO0OO(wja3o2vx62.getDescriptor(), OooO0Oo);
                } else if (OooO0Oo != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) ref$ObjectRef.element;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(OooO0Oo);
                    throw new SerializationException(sb.toString());
                } else {
                    T t = ref$ObjectRef.element;
                    if (t != null) {
                        ref$ObjectRef.element = t;
                        obj = Wja3o2vx62.OooOOO0(wja3o2vx62.getDescriptor(), OooO0Oo, C8275HISPj7KHQ7.OooOoOO(this, Wja3o2vx62, (String) t), (Object) null);
                    } else {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                    }
                }
            } else if (obj != null) {
                Wja3o2vx62.eyd3OXAZgV(descriptor);
                return obj;
            } else {
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) ref$ObjectRef.element)).toString());
            }
        }
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(obj, "value");
        KSerializer OooOoO = C8275HISPj7KHQ7.OooOoO(this, encoder, obj);
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this;
        SerialDescriptor descriptor = wja3o2vx62.getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor);
        Wja3o2vx62.OooOOo0(wja3o2vx62.getDescriptor(), 0, OooOoO.getDescriptor().SJowARcXwM());
        Wja3o2vx62.cWbN6pumKk(wja3o2vx62.getDescriptor(), 1, OooOoO, obj);
        Wja3o2vx62.eyd3OXAZgV(descriptor);
    }
}
