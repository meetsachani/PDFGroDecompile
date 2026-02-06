package oOOO0O0O.o0O0o0oO;

import com.dropbox.core.q;
import com.dropbox.core.u;
import com.fasterxml.jackson.core.JsonFactory;
import com.ironsource.dc;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0O.C3828R7N8DF4OVS;
import oOOO0O0O.o0O0o0O.C3829SJowARcXwM;
import oOOO0O0O.o0O0o0O.C3832eyd3OXAZgV;
import oOOO0O0O.o0O0o0OO.C3835HISPj7KHQ7;
import oOOO0O0O.o0O0o0OO.C3836OooO00o;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0O0oO.C3874HISPj7KHQ7;
import oOOO0O0O.o0O0oO.C3892OooOoO0;
import oOOO0O0O.o0O0oO.C3911R7N8DF4OVS;
import oOOO0O0O.o0OO0O0O.Wja3o2vx62;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;
import oOOO0O0O.oooOO0.C4878HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0o0oO.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C3863cWbN6pumKk {
    private static final JsonFactory a = new JsonFactory();

    /* renamed from: b  reason: collision with root package name */
    private static final Random f4119b = new Random();
    /* access modifiers changed from: private */
    public final C3829SJowARcXwM c;
    private final C3828R7N8DF4OVS d;
    private final String e = null;
    private final C4878HISPj7KHQ7 f;

    public C3863cWbN6pumKk(C3829SJowARcXwM sJowARcXwM) {
        C3828R7N8DF4OVS r7n8df4ovs = C3828R7N8DF4OVS.HISPj7KHQ7;
        this.c = sJowARcXwM;
        this.d = r7n8df4ovs;
    }

    public static Object HISPj7KHQ7(int i, C3861R7N8DF4OVS r7n8df4ovs) {
        if (i == 0) {
            return r7n8df4ovs.a();
        }
        int i2 = 0;
        while (true) {
            try {
                return r7n8df4ovs.a();
            } catch (u e2) {
                if (i2 < i) {
                    i2++;
                    long a2 = e2.a() + ((long) f4119b.nextInt(1000));
                    if (a2 > 0) {
                        try {
                            Thread.sleep(a2);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else {
                    throw e2;
                }
            }
        }
    }

    public static String OyIbF7L6XB(C3856eyd3OXAZgV eyd3oxazgv, Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            C4741eyd3OXAZgV createGenerator = a.createGenerator((Writer) stringWriter);
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) createGenerator;
            wja3o2vx62.getClass();
            wja3o2vx62.o0000o0 = 126;
            eyd3oxazgv.BsUTWEAMAI(obj, createGenerator);
            createGenerator.flush();
            return stringWriter.toString();
        } catch (IOException e2) {
            throw SJowARcXwM.R7N8DF4OVS(e2, "Impossible");
        }
    }

    public final C3828R7N8DF4OVS DxDJysLV5r() {
        return this.d;
    }

    public final C3836OooO00o R7N8DF4OVS(String str, String str2, Object obj, C3856eyd3OXAZgV eyd3oxazgv) {
        String Wja3o2vx62 = C3827OyIbF7L6XB.Wja3o2vx62(str, str2);
        ArrayList arrayList = new ArrayList();
        cWbN6pumKk(arrayList);
        C3827OyIbF7L6XB.BsUTWEAMAI(arrayList, this.c);
        arrayList.add(new C3835HISPj7KHQ7(dc.K, "application/octet-stream"));
        C3827OyIbF7L6XB.eyd3OXAZgV(arrayList, this.c);
        arrayList.add(new C3835HISPj7KHQ7("Dropbox-API-Arg", OyIbF7L6XB(eyd3oxazgv, obj)));
        try {
            return this.c.eyd3OXAZgV().HISPj7KHQ7(Wja3o2vx62, arrayList);
        } catch (IOException e2) {
            throw new q(e2);
        }
    }

    public final String SJowARcXwM() {
        return this.e;
    }

    public final Object Wja3o2vx62(String str, String str2, Object obj, C3856eyd3OXAZgV eyd3oxazgv, C3856eyd3OXAZgV eyd3oxazgv2, C3856eyd3OXAZgV eyd3oxazgv3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object obj2 = obj;
        C3856eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv;
        try {
            eyd3oxazgv.DxDJysLV5r(obj, byteArrayOutputStream, false);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ArrayList arrayList = new ArrayList();
            cWbN6pumKk(arrayList);
            String str3 = str;
            if (!this.d.eyd3OXAZgV().equals(str)) {
                C3827OyIbF7L6XB.BsUTWEAMAI(arrayList, this.c);
            }
            arrayList.add(new C3835HISPj7KHQ7(dc.K, "application/json; charset=utf-8"));
            int DxDJysLV5r = this.c.DxDJysLV5r();
            C3859DxDJysLV5r dxDJysLV5r = new C3859DxDJysLV5r(this, str, str2, byteArray, arrayList, eyd3oxazgv2, eyd3oxazgv3);
            C3859DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r, this.e);
            return HISPj7KHQ7(DxDJysLV5r, dxDJysLV5r);
        } catch (IOException e2) {
            throw SJowARcXwM.R7N8DF4OVS(e2, "Impossible");
        }
    }

    public abstract void cWbN6pumKk(ArrayList arrayList);

    public final C3832eyd3OXAZgV eyd3OXAZgV(String str, C3892OooOoO0 oooOoO0, List list) {
        C3874HISPj7KHQ7 hISPj7KHQ7 = C3874HISPj7KHQ7.OooO0oo;
        C3874HISPj7KHQ7 hISPj7KHQ72 = C3874HISPj7KHQ7.OooO0oo;
        C3911R7N8DF4OVS r7n8df4ovs = C3911R7N8DF4OVS.SJowARcXwM;
        ArrayList arrayList = new ArrayList(list);
        cWbN6pumKk(arrayList);
        C3827OyIbF7L6XB.BsUTWEAMAI(arrayList, this.c);
        arrayList.add(new C3835HISPj7KHQ7("Dropbox-API-Arg", OyIbF7L6XB(hISPj7KHQ7, oooOoO0)));
        arrayList.add(new C3835HISPj7KHQ7(dc.K, ""));
        int DxDJysLV5r = this.c.DxDJysLV5r();
        C3858BsUTWEAMAI bsUTWEAMAI = new C3858BsUTWEAMAI(this, str, new byte[0], arrayList);
        C3858BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI, this.e);
        return (C3832eyd3OXAZgV) HISPj7KHQ7(DxDJysLV5r, bsUTWEAMAI);
    }
}
