package oOOO0O0O.o0Oo0Oo0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

public final class OooO0o {
    @Nullable
    private Object customData;
    private int flags;
    @Nullable
    private byte[] httpBody;
    private int httpMethod;
    private Map<String, String> httpRequestHeaders;
    @Nullable
    private String key;
    private long length;
    private long position;
    @Nullable
    private Uri uri;
    private long uriPositionOffset;

    public OooO0o() {
        this.httpMethod = 1;
        this.httpRequestHeaders = Collections.emptyMap();
        this.length = -1;
    }

    public final void BsUTWEAMAI(Map map) {
        this.httpRequestHeaders = map;
    }

    public final void DxDJysLV5r() {
        this.httpMethod = 2;
    }

    public final C4658OooO0oO HISPj7KHQ7() {
        if (this.uri != null) {
            return new C4658OooO0oO(this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, this.httpRequestHeaders, this.position, this.length, this.key, this.flags, this.customData);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    public final void OyIbF7L6XB(String str) {
        this.uri = Uri.parse(str);
    }

    public final void R7N8DF4OVS(String str) {
        this.key = str;
    }

    public final void SJowARcXwM(Uri uri2) {
        this.uri = uri2;
    }

    public final void Wja3o2vx62(int i) {
        this.flags = i;
    }

    public final void cWbN6pumKk(long j) {
        this.position = j;
    }

    public final void eyd3OXAZgV(byte[] bArr) {
        this.httpBody = bArr;
    }

    public OooO0o(C4658OooO0oO oooO0oO) {
        this.uri = oooO0oO.HISPj7KHQ7;
        this.uriPositionOffset = oooO0oO.Wja3o2vx62;
        this.httpMethod = oooO0oO.eyd3OXAZgV;
        this.httpBody = oooO0oO.DxDJysLV5r;
        this.httpRequestHeaders = oooO0oO.BsUTWEAMAI;
        this.position = oooO0oO.R7N8DF4OVS;
        this.length = oooO0oO.cWbN6pumKk;
        this.key = oooO0oO.SJowARcXwM;
        this.flags = oooO0oO.OyIbF7L6XB;
        this.customData = oooO0oO.OooO00o;
    }
}
