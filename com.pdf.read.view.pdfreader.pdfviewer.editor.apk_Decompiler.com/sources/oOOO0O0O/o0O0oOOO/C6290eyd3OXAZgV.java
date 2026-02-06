package oOOO0O0O.o0o0OOOO;

import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel;
import com.ironsource.d9;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageViewModel;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV;
import oOOO0O0O.o00OoOO0.OooOo00;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oooo0.C7102DxDJysLV5r;
import oOOO0O0O.oO000.HISPj7KHQ7;
import oOOO0O0O.oO000.R7N8DF4OVS;
import oOOO0O0O.oO00000.Wja3o2vx62;
import oOOO0O0O.oO000oo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9250Wja3o2vx62;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9283Oooo;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.ooo0Oo0.C10001Wja3o2vx62;
import okhttp3.OkHttpClient;
import org.koin.android.error.MissingAndroidContextException;

/* renamed from: oOOO0O0O.o0o0OOOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6290eyd3OXAZgV implements Function2 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6290eyd3OXAZgV(int i) {
        this.o0000OO0 = i;
    }

    /* JADX WARNING: type inference failed for: r0v13, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final Object invoke(Object obj, Object obj2) {
        CombinedContext combinedContext;
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        Object obj3 = null;
        switch (this.o0000OO0) {
            case 0:
                ((Long) obj2).longValue();
                C8255OooO0o0.OooOOO0((String) obj, "<unused var>");
                return Unit.INSTANCE;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                C8255OooO0o0.OooOOO0(str, d9.h.j0);
                C8255OooO0o0.OooOOO0(str2, "value");
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 DxDJysLV5r = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r();
                Bundle DxDJysLV5r2 = C3038OoooO.DxDJysLV5r("value", str2);
                Unit unit = Unit.INSTANCE;
                DxDJysLV5r.BsUTWEAMAI(DxDJysLV5r2, str);
                return Unit.INSTANCE;
            case 2:
                C8255OooO0o0.OooOOO0((org.koin.core.scope.HISPj7KHQ7) obj, "$this$single");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return R7N8DF4OVS.HISPj7KHQ7(30, TimeUnit.SECONDS);
            case 3:
                C8255OooO0o0.OooOOO0((org.koin.core.scope.HISPj7KHQ7) obj, "$this$single");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return R7N8DF4OVS.HISPj7KHQ7(10, TimeUnit.MINUTES);
            case 4:
                org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ7 = (org.koin.core.scope.HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$single");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                OkHttpClient okHttpClient = (OkHttpClient) hISPj7KHQ7.DxDJysLV5r((Function0) null, C8256OooO0oO.Wja3o2vx62(OkHttpClient.class), new C9250Wja3o2vx62("shortTimeout"));
                if (C7102DxDJysLV5r.baseModuleBuilder == null) {
                    C7102DxDJysLV5r.baseModuleBuilder = new C7102DxDJysLV5r();
                }
                C7102DxDJysLV5r HISPj7KHQ7 = C7102DxDJysLV5r.baseModuleBuilder;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                String DxDJysLV5r3 = HISPj7KHQ7.DxDJysLV5r();
                if (Wja3o2vx62.instance == null) {
                    Wja3o2vx62.instance = new Object();
                }
                Wja3o2vx62 HISPj7KHQ72 = Wja3o2vx62.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ72);
                String OooOO0o = C3595DxDJysLV5r.OooOO0o(DxDJysLV5r3, HISPj7KHQ72.cWbN6pumKk());
                if (C3595DxDJysLV5r.OooOOO0(OooOO0o)) {
                    C9283Oooo oooo = new C9283Oooo();
                    oooo.Wja3o2vx62(C6887OooO0oo.o000oOoO(OooOO0o));
                    oooo.DxDJysLV5r(okHttpClient);
                    oooo.HISPj7KHQ7(new C9258HISPj7KHQ7(new Gson()));
                    obj3 = oooo.eyd3OXAZgV().Wja3o2vx62(cls);
                }
                return (HISPj7KHQ7) obj3;
            case 5:
                org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ72 = (org.koin.core.scope.HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ72, "$this$single");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                try {
                    Context context = (Context) hISPj7KHQ72.DxDJysLV5r((Function0) null, C8256OooO0oO.Wja3o2vx62(Context.class), (C9249HISPj7KHQ7) null);
                    RoomAppSingleton OooOo0o = RoomAppSingleton.mInstance;
                    if (OooOo0o != null) {
                        return OooOo0o;
                    }
                    OooOo00 HISPj7KHQ73 = C2495eyd3OXAZgV.HISPj7KHQ7(context, RoomAppSingleton.class, "pdf_database");
                    HISPj7KHQ73.Wja3o2vx62(new C10001Wja3o2vx62(1, 2, 0), new C10001Wja3o2vx62(2, 3, 1));
                    RoomAppSingleton roomAppSingleton = (RoomAppSingleton) HISPj7KHQ73.DxDJysLV5r();
                    RoomAppSingleton.mInstance = roomAppSingleton;
                    return roomAppSingleton;
                } catch (Exception unused) {
                    throw new MissingAndroidContextException("Can't resolve Context instance. Please use androidContext() function in your KoinApplication configuration.");
                }
            case 6:
                C8255OooO0o0.OooOOO0((String) obj, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj2, "<unused var>");
                return Unit.INSTANCE;
            case 7:
                C8255OooO0o0.OooOOO0((org.koin.core.scope.HISPj7KHQ7) obj, "$this$single");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return new Object();
            case 8:
                org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ73 = (org.koin.core.scope.HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ73, "$this$viewModel");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return new FeedbackViewModel((HISPj7KHQ7) hISPj7KHQ73.DxDJysLV5r((Function0) null, C8256OooO0oO.Wja3o2vx62(cls), (C9249HISPj7KHQ7) null));
            case 9:
                C8255OooO0o0.OooOOO0((org.koin.core.scope.HISPj7KHQ7) obj, "$this$viewModel");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return new MasterDataViewModel();
            case 10:
                org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ74 = (org.koin.core.scope.HISPj7KHQ7) obj;
                C8255OooO0o0.OooOOO0(hISPj7KHQ74, "$this$viewModel");
                C8255OooO0o0.OooOOO0((C9245HISPj7KHQ7) obj2, "it");
                return new AppLanguageViewModel((SJowARcXwM) hISPj7KHQ74.DxDJysLV5r((Function0) null, C8256OooO0oO.Wja3o2vx62(SJowARcXwM.class), (C9249HISPj7KHQ7) null));
            case 11:
                C8255OooO0o0.OooOOO0((String) obj, "fileType");
                C8255OooO0o0.OooOOO0((String) obj2, "packageName");
                return Unit.INSTANCE;
            case 12:
                return CombinedContext.toString$lambda$2((String) obj, (C9868R7N8DF4OVS) obj2);
            default:
                C9869SJowARcXwM sJowARcXwM = (C9869SJowARcXwM) obj;
                C9868R7N8DF4OVS r7n8df4ovs = (C9868R7N8DF4OVS) obj2;
                C8255OooO0o0.OooOOO0(sJowARcXwM, "acc");
                C8255OooO0o0.OooOOO0(r7n8df4ovs, "element");
                C9869SJowARcXwM minusKey = sJowARcXwM.minusKey(r7n8df4ovs.getKey());
                C9869SJowARcXwM sJowARcXwM2 = EmptyCoroutineContext.INSTANCE;
                if (minusKey == sJowARcXwM2) {
                    return r7n8df4ovs;
                }
                C9864DxDJysLV5r dxDJysLV5r = C9864DxDJysLV5r.o0000OO0;
                C9863BsUTWEAMAI bsUTWEAMAI = (C9863BsUTWEAMAI) minusKey.get(dxDJysLV5r);
                if (bsUTWEAMAI == null) {
                    combinedContext = new CombinedContext(minusKey, r7n8df4ovs);
                } else {
                    C9869SJowARcXwM minusKey2 = minusKey.minusKey(dxDJysLV5r);
                    if (minusKey2 == sJowARcXwM2) {
                        return new CombinedContext(r7n8df4ovs, bsUTWEAMAI);
                    }
                    combinedContext = new CombinedContext(new CombinedContext(minusKey2, r7n8df4ovs), bsUTWEAMAI);
                }
                return combinedContext;
        }
    }
}
