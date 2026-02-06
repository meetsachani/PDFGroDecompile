package oOOO0O0O.oOo0000O;

import com.ironsource.e4;
import io.grpc.Status$Code;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7613SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public final class o000O000 {
    public static final C7613SJowARcXwM cWbN6pumKk = new C7613SJowARcXwM("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    public final C9727o00oOoo BsUTWEAMAI;
    public final Integer DxDJysLV5r;
    public final Long HISPj7KHQ7;
    public final o00oO0O R7N8DF4OVS;
    public final Boolean Wja3o2vx62;
    public final Integer eyd3OXAZgV;

    public o000O000(Map map, boolean z, int i, int i2) {
        C9727o00oOoo o00oooo;
        o00oO0O o00oo0o;
        Map map2 = map;
        this.HISPj7KHQ7 = C9659o0000Ooo.OyIbF7L6XB(e4.f, map2);
        this.Wja3o2vx62 = C9659o0000Ooo.Wja3o2vx62("waitForReady", map2);
        Integer R7N8DF4OVS2 = C9659o0000Ooo.R7N8DF4OVS("maxResponseMessageBytes", map2);
        this.eyd3OXAZgV = R7N8DF4OVS2;
        if (R7N8DF4OVS2 != null) {
            C5505OooOOO0.Oooo0o0(R7N8DF4OVS2, "maxInboundMessageSize %s exceeds bounds", R7N8DF4OVS2.intValue() >= 0);
        }
        Integer R7N8DF4OVS3 = C9659o0000Ooo.R7N8DF4OVS("maxRequestMessageBytes", map2);
        this.DxDJysLV5r = R7N8DF4OVS3;
        if (R7N8DF4OVS3 != null) {
            C5505OooOOO0.Oooo0o0(R7N8DF4OVS3, "maxOutboundMessageSize %s exceeds bounds", R7N8DF4OVS3.intValue() >= 0);
        }
        Map cWbN6pumKk2 = z ? C9659o0000Ooo.cWbN6pumKk("retryPolicy", map2) : null;
        if (cWbN6pumKk2 == null) {
            o00oooo = null;
        } else {
            Integer R7N8DF4OVS4 = C9659o0000Ooo.R7N8DF4OVS("maxAttempts", cWbN6pumKk2);
            C5505OooOOO0.OoooO0O(R7N8DF4OVS4, "maxAttempts cannot be empty");
            int intValue = R7N8DF4OVS4.intValue();
            C5505OooOOO0.Oooo0OO(intValue, "maxAttempts must be greater than 1: %s", intValue >= 2);
            int min = Math.min(intValue, i);
            Long OyIbF7L6XB = C9659o0000Ooo.OyIbF7L6XB("initialBackoff", cWbN6pumKk2);
            C5505OooOOO0.OoooO0O(OyIbF7L6XB, "initialBackoff cannot be empty");
            long longValue = OyIbF7L6XB.longValue();
            C5505OooOOO0.Oooo0oo(longValue > 0, "initialBackoffNanos must be greater than 0: %s", longValue);
            Long OyIbF7L6XB2 = C9659o0000Ooo.OyIbF7L6XB("maxBackoff", cWbN6pumKk2);
            C5505OooOOO0.OoooO0O(OyIbF7L6XB2, "maxBackoff cannot be empty");
            long longValue2 = OyIbF7L6XB2.longValue();
            C5505OooOOO0.Oooo0oo(longValue2 > 0, "maxBackoff must be greater than 0: %s", longValue2);
            Double BsUTWEAMAI2 = C9659o0000Ooo.BsUTWEAMAI("backoffMultiplier", cWbN6pumKk2);
            C5505OooOOO0.OoooO0O(BsUTWEAMAI2, "backoffMultiplier cannot be empty");
            double doubleValue = BsUTWEAMAI2.doubleValue();
            C5505OooOOO0.Oooo0o0(BsUTWEAMAI2, "backoffMultiplier must be greater than 0: %s", doubleValue > 0.0d);
            Long OyIbF7L6XB3 = C9659o0000Ooo.OyIbF7L6XB("perAttemptRecvTimeout", cWbN6pumKk2);
            C5505OooOOO0.Oooo0o0(OyIbF7L6XB3, "perAttemptRecvTimeout cannot be negative: %s", OyIbF7L6XB3 == null || OyIbF7L6XB3.longValue() >= 0);
            Set eyd3OXAZgV2 = o00O0O00.eyd3OXAZgV("retryableStatusCodes", cWbN6pumKk2);
            C8252OooO0OO.OooOoOO("retryableStatusCodes", "%s is required in retry policy", eyd3OXAZgV2 != null);
            C8252OooO0OO.OooOoOO("retryableStatusCodes", "%s must not contain OK", !eyd3OXAZgV2.contains(Status$Code.OK));
            C5505OooOOO0.Oooo0oO(OyIbF7L6XB3 != null || !eyd3OXAZgV2.isEmpty(), "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            o00oooo = new C9727o00oOoo(min, longValue, longValue2, doubleValue, OyIbF7L6XB3, eyd3OXAZgV2);
        }
        this.BsUTWEAMAI = o00oooo;
        Map cWbN6pumKk3 = z ? C9659o0000Ooo.cWbN6pumKk("hedgingPolicy", map2) : null;
        if (cWbN6pumKk3 == null) {
            o00oo0o = null;
        } else {
            Integer R7N8DF4OVS5 = C9659o0000Ooo.R7N8DF4OVS("maxAttempts", cWbN6pumKk3);
            C5505OooOOO0.OoooO0O(R7N8DF4OVS5, "maxAttempts cannot be empty");
            int intValue2 = R7N8DF4OVS5.intValue();
            C5505OooOOO0.Oooo0OO(intValue2, "maxAttempts must be greater than 1: %s", intValue2 >= 2);
            int min2 = Math.min(intValue2, i2);
            Long OyIbF7L6XB4 = C9659o0000Ooo.OyIbF7L6XB("hedgingDelay", cWbN6pumKk3);
            C5505OooOOO0.OoooO0O(OyIbF7L6XB4, "hedgingDelay cannot be empty");
            long longValue3 = OyIbF7L6XB4.longValue();
            C5505OooOOO0.Oooo0oo(longValue3 >= 0, "hedgingDelay must not be negative: %s", longValue3);
            Set<T> eyd3OXAZgV3 = o00O0O00.eyd3OXAZgV("nonFatalStatusCodes", cWbN6pumKk3);
            if (eyd3OXAZgV3 == null) {
                eyd3OXAZgV3 = Collections.unmodifiableSet(EnumSet.noneOf(Status$Code.class));
            } else {
                C8252OooO0OO.OooOoOO("nonFatalStatusCodes", "%s must not contain OK", !eyd3OXAZgV3.contains(Status$Code.OK));
            }
            o00oo0o = new o00oO0O(min2, longValue3, eyd3OXAZgV3);
        }
        this.R7N8DF4OVS = o00oo0o;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o000O000)) {
            return false;
        }
        o000O000 o000o000 = (o000O000) obj;
        return C4651Wja3o2vx62.OooOo00(this.HISPj7KHQ7, o000o000.HISPj7KHQ7) && C4651Wja3o2vx62.OooOo00(this.Wja3o2vx62, o000o000.Wja3o2vx62) && C4651Wja3o2vx62.OooOo00(this.eyd3OXAZgV, o000o000.eyd3OXAZgV) && C4651Wja3o2vx62.OooOo00(this.DxDJysLV5r, o000o000.DxDJysLV5r) && C4651Wja3o2vx62.OooOo00(this.BsUTWEAMAI, o000o000.BsUTWEAMAI) && C4651Wja3o2vx62.OooOo00(this.R7N8DF4OVS, o000o000.R7N8DF4OVS);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.HISPj7KHQ7, "timeoutNanos");
        o000oOoO.eyd3OXAZgV(this.Wja3o2vx62, "waitForReady");
        o000oOoO.eyd3OXAZgV(this.eyd3OXAZgV, "maxInboundMessageSize");
        o000oOoO.eyd3OXAZgV(this.DxDJysLV5r, "maxOutboundMessageSize");
        o000oOoO.eyd3OXAZgV(this.BsUTWEAMAI, "retryPolicy");
        o000oOoO.eyd3OXAZgV(this.R7N8DF4OVS, "hedgingPolicy");
        return o000oOoO.toString();
    }
}
