package oOOO0O0O.o0o00oO;

import com.google.firebase.inappmessaging.CommonTypesProto;
import com.google.firebase.inappmessaging.MessagesProto;
import com.google.internal.firebase.inappmessaging.v1.CampaignProto$ThickContent$PayloadCase;
import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.google.protobuf.MapFieldLite;
import java.util.Collections;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5556R7N8DF4OVS extends C5705OooOooO implements o000OOo {
    public static final int CONTENT_FIELD_NUMBER = 3;
    public static final int DATA_BUNDLE_FIELD_NUMBER = 8;
    /* access modifiers changed from: private */
    public static final C5556R7N8DF4OVS DEFAULT_INSTANCE;
    public static final int EXPERIMENTAL_PAYLOAD_FIELD_NUMBER = 2;
    public static final int IS_TEST_CAMPAIGN_FIELD_NUMBER = 7;
    private static volatile o00000O PARSER = null;
    public static final int PRIORITY_FIELD_NUMBER = 4;
    public static final int TRIGGERING_CONDITIONS_FIELD_NUMBER = 5;
    public static final int VANILLA_PAYLOAD_FIELD_NUMBER = 1;
    private int bitField0_;
    private MessagesProto.Content content_;
    private MapFieldLite<String, String> dataBundle_ = MapFieldLite.emptyMapField();
    private boolean isTestCampaign_;
    private int payloadCase_ = 0;
    private Object payload_;
    private CommonTypesProto.Priority priority_;
    private C6147OoooOOo triggeringConditions_ = C5705OooOooO.emptyProtobufList();

    static {
        C5556R7N8DF4OVS r7n8df4ovs = new C5556R7N8DF4OVS();
        DEFAULT_INSTANCE = r7n8df4ovs;
        C5705OooOooO.registerDefaultInstance(C5556R7N8DF4OVS.class, r7n8df4ovs);
    }

    public final CampaignProto$ThickContent$PayloadCase BsUTWEAMAI() {
        return CampaignProto$ThickContent$PayloadCase.forNumber(this.payloadCase_);
    }

    public final boolean DxDJysLV5r() {
        return this.isTestCampaign_;
    }

    public final CommonTypesProto.Priority R7N8DF4OVS() {
        CommonTypesProto.Priority priority = this.priority_;
        return priority == null ? CommonTypesProto.Priority.getDefaultInstance() : priority;
    }

    public final C5558cWbN6pumKk SJowARcXwM() {
        return this.payloadCase_ == 1 ? (C5558cWbN6pumKk) this.payload_ : C5558cWbN6pumKk.BsUTWEAMAI();
    }

    public final Map Wja3o2vx62() {
        return Collections.unmodifiableMap(this.dataBundle_);
    }

    public final C6147OoooOOo cWbN6pumKk() {
        return this.triggeringConditions_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5555HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5556R7N8DF4OVS();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\b\u0007\u0001\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005\u001b\u0007\u0007\b2", new Object[]{"payload_", "payloadCase_", "bitField0_", C5558cWbN6pumKk.class, C5559eyd3OXAZgV.class, "content_", "priority_", "triggeringConditions_", CommonTypesProto.TriggeringCondition.class, "isTestCampaign_", "dataBundle_", C5553BsUTWEAMAI.HISPj7KHQ7});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5556R7N8DF4OVS.class) {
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

    public final C5559eyd3OXAZgV eyd3OXAZgV() {
        return this.payloadCase_ == 2 ? (C5559eyd3OXAZgV) this.payload_ : C5559eyd3OXAZgV.BsUTWEAMAI();
    }

    public final MessagesProto.Content getContent() {
        MessagesProto.Content content = this.content_;
        return content == null ? MessagesProto.Content.getDefaultInstance() : content;
    }
}
