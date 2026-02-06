package com.facebook.share.internal;

import com.facebook.FacebookException;
import com.facebook.internal.Utility;
import java.util.Set;
import oOOO0O0O.o0OO00Oo.BsUTWEAMAI;
import org.json.JSONObject;

public final class R7N8DF4OVS extends oOOO0O0O.o0OO00Oo.R7N8DF4OVS {
    public static final Set o0000OOo = new VideoUploader$TransferChunkWorkItem$1();
    private String chunkEnd;
    private String chunkStart;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, String str, String str2, int i) {
        super(bsUTWEAMAI, i);
        this.chunkStart = str;
        this.chunkEnd = str2;
    }

    public final void BsUTWEAMAI(FacebookException facebookException) {
        VideoUploader.BsUTWEAMAI(facebookException, "Error uploading video '%s'", this.o0000OO0.OooO00o);
        cWbN6pumKk(facebookException, (String) null);
    }

    public final Set DxDJysLV5r() {
        return o0000OOo;
    }

    public final void HISPj7KHQ7(int i) {
        String str = this.chunkStart;
        String str2 = this.chunkEnd;
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        VideoUploader.DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, str, str2, i));
    }

    public final void R7N8DF4OVS(JSONObject jSONObject) {
        String string = jSONObject.getString("start_offset");
        String string2 = jSONObject.getString("end_offset");
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        if (bsUTWEAMAI.SJowARcXwM != null) {
            bsUTWEAMAI.SJowARcXwM.onProgress(Long.parseLong(string), bsUTWEAMAI.OooO0OO);
        }
        if (Utility.areObjectsEqual(string, string2)) {
            int i = VideoUploader.HISPj7KHQ7;
            VideoUploader.DxDJysLV5r(bsUTWEAMAI, new oOOO0O0O.o0OO00Oo.R7N8DF4OVS(bsUTWEAMAI, 0));
            return;
        }
        VideoUploader.DxDJysLV5r(bsUTWEAMAI, new R7N8DF4OVS(bsUTWEAMAI, string, string2, 0));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0070, code lost:
        r1.OooO0Oo = r3;
        r5 = r4.toByteArray();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle eyd3OXAZgV() {
        /*
            r10 = this;
            java.lang.String r0 = "upload_phase"
            java.lang.String r1 = "transfer"
            android.os.Bundle r0 = oOOO0O0O.o00oO0o.C3038OoooO.DxDJysLV5r(r0, r1)
            oOOO0O0O.o0OO00Oo.BsUTWEAMAI r1 = r10.o0000OO0
            java.lang.String r2 = r1.OyIbF7L6XB
            java.lang.String r3 = "upload_session_id"
            r0.putString(r3, r2)
            java.lang.String r2 = "start_offset"
            java.lang.String r3 = r10.chunkStart
            r0.putString(r2, r3)
            java.lang.String r2 = r10.chunkStart
            java.lang.String r3 = r10.chunkEnd
            int r4 = com.facebook.share.internal.VideoUploader.HISPj7KHQ7
            java.lang.String r4 = r1.OooO0Oo
            boolean r4 = com.facebook.internal.Utility.areObjectsEqual(r2, r4)
            r5 = 0
            if (r4 != 0) goto L_0x0033
            java.lang.String r1 = r1.OooO0Oo
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "Error reading video chunk. Expected chunk '%s'. Requested chunk '%s'."
            com.facebook.share.internal.VideoUploader.BsUTWEAMAI(r5, r2, r1)
            goto L_0x0076
        L_0x0033:
            long r6 = java.lang.Long.parseLong(r2)
            long r8 = java.lang.Long.parseLong(r3)
            long r8 = r8 - r6
            int r2 = (int) r8
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            r6 = 8192(0x2000, float:1.14794E-41)
            int r6 = java.lang.Math.min(r6, r2)
            byte[] r6 = new byte[r6]
        L_0x004a:
            java.io.InputStream r7 = r1.OooO0O0
            int r7 = r7.read(r6)
            r8 = -1
            if (r7 == r8) goto L_0x0070
            r8 = 0
            r4.write(r6, r8, r7)
            int r2 = r2 - r7
            if (r2 != 0) goto L_0x005b
            goto L_0x0070
        L_0x005b:
            if (r2 >= 0) goto L_0x004a
            int r2 = r2 + r7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "Error reading video chunk. Expected buffer length - '%d'. Actual - '%d'."
            com.facebook.share.internal.VideoUploader.BsUTWEAMAI(r5, r2, r1)
            goto L_0x0076
        L_0x0070:
            r1.OooO0Oo = r3
            byte[] r5 = r4.toByteArray()
        L_0x0076:
            if (r5 == 0) goto L_0x007e
            java.lang.String r1 = "video_file_chunk"
            r0.putByteArray(r1, r5)
            return r0
        L_0x007e:
            com.facebook.FacebookException r0 = new com.facebook.FacebookException
            java.lang.String r1 = "Error reading video"
            r0.<init>((java.lang.String) r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.share.internal.R7N8DF4OVS.eyd3OXAZgV():android.os.Bundle");
    }
}
