package io.ktor.client.request.forms;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

final class MultiPartFormDataContent$rawParts$1$provider$1 extends Lambda implements Function0<C7737BsUTWEAMAI> {
    final /* synthetic */ byte[] $bytes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MultiPartFormDataContent$rawParts$1$provider$1(byte[] bArr) {
        super(0);
        this.$bytes = bArr;
    }

    @NotNull
    public final C7737BsUTWEAMAI invoke() {
        byte[] bArr = this.$bytes;
        C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
        try {
            C8368OooOo0o.Ooooooo(dxDJysLV5r, bArr, 0, bArr.length);
            return dxDJysLV5r.o000000();
        } catch (Throwable th) {
            dxDJysLV5r.close();
            throw th;
        }
    }
}
