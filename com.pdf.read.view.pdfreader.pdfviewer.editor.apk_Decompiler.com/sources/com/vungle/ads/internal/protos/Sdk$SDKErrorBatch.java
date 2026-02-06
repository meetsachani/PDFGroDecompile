package com.vungle.ads.internal.protos;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OyIbF7L6XB;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.oO00oOO.C7514DxDJysLV5r;
import oOOO0O0O.oO00oOO.C7517eyd3OXAZgV;

public final class Sdk$SDKErrorBatch extends C5705OooOooO implements C7514DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final Sdk$SDKErrorBatch DEFAULT_INSTANCE;
    public static final int ERRORS_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private C6147OoooOOo errors_ = C5705OooOooO.emptyProtobufList();

    static {
        Sdk$SDKErrorBatch sdk$SDKErrorBatch = new Sdk$SDKErrorBatch();
        DEFAULT_INSTANCE = sdk$SDKErrorBatch;
        C5705OooOooO.registerDefaultInstance(Sdk$SDKErrorBatch.class, sdk$SDKErrorBatch);
    }

    private Sdk$SDKErrorBatch() {
    }

    /* access modifiers changed from: private */
    public void addAllErrors(Iterable<? extends Sdk$SDKError> iterable) {
        ensureErrorsIsMutable();
        C6163eyd3OXAZgV.addAll(iterable, this.errors_);
    }

    /* access modifiers changed from: private */
    public void addErrors(Sdk$SDKError sdk$SDKError) {
        sdk$SDKError.getClass();
        ensureErrorsIsMutable();
        this.errors_.add(sdk$SDKError);
    }

    /* access modifiers changed from: private */
    public void clearErrors() {
        this.errors_ = C5705OooOooO.emptyProtobufList();
    }

    private void ensureErrorsIsMutable() {
        C6147OoooOOo ooooOOo = this.errors_;
        if (!ooooOOo.isModifiable()) {
            this.errors_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
    }

    public static Sdk$SDKErrorBatch getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C7517eyd3OXAZgV newBuilder() {
        return (C7517eyd3OXAZgV) DEFAULT_INSTANCE.createBuilder();
    }

    public static Sdk$SDKErrorBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static o00000O parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeErrors(int i) {
        ensureErrorsIsMutable();
        this.errors_.remove(i);
    }

    /* access modifiers changed from: private */
    public void setErrors(int i, Sdk$SDKError sdk$SDKError) {
        sdk$SDKError.getClass();
        ensureErrorsIsMutable();
        this.errors_.set(i, sdk$SDKError);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (HISPj7KHQ7.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new Sdk$SDKErrorBatch();
            case 2:
                return new C7517eyd3OXAZgV((HISPj7KHQ7) null);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"errors_", Sdk$SDKError.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (Sdk$SDKErrorBatch.class) {
                        try {
                            o00000o = PARSER;
                            if (o00000o == null) {
                                o00000o = new C6136Oooo0OO(DEFAULT_INSTANCE);
                                PARSER = o00000o;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return o00000o;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public Sdk$SDKError getErrors(int i) {
        return (Sdk$SDKError) this.errors_.get(i);
    }

    public int getErrorsCount() {
        return this.errors_.size();
    }

    public List<Sdk$SDKError> getErrorsList() {
        return this.errors_;
    }

    public BsUTWEAMAI getErrorsOrBuilder(int i) {
        return (BsUTWEAMAI) this.errors_.get(i);
    }

    public List<? extends BsUTWEAMAI> getErrorsOrBuilderList() {
        return this.errors_;
    }

    public static C7517eyd3OXAZgV newBuilder(Sdk$SDKErrorBatch sdk$SDKErrorBatch) {
        return (C7517eyd3OXAZgV) DEFAULT_INSTANCE.createBuilder(sdk$SDKErrorBatch);
    }

    public static Sdk$SDKErrorBatch parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addErrors(int i, Sdk$SDKError sdk$SDKError) {
        sdk$SDKError.getClass();
        ensureErrorsIsMutable();
        this.errors_.add(i, sdk$SDKError);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
    }

    public static Sdk$SDKErrorBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Sdk$SDKErrorBatch parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
    }

    public static Sdk$SDKErrorBatch parseFrom(InputStream inputStream) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Sdk$SDKErrorBatch parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
    }

    public static Sdk$SDKErrorBatch parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
    }

    public static Sdk$SDKErrorBatch parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        return (Sdk$SDKErrorBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
    }
}
