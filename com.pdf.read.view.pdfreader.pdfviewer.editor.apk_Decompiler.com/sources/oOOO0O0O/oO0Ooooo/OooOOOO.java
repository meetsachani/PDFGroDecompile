package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOOO extends RequestBody {
    final /* synthetic */ C8803OyIbF7L6XB $output;
    final /* synthetic */ RequestBody $requestBody;

    public OooOOOO(RequestBody requestBody, C8803OyIbF7L6XB oyIbF7L6XB) {
        this.$requestBody = requestBody;
        this.$output = oyIbF7L6XB;
    }

    public long contentLength() {
        return this.$output.o000oOoO();
    }

    @Nullable
    public MediaType contentType() {
        return this.$requestBody.contentType();
    }

    public void writeTo(@NotNull C8769OooO00o oooO00o) throws IOException {
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        oooO00o.o000000O(this.$output.OoooOoO());
    }
}
