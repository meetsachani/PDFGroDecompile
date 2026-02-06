package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6924OooOo0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.DxDJysLV5r;
import io.grpc.okhttp.internal.Protocol;
import java.io.Serializable;
import java.net.ProtocolException;
import java.util.ArrayList;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7030OooOo0O;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class OyIbF7L6XB implements cWbN6pumKk {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;
    public Object o0000OOo;

    public /* synthetic */ OyIbF7L6XB() {
        this.o0000OO0 = 8;
    }

    public static OyIbF7L6XB HISPj7KHQ7(String str) {
        int i;
        Protocol protocol;
        String str2;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                protocol = Protocol.HTTP_1_0;
            } else if (charAt == 1) {
                protocol = Protocol.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (str.startsWith("ICY ")) {
            protocol = Protocol.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                int parseInt = Integer.parseInt(str.substring(i, i2));
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) == ' ') {
                    str2 = str.substring(i + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                return new OyIbF7L6XB((Object) protocol, parseInt, (Serializable) str2, 7);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public C8501OooooOo m() {
        throw null;
    }

    public void reset() {
        C6924OooOo0 oooOo0 = (C6924OooOo0) this.o0000OOO;
        C8492OoooOOO DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(this.o0000OO, oooOo0.HISPj7KHQ7);
        C7031OooOo0o oooOo0o = oooOo0.Wja3o2vx62;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, DxDJysLV5r);
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 3:
                StringBuilder sb = new StringBuilder("TimeRange{timeRangeType=");
                int i = this.o0000OO;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "START_MS_TO_BEFORE_VIEW_THROUGH" : "START_END" : "BEFORE_VIEW_THROUGH" : "AFTER_VIEW_THROUGH" : "ALL_TIME");
                sb.append(", startPlayTimeMs=");
                sb.append((Integer) this.o0000OOO);
                sb.append(", endPlayTimeMs=");
                sb.append((Integer) this.o0000OOo);
                sb.append('}');
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((Protocol) this.o0000OOO) == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb2.append(' ');
                sb2.append(this.o0000OO);
                String str = (String) this.o0000OOo;
                if (str != null) {
                    sb2.append(' ');
                    sb2.append(str);
                }
                return sb2.toString();
            case 8:
                StringBuilder sb3 = new StringBuilder();
                sb3.append((String) this.o0000OOO);
                sb3.append("://");
                int i2 = -1;
                if (((String) this.o0000OOo).indexOf(58) != -1) {
                    sb3.append('[');
                    sb3.append((String) this.o0000OOo);
                    sb3.append(']');
                } else {
                    sb3.append((String) this.o0000OOo);
                }
                int i3 = this.o0000OO;
                if (i3 == -1) {
                    String str2 = (String) this.o0000OOO;
                    i3 = str2.equals("http") ? 80 : str2.equals(TournamentShareDialogURIBuilder.scheme) ? 443 : -1;
                }
                String str3 = (String) this.o0000OOO;
                if (str3.equals("http")) {
                    i2 = 80;
                } else if (str3.equals(TournamentShareDialogURIBuilder.scheme)) {
                    i2 = 443;
                }
                if (i3 != i2) {
                    sb3.append(':');
                    sb3.append(i3);
                }
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ OyIbF7L6XB(int i, Object obj, Object obj2, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
    }

    public OyIbF7L6XB(int i, C8577R7N8DF4OVS r7n8df4ovs) {
        Object obj;
        this.o0000OO0 = 0;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "scope");
        this.o0000OO = i;
        C6924OooOo0 oooOo0 = new C6924OooOo0(i, r7n8df4ovs);
        this.o0000OOO = oooOo0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB oyIbF7L6XB = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB(oooOo0.eyd3OXAZgV, 3);
        C7030OooOo0O HISPj7KHQ7 = C8499OooooO0.HISPj7KHQ7();
        if (i == 0) {
            obj = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.eyd3OXAZgV.HISPj7KHQ7;
        } else {
            obj = new DxDJysLV5r(i);
        }
        this.o0000OOo = BsUTWEAMAI.OooO0oo(oyIbF7L6XB, r7n8df4ovs, HISPj7KHQ7, obj);
    }

    public /* synthetic */ OyIbF7L6XB(Object obj, int i, Serializable serializable, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OO = i;
        this.o0000OOo = serializable;
    }

    public OyIbF7L6XB(int i, ArrayList arrayList, String str) {
        this.o0000OO0 = 2;
        this.o0000OO = i;
        if (arrayList != null) {
            this.o0000OOO = arrayList;
        } else {
            this.o0000OOO = new ArrayList();
        }
        this.o0000OOo = str;
    }

    public OyIbF7L6XB(int i, String str) {
        this.o0000OO0 = 6;
        this.o0000OO = i;
        this.o0000OOO = null;
        this.o0000OOo = str;
    }
}
