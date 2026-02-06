package oOOO0O0O.ooooO000;

import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;
import oOOO0O0O.ooooOoOo.C10068R7N8DF4OVS;
import org.bouncycastle.cms.CMSException;

public abstract class OooOOO0 {
    public final C10008BsUTWEAMAI DxDJysLV5r;
    public C10016OooOO0o HISPj7KHQ7;
    public final HISPj7KHQ7 Wja3o2vx62;
    private C10010HISPj7KHQ7 additionalData;
    public final HISPj7KHQ7 eyd3OXAZgV;
    private OooOOOO operator;
    private byte[] resultMac;

    public OooOOO0(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, C10008BsUTWEAMAI bsUTWEAMAI) {
        this.Wja3o2vx62 = hISPj7KHQ7;
        this.eyd3OXAZgV = hISPj7KHQ72;
        this.DxDJysLV5r = bsUTWEAMAI;
    }

    public final byte[] HISPj7KHQ7(C10068R7N8DF4OVS r7n8df4ovs) {
        try {
            this.operator = Wja3o2vx62(r7n8df4ovs);
            C10008BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
            C10019SJowARcXwM sJowARcXwM = new C10017OyIbF7L6XB(bsUTWEAMAI.HISPj7KHQ7(), this.operator.HISPj7KHQ7(bsUTWEAMAI.Wja3o2vx62())).HISPj7KHQ7;
            int i = C10011OooO00o.HISPj7KHQ7;
            return C9185HISPj7KHQ7.HISPj7KHQ7(sJowARcXwM);
        } catch (IOException e) {
            throw new CMSException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("unable to parse internal stream: ")), e);
        }
    }

    public abstract OooOOOO Wja3o2vx62(C10068R7N8DF4OVS r7n8df4ovs);
}
