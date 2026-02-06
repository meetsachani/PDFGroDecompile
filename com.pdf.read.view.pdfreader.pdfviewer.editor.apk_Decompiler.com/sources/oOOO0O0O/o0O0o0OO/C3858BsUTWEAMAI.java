package oOOO0O0O.o0O0o0oO;

import com.dropbox.core.e;
import com.dropbox.core.n;
import com.dropbox.core.q;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.ironsource.dc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0O.C3832eyd3OXAZgV;
import oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0O0oO.C3874HISPj7KHQ7;
import oOOO0O0O.o0O0oO.C3911R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O0o0oO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3858BsUTWEAMAI implements C3861R7N8DF4OVS {
    public final /* synthetic */ C3856eyd3OXAZgV BsUTWEAMAI;
    public final /* synthetic */ List DxDJysLV5r;
    public final /* synthetic */ String HISPj7KHQ7;
    public final /* synthetic */ C3856eyd3OXAZgV R7N8DF4OVS;
    public final /* synthetic */ String Wja3o2vx62 = "2/files/download";
    public final /* synthetic */ C3863cWbN6pumKk cWbN6pumKk;
    public final /* synthetic */ byte[] eyd3OXAZgV;
    private String h;

    public C3858BsUTWEAMAI(C3863cWbN6pumKk cwbn6pumkk, String str, byte[] bArr, ArrayList arrayList) {
        C3874HISPj7KHQ7 hISPj7KHQ7 = C3874HISPj7KHQ7.OooO;
        C3911R7N8DF4OVS r7n8df4ovs = C3911R7N8DF4OVS.SJowARcXwM;
        this.cWbN6pumKk = cwbn6pumkk;
        this.HISPj7KHQ7 = str;
        this.eyd3OXAZgV = bArr;
        this.DxDJysLV5r = arrayList;
        this.BsUTWEAMAI = hISPj7KHQ7;
        this.R7N8DF4OVS = r7n8df4ovs;
    }

    public static void HISPj7KHQ7(C3858BsUTWEAMAI bsUTWEAMAI, String str) {
        bsUTWEAMAI.h = str;
    }

    public final Object a() {
        C3841Wja3o2vx62 DxDJysLV5r2 = C3827OyIbF7L6XB.DxDJysLV5r(this.cWbN6pumKk.c, this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, (ArrayList) this.DxDJysLV5r);
        String R7N8DF4OVS2 = C3827OyIbF7L6XB.R7N8DF4OVS(DxDJysLV5r2, "X-Dropbox-Request-Id");
        String R7N8DF4OVS3 = C3827OyIbF7L6XB.R7N8DF4OVS(DxDJysLV5r2, dc.K);
        try {
            int HISPj7KHQ72 = DxDJysLV5r2.HISPj7KHQ7();
            if (HISPj7KHQ72 == 200 || HISPj7KHQ72 == 206) {
                List list = (List) DxDJysLV5r2.eyd3OXAZgV().get("dropbox-api-result");
                if (list == null) {
                    throw new e(R7N8DF4OVS2, "Missing Dropbox-API-Result header; " + DxDJysLV5r2.eyd3OXAZgV());
                } else if (list.size() != 0) {
                    String str = (String) list.get(0);
                    if (str != null) {
                        return new C3832eyd3OXAZgV(this.BsUTWEAMAI.Wja3o2vx62(str), DxDJysLV5r2.Wja3o2vx62(), R7N8DF4OVS3);
                    }
                    throw new e(R7N8DF4OVS2, "Null Dropbox-API-Result header; " + DxDJysLV5r2.eyd3OXAZgV());
                } else {
                    throw new e(R7N8DF4OVS2, "No Dropbox-API-Result header; " + DxDJysLV5r2.eyd3OXAZgV());
                }
            } else if (HISPj7KHQ72 != 409) {
                throw C3827OyIbF7L6XB.HISPj7KHQ7(DxDJysLV5r2);
            } else {
                throw n.a(this.R7N8DF4OVS, DxDJysLV5r2, this.h);
            }
        } catch (JsonProcessingException e) {
            throw new e(R7N8DF4OVS2, "Bad JSON: " + e.getMessage(), e);
        } catch (IOException e2) {
            throw new q(e2);
        }
    }
}
