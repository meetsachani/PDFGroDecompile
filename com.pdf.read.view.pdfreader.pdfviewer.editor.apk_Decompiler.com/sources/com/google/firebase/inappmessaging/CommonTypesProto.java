package com.google.firebase.inappmessaging;

import com.google.firebase.inappmessaging.MessagesProto;
import com.google.protobuf.ByteString;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.OyIbF7L6XB;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00ooO.C6191BsUTWEAMAI;
import oOOO0O0O.o0o00ooO.C6192DxDJysLV5r;
import oOOO0O0O.o0o00ooO.C6195SJowARcXwM;
import oOOO0O0O.o0o00ooO.C6197cWbN6pumKk;

public final class CommonTypesProto {

    /* renamed from: com.google.firebase.inappmessaging.CommonTypesProto$1  reason: invalid class name */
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.inappmessaging.CommonTypesProto.AnonymousClass1.<clinit>():void");
        }
    }

    public enum CampaignState implements C6132Oooo {
        UNKNOWN_CAMPAIGN_STATE(0),
        DRAFT(1),
        PUBLISHED(2),
        STOPPED(3),
        DELETED(4),
        UNRECOGNIZED(-1);
        
        public static final int DELETED_VALUE = 4;
        public static final int DRAFT_VALUE = 1;
        public static final int PUBLISHED_VALUE = 2;
        public static final int STOPPED_VALUE = 3;
        public static final int UNKNOWN_CAMPAIGN_STATE_VALUE = 0;
        private static final C6143OoooO00 internalValueMap = null;
        private final int value;

        public static final class CampaignStateVerifier implements C6142OoooO0 {
            static final C6142OoooO0 INSTANCE = null;

            static {
                INSTANCE = new CampaignStateVerifier();
            }

            private CampaignStateVerifier() {
            }

            public boolean isInRange(int i) {
                return CampaignState.forNumber(i) != null;
            }
        }

        static {
            internalValueMap = new C6143OoooO00() {
                public CampaignState findValueByNumber(int i) {
                    return CampaignState.forNumber(i);
                }
            };
        }

        private CampaignState(int i) {
            this.value = i;
        }

        public static CampaignState forNumber(int i) {
            if (i == 0) {
                return UNKNOWN_CAMPAIGN_STATE;
            }
            if (i == 1) {
                return DRAFT;
            }
            if (i == 2) {
                return PUBLISHED;
            }
            if (i == 3) {
                return STOPPED;
            }
            if (i != 4) {
                return null;
            }
            return DELETED;
        }

        public static C6143OoooO00 internalGetValueMap() {
            return internalValueMap;
        }

        public static C6142OoooO0 internalGetVerifier() {
            return CampaignStateVerifier.INSTANCE;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static CampaignState valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class CampaignTime extends C5705OooOooO implements CampaignTimeOrBuilder {
        public static final int DATE_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final CampaignTime DEFAULT_INSTANCE;
        private static volatile o00000O PARSER = null;
        public static final int TIME_FIELD_NUMBER = 2;
        public static final int TIME_ZONE_FIELD_NUMBER = 3;
        private int bitField0_;
        private C6191BsUTWEAMAI date_;
        private String timeZone_ = "";
        private C6195SJowARcXwM time_;

        public static final class Builder extends C6135Oooo0O0 implements CampaignTimeOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearDate() {
                copyOnWrite();
                ((CampaignTime) this.instance).clearDate();
                return this;
            }

            public Builder clearTime() {
                copyOnWrite();
                ((CampaignTime) this.instance).clearTime();
                return this;
            }

            public Builder clearTimeZone() {
                copyOnWrite();
                ((CampaignTime) this.instance).clearTimeZone();
                return this;
            }

            public C6191BsUTWEAMAI getDate() {
                return ((CampaignTime) this.instance).getDate();
            }

            public C6195SJowARcXwM getTime() {
                return ((CampaignTime) this.instance).getTime();
            }

            public String getTimeZone() {
                return ((CampaignTime) this.instance).getTimeZone();
            }

            public ByteString getTimeZoneBytes() {
                return ((CampaignTime) this.instance).getTimeZoneBytes();
            }

            public boolean hasDate() {
                return ((CampaignTime) this.instance).hasDate();
            }

            public boolean hasTime() {
                return ((CampaignTime) this.instance).hasTime();
            }

            public Builder mergeDate(C6191BsUTWEAMAI bsUTWEAMAI) {
                copyOnWrite();
                ((CampaignTime) this.instance).mergeDate(bsUTWEAMAI);
                return this;
            }

            public Builder mergeTime(C6195SJowARcXwM sJowARcXwM) {
                copyOnWrite();
                ((CampaignTime) this.instance).mergeTime(sJowARcXwM);
                return this;
            }

            public Builder setDate(C6191BsUTWEAMAI bsUTWEAMAI) {
                copyOnWrite();
                ((CampaignTime) this.instance).setDate(bsUTWEAMAI);
                return this;
            }

            public Builder setTime(C6195SJowARcXwM sJowARcXwM) {
                copyOnWrite();
                ((CampaignTime) this.instance).setTime(sJowARcXwM);
                return this;
            }

            public Builder setTimeZone(String str) {
                copyOnWrite();
                ((CampaignTime) this.instance).setTimeZone(str);
                return this;
            }

            public Builder setTimeZoneBytes(ByteString byteString) {
                copyOnWrite();
                ((CampaignTime) this.instance).setTimeZoneBytes(byteString);
                return this;
            }

            private Builder() {
                super(CampaignTime.DEFAULT_INSTANCE);
            }

            public Builder setDate(C6192DxDJysLV5r dxDJysLV5r) {
                copyOnWrite();
                ((CampaignTime) this.instance).setDate((C6191BsUTWEAMAI) dxDJysLV5r.build());
                return this;
            }

            public Builder setTime(C6197cWbN6pumKk cwbn6pumkk) {
                copyOnWrite();
                ((CampaignTime) this.instance).setTime((C6195SJowARcXwM) cwbn6pumkk.build());
                return this;
            }
        }

        static {
            CampaignTime campaignTime = new CampaignTime();
            DEFAULT_INSTANCE = campaignTime;
            C5705OooOooO.registerDefaultInstance(CampaignTime.class, campaignTime);
        }

        private CampaignTime() {
        }

        /* access modifiers changed from: private */
        public void clearDate() {
            this.date_ = null;
            this.bitField0_ &= -2;
        }

        /* access modifiers changed from: private */
        public void clearTime() {
            this.time_ = null;
            this.bitField0_ &= -3;
        }

        /* access modifiers changed from: private */
        public void clearTimeZone() {
            this.timeZone_ = getDefaultInstance().getTimeZone();
        }

        public static CampaignTime getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeDate(C6191BsUTWEAMAI bsUTWEAMAI) {
            bsUTWEAMAI.getClass();
            C6191BsUTWEAMAI bsUTWEAMAI2 = this.date_;
            if (bsUTWEAMAI2 == null || bsUTWEAMAI2 == C6191BsUTWEAMAI.Wja3o2vx62()) {
                this.date_ = bsUTWEAMAI;
            } else {
                this.date_ = (C6191BsUTWEAMAI) ((C6192DxDJysLV5r) C6191BsUTWEAMAI.eyd3OXAZgV(this.date_).mergeFrom(bsUTWEAMAI)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void mergeTime(C6195SJowARcXwM sJowARcXwM) {
            sJowARcXwM.getClass();
            C6195SJowARcXwM sJowARcXwM2 = this.time_;
            if (sJowARcXwM2 == null || sJowARcXwM2 == C6195SJowARcXwM.Wja3o2vx62()) {
                this.time_ = sJowARcXwM;
            } else {
                this.time_ = (C6195SJowARcXwM) ((C6197cWbN6pumKk) C6195SJowARcXwM.eyd3OXAZgV(this.time_).mergeFrom(sJowARcXwM)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignTime parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CampaignTime) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignTime parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setDate(C6191BsUTWEAMAI bsUTWEAMAI) {
            bsUTWEAMAI.getClass();
            this.date_ = bsUTWEAMAI;
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void setTime(C6195SJowARcXwM sJowARcXwM) {
            sJowARcXwM.getClass();
            this.time_ = sJowARcXwM;
            this.bitField0_ |= 2;
        }

        /* access modifiers changed from: private */
        public void setTimeZone(String str) {
            str.getClass();
            this.timeZone_ = str;
        }

        /* access modifiers changed from: private */
        public void setTimeZoneBytes(ByteString byteString) {
            C6163eyd3OXAZgV.checkByteStringIsUtf8(byteString);
            this.timeZone_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new CampaignTime();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ", new Object[]{"bitField0_", "date_", "time_", "timeZone_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (CampaignTime.class) {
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

        public C6191BsUTWEAMAI getDate() {
            C6191BsUTWEAMAI bsUTWEAMAI = this.date_;
            return bsUTWEAMAI == null ? C6191BsUTWEAMAI.Wja3o2vx62() : bsUTWEAMAI;
        }

        public C6195SJowARcXwM getTime() {
            C6195SJowARcXwM sJowARcXwM = this.time_;
            return sJowARcXwM == null ? C6195SJowARcXwM.Wja3o2vx62() : sJowARcXwM;
        }

        public String getTimeZone() {
            return this.timeZone_;
        }

        public ByteString getTimeZoneBytes() {
            return ByteString.copyFromUtf8(this.timeZone_);
        }

        public boolean hasDate() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasTime() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(CampaignTime campaignTime) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(campaignTime);
        }

        public static CampaignTime parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (CampaignTime) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static CampaignTime parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static CampaignTime parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CampaignTime parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static CampaignTime parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CampaignTime parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static CampaignTime parseFrom(InputStream inputStream) throws IOException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignTime parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static CampaignTime parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static CampaignTime parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (CampaignTime) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface CampaignTimeOrBuilder extends o000OOo {
        C6191BsUTWEAMAI getDate();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        C6195SJowARcXwM getTime();

        String getTimeZone();

        ByteString getTimeZoneBytes();

        boolean hasDate();

        boolean hasTime();

        /* synthetic */ boolean isInitialized();
    }

    public static final class DailyAnalyticsSummary extends C5705OooOooO implements DailyAnalyticsSummaryOrBuilder {
        public static final int CLICKS_FIELD_NUMBER = 3;
        /* access modifiers changed from: private */
        public static final DailyAnalyticsSummary DEFAULT_INSTANCE;
        public static final int ERRORS_FIELD_NUMBER = 4;
        public static final int IMPRESSIONS_FIELD_NUMBER = 2;
        private static volatile o00000O PARSER = null;
        public static final int START_OF_DAY_MILLIS_FIELD_NUMBER = 1;
        private int clicks_;
        private int errors_;
        private int impressions_;
        private long startOfDayMillis_;

        public static final class Builder extends C6135Oooo0O0 implements DailyAnalyticsSummaryOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearClicks() {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).clearClicks();
                return this;
            }

            public Builder clearErrors() {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).clearErrors();
                return this;
            }

            public Builder clearImpressions() {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).clearImpressions();
                return this;
            }

            public Builder clearStartOfDayMillis() {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).clearStartOfDayMillis();
                return this;
            }

            public int getClicks() {
                return ((DailyAnalyticsSummary) this.instance).getClicks();
            }

            public int getErrors() {
                return ((DailyAnalyticsSummary) this.instance).getErrors();
            }

            public int getImpressions() {
                return ((DailyAnalyticsSummary) this.instance).getImpressions();
            }

            public long getStartOfDayMillis() {
                return ((DailyAnalyticsSummary) this.instance).getStartOfDayMillis();
            }

            public Builder setClicks(int i) {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).setClicks(i);
                return this;
            }

            public Builder setErrors(int i) {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).setErrors(i);
                return this;
            }

            public Builder setImpressions(int i) {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).setImpressions(i);
                return this;
            }

            public Builder setStartOfDayMillis(long j) {
                copyOnWrite();
                ((DailyAnalyticsSummary) this.instance).setStartOfDayMillis(j);
                return this;
            }

            private Builder() {
                super(DailyAnalyticsSummary.DEFAULT_INSTANCE);
            }
        }

        static {
            DailyAnalyticsSummary dailyAnalyticsSummary = new DailyAnalyticsSummary();
            DEFAULT_INSTANCE = dailyAnalyticsSummary;
            C5705OooOooO.registerDefaultInstance(DailyAnalyticsSummary.class, dailyAnalyticsSummary);
        }

        private DailyAnalyticsSummary() {
        }

        /* access modifiers changed from: private */
        public void clearClicks() {
            this.clicks_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearErrors() {
            this.errors_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearImpressions() {
            this.impressions_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearStartOfDayMillis() {
            this.startOfDayMillis_ = 0;
        }

        public static DailyAnalyticsSummary getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static DailyAnalyticsSummary parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DailyAnalyticsSummary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setClicks(int i) {
            this.clicks_ = i;
        }

        /* access modifiers changed from: private */
        public void setErrors(int i) {
            this.errors_ = i;
        }

        /* access modifiers changed from: private */
        public void setImpressions(int i) {
            this.impressions_ = i;
        }

        /* access modifiers changed from: private */
        public void setStartOfDayMillis(long j) {
            this.startOfDayMillis_ = j;
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new DailyAnalyticsSummary();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0002\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"startOfDayMillis_", "impressions_", "clicks_", "errors_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (DailyAnalyticsSummary.class) {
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

        public int getClicks() {
            return this.clicks_;
        }

        public int getErrors() {
            return this.errors_;
        }

        public int getImpressions() {
            return this.impressions_;
        }

        public long getStartOfDayMillis() {
            return this.startOfDayMillis_;
        }

        public static Builder newBuilder(DailyAnalyticsSummary dailyAnalyticsSummary) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(dailyAnalyticsSummary);
        }

        public static DailyAnalyticsSummary parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static DailyAnalyticsSummary parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static DailyAnalyticsSummary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DailyAnalyticsSummary parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static DailyAnalyticsSummary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DailyAnalyticsSummary parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static DailyAnalyticsSummary parseFrom(InputStream inputStream) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DailyAnalyticsSummary parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static DailyAnalyticsSummary parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static DailyAnalyticsSummary parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (DailyAnalyticsSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface DailyAnalyticsSummaryOrBuilder extends o000OOo {
        int getClicks();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        int getErrors();

        int getImpressions();

        long getStartOfDayMillis();

        /* synthetic */ boolean isInitialized();
    }

    public static final class DailyConversionSummary extends C5705OooOooO implements DailyConversionSummaryOrBuilder {
        public static final int CONVERSIONS_FIELD_NUMBER = 2;
        /* access modifiers changed from: private */
        public static final DailyConversionSummary DEFAULT_INSTANCE;
        private static volatile o00000O PARSER = null;
        public static final int START_OF_DAY_MILLIS_FIELD_NUMBER = 1;
        private int conversions_;
        private long startOfDayMillis_;

        public static final class Builder extends C6135Oooo0O0 implements DailyConversionSummaryOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearConversions() {
                copyOnWrite();
                ((DailyConversionSummary) this.instance).clearConversions();
                return this;
            }

            public Builder clearStartOfDayMillis() {
                copyOnWrite();
                ((DailyConversionSummary) this.instance).clearStartOfDayMillis();
                return this;
            }

            public int getConversions() {
                return ((DailyConversionSummary) this.instance).getConversions();
            }

            public long getStartOfDayMillis() {
                return ((DailyConversionSummary) this.instance).getStartOfDayMillis();
            }

            public Builder setConversions(int i) {
                copyOnWrite();
                ((DailyConversionSummary) this.instance).setConversions(i);
                return this;
            }

            public Builder setStartOfDayMillis(long j) {
                copyOnWrite();
                ((DailyConversionSummary) this.instance).setStartOfDayMillis(j);
                return this;
            }

            private Builder() {
                super(DailyConversionSummary.DEFAULT_INSTANCE);
            }
        }

        static {
            DailyConversionSummary dailyConversionSummary = new DailyConversionSummary();
            DEFAULT_INSTANCE = dailyConversionSummary;
            C5705OooOooO.registerDefaultInstance(DailyConversionSummary.class, dailyConversionSummary);
        }

        private DailyConversionSummary() {
        }

        /* access modifiers changed from: private */
        public void clearConversions() {
            this.conversions_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearStartOfDayMillis() {
            this.startOfDayMillis_ = 0;
        }

        public static DailyConversionSummary getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static DailyConversionSummary parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DailyConversionSummary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setConversions(int i) {
            this.conversions_ = i;
        }

        /* access modifiers changed from: private */
        public void setStartOfDayMillis(long j) {
            this.startOfDayMillis_ = j;
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new DailyConversionSummary();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"startOfDayMillis_", "conversions_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (DailyConversionSummary.class) {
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

        public int getConversions() {
            return this.conversions_;
        }

        public long getStartOfDayMillis() {
            return this.startOfDayMillis_;
        }

        public static Builder newBuilder(DailyConversionSummary dailyConversionSummary) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(dailyConversionSummary);
        }

        public static DailyConversionSummary parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static DailyConversionSummary parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static DailyConversionSummary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DailyConversionSummary parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static DailyConversionSummary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DailyConversionSummary parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static DailyConversionSummary parseFrom(InputStream inputStream) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DailyConversionSummary parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static DailyConversionSummary parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static DailyConversionSummary parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (DailyConversionSummary) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface DailyConversionSummaryOrBuilder extends o000OOo {
        int getConversions();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        long getStartOfDayMillis();

        /* synthetic */ boolean isInitialized();
    }

    public static final class Event extends C5705OooOooO implements EventOrBuilder {
        public static final int COUNT_FIELD_NUMBER = 5;
        /* access modifiers changed from: private */
        public static final Event DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 2;
        private static volatile o00000O PARSER = null;
        public static final int PREVIOUS_TIMESTAMP_MILLIS_FIELD_NUMBER = 4;
        public static final int TIMESTAMP_MILLIS_FIELD_NUMBER = 3;
        public static final int TRIGGER_PARAMS_FIELD_NUMBER = 1;
        private int count_;
        private String name_ = "";
        private long previousTimestampMillis_;
        private long timestampMillis_;
        private C6147OoooOOo triggerParams_ = C5705OooOooO.emptyProtobufList();

        public static final class Builder extends C6135Oooo0O0 implements EventOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder addAllTriggerParams(Iterable<? extends TriggerParam> iterable) {
                copyOnWrite();
                ((Event) this.instance).addAllTriggerParams(iterable);
                return this;
            }

            public Builder addTriggerParams(TriggerParam triggerParam) {
                copyOnWrite();
                ((Event) this.instance).addTriggerParams(triggerParam);
                return this;
            }

            public Builder clearCount() {
                copyOnWrite();
                ((Event) this.instance).clearCount();
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((Event) this.instance).clearName();
                return this;
            }

            public Builder clearPreviousTimestampMillis() {
                copyOnWrite();
                ((Event) this.instance).clearPreviousTimestampMillis();
                return this;
            }

            public Builder clearTimestampMillis() {
                copyOnWrite();
                ((Event) this.instance).clearTimestampMillis();
                return this;
            }

            public Builder clearTriggerParams() {
                copyOnWrite();
                ((Event) this.instance).clearTriggerParams();
                return this;
            }

            public int getCount() {
                return ((Event) this.instance).getCount();
            }

            public String getName() {
                return ((Event) this.instance).getName();
            }

            public ByteString getNameBytes() {
                return ((Event) this.instance).getNameBytes();
            }

            public long getPreviousTimestampMillis() {
                return ((Event) this.instance).getPreviousTimestampMillis();
            }

            public long getTimestampMillis() {
                return ((Event) this.instance).getTimestampMillis();
            }

            public TriggerParam getTriggerParams(int i) {
                return ((Event) this.instance).getTriggerParams(i);
            }

            public int getTriggerParamsCount() {
                return ((Event) this.instance).getTriggerParamsCount();
            }

            public List<TriggerParam> getTriggerParamsList() {
                return Collections.unmodifiableList(((Event) this.instance).getTriggerParamsList());
            }

            public Builder removeTriggerParams(int i) {
                copyOnWrite();
                ((Event) this.instance).removeTriggerParams(i);
                return this;
            }

            public Builder setCount(int i) {
                copyOnWrite();
                ((Event) this.instance).setCount(i);
                return this;
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((Event) this.instance).setName(str);
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                copyOnWrite();
                ((Event) this.instance).setNameBytes(byteString);
                return this;
            }

            public Builder setPreviousTimestampMillis(long j) {
                copyOnWrite();
                ((Event) this.instance).setPreviousTimestampMillis(j);
                return this;
            }

            public Builder setTimestampMillis(long j) {
                copyOnWrite();
                ((Event) this.instance).setTimestampMillis(j);
                return this;
            }

            public Builder setTriggerParams(int i, TriggerParam triggerParam) {
                copyOnWrite();
                ((Event) this.instance).setTriggerParams(i, triggerParam);
                return this;
            }

            private Builder() {
                super(Event.DEFAULT_INSTANCE);
            }

            public Builder addTriggerParams(int i, TriggerParam triggerParam) {
                copyOnWrite();
                ((Event) this.instance).addTriggerParams(i, triggerParam);
                return this;
            }

            public Builder setTriggerParams(int i, TriggerParam.Builder builder) {
                copyOnWrite();
                ((Event) this.instance).setTriggerParams(i, (TriggerParam) builder.build());
                return this;
            }

            public Builder addTriggerParams(TriggerParam.Builder builder) {
                copyOnWrite();
                ((Event) this.instance).addTriggerParams((TriggerParam) builder.build());
                return this;
            }

            public Builder addTriggerParams(int i, TriggerParam.Builder builder) {
                copyOnWrite();
                ((Event) this.instance).addTriggerParams(i, (TriggerParam) builder.build());
                return this;
            }
        }

        static {
            Event event = new Event();
            DEFAULT_INSTANCE = event;
            C5705OooOooO.registerDefaultInstance(Event.class, event);
        }

        private Event() {
        }

        /* access modifiers changed from: private */
        public void addAllTriggerParams(Iterable<? extends TriggerParam> iterable) {
            ensureTriggerParamsIsMutable();
            C6163eyd3OXAZgV.addAll(iterable, this.triggerParams_);
        }

        /* access modifiers changed from: private */
        public void addTriggerParams(TriggerParam triggerParam) {
            triggerParam.getClass();
            ensureTriggerParamsIsMutable();
            this.triggerParams_.add(triggerParam);
        }

        /* access modifiers changed from: private */
        public void clearCount() {
            this.count_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        /* access modifiers changed from: private */
        public void clearPreviousTimestampMillis() {
            this.previousTimestampMillis_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearTimestampMillis() {
            this.timestampMillis_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearTriggerParams() {
            this.triggerParams_ = C5705OooOooO.emptyProtobufList();
        }

        private void ensureTriggerParamsIsMutable() {
            C6147OoooOOo ooooOOo = this.triggerParams_;
            if (!ooooOOo.isModifiable()) {
                this.triggerParams_ = C5705OooOooO.mutableCopy(ooooOOo);
            }
        }

        public static Event getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Event parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Event) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Event parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void removeTriggerParams(int i) {
            ensureTriggerParamsIsMutable();
            this.triggerParams_.remove(i);
        }

        /* access modifiers changed from: private */
        public void setCount(int i) {
            this.count_ = i;
        }

        /* access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.name_ = str;
        }

        /* access modifiers changed from: private */
        public void setNameBytes(ByteString byteString) {
            C6163eyd3OXAZgV.checkByteStringIsUtf8(byteString);
            this.name_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setPreviousTimestampMillis(long j) {
            this.previousTimestampMillis_ = j;
        }

        /* access modifiers changed from: private */
        public void setTimestampMillis(long j) {
            this.timestampMillis_ = j;
        }

        /* access modifiers changed from: private */
        public void setTriggerParams(int i, TriggerParam triggerParam) {
            triggerParam.getClass();
            ensureTriggerParamsIsMutable();
            this.triggerParams_.set(i, triggerParam);
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new Event();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002Ȉ\u0003\u0002\u0004\u0002\u0005\u0004", new Object[]{"triggerParams_", TriggerParam.class, "name_", "timestampMillis_", "previousTimestampMillis_", "count_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (Event.class) {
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

        public int getCount() {
            return this.count_;
        }

        public String getName() {
            return this.name_;
        }

        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        public long getPreviousTimestampMillis() {
            return this.previousTimestampMillis_;
        }

        public long getTimestampMillis() {
            return this.timestampMillis_;
        }

        public TriggerParam getTriggerParams(int i) {
            return (TriggerParam) this.triggerParams_.get(i);
        }

        public int getTriggerParamsCount() {
            return this.triggerParams_.size();
        }

        public List<TriggerParam> getTriggerParamsList() {
            return this.triggerParams_;
        }

        public TriggerParamOrBuilder getTriggerParamsOrBuilder(int i) {
            return (TriggerParamOrBuilder) this.triggerParams_.get(i);
        }

        public List<? extends TriggerParamOrBuilder> getTriggerParamsOrBuilderList() {
            return this.triggerParams_;
        }

        public static Builder newBuilder(Event event) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(event);
        }

        public static Event parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Event) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Event parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static Event parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* access modifiers changed from: private */
        public void addTriggerParams(int i, TriggerParam triggerParam) {
            triggerParam.getClass();
            ensureTriggerParamsIsMutable();
            this.triggerParams_.add(i, triggerParam);
        }

        public static Event parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static Event parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Event parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static Event parseFrom(InputStream inputStream) throws IOException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Event parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Event parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static Event parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (Event) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface EventOrBuilder extends o000OOo {
        int getCount();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        String getName();

        ByteString getNameBytes();

        long getPreviousTimestampMillis();

        long getTimestampMillis();

        TriggerParam getTriggerParams(int i);

        int getTriggerParamsCount();

        List<TriggerParam> getTriggerParamsList();

        /* synthetic */ boolean isInitialized();
    }

    public static final class ExperimentVariant extends C5705OooOooO implements ExperimentVariantOrBuilder {
        public static final int CONTENT_FIELD_NUMBER = 2;
        /* access modifiers changed from: private */
        public static final ExperimentVariant DEFAULT_INSTANCE;
        public static final int INDEX_FIELD_NUMBER = 1;
        private static volatile o00000O PARSER;
        private int bitField0_;
        private MessagesProto.Content content_;
        private int index_;

        public static final class Builder extends C6135Oooo0O0 implements ExperimentVariantOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearContent() {
                copyOnWrite();
                ((ExperimentVariant) this.instance).clearContent();
                return this;
            }

            public Builder clearIndex() {
                copyOnWrite();
                ((ExperimentVariant) this.instance).clearIndex();
                return this;
            }

            public MessagesProto.Content getContent() {
                return ((ExperimentVariant) this.instance).getContent();
            }

            public int getIndex() {
                return ((ExperimentVariant) this.instance).getIndex();
            }

            public boolean hasContent() {
                return ((ExperimentVariant) this.instance).hasContent();
            }

            public Builder mergeContent(MessagesProto.Content content) {
                copyOnWrite();
                ((ExperimentVariant) this.instance).mergeContent(content);
                return this;
            }

            public Builder setContent(MessagesProto.Content content) {
                copyOnWrite();
                ((ExperimentVariant) this.instance).setContent(content);
                return this;
            }

            public Builder setIndex(int i) {
                copyOnWrite();
                ((ExperimentVariant) this.instance).setIndex(i);
                return this;
            }

            private Builder() {
                super(ExperimentVariant.DEFAULT_INSTANCE);
            }

            public Builder setContent(MessagesProto.Content.Builder builder) {
                copyOnWrite();
                ((ExperimentVariant) this.instance).setContent((MessagesProto.Content) builder.build());
                return this;
            }
        }

        static {
            ExperimentVariant experimentVariant = new ExperimentVariant();
            DEFAULT_INSTANCE = experimentVariant;
            C5705OooOooO.registerDefaultInstance(ExperimentVariant.class, experimentVariant);
        }

        private ExperimentVariant() {
        }

        /* access modifiers changed from: private */
        public void clearContent() {
            this.content_ = null;
            this.bitField0_ &= -2;
        }

        /* access modifiers changed from: private */
        public void clearIndex() {
            this.index_ = 0;
        }

        public static ExperimentVariant getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeContent(MessagesProto.Content content) {
            content.getClass();
            MessagesProto.Content content2 = this.content_;
            if (content2 == null || content2 == MessagesProto.Content.getDefaultInstance()) {
                this.content_ = content;
            } else {
                this.content_ = (MessagesProto.Content) ((MessagesProto.Content.Builder) MessagesProto.Content.newBuilder(this.content_).mergeFrom(content)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ExperimentVariant parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExperimentVariant parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setContent(MessagesProto.Content content) {
            content.getClass();
            this.content_ = content;
            this.bitField0_ |= 1;
        }

        /* access modifiers changed from: private */
        public void setIndex(int i) {
            this.index_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new ExperimentVariant();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000", new Object[]{"bitField0_", "index_", "content_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (ExperimentVariant.class) {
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

        public MessagesProto.Content getContent() {
            MessagesProto.Content content = this.content_;
            return content == null ? MessagesProto.Content.getDefaultInstance() : content;
        }

        public int getIndex() {
            return this.index_;
        }

        public boolean hasContent() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ExperimentVariant experimentVariant) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(experimentVariant);
        }

        public static ExperimentVariant parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static ExperimentVariant parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static ExperimentVariant parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExperimentVariant parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static ExperimentVariant parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExperimentVariant parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static ExperimentVariant parseFrom(InputStream inputStream) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExperimentVariant parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static ExperimentVariant parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static ExperimentVariant parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (ExperimentVariant) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface ExperimentVariantOrBuilder extends o000OOo {
        MessagesProto.Content getContent();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        int getIndex();

        boolean hasContent();

        /* synthetic */ boolean isInitialized();
    }

    public enum ExperimentalCampaignState implements C6132Oooo {
        UNKNOWN_EXPERIMENTAL_CAMPAIGN_STATE(0),
        EXPERIMENT_DRAFT(1),
        EXPERIMENT_RUNNING(2),
        EXPERIMENT_STOPPED(3),
        EXPERIMENT_ROLLED_OUT(4),
        UNRECOGNIZED(-1);
        
        public static final int EXPERIMENT_DRAFT_VALUE = 1;
        public static final int EXPERIMENT_ROLLED_OUT_VALUE = 4;
        public static final int EXPERIMENT_RUNNING_VALUE = 2;
        public static final int EXPERIMENT_STOPPED_VALUE = 3;
        public static final int UNKNOWN_EXPERIMENTAL_CAMPAIGN_STATE_VALUE = 0;
        private static final C6143OoooO00 internalValueMap = null;
        private final int value;

        public static final class ExperimentalCampaignStateVerifier implements C6142OoooO0 {
            static final C6142OoooO0 INSTANCE = null;

            static {
                INSTANCE = new ExperimentalCampaignStateVerifier();
            }

            private ExperimentalCampaignStateVerifier() {
            }

            public boolean isInRange(int i) {
                return ExperimentalCampaignState.forNumber(i) != null;
            }
        }

        static {
            internalValueMap = new C6143OoooO00() {
                public ExperimentalCampaignState findValueByNumber(int i) {
                    return ExperimentalCampaignState.forNumber(i);
                }
            };
        }

        private ExperimentalCampaignState(int i) {
            this.value = i;
        }

        public static ExperimentalCampaignState forNumber(int i) {
            if (i == 0) {
                return UNKNOWN_EXPERIMENTAL_CAMPAIGN_STATE;
            }
            if (i == 1) {
                return EXPERIMENT_DRAFT;
            }
            if (i == 2) {
                return EXPERIMENT_RUNNING;
            }
            if (i == 3) {
                return EXPERIMENT_STOPPED;
            }
            if (i != 4) {
                return null;
            }
            return EXPERIMENT_ROLLED_OUT;
        }

        public static C6143OoooO00 internalGetValueMap() {
            return internalValueMap;
        }

        public static C6142OoooO0 internalGetVerifier() {
            return ExperimentalCampaignStateVerifier.INSTANCE;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ExperimentalCampaignState valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class Priority extends C5705OooOooO implements PriorityOrBuilder {
        /* access modifiers changed from: private */
        public static final Priority DEFAULT_INSTANCE;
        private static volatile o00000O PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 1;
        private int value_;

        public static final class Builder extends C6135Oooo0O0 implements PriorityOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearValue() {
                copyOnWrite();
                ((Priority) this.instance).clearValue();
                return this;
            }

            public int getValue() {
                return ((Priority) this.instance).getValue();
            }

            public Builder setValue(int i) {
                copyOnWrite();
                ((Priority) this.instance).setValue(i);
                return this;
            }

            private Builder() {
                super(Priority.DEFAULT_INSTANCE);
            }
        }

        static {
            Priority priority = new Priority();
            DEFAULT_INSTANCE = priority;
            C5705OooOooO.registerDefaultInstance(Priority.class, priority);
        }

        private Priority() {
        }

        /* access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0;
        }

        public static Priority getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Priority parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Priority) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Priority parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setValue(int i) {
            this.value_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new Priority();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (Priority.class) {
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

        public int getValue() {
            return this.value_;
        }

        public static Builder newBuilder(Priority priority) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(priority);
        }

        public static Priority parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Priority) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Priority parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static Priority parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Priority parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static Priority parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Priority parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static Priority parseFrom(InputStream inputStream) throws IOException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Priority parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static Priority parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static Priority parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (Priority) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface PriorityOrBuilder extends o000OOo {
        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        int getValue();

        /* synthetic */ boolean isInitialized();
    }

    public static final class ScionConversionEvent extends C5705OooOooO implements ScionConversionEventOrBuilder {
        /* access modifiers changed from: private */
        public static final ScionConversionEvent DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        private static volatile o00000O PARSER;
        private String name_ = "";

        public static final class Builder extends C6135Oooo0O0 implements ScionConversionEventOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearName() {
                copyOnWrite();
                ((ScionConversionEvent) this.instance).clearName();
                return this;
            }

            public String getName() {
                return ((ScionConversionEvent) this.instance).getName();
            }

            public ByteString getNameBytes() {
                return ((ScionConversionEvent) this.instance).getNameBytes();
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((ScionConversionEvent) this.instance).setName(str);
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                copyOnWrite();
                ((ScionConversionEvent) this.instance).setNameBytes(byteString);
                return this;
            }

            private Builder() {
                super(ScionConversionEvent.DEFAULT_INSTANCE);
            }
        }

        static {
            ScionConversionEvent scionConversionEvent = new ScionConversionEvent();
            DEFAULT_INSTANCE = scionConversionEvent;
            C5705OooOooO.registerDefaultInstance(ScionConversionEvent.class, scionConversionEvent);
        }

        private ScionConversionEvent() {
        }

        /* access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        public static ScionConversionEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static ScionConversionEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScionConversionEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.name_ = str;
        }

        /* access modifiers changed from: private */
        public void setNameBytes(ByteString byteString) {
            C6163eyd3OXAZgV.checkByteStringIsUtf8(byteString);
            this.name_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new ScionConversionEvent();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (ScionConversionEvent.class) {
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

        public String getName() {
            return this.name_;
        }

        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        public static Builder newBuilder(ScionConversionEvent scionConversionEvent) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(scionConversionEvent);
        }

        public static ScionConversionEvent parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static ScionConversionEvent parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static ScionConversionEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ScionConversionEvent parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static ScionConversionEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ScionConversionEvent parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static ScionConversionEvent parseFrom(InputStream inputStream) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ScionConversionEvent parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static ScionConversionEvent parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static ScionConversionEvent parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (ScionConversionEvent) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface ScionConversionEventOrBuilder extends o000OOo {
        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ boolean isInitialized();
    }

    public enum Trigger implements C6132Oooo {
        UNKNOWN_TRIGGER(0),
        APP_LAUNCH(1),
        ON_FOREGROUND(2),
        UNRECOGNIZED(-1);
        
        public static final int APP_LAUNCH_VALUE = 1;
        public static final int ON_FOREGROUND_VALUE = 2;
        public static final int UNKNOWN_TRIGGER_VALUE = 0;
        private static final C6143OoooO00 internalValueMap = null;
        private final int value;

        public static final class TriggerVerifier implements C6142OoooO0 {
            static final C6142OoooO0 INSTANCE = null;

            static {
                INSTANCE = new TriggerVerifier();
            }

            private TriggerVerifier() {
            }

            public boolean isInRange(int i) {
                return Trigger.forNumber(i) != null;
            }
        }

        static {
            internalValueMap = new C6143OoooO00() {
                public Trigger findValueByNumber(int i) {
                    return Trigger.forNumber(i);
                }
            };
        }

        private Trigger(int i) {
            this.value = i;
        }

        public static Trigger forNumber(int i) {
            if (i == 0) {
                return UNKNOWN_TRIGGER;
            }
            if (i == 1) {
                return APP_LAUNCH;
            }
            if (i != 2) {
                return null;
            }
            return ON_FOREGROUND;
        }

        public static C6143OoooO00 internalGetValueMap() {
            return internalValueMap;
        }

        public static C6142OoooO0 internalGetVerifier() {
            return TriggerVerifier.INSTANCE;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static Trigger valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class TriggerParam extends C5705OooOooO implements TriggerParamOrBuilder {
        /* access modifiers changed from: private */
        public static final TriggerParam DEFAULT_INSTANCE;
        public static final int DOUBLE_VALUE_FIELD_NUMBER = 5;
        public static final int FLOAT_VALUE_FIELD_NUMBER = 4;
        public static final int INT_VALUE_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 1;
        private static volatile o00000O PARSER = null;
        public static final int STRING_VALUE_FIELD_NUMBER = 2;
        private double doubleValue_;
        private float floatValue_;
        private long intValue_;
        private String name_ = "";
        private String stringValue_ = "";

        public static final class Builder extends C6135Oooo0O0 implements TriggerParamOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearDoubleValue() {
                copyOnWrite();
                ((TriggerParam) this.instance).clearDoubleValue();
                return this;
            }

            public Builder clearFloatValue() {
                copyOnWrite();
                ((TriggerParam) this.instance).clearFloatValue();
                return this;
            }

            public Builder clearIntValue() {
                copyOnWrite();
                ((TriggerParam) this.instance).clearIntValue();
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((TriggerParam) this.instance).clearName();
                return this;
            }

            public Builder clearStringValue() {
                copyOnWrite();
                ((TriggerParam) this.instance).clearStringValue();
                return this;
            }

            public double getDoubleValue() {
                return ((TriggerParam) this.instance).getDoubleValue();
            }

            public float getFloatValue() {
                return ((TriggerParam) this.instance).getFloatValue();
            }

            public long getIntValue() {
                return ((TriggerParam) this.instance).getIntValue();
            }

            public String getName() {
                return ((TriggerParam) this.instance).getName();
            }

            public ByteString getNameBytes() {
                return ((TriggerParam) this.instance).getNameBytes();
            }

            public String getStringValue() {
                return ((TriggerParam) this.instance).getStringValue();
            }

            public ByteString getStringValueBytes() {
                return ((TriggerParam) this.instance).getStringValueBytes();
            }

            public Builder setDoubleValue(double d) {
                copyOnWrite();
                ((TriggerParam) this.instance).setDoubleValue(d);
                return this;
            }

            public Builder setFloatValue(float f) {
                copyOnWrite();
                ((TriggerParam) this.instance).setFloatValue(f);
                return this;
            }

            public Builder setIntValue(long j) {
                copyOnWrite();
                ((TriggerParam) this.instance).setIntValue(j);
                return this;
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((TriggerParam) this.instance).setName(str);
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                copyOnWrite();
                ((TriggerParam) this.instance).setNameBytes(byteString);
                return this;
            }

            public Builder setStringValue(String str) {
                copyOnWrite();
                ((TriggerParam) this.instance).setStringValue(str);
                return this;
            }

            public Builder setStringValueBytes(ByteString byteString) {
                copyOnWrite();
                ((TriggerParam) this.instance).setStringValueBytes(byteString);
                return this;
            }

            private Builder() {
                super(TriggerParam.DEFAULT_INSTANCE);
            }
        }

        static {
            TriggerParam triggerParam = new TriggerParam();
            DEFAULT_INSTANCE = triggerParam;
            C5705OooOooO.registerDefaultInstance(TriggerParam.class, triggerParam);
        }

        private TriggerParam() {
        }

        /* access modifiers changed from: private */
        public void clearDoubleValue() {
            this.doubleValue_ = 0.0d;
        }

        /* access modifiers changed from: private */
        public void clearFloatValue() {
            this.floatValue_ = 0.0f;
        }

        /* access modifiers changed from: private */
        public void clearIntValue() {
            this.intValue_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        /* access modifiers changed from: private */
        public void clearStringValue() {
            this.stringValue_ = getDefaultInstance().getStringValue();
        }

        public static TriggerParam getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static TriggerParam parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TriggerParam) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TriggerParam parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setDoubleValue(double d) {
            this.doubleValue_ = d;
        }

        /* access modifiers changed from: private */
        public void setFloatValue(float f) {
            this.floatValue_ = f;
        }

        /* access modifiers changed from: private */
        public void setIntValue(long j) {
            this.intValue_ = j;
        }

        /* access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.name_ = str;
        }

        /* access modifiers changed from: private */
        public void setNameBytes(ByteString byteString) {
            C6163eyd3OXAZgV.checkByteStringIsUtf8(byteString);
            this.name_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setStringValue(String str) {
            str.getClass();
            this.stringValue_ = str;
        }

        /* access modifiers changed from: private */
        public void setStringValueBytes(ByteString byteString) {
            C6163eyd3OXAZgV.checkByteStringIsUtf8(byteString);
            this.stringValue_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new TriggerParam();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004\u0001\u0005\u0000", new Object[]{"name_", "stringValue_", "intValue_", "floatValue_", "doubleValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (TriggerParam.class) {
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

        public double getDoubleValue() {
            return this.doubleValue_;
        }

        public float getFloatValue() {
            return this.floatValue_;
        }

        public long getIntValue() {
            return this.intValue_;
        }

        public String getName() {
            return this.name_;
        }

        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        public String getStringValue() {
            return this.stringValue_;
        }

        public ByteString getStringValueBytes() {
            return ByteString.copyFromUtf8(this.stringValue_);
        }

        public static Builder newBuilder(TriggerParam triggerParam) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(triggerParam);
        }

        public static TriggerParam parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (TriggerParam) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static TriggerParam parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static TriggerParam parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TriggerParam parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static TriggerParam parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TriggerParam parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static TriggerParam parseFrom(InputStream inputStream) throws IOException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TriggerParam parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static TriggerParam parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static TriggerParam parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (TriggerParam) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface TriggerParamOrBuilder extends o000OOo {
        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        double getDoubleValue();

        float getFloatValue();

        long getIntValue();

        String getName();

        ByteString getNameBytes();

        String getStringValue();

        ByteString getStringValueBytes();

        /* synthetic */ boolean isInitialized();
    }

    public static final class TriggeringCondition extends C5705OooOooO implements TriggeringConditionOrBuilder {
        /* access modifiers changed from: private */
        public static final TriggeringCondition DEFAULT_INSTANCE;
        public static final int EVENT_FIELD_NUMBER = 2;
        public static final int FIAM_TRIGGER_FIELD_NUMBER = 1;
        private static volatile o00000O PARSER;
        private int conditionCase_ = 0;
        private Object condition_;

        public static final class Builder extends C6135Oooo0O0 implements TriggeringConditionOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r1) {
                this();
            }

            public Builder clearCondition() {
                copyOnWrite();
                ((TriggeringCondition) this.instance).clearCondition();
                return this;
            }

            public Builder clearEvent() {
                copyOnWrite();
                ((TriggeringCondition) this.instance).clearEvent();
                return this;
            }

            public Builder clearFiamTrigger() {
                copyOnWrite();
                ((TriggeringCondition) this.instance).clearFiamTrigger();
                return this;
            }

            public ConditionCase getConditionCase() {
                return ((TriggeringCondition) this.instance).getConditionCase();
            }

            public Event getEvent() {
                return ((TriggeringCondition) this.instance).getEvent();
            }

            public Trigger getFiamTrigger() {
                return ((TriggeringCondition) this.instance).getFiamTrigger();
            }

            public int getFiamTriggerValue() {
                return ((TriggeringCondition) this.instance).getFiamTriggerValue();
            }

            public boolean hasEvent() {
                return ((TriggeringCondition) this.instance).hasEvent();
            }

            public boolean hasFiamTrigger() {
                return ((TriggeringCondition) this.instance).hasFiamTrigger();
            }

            public Builder mergeEvent(Event event) {
                copyOnWrite();
                ((TriggeringCondition) this.instance).mergeEvent(event);
                return this;
            }

            public Builder setEvent(Event event) {
                copyOnWrite();
                ((TriggeringCondition) this.instance).setEvent(event);
                return this;
            }

            public Builder setFiamTrigger(Trigger trigger) {
                copyOnWrite();
                ((TriggeringCondition) this.instance).setFiamTrigger(trigger);
                return this;
            }

            public Builder setFiamTriggerValue(int i) {
                copyOnWrite();
                ((TriggeringCondition) this.instance).setFiamTriggerValue(i);
                return this;
            }

            private Builder() {
                super(TriggeringCondition.DEFAULT_INSTANCE);
            }

            public Builder setEvent(Event.Builder builder) {
                copyOnWrite();
                ((TriggeringCondition) this.instance).setEvent((Event) builder.build());
                return this;
            }
        }

        public enum ConditionCase {
            FIAM_TRIGGER(1),
            EVENT(2),
            CONDITION_NOT_SET(0);
            
            private final int value;

            private ConditionCase(int i) {
                this.value = i;
            }

            public static ConditionCase forNumber(int i) {
                if (i == 0) {
                    return CONDITION_NOT_SET;
                }
                if (i == 1) {
                    return FIAM_TRIGGER;
                }
                if (i != 2) {
                    return null;
                }
                return EVENT;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ConditionCase valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            TriggeringCondition triggeringCondition = new TriggeringCondition();
            DEFAULT_INSTANCE = triggeringCondition;
            C5705OooOooO.registerDefaultInstance(TriggeringCondition.class, triggeringCondition);
        }

        private TriggeringCondition() {
        }

        /* access modifiers changed from: private */
        public void clearCondition() {
            this.conditionCase_ = 0;
            this.condition_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvent() {
            if (this.conditionCase_ == 2) {
                this.conditionCase_ = 0;
                this.condition_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearFiamTrigger() {
            if (this.conditionCase_ == 1) {
                this.conditionCase_ = 0;
                this.condition_ = null;
            }
        }

        public static TriggeringCondition getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeEvent(Event event) {
            event.getClass();
            if (this.conditionCase_ != 2 || this.condition_ == Event.getDefaultInstance()) {
                this.condition_ = event;
            } else {
                this.condition_ = ((Event.Builder) Event.newBuilder((Event) this.condition_).mergeFrom(event)).buildPartial();
            }
            this.conditionCase_ = 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static TriggeringCondition parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TriggeringCondition parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static o00000O parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setEvent(Event event) {
            event.getClass();
            this.condition_ = event;
            this.conditionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setFiamTrigger(Trigger trigger) {
            this.condition_ = Integer.valueOf(trigger.getNumber());
            this.conditionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setFiamTriggerValue(int i) {
            this.conditionCase_ = 1;
            this.condition_ = Integer.valueOf(i);
        }

        public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[generatedMessageLite$MethodToInvoke.ordinal()]) {
                case 1:
                    return new TriggeringCondition();
                case 2:
                    return new Builder((AnonymousClass1) null);
                case 3:
                    return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001?\u0000\u0002<\u0000", new Object[]{"condition_", "conditionCase_", Event.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    o00000O o00000o = PARSER;
                    if (o00000o == null) {
                        synchronized (TriggeringCondition.class) {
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

        public ConditionCase getConditionCase() {
            return ConditionCase.forNumber(this.conditionCase_);
        }

        public Event getEvent() {
            return this.conditionCase_ == 2 ? (Event) this.condition_ : Event.getDefaultInstance();
        }

        public Trigger getFiamTrigger() {
            if (this.conditionCase_ != 1) {
                return Trigger.UNKNOWN_TRIGGER;
            }
            Trigger forNumber = Trigger.forNumber(((Integer) this.condition_).intValue());
            return forNumber == null ? Trigger.UNRECOGNIZED : forNumber;
        }

        public int getFiamTriggerValue() {
            if (this.conditionCase_ == 1) {
                return ((Integer) this.condition_).intValue();
            }
            return 0;
        }

        public boolean hasEvent() {
            return this.conditionCase_ == 2;
        }

        public boolean hasFiamTrigger() {
            return this.conditionCase_ == 1;
        }

        public static Builder newBuilder(TriggeringCondition triggeringCondition) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(triggeringCondition);
        }

        public static TriggeringCondition parseDelimitedFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static TriggeringCondition parseFrom(ByteBuffer byteBuffer, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteBuffer, oooOo);
        }

        public static TriggeringCondition parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TriggeringCondition parseFrom(ByteString byteString, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, byteString, oooOo);
        }

        public static TriggeringCondition parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TriggeringCondition parseFrom(byte[] bArr, OooOo oooOo) throws InvalidProtocolBufferException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr, oooOo);
        }

        public static TriggeringCondition parseFrom(InputStream inputStream) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TriggeringCondition parseFrom(InputStream inputStream, OooOo oooOo) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, inputStream, oooOo);
        }

        public static TriggeringCondition parseFrom(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB);
        }

        public static TriggeringCondition parseFrom(OyIbF7L6XB oyIbF7L6XB, OooOo oooOo) throws IOException {
            return (TriggeringCondition) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, oyIbF7L6XB, oooOo);
        }
    }

    public interface TriggeringConditionOrBuilder extends o000OOo {
        TriggeringCondition.ConditionCase getConditionCase();

        /* synthetic */ o0O0O00 getDefaultInstanceForType();

        Event getEvent();

        Trigger getFiamTrigger();

        int getFiamTriggerValue();

        boolean hasEvent();

        boolean hasFiamTrigger();

        /* synthetic */ boolean isInitialized();
    }

    private CommonTypesProto() {
    }

    public static void registerAllExtensions(OooOo oooOo) {
    }
}
