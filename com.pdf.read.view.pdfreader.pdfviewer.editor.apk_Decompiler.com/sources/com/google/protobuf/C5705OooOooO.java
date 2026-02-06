package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0o00oo0.C6112HISPj7KHQ7;
import oOOO0O0O.o0o00oo0.C6121OooOOoo;
import oOOO0O0O.o0o00oo0.C6134Oooo00o;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6137Oooo0o;
import oOOO0O0O.o0o00oo0.C6139Oooo0oO;
import oOOO0O0O.o0o00oo0.C6140Oooo0oo;
import oOOO0O0O.o0o00oo0.C6141OoooO;
import oOOO0O0O.o0o00oo0.C6143OoooO00;
import oOOO0O0O.o0o00oo0.C6144OoooO0O;
import oOOO0O0O.o0o00oo0.C6146OoooOOO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6162cWbN6pumKk;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.C6165o00000Oo;
import oOOO0O0O.o0o00oo0.C6166o00000o0;
import oOOO0O0O.o0o00oo0.C6167o00000oO;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.OooOo00;
import oOOO0O0O.o0o00oo0.SJowARcXwM;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o00Oo0;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooOooO  reason: case insensitive filesystem */
public abstract class C5705OooOooO extends C6163eyd3OXAZgV {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, C5705OooOooO> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C5717OoooO0 unknownFields = C5717OoooO0.getDefaultInstance();

    /* access modifiers changed from: private */
    public static <MessageType extends C5702OooOoOO, BuilderType, T> C5703OooOoo checkIsLite(OooOo00 oooOo00) {
        if (oooOo00.isLite()) {
            return (C5703OooOoo) oooOo00;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends C5705OooOooO> T checkMessageInitialized(T t) throws InvalidProtocolBufferException {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw t.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(t);
    }

    private int computeSerializedSize(o0000 o0000) {
        return o0000 == null ? C6165o00000Oo.getInstance().schemaFor(this).getSerializedSize(this) : o0000.getSerializedSize(this);
    }

    public static C6139Oooo0oO emptyBooleanList() {
        return SJowARcXwM.emptyList();
    }

    public static C6140Oooo0oo emptyDoubleList() {
        return C6121OooOOoo.emptyList();
    }

    public static C6144OoooO0O emptyFloatList() {
        return C6134Oooo00o.emptyList();
    }

    public static C6141OoooO emptyIntList() {
        return C6137Oooo0o.emptyList();
    }

    public static C6146OoooOOO emptyLongList() {
        return o00Oo0.emptyList();
    }

    public static <E> C6147OoooOOo emptyProtobufList() {
        return C6166o00000o0.emptyList();
    }

    private void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == C5717OoooO0.getDefaultInstance()) {
            this.unknownFields = C5717OoooO0.newInstance();
        }
    }

    public static <T extends C5705OooOooO> T getDefaultInstance(Class<T> cls) {
        T t = (C5705OooOooO) defaultInstanceMap.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (C5705OooOooO) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t == null) {
            t = ((C5705OooOooO) C5722OoooOOo.allocateInstance(cls)).getDefaultInstanceForType();
            if (t != null) {
                defaultInstanceMap.put(cls, t);
            } else {
                throw new IllegalStateException();
            }
        }
        return t;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    public static C6141OoooO mutableCopy(C6141OoooO ooooO) {
        int size = ooooO.size();
        return ((C6137Oooo0o) ooooO).mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static Object newMessageInfo(o0O0O00 o0o0o00, String str, Object[] objArr) {
        return new C6167o00000oO(o0o0o00, str, objArr);
    }

    public static <ContainingType extends o0O0O00, Type> C5703OooOoo newRepeatedGeneratedExtension(ContainingType containingtype, o0O0O00 o0o0o00, C6143OoooO00 ooooO00, int i, WireFormat$FieldType wireFormat$FieldType, boolean z, Class cls) {
        return new C5703OooOoo(containingtype, Collections.emptyList(), o0o0o00, new C5704OooOoo0(ooooO00, i, wireFormat$FieldType, true, z), cls);
    }

    public static <ContainingType extends o0O0O00, Type> C5703OooOoo newSingularGeneratedExtension(ContainingType containingtype, Type type, o0O0O00 o0o0o00, C6143OoooO00 ooooO00, int i, WireFormat$FieldType wireFormat$FieldType, Class cls) {
        return new C5703OooOoo(containingtype, type, o0o0o00, new C5704OooOoo0(ooooO00, i, wireFormat$FieldType, false, false), cls);
    }

    public static <T extends C5705OooOooO> T parseDelimitedFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, OooOo.getEmptyRegistry()));
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parseFrom(t, OyIbF7L6XB.newInstance(byteBuffer), oooOo));
    }

    private static <T extends C5705OooOooO> T parsePartialDelimitedFrom(T t, InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            OyIbF7L6XB newInstance = OyIbF7L6XB.newInstance((InputStream) new C6112HISPj7KHQ7(inputStream, OyIbF7L6XB.readRawVarint32(read, inputStream)));
            T parsePartialFrom = parsePartialFrom(t, newInstance, oooOo);
            try {
                newInstance.checkLastTagWas(0);
                return parsePartialFrom;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(parsePartialFrom);
            }
        } catch (InvalidProtocolBufferException e2) {
            e = e2;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e;
        } catch (IOException e3) {
            throw new InvalidProtocolBufferException(e3);
        }
    }

    public static <T extends C5705OooOooO> T parsePartialFrom(T t, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws InvalidProtocolBufferException {
        T newMutableInstance = t.newMutableInstance();
        try {
            o0000 schemaFor = C6165o00000Oo.getInstance().schemaFor(newMutableInstance);
            schemaFor.mergeFrom(newMutableInstance, OooO0O0.forCodedInput(oyIbF7L6XB), oooOo);
            schemaFor.makeImmutable(newMutableInstance);
            return newMutableInstance;
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(newMutableInstance);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(newMutableInstance);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(newMutableInstance);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends C5705OooOooO> void registerDefaultInstance(Class<T> cls, T t) {
        t.markImmutable();
        defaultInstanceMap.put(cls, t);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        return C6165o00000Oo.getInstance().schemaFor(this).hashCode(this);
    }

    public final <MessageType extends C5705OooOooO, BuilderType extends C6135Oooo0O0> BuilderType createBuilder() {
        return (C6135Oooo0O0) dynamicMethod(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
    }

    public Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj) {
        return dynamicMethod(generatedMessageLite$MethodToInvoke, obj, (Object) null);
    }

    public abstract Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C6165o00000Oo.getInstance().schemaFor(this).equals(this, (C5705OooOooO) obj);
        }
        return false;
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final o00000O getParserForType() {
        return (o00000O) dynamicMethod(GeneratedMessageLite$MethodToInvoke.GET_PARSER);
    }

    public int getSerializedSize(o0000 o0000) {
        if (isMutable()) {
            int computeSerializedSize = computeSerializedSize(o0000);
            if (computeSerializedSize >= 0) {
                return computeSerializedSize;
            }
            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(computeSerializedSize, "serialized size must be non-negative, was "));
        } else if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        } else {
            int computeSerializedSize2 = computeSerializedSize(o0000);
            setMemoizedSerializedSize(computeSerializedSize2);
            return computeSerializedSize2;
        }
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void makeImmutable() {
        C6165o00000Oo.getInstance().schemaFor(this).makeImmutable(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i, ByteString byteString) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeLengthDelimitedField(i, byteString);
    }

    public final void mergeUnknownFields(C5717OoooO0 ooooO0) {
        this.unknownFields = C5717OoooO0.mutableCopyOf(this.unknownFields, ooooO0);
    }

    public void mergeVarintField(int i, int i2) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeVarintField(i, i2);
    }

    public C5705OooOooO newMutableInstance() {
        return (C5705OooOooO) dynamicMethod(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public boolean parseUnknownField(int i, OyIbF7L6XB oyIbF7L6XB) throws IOException {
        if (C5728OooooO0.getTagWireType(i) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.mergeFieldFrom(i, oyIbF7L6XB);
    }

    public void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    public void setMemoizedSerializedSize(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
            return;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "serialized size must be non-negative, was "));
    }

    public String toString() {
        return Oooo000.toString(this, super.toString());
    }

    public void writeTo(OooO oooO) throws IOException {
        C6165o00000Oo.getInstance().schemaFor(this).writeTo(this, OooOO0O.forCodedOutput(oooO));
    }

    public static final <T extends C5705OooOooO> boolean isInitialized(T t, boolean z) {
        byte byteValue = ((Byte) t.dynamicMethod(GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = C6165o00000Oo.getInstance().schemaFor(t).isInitialized(t);
        if (z) {
            t.dynamicMethod(GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? t : null);
        }
        return isInitialized;
    }

    public final <MessageType extends C5705OooOooO, BuilderType extends C6135Oooo0O0> BuilderType createBuilder(MessageType messagetype) {
        return createBuilder().mergeFrom(messagetype);
    }

    public Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        return dynamicMethod(generatedMessageLite$MethodToInvoke, (Object) null, (Object) null);
    }

    public final C5705OooOooO getDefaultInstanceForType() {
        return (C5705OooOooO) dynamicMethod(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public final C6135Oooo0O0 newBuilderForType() {
        return (C6135Oooo0O0) dynamicMethod(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
    }

    public final C6135Oooo0O0 toBuilder() {
        return ((C6135Oooo0O0) dynamicMethod(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER)).mergeFrom(this);
    }

    public static C6146OoooOOO mutableCopy(C6146OoooOOO ooooOOO) {
        int size = ooooOOO.size();
        return ((o00Oo0) ooooOOO).mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return parseFrom(t, byteBuffer, OooOo.getEmptyRegistry());
    }

    public static <T extends C5705OooOooO> T parseDelimitedFrom(T t, InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, oooOo));
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, ByteString byteString) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parseFrom(t, byteString, OooOo.getEmptyRegistry()));
    }

    public static C6144OoooO0O mutableCopy(C6144OoooO0O ooooO0O) {
        int size = ooooO0O.size();
        return ((C6134Oooo00o) ooooO0O).mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, byteString, oooOo));
    }

    public static C6140Oooo0oo mutableCopy(C6140Oooo0oo oooo0oo) {
        int size = oooo0oo.size();
        return ((C6121OooOOoo) oooo0oo).mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, byte[] bArr) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, OooOo.getEmptyRegistry()));
    }

    public static C6139Oooo0oO mutableCopy(C6139Oooo0oO oooo0oO) {
        int size = oooo0oO.size();
        return ((SJowARcXwM) oooo0oO).mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, oooOo));
    }

    public static <E> C6147OoooOOo mutableCopy(C6147OoooOOo ooooOOo) {
        int size = ooooOOo.size();
        return ooooOOo.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, OyIbF7L6XB.newInstance(inputStream), OooOo.getEmptyRegistry()));
    }

    public int getSerializedSize() {
        return getSerializedSize((o0000) null);
    }

    /* access modifiers changed from: private */
    public static <T extends C5705OooOooO> T parsePartialFrom(T t, byte[] bArr, int i, int i2, OooOo oooOo) throws InvalidProtocolBufferException {
        T newMutableInstance = t.newMutableInstance();
        try {
            o0000 schemaFor = C6165o00000Oo.getInstance().schemaFor(newMutableInstance);
            schemaFor.mergeFrom(newMutableInstance, bArr, i, i + i2, new C6162cWbN6pumKk(oooOo));
            schemaFor.makeImmutable(newMutableInstance);
            return newMutableInstance;
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(newMutableInstance);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(newMutableInstance);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(newMutableInstance);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(newMutableInstance);
        }
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, InputStream inputStream, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, OyIbF7L6XB.newInstance(inputStream), oooOo));
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, OyIbF7L6XB oyIbF7L6XB) throws InvalidProtocolBufferException {
        return parseFrom(t, oyIbF7L6XB, OooOo.getEmptyRegistry());
    }

    public static <T extends C5705OooOooO> T parseFrom(T t, OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(t, oyIbF7L6XB, oooOo));
    }

    public static <T extends C5705OooOooO> T parsePartialFrom(T t, OyIbF7L6XB oyIbF7L6XB) throws InvalidProtocolBufferException {
        return parsePartialFrom(t, oyIbF7L6XB, OooOo.getEmptyRegistry());
    }

    private static <T extends C5705OooOooO> T parsePartialFrom(T t, ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        OyIbF7L6XB newCodedInput = byteString.newCodedInput();
        T parsePartialFrom = parsePartialFrom(t, newCodedInput, oooOo);
        try {
            newCodedInput.checkLastTagWas(0);
            return parsePartialFrom;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(parsePartialFrom);
        }
    }
}
