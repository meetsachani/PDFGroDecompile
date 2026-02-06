package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils;

import android.content.Context;
import android.os.Build;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.EncryptionHelper$createCustomizedToken$2", f = "EncryptionHelper.kt", l = {23, 29}, m = "invokeSuspend")
final class EncryptionHelper$createCustomizedToken$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super String>, Object> {
    final /* synthetic */ String $timestamp;
    Object L$0;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EncryptionHelper$createCustomizedToken$2(Wja3o2vx62 wja3o2vx62, String str, C9872eyd3OXAZgV<? super EncryptionHelper$createCustomizedToken$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
        this.$timestamp = str;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EncryptionHelper$createCustomizedToken$2(this.this$0, this.$timestamp, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        StringBuilder sb;
        Object obj2;
        Object obj3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.this$0;
            Context Wja3o2vx62 = wja3o2vx62.context;
            this.label = 1;
            obj3 = Wja3o2vx62.eyd3OXAZgV(wja3o2vx62, Wja3o2vx62, this);
            if (obj3 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            obj3 = obj;
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            sb = (StringBuilder) this.L$0;
            obj2 = obj;
            sb.append((String) obj2);
            return sb.toString().toString();
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String OooOO0o = C3595DxDJysLV5r.OooOO0o((String) obj3, "-");
        Context Wja3o2vx622 = this.this$0.context;
        C8255OooO0o0.OooOOO0(Wja3o2vx622, "<this>");
        String OooOO0o2 = C3595DxDJysLV5r.OooOO0o(C3607eyd3OXAZgV.OooOo0o(R.string.install_source_play_store, Wja3o2vx622), "-");
        String OooOO0o3 = C3595DxDJysLV5r.OooOO0o(oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo0(this.this$0.context), "-");
        Context Wja3o2vx623 = this.this$0.context;
        C8255OooO0o0.OooOOO0(Wja3o2vx623, "<this>");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        String OooOO0o4 = C3595DxDJysLV5r.OooOO0o(C3595DxDJysLV5r.OooOOO0((String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.main_user_id, Wja3o2vx623))) ? C3607eyd3OXAZgV.OooOo0o(R.string.user_type_google, Wja3o2vx623) : C3607eyd3OXAZgV.OooOo0o(R.string.user_type_normal, Wja3o2vx623), "-");
        Context Wja3o2vx624 = this.this$0.context;
        C8255OooO0o0.OooOOO0(Wja3o2vx624, "mContext");
        Pair pair = new Pair("appVersion", oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo0(Wja3o2vx624));
        Pair pair2 = new Pair("versionCode", String.valueOf(((Number) C7893HISPj7KHQ7.Wja3o2vx62(0, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_application_version_code, Wja3o2vx624))).intValue()));
        Pair pair3 = new Pair("deviceId", HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx624));
        Pair pair4 = new Pair("country", C3595DxDJysLV5r.OooOO0o(oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOooo(Wja3o2vx624), "in"));
        Pair pair5 = new Pair("fcmToken", PreferenceHolder.INSTANCE.getPreferenceFcmToken(Wja3o2vx624));
        CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
        String json = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.R7N8DF4OVS().toJson((Object) kotlin.collections.HISPj7KHQ7.cWbN6pumKk(pair, pair2, pair3, pair4, pair5, new Pair("sdkVersion", "" + Build.VERSION.SDK_INT), new Pair("deviceVersion", Build.VERSION.RELEASE), new Pair("deviceName", C6676OooO0o.OooooO0())));
        C8255OooO0o0.OooOO0o(json, "toJson(...)");
        String OooOO0o5 = C3595DxDJysLV5r.OooOO0o(json, "-");
        sb = new StringBuilder();
        sb.append(OooOO0o);
        sb.append("__");
        sb.append(OooOO0o2);
        sb.append("__");
        sb.append(OooOO0o3);
        sb.append("__");
        C0810OooO0o.OooOo00(sb, this.$timestamp, "__", OooOO0o4, "__");
        Wja3o2vx62 wja3o2vx622 = this.this$0;
        this.L$0 = sb;
        this.label = 2;
        obj2 = Wja3o2vx62.HISPj7KHQ7(wja3o2vx622, OooOO0o5, this);
        CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
        if (obj2 == coroutineSingletons3) {
            return coroutineSingletons3;
        }
        sb.append((String) obj2);
        return sb.toString().toString();
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super String> eyd3oxazgv) {
        return ((EncryptionHelper$createCustomizedToken$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
