package oOOO0O0O.o0ooO0OO;

import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

public abstract class o0000O0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f6265b = C6636DxDJysLV5r.R7N8DF4OVS("\\b");
    private static final byte[] f = C6636DxDJysLV5r.R7N8DF4OVS("\\f");
    private static final byte[] n = C6636DxDJysLV5r.R7N8DF4OVS("\\n");
    private static final byte[] r = C6636DxDJysLV5r.R7N8DF4OVS("\\r");
    private static final byte[] t = C6636DxDJysLV5r.R7N8DF4OVS("\\t");

    public static void HISPj7KHQ7(byte[] bArr, C6756R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.OooO0oo(40);
        for (byte b2 : bArr) {
            if (b2 == 12) {
                r7n8df4ovs.OyIbF7L6XB(f);
            } else if (b2 != 13) {
                if (b2 != 40 && b2 != 41 && b2 != 92) {
                    switch (b2) {
                        case 8:
                            r7n8df4ovs.OyIbF7L6XB(f6265b);
                            break;
                        case 9:
                            r7n8df4ovs.OyIbF7L6XB(t);
                            break;
                        case 10:
                            r7n8df4ovs.OyIbF7L6XB(n);
                            break;
                        default:
                            r7n8df4ovs.OooO0oo(b2);
                            break;
                    }
                } else {
                    r7n8df4ovs.OooO0oo(92);
                    r7n8df4ovs.OooO0oo(b2);
                }
            } else {
                r7n8df4ovs.OyIbF7L6XB(r);
            }
        }
        r7n8df4ovs.OooO0oo(41);
    }

    public static byte[] Wja3o2vx62(byte[] bArr) {
        C6756R7N8DF4OVS r7n8df4ovs = new C6756R7N8DF4OVS();
        HISPj7KHQ7(bArr, r7n8df4ovs);
        return r7n8df4ovs.OooOOOo();
    }
}
