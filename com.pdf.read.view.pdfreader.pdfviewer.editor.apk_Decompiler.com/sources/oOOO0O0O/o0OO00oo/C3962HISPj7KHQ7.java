package oOOO0O0O.o0OO00oo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.facebook.CallbackManager;
import com.facebook.login.widget.LoginButton;
import com.five_corp.ad.j;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.OooO;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.o0OOOo.C4043OooO00o;
import oOOO0O0O.o0OOOoOo.C4094OooO0Oo;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00O.C4133OooO0oO;
import oOOO0O0O.o0OOo0O.C4142OooO00o;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0OOo0O.C4169Oooo00o;
import oOOO0O0O.o0OOo0O.C4172Oooo0o;
import oOOO0O0O.o0OOo0O.C4174Oooo0oO;
import oOOO0O0O.o0OOo0O.C4175Oooo0oo;
import oOOO0O0O.o0OOo0O.C4179OoooO0O;
import oOOO0O0O.o0OOo0O.C4180OoooOO0;
import oOOO0O0O.o0OOo0O.C4181OoooOOO;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4186Ooooo00;
import oOOO0O0O.o0OOo0O.C4201o000000o;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4205o00000oo;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o00000OO;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0OOo0O.o00O0O;
import oOOO0O0O.o0OOo0O.o0OO00O;
import oOOO0O0O.o0OOo0OO.C4218DxDJysLV5r;
import oOOO0O0O.o0OOo0OO.C4224Wja3o2vx62;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.o0OooOo.C4757HISPj7KHQ7;
import oOOO0O0O.o0ooO0O0.C4869Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OO00oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3962HISPj7KHQ7 implements HISPj7KHQ7, j, C1526OooOo0o, C4043OooO00o, C4133OooO0oO, C4142OooO00o, OooOO0O {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3962HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public void HISPj7KHQ7(Object obj) {
        CallbackManager.ActivityResultParameters activityResultParameters = (CallbackManager.ActivityResultParameters) obj;
        LoginButton.Companion companion = LoginButton.Companion;
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        switch (this.o0000OO0) {
            case 2:
                eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(135);
                view.setPadding(R7N8DF4OVS.HISPj7KHQ7, R7N8DF4OVS.Wja3o2vx62, R7N8DF4OVS.eyd3OXAZgV, R7N8DF4OVS.DxDJysLV5r);
                return oo0o0Oo.HISPj7KHQ7;
            default:
                view.setPadding(0, 0, 0, oo0o0oo.R7N8DF4OVS(2).DxDJysLV5r);
                view.setBackgroundColor(-1);
                return oo0o0Oo.HISPj7KHQ7;
        }
    }

    public void Wja3o2vx62(Exception exc) {
    }

    public OooO a(Context context, SJowARcXwM sJowARcXwM) {
        return new OooO(context, sJowARcXwM);
    }

    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        switch (this.o0000OO0) {
            case 5:
                return Boolean.valueOf(cursor.getCount() > 0);
            default:
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    C4094OooO0Oo HISPj7KHQ7 = C4099OooOOOo.HISPj7KHQ7();
                    HISPj7KHQ7.Wja3o2vx62(cursor.getString(1));
                    HISPj7KHQ7.DxDJysLV5r(C4757HISPj7KHQ7.Wja3o2vx62(cursor.getInt(2)));
                    String string = cursor.getString(3);
                    HISPj7KHQ7.eyd3OXAZgV(string == null ? null : Base64.decode(string, 0));
                    arrayList.add(HISPj7KHQ7.HISPj7KHQ7());
                }
                return arrayList;
        }
    }

    /* JADX WARNING: type inference failed for: r0v30, types: [oOOO0O0O.o0OOo0O.o000oOoO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v31, types: [oOOO0O0O.o0OOo0O.OoooOoo, java.lang.Object] */
    public C4143OooO0O0 eyd3OXAZgV(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        C4143OooO0O0 oooo00o;
        switch (this.o0000OO0) {
            case 7:
                return ExoPlaybackException.HISPj7KHQ7(bundle);
            case 11:
                return Oooo000.HISPj7KHQ7(bundle);
            case 12:
                C3607eyd3OXAZgV.OooO00o(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new C4169Oooo00o(bundle.getBoolean(Integer.toString(2, 36), false)) : new C4169Oooo00o();
            case 13:
                String string = bundle.getString(Integer.toString(0, 36), "");
                string.getClass();
                Bundle bundle4 = bundle.getBundle(Integer.toString(1, 36));
                C4179OoooO0O ooooO0O = bundle4 == null ? C4179OoooO0O.o0000Oo : (C4179OoooO0O) C4179OoooO0O.o0000OoO.eyd3OXAZgV(bundle4);
                Bundle bundle5 = bundle.getBundle(Integer.toString(2, 36));
                C4186Ooooo00 ooooo00 = bundle5 == null ? C4186Ooooo00.o000O : (C4186Ooooo00) C4186Ooooo00.o000OO00.eyd3OXAZgV(bundle5);
                Bundle bundle6 = bundle.getBundle(Integer.toString(3, 36));
                C4175Oooo0oo oooo0oo = bundle6 == null ? C4175Oooo0oo.o0000OoO : (C4175Oooo0oo) C4174Oooo0oO.o0000Oo.eyd3OXAZgV(bundle6);
                Bundle bundle7 = bundle.getBundle(Integer.toString(4, 36));
                return new C4184OoooOoO(string, oooo0oo, (C4180OoooOO0) null, ooooO0O, ooooo00, bundle7 == null ? C4181OoooOOO.o0000OOo : (C4181OoooOOO) C4181OoooOOO.o0000Oo0.eyd3OXAZgV(bundle7));
            case 14:
                C4172Oooo0o oooo0o = new C4172Oooo0o();
                oooo0o.OyIbF7L6XB(bundle.getLong(Integer.toString(0, 36), 0));
                oooo0o.R7N8DF4OVS(bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE));
                oooo0o.SJowARcXwM(bundle.getBoolean(Integer.toString(2, 36), false));
                oooo0o.cWbN6pumKk(bundle.getBoolean(Integer.toString(3, 36), false));
                oooo0o.OooO00o(bundle.getBoolean(Integer.toString(4, 36), false));
                return new C4174Oooo0oO(oooo0o);
            case 15:
                return new C4179OoooO0O(bundle.getLong(Integer.toString(0, 36), C.TIME_UNSET), bundle.getLong(Integer.toString(1, 36), C.TIME_UNSET), bundle.getLong(Integer.toString(2, 36), C.TIME_UNSET), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
            case 16:
                ? obj = new Object();
                obj.BsUTWEAMAI((Uri) bundle.getParcelable(Integer.toString(0, 36)));
                obj.R7N8DF4OVS(bundle.getString(Integer.toString(1, 36)));
                obj.DxDJysLV5r(bundle.getBundle(Integer.toString(2, 36)));
                return new C4181OoooOOO(obj);
            case 17:
                ? obj2 = new Object();
                obj2.OoooOOO(bundle.getCharSequence(Integer.toString(0, 36)));
                obj2.OooOoOO(bundle.getCharSequence(Integer.toString(1, 36)));
                obj2.OooOoO(bundle.getCharSequence(Integer.toString(2, 36)));
                obj2.OooOoO0(bundle.getCharSequence(Integer.toString(3, 36)));
                obj2.Oooo0(bundle.getCharSequence(Integer.toString(4, 36)));
                obj2.o000oOoO(bundle.getCharSequence(Integer.toString(5, 36)));
                obj2.Oooo00O(bundle.getCharSequence(Integer.toString(6, 36)));
                obj2.OooOoo0(bundle.getByteArray(Integer.toString(10, 36)), bundle.containsKey(Integer.toString(29, 36)) ? Integer.valueOf(bundle.getInt(Integer.toString(29, 36))) : null);
                obj2.OooOoo((Uri) bundle.getParcelable(Integer.toString(11, 36)));
                obj2.Ooooo00(bundle.getCharSequence(Integer.toString(22, 36)));
                obj2.OooOooo(bundle.getCharSequence(Integer.toString(23, 36)));
                obj2.Oooo000(bundle.getCharSequence(Integer.toString(24, 36)));
                obj2.Oooo0o0(bundle.getCharSequence(Integer.toString(27, 36)));
                obj2.OooOooO(bundle.getCharSequence(Integer.toString(28, 36)));
                obj2.OoooOO0(bundle.getCharSequence(Integer.toString(30, 36)));
                obj2.Oooo0O0(bundle.getBundle(Integer.toString(1000, 36)));
                boolean containsKey = bundle.containsKey(Integer.toString(8, 36));
                C3962HISPj7KHQ7 hISPj7KHQ7 = o0OO00O.o0000OO0;
                if (containsKey && (bundle3 = bundle.getBundle(Integer.toString(8, 36))) != null) {
                    obj2.OoooOoo((o0OO00O) hISPj7KHQ7.eyd3OXAZgV(bundle3));
                }
                if (bundle.containsKey(Integer.toString(9, 36)) && (bundle2 = bundle.getBundle(Integer.toString(9, 36))) != null) {
                    obj2.Oooo0oO((o0OO00O) hISPj7KHQ7.eyd3OXAZgV(bundle2));
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    obj2.OoooOoO(Integer.valueOf(bundle.getInt(Integer.toString(12, 36))));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    obj2.OoooOo0(Integer.valueOf(bundle.getInt(Integer.toString(13, 36))));
                }
                if (bundle.containsKey(Integer.toString(14, 36))) {
                    obj2.Oooo0OO(Integer.valueOf(bundle.getInt(Integer.toString(14, 36))));
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    obj2.Oooo0o(Boolean.valueOf(bundle.getBoolean(Integer.toString(15, 36))));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    obj2.OoooO00(Integer.valueOf(bundle.getInt(Integer.toString(16, 36))));
                }
                if (bundle.containsKey(Integer.toString(17, 36))) {
                    obj2.Oooo(Integer.valueOf(bundle.getInt(Integer.toString(17, 36))));
                }
                if (bundle.containsKey(Integer.toString(18, 36))) {
                    obj2.Oooo0oo(Integer.valueOf(bundle.getInt(Integer.toString(18, 36))));
                }
                if (bundle.containsKey(Integer.toString(19, 36))) {
                    obj2.OoooO(Integer.valueOf(bundle.getInt(Integer.toString(19, 36))));
                }
                if (bundle.containsKey(Integer.toString(20, 36))) {
                    obj2.OoooO0O(Integer.valueOf(bundle.getInt(Integer.toString(20, 36))));
                }
                if (bundle.containsKey(Integer.toString(21, 36))) {
                    obj2.OoooO0(Integer.valueOf(bundle.getInt(Integer.toString(21, 36))));
                }
                if (bundle.containsKey(Integer.toString(25, 36))) {
                    obj2.Oooo00o(Integer.valueOf(bundle.getInt(Integer.toString(25, 36))));
                }
                if (bundle.containsKey(Integer.toString(26, 36))) {
                    obj2.OoooOOo(Integer.valueOf(bundle.getInt(Integer.toString(26, 36))));
                }
                return new C4186Ooooo00(obj2);
            case 18:
                boolean z = false;
                if (bundle.getInt(Integer.toString(0, 36), -1) == 1) {
                    z = true;
                }
                C3607eyd3OXAZgV.OooO00o(z);
                float f = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                return f == -1.0f ? new o00O0O() : new o00O0O(f);
            case 19:
                return new PlaybackException(bundle);
            case 20:
                boolean z2 = false;
                int i = bundle.getInt(Integer.toString(0, 36), -1);
                if (i == 0) {
                    C3607eyd3OXAZgV.OooO00o(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                    if (bundle.getBoolean(Integer.toString(1, 36), false)) {
                        return new C4169Oooo00o(bundle.getBoolean(Integer.toString(2, 36), false));
                    }
                    oooo00o = new C4169Oooo00o();
                } else if (i == 1) {
                    if (bundle.getInt(Integer.toString(0, 36), -1) == 1) {
                        z2 = true;
                    }
                    C3607eyd3OXAZgV.OooO00o(z2);
                    float f2 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                    if (f2 != -1.0f) {
                        return new o00O0O(f2);
                    }
                    oooo00o = new o00O0O();
                } else if (i == 2) {
                    if (bundle.getInt(Integer.toString(0, 36), -1) == 2) {
                        z2 = true;
                    }
                    C3607eyd3OXAZgV.OooO00o(z2);
                    int i2 = bundle.getInt(Integer.toString(1, 36), 5);
                    float f3 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                    if (f3 != -1.0f) {
                        return new C4201o000000o(i2, f3);
                    }
                    oooo00o = new C4201o000000o(i2);
                } else if (i == 3) {
                    C3607eyd3OXAZgV.OooO00o(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                    return bundle.getBoolean(Integer.toString(1, 36), false) ? new o00000OO(bundle.getBoolean(Integer.toString(2, 36), false)) : new o00000OO();
                } else {
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown RatingType: "));
                }
                return oooo00o;
            case 21:
                boolean z3 = false;
                if (bundle.getInt(Integer.toString(0, 36), -1) == 2) {
                    z3 = true;
                }
                C3607eyd3OXAZgV.OooO00o(z3);
                int i3 = bundle.getInt(Integer.toString(1, 36), 5);
                float f4 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                return f4 == -1.0f ? new C4201o000000o(i3) : new C4201o000000o(i3, f4);
            case 22:
                C3607eyd3OXAZgV.OooO00o(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new o00000OO(bundle.getBoolean(Integer.toString(2, 36), false)) : new o00000OO();
            case 23:
                int i4 = bundle.getInt(Integer.toString(0, 36), 0);
                long j = bundle.getLong(Integer.toString(1, 36), C.TIME_UNSET);
                long j2 = bundle.getLong(Integer.toString(2, 36), 0);
                boolean z4 = bundle.getBoolean(Integer.toString(3, 36));
                Bundle bundle8 = bundle.getBundle(Integer.toString(4, 36));
                C4869Wja3o2vx62 wja3o2vx62 = bundle8 != null ? (C4869Wja3o2vx62) C4869Wja3o2vx62.o0000OoO.eyd3OXAZgV(bundle8) : C4869Wja3o2vx62.o0000Oo;
                C4203o00000o0 o00000o0 = new C4203o00000o0();
                o00000o0.OooO0oO((Object) null, (Object) null, i4, j, j2, wja3o2vx62, z4);
                return o00000o0;
            case 24:
                return o0000Ooo.HISPj7KHQ7(bundle);
            default:
                Bundle bundle9 = bundle.getBundle(Integer.toString(0, 36));
                bundle9.getClass();
                ArrayList parcelableArrayList = bundle9.getParcelableArrayList(Integer.toString(0, 36));
                C4552Ooooooo ooooooo = new C4552Ooooooo(bundle9.getString(Integer.toString(1, 36), ""), (Oooo000[]) (parcelableArrayList == null ? ImmutableList.of() : C4651Wja3o2vx62.OooOoO0(Oooo000.o000O0oo, parcelableArrayList)).toArray(new Oooo000[0]));
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                int i5 = ooooooo.o0000OO0;
                return new C4205o00000oo(ooooooo, bundle.getBoolean(Integer.toString(4, 36), false), (int[]) C3595DxDJysLV5r.OooOo(intArray, new int[i5]), (boolean[]) C3595DxDJysLV5r.OooOo(bundle.getBooleanArray(Integer.toString(3, 36)), new boolean[i5]));
        }
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 8:
                ((C4207o00oO0o) obj).OooOo0(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
                return;
            case 9:
                ((C4207o00oO0o) obj).onSeekProcessed();
                return;
            case 10:
                ((C4207o00oO0o) obj).onRenderedFirstFrame();
                return;
            case 26:
                ((C4218DxDJysLV5r) obj).getClass();
                return;
            case 27:
                ((C4218DxDJysLV5r) obj).getClass();
                return;
            case 28:
                ((C4218DxDJysLV5r) obj).getClass();
                return;
            default:
                ((C4218DxDJysLV5r) obj).getClass();
                return;
        }
    }

    public /* synthetic */ C3962HISPj7KHQ7(C4224Wja3o2vx62 wja3o2vx62, String str, long j, long j2) {
        this.o0000OO0 = 26;
    }
}
