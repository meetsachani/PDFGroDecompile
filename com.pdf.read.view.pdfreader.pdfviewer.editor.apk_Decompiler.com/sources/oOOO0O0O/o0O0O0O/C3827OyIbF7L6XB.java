package oOOO0O0O.o0O0o0O;

import com.dropbox.core.HISPj7KHQ7;
import com.dropbox.core.d.a$c;
import com.dropbox.core.d.a$e;
import com.dropbox.core.e;
import com.dropbox.core.q;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.foundation.download.Command;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0o0OO.C3835HISPj7KHQ7;
import oOOO0O0O.o0O0o0OO.C3836OooO00o;
import oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62;
import oOOO0O0O.o0oOo0O0.C4826BsUTWEAMAI;
import oOOO0O0O.o0oOo0O0.C4827DxDJysLV5r;
import oOOO0O0O.o0oOo0O0.C4829R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O0o0O.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C3827OyIbF7L6XB {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final Random f4105b = new Random();

    public static void BsUTWEAMAI(ArrayList arrayList, C3829SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM.Wja3o2vx62() != null) {
            arrayList.add(new C3835HISPj7KHQ7("Dropbox-API-User-Locale", sJowARcXwM.Wja3o2vx62()));
        }
    }

    public static C3841Wja3o2vx62 DxDJysLV5r(C3829SJowARcXwM sJowARcXwM, String str, String str2, byte[] bArr, ArrayList arrayList) {
        C3836OooO00o HISPj7KHQ72;
        C4826BsUTWEAMAI HISPj7KHQ73;
        String Wja3o2vx62 = Wja3o2vx62(str, str2);
        ArrayList arrayList2 = new ArrayList(arrayList);
        eyd3OXAZgV(arrayList2, sJowARcXwM);
        arrayList2.add(new C3835HISPj7KHQ7("Content-Length", Integer.toString(bArr.length)));
        try {
            HISPj7KHQ72 = sJowARcXwM.eyd3OXAZgV().HISPj7KHQ7(Wja3o2vx62, arrayList2);
            HISPj7KHQ73 = HISPj7KHQ72.HISPj7KHQ7();
            HISPj7KHQ73.write(bArr);
            HISPj7KHQ73.close();
            C3841Wja3o2vx62 BsUTWEAMAI = HISPj7KHQ72.BsUTWEAMAI();
            HISPj7KHQ72.DxDJysLV5r();
            return BsUTWEAMAI;
        } catch (IOException e) {
            throw new q(e);
        } catch (Throwable th) {
            HISPj7KHQ72.DxDJysLV5r();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r8v1 */
    /* JADX WARNING: type inference failed for: r1v23, types: [com.dropbox.core.t] */
    /* JADX WARNING: type inference failed for: r1v24, types: [com.dropbox.core.u] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.dropbox.core.h HISPj7KHQ7(oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62 r9) {
        /*
            java.lang.String r0 = "X-Dropbox-Request-Id"
            java.lang.String r0 = R7N8DF4OVS(r9, r0)
            int r1 = r9.HISPj7KHQ7()
            r2 = 403(0x193, float:5.65E-43)
            java.lang.String r3 = "Bad JSON: "
            r4 = 0
            if (r1 == r2) goto L_0x0128
            r2 = 422(0x1a6, float:5.91E-43)
            if (r1 == r2) goto L_0x00dc
            r2 = 429(0x1ad, float:6.01E-43)
            java.lang.String r7 = "Invalid value for HTTP header: \"Retry-After\""
            if (r1 == r2) goto L_0x009c
            r2 = 500(0x1f4, float:7.0E-43)
            if (r1 == r2) goto L_0x0095
            r2 = 503(0x1f7, float:7.05E-43)
            if (r1 == r2) goto L_0x0063
            r2 = 400(0x190, float:5.6E-43)
            if (r1 == r2) goto L_0x0058
            r2 = 401(0x191, float:5.62E-43)
            if (r1 == r2) goto L_0x004d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unexpected HTTP status code: "
            r1.<init>(r2)
            int r2 = r9.HISPj7KHQ7()
            r1.append(r2)
            java.lang.String r2 = ": null"
            r1.append(r2)
            com.dropbox.core.d r2 = new com.dropbox.core.d
            java.lang.String r1 = r1.toString()
            int r9 = r9.HISPj7KHQ7()
            r2.<init>(r0, r1, r9)
            goto L_0x0157
        L_0x004d:
            com.dropbox.core.o r2 = new com.dropbox.core.o
            java.lang.String r9 = cWbN6pumKk(r9, r0)
            r2.<init>(r0, r9)
            goto L_0x0157
        L_0x0058:
            com.dropbox.core.c r2 = new com.dropbox.core.c
            java.lang.String r9 = cWbN6pumKk(r9, r0)
            r2.<init>(r0, r9)
            goto L_0x0157
        L_0x0063:
            java.lang.String r1 = "Retry-After"
            java.lang.String r9 = R7N8DF4OVS(r9, r1)
            if (r9 == 0) goto L_0x0087
            java.lang.String r1 = r9.trim()     // Catch:{ NumberFormatException -> 0x008e }
            boolean r1 = r1.isEmpty()     // Catch:{ NumberFormatException -> 0x008e }
            if (r1 != 0) goto L_0x0087
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x008e }
            com.dropbox.core.u r8 = new com.dropbox.core.u     // Catch:{ NumberFormatException -> 0x008e }
            long r4 = (long) r9     // Catch:{ NumberFormatException -> 0x008e }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ NumberFormatException -> 0x008e }
            r3 = 0
            r1 = r8
            r2 = r0
            r1.<init>(r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x008e }
        L_0x0084:
            r2 = r8
            goto L_0x0157
        L_0x0087:
            com.dropbox.core.u r2 = new com.dropbox.core.u     // Catch:{ NumberFormatException -> 0x008e }
            r2.<init>(r0, r4)     // Catch:{ NumberFormatException -> 0x008e }
            goto L_0x0157
        L_0x008e:
            com.dropbox.core.e r2 = new com.dropbox.core.e
            r2.<init>(r0, r7)
            goto L_0x0157
        L_0x0095:
            com.dropbox.core.v r2 = new com.dropbox.core.v
            r2.<init>(r0, r4)
            goto L_0x0157
        L_0x009c:
            com.dropbox.core.t r8 = new com.dropbox.core.t     // Catch:{ NumberFormatException -> 0x00d5 }
            java.lang.String r1 = "Retry-After"
            java.util.Map r2 = r9.eyd3OXAZgV()     // Catch:{ NumberFormatException -> 0x00d5 }
            java.lang.Object r1 = r2.get(r1)     // Catch:{ NumberFormatException -> 0x00d5 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ NumberFormatException -> 0x00d5 }
            if (r1 == 0) goto L_0x00c7
            boolean r2 = r1.isEmpty()     // Catch:{ NumberFormatException -> 0x00d5 }
            if (r2 != 0) goto L_0x00c7
            r9 = 0
            java.lang.Object r9 = r1.get(r9)     // Catch:{ NumberFormatException -> 0x00d5 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ NumberFormatException -> 0x00d5 }
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x00d5 }
            long r4 = (long) r9     // Catch:{ NumberFormatException -> 0x00d5 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ NumberFormatException -> 0x00d5 }
            r3 = 0
            r1 = r8
            r2 = r0
            r1.<init>(r2, r3, r4, r6)     // Catch:{ NumberFormatException -> 0x00d5 }
            goto L_0x0084
        L_0x00c7:
            java.lang.String r1 = "X-Dropbox-Request-Id"
            java.lang.String r9 = R7N8DF4OVS(r9, r1)     // Catch:{ NumberFormatException -> 0x00d5 }
            com.dropbox.core.e r1 = new com.dropbox.core.e     // Catch:{ NumberFormatException -> 0x00d5 }
            java.lang.String r2 = "missing HTTP header \"Retry-After\""
            r1.<init>(r9, r2)     // Catch:{ NumberFormatException -> 0x00d5 }
            throw r1     // Catch:{ NumberFormatException -> 0x00d5 }
        L_0x00d5:
            com.dropbox.core.e r2 = new com.dropbox.core.e
            r2.<init>(r0, r7)
            goto L_0x0157
        L_0x00dc:
            oOOO0O0O.o0O0o0O.HISPj7KHQ7 r1 = new oOOO0O0O.o0O0o0O.HISPj7KHQ7     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            oOOO0O0O.oooOO0.eyd3OXAZgV r2 = oOOO0O0O.oooOO0.C4883eyd3OXAZgV.HISPj7KHQ7     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            r1.<init>(r2)     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            java.io.InputStream r9 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            java.lang.Object r9 = r1.HISPj7KHQ7(r9)     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            oOOO0O0O.o0O0o0O.Wja3o2vx62 r9 = (oOOO0O0O.o0O0o0O.C3830Wja3o2vx62) r9     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            oOOO0O0O.o0O0o0O.OooO0OO r1 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            if (r1 == 0) goto L_0x0100
            oOOO0O0O.o0O0o0O.OooO0OO r1 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            java.lang.String r4 = r1.toString()     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            goto L_0x0100
        L_0x00fc:
            r9 = move-exception
            goto L_0x010c
        L_0x00fe:
            r9 = move-exception
            goto L_0x0112
        L_0x0100:
            com.dropbox.core.r r2 = new com.dropbox.core.r     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            java.lang.Object r9 = r9.HISPj7KHQ7()     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            oOOO0O0O.oooOO0.DxDJysLV5r r9 = (oOOO0O0O.oooOO0.C4877DxDJysLV5r) r9     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            r2.<init>(r0, r4, r9)     // Catch:{ JsonProcessingException -> 0x00fe, IOException -> 0x00fc }
            goto L_0x0157
        L_0x010c:
            com.dropbox.core.q r0 = new com.dropbox.core.q
            r0.<init>(r9)
            throw r0
        L_0x0112:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r9.getMessage()
            r1.append(r2)
            com.dropbox.core.e r2 = new com.dropbox.core.e
            java.lang.String r1 = r1.toString()
            r2.<init>(r0, r1, r9)
            throw r2
        L_0x0128:
            oOOO0O0O.o0O0o0O.HISPj7KHQ7 r1 = new oOOO0O0O.o0O0o0O.HISPj7KHQ7     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            oOOO0O0O.o0O0o0oo.Wja3o2vx62 r2 = oOOO0O0O.o0O0o0oo.C3869Wja3o2vx62.HISPj7KHQ7     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            r1.<init>(r2)     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            java.io.InputStream r9 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            java.lang.Object r9 = r1.HISPj7KHQ7(r9)     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            oOOO0O0O.o0O0o0O.Wja3o2vx62 r9 = (oOOO0O0O.o0O0o0O.C3830Wja3o2vx62) r9     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            oOOO0O0O.o0O0o0O.OooO0OO r1 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            if (r1 == 0) goto L_0x014c
            oOOO0O0O.o0O0o0O.OooO0OO r1 = r9.Wja3o2vx62()     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            java.lang.String r4 = r1.toString()     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            goto L_0x014c
        L_0x0148:
            r9 = move-exception
            goto L_0x0158
        L_0x014a:
            r9 = move-exception
            goto L_0x015e
        L_0x014c:
            com.dropbox.core.a r2 = new com.dropbox.core.a     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            java.lang.Object r9 = r9.HISPj7KHQ7()     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            oOOO0O0O.o0O0o0oo.eyd3OXAZgV r9 = (oOOO0O0O.o0O0o0oo.C3871eyd3OXAZgV) r9     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
            r2.<init>(r0, r4, r9)     // Catch:{ JsonProcessingException -> 0x014a, IOException -> 0x0148 }
        L_0x0157:
            return r2
        L_0x0158:
            com.dropbox.core.q r0 = new com.dropbox.core.q
            r0.<init>(r9)
            throw r0
        L_0x015e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r9.getMessage()
            r1.append(r2)
            com.dropbox.core.e r2 = new com.dropbox.core.e
            java.lang.String r1 = r1.toString()
            r2.<init>(r0, r1, r9)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB.HISPj7KHQ7(oOOO0O0O.o0O0o0OO.Wja3o2vx62):com.dropbox.core.h");
    }

    public static String R7N8DF4OVS(C3841Wja3o2vx62 wja3o2vx62, String str) {
        List list = (List) wja3o2vx62.eyd3OXAZgV().get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static String Wja3o2vx62(String str, String str2) {
        try {
            return new URI(TournamentShareDialogURIBuilder.scheme, str, RemoteSettings.FORWARD_SLASH_STRING.concat(str2), (String) null).toASCIIString();
        } catch (URISyntaxException e) {
            throw SJowARcXwM.R7N8DF4OVS(e, "URI creation failed, host=" + C4829R7N8DF4OVS.HISPj7KHQ7(str) + ", path=" + C4829R7N8DF4OVS.HISPj7KHQ7(str2));
        }
    }

    public static String cWbN6pumKk(C3841Wja3o2vx62 wja3o2vx62, String str) {
        byte[] bArr;
        if (wja3o2vx62.Wja3o2vx62() == null) {
            bArr = new byte[0];
        } else {
            try {
                InputStream Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
                int i = C4827DxDJysLV5r.HISPj7KHQ7;
                byte[] bArr2 = new byte[16384];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int read = Wja3o2vx62.read(bArr2);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                throw new a$c(e);
            } catch (IOException e2) {
                throw new a$e(e2);
            } catch (IOException e3) {
                throw new q(e3);
            }
        }
        int HISPj7KHQ72 = wja3o2vx62.HISPj7KHQ7();
        try {
            Charset charset = C4829R7N8DF4OVS.HISPj7KHQ7;
            return C4829R7N8DF4OVS.HISPj7KHQ7.newDecoder().decode(ByteBuffer.wrap(bArr, 0, bArr.length)).toString();
        } catch (CharacterCodingException e4) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(HISPj7KHQ72, "Got non-UTF8 response body: ", ": ");
            OooOO0.append(e4.getMessage());
            throw new e(str, OooOO0.toString());
        }
    }

    public static List eyd3OXAZgV(ArrayList arrayList, C3829SJowARcXwM sJowARcXwM) {
        arrayList.add(new C3835HISPj7KHQ7(Command.HTTP_HEADER_USER_AGENT, sJowARcXwM.HISPj7KHQ7() + " OfficialDropboxJavaSDKv2/" + HISPj7KHQ7.HISPj7KHQ7));
        return arrayList;
    }
}
