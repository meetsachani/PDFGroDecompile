package com.google.firebase.inappmessaging.internal;

import com.google.protobuf.ByteString;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.OyIbF7L6XB;
import com.google.protobuf.WireFormat$FieldType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6188o0ooOO0;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;
import oOOO0O0O.o0o00oo0.o0O0O00;

public final class RateLimitProto {

    /* renamed from: com.google.firebase.inappmessaging.internal.RateLimitProto$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke[] r0 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = r0
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.NEW_BUILDER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.GET_PARSER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.google.protobuf.GeneratedMessageLite$MethodToInvoke r1 = com.google.protobuf.GeneratedMessageLite$MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.inappmessaging.internal.RateLimitProto.AnonymousClass1.<clinit>():void");
        }
    }

    public static final class Counter extends C5705OooOooO implements CounterOrBuilder {
        /* access modifiers changed from: private */
        public static final Counter DEFAULT_INSTANCE;
        private static volatile o00000O PARSER = null;
        public static final int START_TIME_EPOCH_FIELD_NUMBER = 2;
        public static final int VALUE_FIELD_NUMBER = 1;
        private long startTimeEpoch_;
        private long value_;

        public static final class Builder extends C6135Oooo0O0 implements CounterOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearStartTimeEpoch() {
                copyOnWrite();
                ((Counter) this.instance).clearStartTimeEpoch();
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((Counter) this.instance).clearValue();
                return this;
            }

            public long getStartTimeEpoch() {
                return ((Counter) this.instance).getStartTimeEpoch();
            }

            public long getValue() {
                return ((Counter) this.instance).getValue();
            }

            public Builder setStartTimeEpoch(long j) {
                copyOnWrite();
                ((Counter) this.instance).setStartTimeEpoch(j);
                return this;
            }

            public Builder setValue(long j) {
                copyOnWrite();
                ((Counter) this.instance).setValue(j);
                return this;
            }

            private Builder() {
                super(Counter.DEFAULT_INSTANCE);
            }
        }

        static {
            Counter counter = new Counter();
            DEFAULT_INSTANCE = counter;
            C5705OooOooO.registerDefaultInstance(Counter.class, counter);
        }

        private Counter() {
        }

        /* access modifiers changed from: private */
        public void clearStartTimeEpoch() {
            this.startTimeEpoch_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0;
        }

        public static Counter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Counter parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Counter) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Counter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setStartTimeEpoch(long j) {
            this.startTimeEpoch_ = j;
        }

        /* access modifiers changed from: private */
        public void setValue(long j) {
            this.value_ = j;
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new Counter();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002", new Object[]{"value_", "startTimeEpoch_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (Counter.class) {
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

        public long getStartTimeEpoch() {
            return this.startTimeEpoch_;
        }

        public long getValue() {
            return this.value_;
        }

        public static Builder newBuilder(Counter counter) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(counter);
        }

        public static Counter parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Counter) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Counter parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static Counter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Counter parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static Counter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Counter parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static Counter parseFrom(InputStream inputStream) throws IOException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Counter parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Counter parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static Counter parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (Counter) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface CounterOrBuilder extends o000OOo {
        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        long getStartTimeEpoch();

        long getValue();

        /* synthetic */ boolean isInitialized();
    }

    public static final class RateLimit extends C5705OooOooO implements RateLimitOrBuilder {
        /* access modifiers changed from: private */
        public static final RateLimit DEFAULT_INSTANCE;
        public static final int LIMITS_FIELD_NUMBER = 1;
        private static volatile o00000O PARSER;
        private MapFieldLite<String, Counter> limits_ = MapFieldLite.emptyMapField();

        public static final class Builder extends C6135Oooo0O0 implements RateLimitOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearLimits() {
                copyOnWrite();
                ((RateLimit) this.instance).getMutableLimitsMap().clear();
                return this;
            }

            public boolean containsLimits(String str) {
                str.getClass();
                return ((RateLimit) this.instance).getLimitsMap().containsKey(str);
            }

            @Deprecated
            public Map<String, Counter> getLimits() {
                return getLimitsMap();
            }

            public int getLimitsCount() {
                return ((RateLimit) this.instance).getLimitsMap().size();
            }

            public Map<String, Counter> getLimitsMap() {
                return Collections.unmodifiableMap(((RateLimit) this.instance).getLimitsMap());
            }

            public Counter getLimitsOrDefault(String str, Counter counter) {
                str.getClass();
                Map<String, Counter> limitsMap = ((RateLimit) this.instance).getLimitsMap();
                return limitsMap.containsKey(str) ? limitsMap.get(str) : counter;
            }

            public Counter getLimitsOrThrow(String str) {
                str.getClass();
                Map<String, Counter> limitsMap = ((RateLimit) this.instance).getLimitsMap();
                if (limitsMap.containsKey(str)) {
                    return limitsMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            public Builder putAllLimits(Map<String, Counter> map) {
                copyOnWrite();
                ((RateLimit) this.instance).getMutableLimitsMap().putAll(map);
                return this;
            }

            public Builder putLimits(String str, Counter counter) {
                str.getClass();
                counter.getClass();
                copyOnWrite();
                ((RateLimit) this.instance).getMutableLimitsMap().put(str, counter);
                return this;
            }

            public Builder removeLimits(String str) {
                str.getClass();
                copyOnWrite();
                ((RateLimit) this.instance).getMutableLimitsMap().remove(str);
                return this;
            }

            private Builder() {
                super(RateLimit.DEFAULT_INSTANCE);
            }
        }

        public static final class LimitsDefaultEntryHolder {
            static final C6188o0ooOO0 defaultEntry = C6188o0ooOO0.newDefaultInstance(WireFormat$FieldType.STRING, "", WireFormat$FieldType.MESSAGE, Counter.getDefaultInstance());

            private LimitsDefaultEntryHolder() {
            }
        }

        static {
            RateLimit rateLimit = new RateLimit();
            DEFAULT_INSTANCE = rateLimit;
            C5705OooOooO.registerDefaultInstance(RateLimit.class, rateLimit);
        }

        private RateLimit() {
        }

        public static RateLimit getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public Map<String, Counter> getMutableLimitsMap() {
            return internalGetMutableLimits();
        }

        private MapFieldLite<String, Counter> internalGetLimits() {
            return this.limits_;
        }

        private MapFieldLite<String, Counter> internalGetMutableLimits() {
            if (!this.limits_.isMutable()) {
                this.limits_ = this.limits_.mutableCopy();
            }
            return this.limits_;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static RateLimit parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RateLimit) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RateLimit parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public boolean containsLimits(String str) {
            str.getClass();
            return internalGetLimits().containsKey(str);
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new RateLimit();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"limits_", LimitsDefaultEntryHolder.defaultEntry});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (RateLimit.class) {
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

        @Deprecated
        public Map<String, Counter> getLimits() {
            return getLimitsMap();
        }

        public int getLimitsCount() {
            return internalGetLimits().size();
        }

        public Map<String, Counter> getLimitsMap() {
            return Collections.unmodifiableMap(internalGetLimits());
        }

        public Counter getLimitsOrDefault(String str, Counter counter) {
            str.getClass();
            MapFieldLite<String, Counter> internalGetLimits = internalGetLimits();
            return internalGetLimits.containsKey(str) ? internalGetLimits.get(str) : counter;
        }

        public Counter getLimitsOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, Counter> internalGetLimits = internalGetLimits();
            if (internalGetLimits.containsKey(str)) {
                return internalGetLimits.get(str);
            }
            throw new IllegalArgumentException();
        }

        public static Builder newBuilder(RateLimit rateLimit) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(rateLimit);
        }

        public static RateLimit parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (RateLimit) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static RateLimit parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static RateLimit parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RateLimit parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static RateLimit parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RateLimit parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static RateLimit parseFrom(InputStream inputStream) throws IOException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RateLimit parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static RateLimit parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static RateLimit parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (RateLimit) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface RateLimitOrBuilder extends o000OOo {
        boolean containsLimits(String str);

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        @Deprecated
        Map<String, Counter> getLimits();

        int getLimitsCount();

        Map<String, Counter> getLimitsMap();

        Counter getLimitsOrDefault(String str, Counter counter);

        Counter getLimitsOrThrow(String str);

        /* synthetic */ boolean isInitialized();
    }

    private RateLimitProto() {
    }

    public static void registerAllExtensions(OooOo oooOo) {
    }
}
