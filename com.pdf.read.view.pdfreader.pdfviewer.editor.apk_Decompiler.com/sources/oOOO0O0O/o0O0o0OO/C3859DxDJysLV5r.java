package oOOO0O0O.o0O0o0oO;

import com.dropbox.core.e;
import com.dropbox.core.n;
import com.dropbox.core.q;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0o0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3859DxDJysLV5r implements C3861R7N8DF4OVS {
    public final /* synthetic */ C3856eyd3OXAZgV BsUTWEAMAI;
    public final /* synthetic */ List DxDJysLV5r;
    public final /* synthetic */ String HISPj7KHQ7;
    public final /* synthetic */ C3856eyd3OXAZgV R7N8DF4OVS;
    public final /* synthetic */ String Wja3o2vx62;
    public final /* synthetic */ C3863cWbN6pumKk cWbN6pumKk;
    public final /* synthetic */ byte[] eyd3OXAZgV;
    private String h;

    public C3859DxDJysLV5r(C3863cWbN6pumKk cwbn6pumkk, String str, String str2, byte[] bArr, ArrayList arrayList, C3856eyd3OXAZgV eyd3oxazgv, C3856eyd3OXAZgV eyd3oxazgv2) {
        this.cWbN6pumKk = cwbn6pumkk;
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = bArr;
        this.DxDJysLV5r = arrayList;
        this.BsUTWEAMAI = eyd3oxazgv;
        this.R7N8DF4OVS = eyd3oxazgv2;
    }

    public static void HISPj7KHQ7(C3859DxDJysLV5r dxDJysLV5r, String str) {
        dxDJysLV5r.h = str;
    }

    public final Object a() {
        C3841Wja3o2vx62 DxDJysLV5r2 = C3827OyIbF7L6XB.DxDJysLV5r(this.cWbN6pumKk.c, this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, (ArrayList) this.DxDJysLV5r);
        try {
            int HISPj7KHQ72 = DxDJysLV5r2.HISPj7KHQ7();
            if (HISPj7KHQ72 == 200) {
                return this.BsUTWEAMAI.HISPj7KHQ7(DxDJysLV5r2.Wja3o2vx62());
            }
            if (HISPj7KHQ72 != 409) {
                throw C3827OyIbF7L6XB.HISPj7KHQ7(DxDJysLV5r2);
            }
            throw n.a(this.R7N8DF4OVS, DxDJysLV5r2, this.h);
        } catch (JsonProcessingException e) {
            String R7N8DF4OVS2 = C3827OyIbF7L6XB.R7N8DF4OVS(DxDJysLV5r2, "X-Dropbox-Request-Id");
            throw new e(R7N8DF4OVS2, "Bad JSON: " + e.getMessage(), e);
        } catch (IOException e2) {
            throw new q(e2);
        }
    }
}
