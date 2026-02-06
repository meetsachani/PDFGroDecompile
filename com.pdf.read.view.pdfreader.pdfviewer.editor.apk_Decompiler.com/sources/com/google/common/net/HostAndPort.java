package com.google.common.net;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class HostAndPort implements Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    private HostAndPort(String str, int i, boolean z) {
        this.host = str;
        this.port = i;
        this.hasBracketlessColons = z;
    }

    public static HostAndPort fromHost(String str) {
        HostAndPort fromString = fromString(str);
        C5505OooOOO0.Oooo0o0(str, "Host has a port: %s", !fromString.hasPort());
        return fromString;
    }

    public static HostAndPort fromParts(String str, int i) {
        C5505OooOOO0.Oooo0OO(i, "Port out of range: %s", isValidPort(i));
        HostAndPort fromString = fromString(str);
        C5505OooOOO0.Oooo0o0(str, "Host has a port: %s", !fromString.hasPort());
        return new HostAndPort(fromString.host, i, fromString.hasBracketlessColons);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.common.net.HostAndPort fromString(java.lang.String r9) {
        /*
            r9.getClass()
            java.lang.String r0 = "["
            boolean r0 = r9.startsWith(r0)
            r1 = 1
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L_0x0019
            java.lang.String[] r0 = getHostAndPortFromBracketedHost(r9)
            r4 = r0[r3]
            r0 = r0[r1]
        L_0x0016:
            r5 = r4
            r4 = r3
            goto L_0x003c
        L_0x0019:
            r0 = 58
            int r4 = r9.indexOf(r0)
            if (r4 < 0) goto L_0x0032
            int r5 = r4 + 1
            int r0 = r9.indexOf(r0, r5)
            if (r0 != r2) goto L_0x0032
            java.lang.String r4 = r9.substring(r3, r4)
            java.lang.String r0 = r9.substring(r5)
            goto L_0x0016
        L_0x0032:
            if (r4 < 0) goto L_0x0036
            r0 = r1
            goto L_0x0037
        L_0x0036:
            r0 = r3
        L_0x0037:
            r4 = 0
            r5 = r9
            r8 = r4
            r4 = r0
            r0 = r8
        L_0x003c:
            boolean r6 = com.google.common.base.BsUTWEAMAI.eyd3OXAZgV(r0)
            if (r6 != 0) goto L_0x0084
            java.lang.String r2 = "+"
            boolean r2 = r0.startsWith(r2)
            if (r2 != 0) goto L_0x0064
            oOOO0O0O.o0Ooo0oO.Wja3o2vx62 r2 = oOOO0O0O.o0Ooo0oO.C5394Wja3o2vx62.o0000OO
            r2.getClass()
            int r6 = r0.length()
            int r6 = r6 - r1
        L_0x0054:
            if (r6 < 0) goto L_0x0065
            char r7 = r0.charAt(r6)
            boolean r7 = r2.eyd3OXAZgV(r7)
            if (r7 != 0) goto L_0x0061
            goto L_0x0064
        L_0x0061:
            int r6 = r6 + -1
            goto L_0x0054
        L_0x0064:
            r1 = r3
        L_0x0065:
            java.lang.String r2 = "Unparseable port number: %s"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo0o0(r9, r2, r1)
            int r2 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0078 }
            boolean r0 = isValidPort(r2)
            java.lang.String r1 = "Port number out of range: %s"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo0o0(r9, r1, r0)
            goto L_0x0084
        L_0x0078:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unparseable port number: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        L_0x0084:
            com.google.common.net.HostAndPort r9 = new com.google.common.net.HostAndPort
            r9.<init>(r5, r2, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.net.HostAndPort.fromString(java.lang.String):com.google.common.net.HostAndPort");
    }

    private static String[] getHostAndPortFromBracketedHost(String str) {
        boolean z = false;
        C5505OooOOO0.Oooo0o0(str, "Bracketed host-port string must start with a bracket: %s", str.charAt(0) == '[');
        int indexOf = str.indexOf(58);
        int lastIndexOf = str.lastIndexOf(93);
        C5505OooOOO0.Oooo0o0(str, "Invalid bracketed host/port: %s", indexOf > -1 && lastIndexOf > indexOf);
        String substring = str.substring(1, lastIndexOf);
        int i = lastIndexOf + 1;
        if (i == str.length()) {
            return new String[]{substring, ""};
        }
        if (str.charAt(i) == ':') {
            z = true;
        }
        C5505OooOOO0.Oooo0o0(str, "Only a colon may follow a close bracket: %s", z);
        int i2 = lastIndexOf + 2;
        for (int i3 = i2; i3 < str.length(); i3++) {
            C5505OooOOO0.Oooo0o0(str, "Port must be numeric: %s", Character.isDigit(str.charAt(i3)));
        }
        return new String[]{substring, str.substring(i2)};
    }

    private static boolean isValidPort(int i) {
        return i >= 0 && i <= 65535;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostAndPort)) {
            return false;
        }
        HostAndPort hostAndPort = (HostAndPort) obj;
        return C4651Wja3o2vx62.OooOo00(this.host, hostAndPort.host) && this.port == hostAndPort.port;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        C5505OooOOO0.OoooOo0(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i) {
        return hasPort() ? this.port : i;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.host, Integer.valueOf(this.port)});
    }

    public HostAndPort requireBracketsForIPv6() {
        C5505OooOOO0.Oooo0o0(this.host, "Possible bracketless IPv6 literal: %s", !this.hasBracketlessColons);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.host);
            sb.append(']');
        } else {
            sb.append(this.host);
        }
        if (hasPort()) {
            sb.append(':');
            sb.append(this.port);
        }
        return sb.toString();
    }

    public HostAndPort withDefaultPort(int i) {
        C5505OooOOO0.Oooo0o(isValidPort(i));
        return hasPort() ? this : new HostAndPort(this.host, i, this.hasBracketlessColons);
    }
}
