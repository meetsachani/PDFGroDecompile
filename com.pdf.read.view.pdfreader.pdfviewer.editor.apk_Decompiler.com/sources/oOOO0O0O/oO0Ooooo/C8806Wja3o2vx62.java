package oOOO0O0O.oO0oooOO;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00oo0.C9911Wja3o2vx62;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8806Wja3o2vx62 {
    private static final int DEFAULT__ByteString_size = -1234567890;
    @NotNull
    private static final C8805SJowARcXwM DEFAULT__new_UnsafeCursor = new C8805SJowARcXwM();

    public static final int BsUTWEAMAI(int i, byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        return i == DEFAULT__ByteString_size ? bArr.length : i;
    }

    public static final C8805SJowARcXwM DxDJysLV5r() {
        return DEFAULT__new_UnsafeCursor;
    }

    public static final boolean HISPj7KHQ7(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        C8255OooO0o0.OooOOO0(bArr, "a");
        C8255OooO0o0.OooOOO0(bArr2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final String OyIbF7L6XB(byte b2) {
        return new String(new char[]{C9911Wja3o2vx62.Wja3o2vx62()[(b2 >> 4) & 15], C9911Wja3o2vx62.Wja3o2vx62()[b2 & 15]});
    }

    public static final int R7N8DF4OVS(ByteString byteString, int i) {
        C8255OooO0o0.OooOOO0(byteString, "<this>");
        return i == DEFAULT__ByteString_size ? byteString.size() : i;
    }

    public static final int SJowARcXwM(int i) {
        return ((i & 255) << 24) | ((-16777216 & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static final void Wja3o2vx62(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("size=", " offset=", j);
            OooOO0o.append(j2);
            OooOO0o.append(" byteCount=");
            OooOO0o.append(j3);
            throw new ArrayIndexOutOfBoundsException(OooOO0o.toString());
        }
    }

    public static final C8805SJowARcXwM cWbN6pumKk(C8805SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "unsafeCursor");
        return sJowARcXwM == DEFAULT__new_UnsafeCursor ? new C8805SJowARcXwM() : sJowARcXwM;
    }

    public static final int eyd3OXAZgV() {
        return DEFAULT__ByteString_size;
    }
}
