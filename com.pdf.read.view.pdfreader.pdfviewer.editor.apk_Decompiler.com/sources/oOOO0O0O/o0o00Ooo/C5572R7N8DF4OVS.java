package oOOO0O0O.o0o00oOO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5572R7N8DF4OVS extends C5705OooOooO implements o000OOo {
    public static final int ALREADY_SEEN_CAMPAIGNS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C5572R7N8DF4OVS DEFAULT_INSTANCE;
    private static volatile o00000O PARSER;
    private C6147OoooOOo alreadySeenCampaigns_ = C5705OooOooO.emptyProtobufList();

    static {
        C5572R7N8DF4OVS r7n8df4ovs = new C5572R7N8DF4OVS();
        DEFAULT_INSTANCE = r7n8df4ovs;
        C5705OooOooO.registerDefaultInstance(C5572R7N8DF4OVS.class, r7n8df4ovs);
    }

    public static C5560BsUTWEAMAI BsUTWEAMAI() {
        return (C5560BsUTWEAMAI) DEFAULT_INSTANCE.createBuilder();
    }

    public static C5572R7N8DF4OVS DxDJysLV5r() {
        return DEFAULT_INSTANCE;
    }

    public static C5560BsUTWEAMAI R7N8DF4OVS(C5572R7N8DF4OVS r7n8df4ovs) {
        return (C5560BsUTWEAMAI) DEFAULT_INSTANCE.createBuilder(r7n8df4ovs);
    }

    public static void Wja3o2vx62(C5572R7N8DF4OVS r7n8df4ovs, C5576eyd3OXAZgV eyd3oxazgv) {
        r7n8df4ovs.getClass();
        eyd3oxazgv.getClass();
        C6147OoooOOo ooooOOo = r7n8df4ovs.alreadySeenCampaigns_;
        if (!ooooOOo.isModifiable()) {
            r7n8df4ovs.alreadySeenCampaigns_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        r7n8df4ovs.alreadySeenCampaigns_.add(eyd3oxazgv);
    }

    public static o00000O parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5561DxDJysLV5r.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5572R7N8DF4OVS();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"alreadySeenCampaigns_", C5576eyd3OXAZgV.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5572R7N8DF4OVS.class) {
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

    public final C6147OoooOOo eyd3OXAZgV() {
        return this.alreadySeenCampaigns_;
    }
}
