package oOOO0O0O.o000o0oO;

import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.R7N8DF4OVS;
import androidx.datastore.preferences.protobuf.SJowARcXwM;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import oOOO0O0O.o000oOoo.C1688OooOOOo;
import oOOO0O0O.o000oOoo.C1692OooOo;
import oOOO0O0O.o000oOoo.C1698OooOoO0;
import oOOO0O0O.o000oOoo.C1724OoooOoo;
import oOOO0O0O.o000oOoo.C1726Ooooo0o;
import oOOO0O0O.o000oOoo.C1728OooooOO;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1740o000oOoO;

/* renamed from: oOOO0O0O.o000o0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1634DxDJysLV5r extends C0353OooO0Oo {
    private static final C1634DxDJysLV5r DEFAULT_INSTANCE;
    private static volatile C1724OoooOoo PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite<String, C1638SJowARcXwM> preferences_ = MapFieldLite.emptyMapField();

    static {
        C1634DxDJysLV5r dxDJysLV5r = new C1634DxDJysLV5r();
        DEFAULT_INSTANCE = dxDJysLV5r;
        C0353OooO0Oo.OooO0OO(C1634DxDJysLV5r.class, dxDJysLV5r);
    }

    public static C1634DxDJysLV5r OooO(InputStream inputStream) {
        C1634DxDJysLV5r dxDJysLV5r = DEFAULT_INSTANCE;
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(inputStream);
        C1688OooOOOo Wja3o2vx62 = C1688OooOOOo.Wja3o2vx62();
        C0353OooO0Oo OooO0O0 = dxDJysLV5r.OooO0O0();
        try {
            C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
            HISPj7KHQ7.getClass();
            C1731Oooooo0 Wja3o2vx622 = HISPj7KHQ7.Wja3o2vx62(OooO0O0.getClass());
            SJowARcXwM sJowARcXwM = r7n8df4ovs.DxDJysLV5r;
            if (sJowARcXwM == null) {
                sJowARcXwM = new SJowARcXwM(r7n8df4ovs);
            }
            Wja3o2vx622.Wja3o2vx62(OooO0O0, sJowARcXwM, Wja3o2vx62);
            Wja3o2vx622.makeImmutable(OooO0O0);
            if (C0353OooO0Oo.SJowARcXwM(OooO0O0, true)) {
                return (C1634DxDJysLV5r) OooO0O0;
            }
            throw new UninitializedMessageException((C1740o000oOoO) OooO0O0).asInvalidProtocolBufferException().setUnfinishedMessage(OooO0O0);
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(OooO0O0);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(OooO0O0);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(OooO0O0);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public static MapFieldLite OooO0o(C1634DxDJysLV5r dxDJysLV5r) {
        if (!dxDJysLV5r.preferences_.isMutable()) {
            dxDJysLV5r.preferences_ = dxDJysLV5r.preferences_.mutableCopy();
        }
        return dxDJysLV5r.preferences_;
    }

    public static C1639Wja3o2vx62 OooO0oo() {
        C1634DxDJysLV5r dxDJysLV5r = DEFAULT_INSTANCE;
        dxDJysLV5r.getClass();
        return (C1639Wja3o2vx62) ((C1692OooOo) dxDJysLV5r.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public final Object DxDJysLV5r(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (C1635HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C1634DxDJysLV5r();
            case 2:
                return new C1692OooOo(DEFAULT_INSTANCE);
            case 3:
                return new C1728OooooOO(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", C1641eyd3OXAZgV.HISPj7KHQ7});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                C1724OoooOoo ooooOoo = PARSER;
                if (ooooOoo == null) {
                    synchronized (C1634DxDJysLV5r.class) {
                        try {
                            ooooOoo = PARSER;
                            if (ooooOoo == null) {
                                ooooOoo = new C1698OooOoO0(DEFAULT_INSTANCE);
                                PARSER = ooooOoo;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return ooooOoo;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map OooO0oO() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
