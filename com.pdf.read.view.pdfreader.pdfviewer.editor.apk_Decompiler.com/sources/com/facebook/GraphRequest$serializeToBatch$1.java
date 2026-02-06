package com.facebook;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class GraphRequest$serializeToBatch$1 implements C3555OooO0o0 {
    public final /* synthetic */ ArrayList HISPj7KHQ7;

    public GraphRequest$serializeToBatch$1(ArrayList arrayList) {
        this.HISPj7KHQ7 = arrayList;
    }

    public void writeString(@NotNull String str, @NotNull String str2) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.HISPj7KHQ7.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, C.UTF8_NAME)}, 2)));
    }
}
