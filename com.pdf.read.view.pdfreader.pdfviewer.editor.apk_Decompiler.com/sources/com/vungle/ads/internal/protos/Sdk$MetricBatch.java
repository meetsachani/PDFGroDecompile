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
import oOOO0O0O.oO00oOO.C7515HISPj7KHQ7;
import oOOO0O0O.oO00oOO.C7516Wja3o2vx62;

public final class Sdk$MetricBatch extends C5705OooOooO implements C7516Wja3o2vx62 {
    /* access modifiers changed from: private */
    public static final Sdk$MetricBatch DEFAULT_INSTANCE;
    public static final int METRICS_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private C6147OoooOOo metrics_ = C5705OooOooO.emptyProtobufList();

    static {
        Sdk$MetricBatch sdk$MetricBatch = new Sdk$MetricBatch();
        DEFAULT_INSTANCE = sdk$MetricBatch;
        C5705OooOooO.registerDefaultInstance(Sdk$MetricBatch.class, sdk$MetricBatch);
    }

    private Sdk$MetricBatch() {
    }

    /* access modifiers changed from: private */
    public void addAllMetrics(Iterable<? extends Sdk$SDKMetric> iterable) {
        ensureMetricsIsMutable();
        C6163eyd3OXAZgV.addAll(iterable, this.metrics_);
    }

    /* access modifiers changed from: private */
    public void addMetrics(Sdk$SDKMetric sdk$SDKMetric) {
        sdk$SDKMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(sdk$SDKMetric);
    }

    /* access modifiers changed from: private */
    public void clearMetrics() {
        this.metrics_ = C5705OooOooO.emptyProtobufList();
    }

    private void ensureMetricsIsMutable() {
        C6147OoooOOo ooooOOo = this.metrics_;
        if (!ooooOOo.isModifiable()) {
            this.metrics_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
    }

    public static Sdk$MetricBatch getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static C7515HISPj7KHQ7 newBuilder() {
        return (C7515HISPj7KHQ7) DEFAULT_INSTANCE.createBuilder();
    }

    public static Sdk$MetricBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Sdk$MetricBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static o00000O parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeMetrics(int i) {
        ensureMetricsIsMutable();
        this.metrics_.remove(i);
    }

    /* access modifiers changed from: private */
    public void setMetrics(int i, Sdk$SDKMetric sdk$SDKMetric) {
        sdk$SDKMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.set(i, sdk$SDKMetric);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (HISPj7KHQ7.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new Sdk$MetricBatch();
            case 2:
                return new C7515HISPj7KHQ7((HISPj7KHQ7) null);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", Sdk$SDKMetric.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (Sdk$MetricBatch.class) {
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

    public Sdk$SDKMetric getMetrics(int i) {
        return (Sdk$SDKMetric) this.metrics_.get(i);
    }

    public int getMetricsCount() {
        return this.metrics_.size();
    }

    public List<Sdk$SDKMetric> getMetricsList() {
        return this.metrics_;
    }

    public OyIbF7L6XB getMetricsOrBuilder(int i) {
        return (OyIbF7L6XB) this.metrics_.get(i);
    }

    public List<? extends OyIbF7L6XB> getMetricsOrBuilderList() {
        return this.metrics_;
    }

    public static C7515HISPj7KHQ7 newBuilder(Sdk$MetricBatch sdk$MetricBatch) {
        return (C7515HISPj7KHQ7) DEFAULT_INSTANCE.createBuilder(sdk$MetricBatch);
    }

    public static Sdk$MetricBatch parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
    }

    public static Sdk$MetricBatch parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
    }

    public static Sdk$MetricBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addMetrics(int i, Sdk$SDKMetric sdk$SDKMetric) {
        sdk$SDKMetric.getClass();
        ensureMetricsIsMutable();
        this.metrics_.add(i, sdk$SDKMetric);
    }

    public static Sdk$MetricBatch parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
    }

    public static Sdk$MetricBatch parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Sdk$MetricBatch parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
    }

    public static Sdk$MetricBatch parseFrom(InputStream inputStream) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Sdk$MetricBatch parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
    }

    public static Sdk$MetricBatch parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
    }

    public static Sdk$MetricBatch parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
        return (Sdk$MetricBatch) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
    }
}
