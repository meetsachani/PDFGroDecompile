package com.google.protobuf;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import oOOO0O0O.o0o00oo0.o0O0O00;

public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final Class<?> messageClass;
    private final String messageClassName;

    public GeneratedMessageLite$SerializedForm(o0O0O00 o0o0o00) {
        this.messageClass = o0o0o00.getClass();
        this.messageClassName = o0o0o00.getClass().getName();
        this.asBytes = o0o0o00.toByteArray();
    }

    public static GeneratedMessageLite$SerializedForm of(o0O0O00 o0o0o00) {
        return new GeneratedMessageLite$SerializedForm(o0o0o00);
    }

    @Deprecated
    private Object readResolveFallback() throws ObjectStreamException {
        try {
            Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
            declaredField.setAccessible(true);
            return ((o0O0O00) declaredField.get((Object) null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e);
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e2);
        } catch (SecurityException e3) {
            throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Unable to call parsePartialFrom", e4);
        } catch (InvalidProtocolBufferException e5) {
            throw new RuntimeException("Unable to understand proto buffer", e5);
        }
    }

    private Class<?> resolveMessageClass() throws ClassNotFoundException {
        Class<?> cls = this.messageClass;
        return cls != null ? cls : Class.forName(this.messageClassName);
    }

    public Object readResolve() throws ObjectStreamException {
        try {
            Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            declaredField.setAccessible(true);
            return ((o0O0O00) declaredField.get((Object) null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e);
        } catch (NoSuchFieldException unused) {
            return readResolveFallback();
        } catch (SecurityException e2) {
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Unable to call parsePartialFrom", e3);
        } catch (InvalidProtocolBufferException e4) {
            throw new RuntimeException("Unable to understand proto buffer", e4);
        }
    }
}
