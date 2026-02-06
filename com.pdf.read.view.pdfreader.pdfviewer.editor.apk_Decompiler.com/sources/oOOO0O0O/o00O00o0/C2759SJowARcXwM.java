package oOOO0O0O.o00o00o0;

import com.google.firebase.sessions.settings.RemoteSettings;

/* renamed from: oOOO0O0O.o00o00o0.SJowARcXwM  reason: case insensitive filesystem */
public final class C2759SJowARcXwM {
    public final C2758R7N8DF4OVS DxDJysLV5r;
    public final boolean HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C2759SJowARcXwM(String str, String str2, boolean z, C2758R7N8DF4OVS r7n8df4ovs) {
        if (str2.isEmpty() || str2.charAt(0) != '/') {
            throw new IllegalArgumentException("Path should start with a slash '/'.");
        } else if (str2.endsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
            this.Wja3o2vx62 = str;
            this.eyd3OXAZgV = str2;
            this.HISPj7KHQ7 = z;
            this.DxDJysLV5r = r7n8df4ovs;
        } else {
            throw new IllegalArgumentException("Path should end with a slash '/'");
        }
    }
}
