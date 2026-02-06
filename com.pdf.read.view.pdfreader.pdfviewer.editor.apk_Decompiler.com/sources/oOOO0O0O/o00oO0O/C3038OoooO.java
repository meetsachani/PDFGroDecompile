package oOOO0O0O.o00oO0o;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Window;
import android.widget.RelativeLayout;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdListener;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzea;
import com.google.android.gms.internal.ads.zzgym;
import com.google.android.gms.internal.measurement.zzbl;
import com.google.android.gms.internal.measurement.zzh;
import com.google.android.gms.internal.measurement.zzlk;
import com.google.android.gms.internal.play_billing.zzby;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0O0o0o.C3848DxDJysLV5r;
import oOOO0O0O.o0O0o0o.C3852R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00oO0o.OoooO  reason: case insensitive filesystem */
public abstract /* synthetic */ class C3038OoooO {
    public static RelativeLayout.LayoutParams BsUTWEAMAI(int i, int i2, int i3) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
        layoutParams.addRule(i3);
        return layoutParams;
    }

    public static Bundle DxDJysLV5r(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static float HISPj7KHQ7(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static JSONArray OooO(JSONObject jSONObject, String str) {
        return JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
    }

    public static Object OooO00o(int i, List list) {
        return list.get(list.size() - i);
    }

    public static Object OooO0O0(zzbl zzbl, int i, List list, int i2) {
        zzh.zzh(zzbl.name(), i, list);
        return list.get(i2);
    }

    public static Object OooO0OO(C3848DxDJysLV5r dxDJysLV5r, C4736DxDJysLV5r dxDJysLV5r2) {
        return new C3852R7N8DF4OVS(dxDJysLV5r).cWbN6pumKk(dxDJysLV5r2);
    }

    public static String OooO0Oo(Exception exc, StringBuilder sb) {
        sb.append(exc.getMessage());
        return sb.toString();
    }

    public static String OooO0o(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String OooO0o0(String str, Number number) {
        return number.getClass().getName().concat(str);
    }

    public static String OooO0oO(StringBuilder sb, Map map, char c) {
        sb.append(map);
        sb.append(c);
        return sb.toString();
    }

    public static HashMap OooO0oo(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, str2);
        return hashMap;
    }

    public static void OooOO0(int i, String str, String str2) {
        C4632OooOOOo.R7N8DF4OVS(str2, str + i);
    }

    public static void OooOO0O(Bundle bundle, String str) {
        bundle.putLong(str, zzv.zzD().currentTimeMillis());
    }

    public static void OooOO0o(Window window, int i) {
        window.setBackgroundDrawable(new ColorDrawable(i));
    }

    public static void OooOOO(String str, String str2, String str3) {
        C4632OooOOOo.R7N8DF4OVS(str3, str + str2);
    }

    public static void OooOOO0(String str, String str2, o oVar, String str3) {
        oVar.a(str3, str + str2);
    }

    public static void OooOOOO(StringBuilder sb, MaxAdListener maxAdListener, o oVar, String str) {
        sb.append(maxAdListener);
        oVar.a(str, sb.toString());
    }

    public static boolean OooOOOo(Da da, String str) {
        return TextUtils.equals(da.nO().vDE(), str);
    }

    public static void OooOOo(int i, String str, String str2) {
        zzea.zzf(str2, str + i);
    }

    public static int OooOOo0(int i, int i2, int i3) {
        return zzgym.zzD(i) + i2 + i3;
    }

    public static void OooOOoo(String str, String str2, String str3) {
        zzea.zzf(str3, str2.concat(String.valueOf(str)));
    }

    public static int OooOo00(int i, int i2, int i3) {
        return zzlk.zzz(i) + i2 + i3;
    }

    public static FieldDescriptor OyIbF7L6XB(int i, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i).build()).build();
    }

    public static l4 R7N8DF4OVS(String str, long j, TimeUnit timeUnit) {
        return l4.a(str, Long.valueOf(timeUnit.toMillis(j)));
    }

    public static IObjectWrapper SJowARcXwM(Parcel parcel) {
        IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return asInterface;
    }

    public static int Wja3o2vx62(int i, int i2, int i3) {
        return zzby.zzw(i) + i2 + i3;
    }

    public static Is cWbN6pumKk(String str) {
        Is is = new Is();
        is.vDE(str);
        return is;
    }

    public static long eyd3OXAZgV(long j, long j2, long j3, long j4) {
        return (j * j2) + j3 + j4;
    }
}
