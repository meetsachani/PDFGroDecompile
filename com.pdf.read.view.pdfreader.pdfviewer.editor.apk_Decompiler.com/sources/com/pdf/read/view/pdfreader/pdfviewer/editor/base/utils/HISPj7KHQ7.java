package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oooo0.C7102DxDJysLV5r;
import oOOO0O0O.oO000.R7N8DF4OVS;
import oOOO0O0O.oO00000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9283Oooo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    @Nullable
    private static oOOO0O0O.oO000.HISPj7KHQ7 apiService;
    /* access modifiers changed from: private */
    public static boolean isEncodeInProgress;

    public static Object DxDJysLV5r(Context context, com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel.HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0Oo = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new ApiManager$encodeTokenIfRequire$2(context, hISPj7KHQ7, (C9872eyd3OXAZgV<? super ApiManager$encodeTokenIfRequire$2>) null), eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public static final oOOO0O0O.oO000.HISPj7KHQ7 HISPj7KHQ7() {
        Object obj;
        if (apiService == null) {
            OkHttpClient Wja3o2vx62 = R7N8DF4OVS.HISPj7KHQ7(30, TimeUnit.SECONDS);
            if (C7102DxDJysLV5r.baseModuleBuilder == null) {
                C7102DxDJysLV5r.baseModuleBuilder = new C7102DxDJysLV5r();
            }
            C7102DxDJysLV5r HISPj7KHQ7 = C7102DxDJysLV5r.baseModuleBuilder;
            C8255OooO0o0.OooOO0(HISPj7KHQ7);
            String DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r();
            if (Wja3o2vx62.instance == null) {
                Wja3o2vx62.instance = new Object();
            }
            Wja3o2vx62 HISPj7KHQ72 = Wja3o2vx62.instance;
            C8255OooO0o0.OooOO0(HISPj7KHQ72);
            String OooOO0o = C3595DxDJysLV5r.OooOO0o(DxDJysLV5r, HISPj7KHQ72.cWbN6pumKk());
            if (C3595DxDJysLV5r.OooOOO0(OooOO0o)) {
                C9283Oooo oooo = new C9283Oooo();
                oooo.Wja3o2vx62(C6887OooO0oo.o000oOoO(OooOO0o));
                oooo.DxDJysLV5r(Wja3o2vx62);
                oooo.HISPj7KHQ7(new C9258HISPj7KHQ7(new Gson()));
                obj = oooo.eyd3OXAZgV().Wja3o2vx62(oOOO0O0O.oO000.HISPj7KHQ7.class);
            } else {
                obj = null;
            }
            apiService = (oOOO0O0O.oO000.HISPj7KHQ7) obj;
        }
        return apiService;
    }
}
