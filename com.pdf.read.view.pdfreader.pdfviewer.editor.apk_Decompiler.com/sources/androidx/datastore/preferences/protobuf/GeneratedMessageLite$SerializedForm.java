package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import oOOO0O0O.o000oOoo.C1672HISPj7KHQ7;
import oOOO0O0O.o000oOoo.C1692OooOo;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1740o000oOoO;

public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final Class<?> messageClass;
    private final String messageClassName;

    public GeneratedMessageLite$SerializedForm(C1740o000oOoO o000oooo) {
        this.messageClass = o000oooo.getClass();
        this.messageClassName = o000oooo.getClass().getName();
        C1672HISPj7KHQ7 hISPj7KHQ7 = (C1672HISPj7KHQ7) o000oooo;
        try {
            int HISPj7KHQ7 = ((C0353OooO0Oo) hISPj7KHQ7).HISPj7KHQ7((C1731Oooooo0) null);
            byte[] bArr = new byte[HISPj7KHQ7];
            int i = OooO0O0.Wja3o2vx62;
            OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(bArr, HISPj7KHQ7);
            ((C0353OooO0Oo) hISPj7KHQ7).OooO0o0(oyIbF7L6XB);
            if (oyIbF7L6XB.OooOo0() == 0) {
                this.asBytes = bArr;
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + hISPj7KHQ7.getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static GeneratedMessageLite$SerializedForm of(C1740o000oOoO o000oooo) {
        return new GeneratedMessageLite$SerializedForm(o000oooo);
    }

    private Class<?> resolveMessageClass() throws ClassNotFoundException {
        Class<?> cls = this.messageClass;
        return cls != null ? cls : Class.forName(this.messageClassName);
    }

    public Object readResolve() throws ObjectStreamException {
        try {
            Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            declaredField.setAccessible(true);
            C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) ((C1740o000oOoO) declaredField.get((Object) null));
            oooO0Oo.getClass();
            C1692OooOo oooOo = (C1692OooOo) oooO0Oo.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
            oooOo.DxDJysLV5r(this.asBytes);
            return oooOo.Wja3o2vx62();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e);
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.messageClassName, e2);
        } catch (SecurityException e3) {
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Unable to call parsePartialFrom", e4);
        } catch (InvalidProtocolBufferException e5) {
            throw new RuntimeException("Unable to understand proto buffer", e5);
        }
    }
}
