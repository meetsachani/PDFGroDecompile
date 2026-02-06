package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

public abstract class w<T> extends x<WebView, T> {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private iq f3049;
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public w<T>.e f3050 = new e();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ab f3051;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Map<T, ab> f3052 = new WeakHashMap();

    public class e {
        /* access modifiers changed from: private */

        /* renamed from: ﭴ  reason: contains not printable characters */
        public boolean f3063;
        /* access modifiers changed from: private */

        /* renamed from: ﮐ  reason: contains not printable characters */
        public boolean f3064;
        /* access modifiers changed from: private */

        /* renamed from: ﱟ  reason: contains not printable characters */
        public boolean f3065;
        /* access modifiers changed from: private */

        /* renamed from: ﱡ  reason: contains not printable characters */
        public boolean f3066;
        /* access modifiers changed from: private */

        /* renamed from: ﺙ  reason: contains not printable characters */
        public boolean f3067;
        /* access modifiers changed from: private */

        /* renamed from: ﻏ  reason: contains not printable characters */
        public boolean f3068;
        /* access modifiers changed from: private */

        /* renamed from: ﻐ  reason: contains not printable characters */
        public boolean f3069;
        /* access modifiers changed from: private */

        /* renamed from: ﻛ  reason: contains not printable characters */
        public String f3070;
        /* access modifiers changed from: private */

        /* renamed from: ｋ  reason: contains not printable characters */
        public boolean f3071;

        /* renamed from: ﾇ  reason: contains not printable characters */
        protected List<String> f3072 = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: ﾒ  reason: contains not printable characters */
        public List<String> f3073;

        /* renamed from: ﱟ  reason: contains not printable characters */
        public final w<T>.e m4198(boolean z) {
            this.f3068 = z;
            return this;
        }

        /* renamed from: ﱡ  reason: contains not printable characters */
        public final w<T>.e m4199(boolean z) {
            this.f3064 = z;
            return this;
        }

        /* renamed from: ﺙ  reason: contains not printable characters */
        public final w<T>.e m4200(boolean z) {
            this.f3063 = z;
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final w<T>.e m4201(boolean z) {
            this.f3066 = z;
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final w<T>.e m4203(boolean z) {
            this.f3065 = z;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final w<T>.e m4204(String str) {
            this.f3070 = str;
            return this;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final w<T>.e m4207(boolean z) {
            this.f3067 = z;
            return this;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final w<T>.e m4208(boolean z) {
            this.f3069 = z;
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final w<T>.e m4202(List<String> list) {
            if (list != null) {
                this.f3072 = list;
            }
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final w<T>.e m4205(List<String> list) {
            this.f3073 = list;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final w<T>.e m4206(boolean z) {
            this.f3071 = z;
            return this;
        }
    }

    public w(iq iqVar) {
        this.f3049 = iqVar;
    }

    /* access modifiers changed from: private */
    /* renamed from: ﾇ  reason: contains not printable characters */
    public void m4173(T t, List<WebView> list) {
        ab abVar;
        ab abVar2;
        if (this.f3050.f3068) {
            abVar = this.f3052.get(t);
        } else {
            abVar = this.f3051;
        }
        abVar.m314(list);
        if (this.f3050.f3071) {
            if (this.f3050.f3068) {
                abVar2 = this.f3052.get(t);
            } else {
                abVar2 = this.f3051;
            }
            abVar2.m316(Integer.toHexString(list.get(0).hashCode()));
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public void m4177(T t, String str) {
        m4182(new JSONObject(), t, str);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract p<WebView, T> m4178();

    /* renamed from: ｋ  reason: contains not printable characters */
    public final /* synthetic */ void m4181(JSONObject jSONObject, Object obj, Object obj2) {
        super.m4214(jSONObject, (WebView) obj, obj2);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract View m4183(T t);

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract ab m4184();

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract void m4186(T t, List<WebView> list);

    /* renamed from: ﻐ  reason: contains not printable characters */
    public void m4176(T t) {
        ab abVar;
        JSONObject jSONObject = new JSONObject();
        if (this.f3050.f3068) {
            abVar = this.f3052.get(t);
        } else {
            abVar = this.f3051;
        }
        m4215(jSONObject, abVar.m317(), t);
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4180(w<T>.e eVar) {
        this.f3050 = eVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4185(iq iqVar) {
        this.f3049 = iqVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4182(final JSONObject jSONObject, final T t, String str) {
        ab abVar;
        boolean z = this.f3050.f3069 && !TextUtils.isEmpty(this.f3050.f3070);
        if (this.f3050.f3068) {
            abVar = this.f3052.get(t);
        } else {
            abVar = this.f3051;
        }
        if (abVar == null) {
            abVar = m4184();
            if (this.f3050.f3068) {
                this.f3052.put(t, abVar);
            } else {
                this.f3051 = abVar;
            }
            abVar.m4219(m4178());
        }
        abVar.m310();
        abVar.m313(this.f3050.f3070, this.f3050.f3073, z, this.f3050.f3066, this.f3050.f3064);
        abVar.m316(str);
        if (!this.f3050.f3065) {
            super.m4217(jSONObject, null, t);
            return;
        }
        ArrayList arrayList = new ArrayList();
        m4186(t, arrayList);
        List arrayList2 = new ArrayList();
        iq iqVar = this.f3049;
        if (iqVar != null) {
            arrayList2 = iqVar.m3462(t);
        }
        final List r11 = ju.m3771(arrayList, arrayList2);
        if (r11.isEmpty() || this.f3050.f3067) {
            View r2 = m4183(t);
            if (r2 != null) {
                r2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {

                    /* renamed from: ﱡ  reason: contains not printable characters */
                    private static int f3053 = 1;

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private static char[] f3054 = {9414, 25138, 43362, 61625, 16367, 17664, 35928, 52116, 4829, 22545, 59143, 11881, 30108, 48378, 64012, 333, 18588, 38866, 56588, 19589, 2677, 49468, 39162, 22446, 11523, 58371, 41951, 31448, 12368, 36712, 17921, 7669, 54434, 37453, 26908, 8388, 65460, 46422, 3172, 52002, 33524, 22975};

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private static int f3055;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private static long f3056 = 4886772979458262727L;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private static String m4187(int i, char c, int i2) {
                        String str;
                        synchronized (a.f90) {
                            try {
                                char[] cArr = new char[i2];
                                a.f91 = 0;
                                while (true) {
                                    int i3 = a.f91;
                                    if (i3 < i2) {
                                        cArr[i3] = (char) ((int) ((((long) f3054[i + i3]) ^ (((long) i3) * f3056)) ^ ((long) c)));
                                        a.f91 = i3 + 1;
                                    } else {
                                        str = new String(cArr);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str;
                    }

                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            w.this.m4186(t, arrayList);
                            if (!arrayList.isEmpty()) {
                                f3053 = (f3055 + 21) % 128;
                                View r3 = w.this.m4183(t);
                                if (r3 != null) {
                                    int i9 = f3055 + 39;
                                    f3053 = i9 % 128;
                                    if (i9 % 2 == 0) {
                                        boolean unused = w.this.f3050.f3067;
                                        throw null;
                                    } else if (!w.this.f3050.f3067) {
                                        r3.removeOnLayoutChangeListener(this);
                                    }
                                }
                                w.this.m4173(t, arrayList);
                                w.this.m4222(new JSONObject(), arrayList.get(0), t);
                            }
                            int i10 = f3053 + 69;
                            f3055 = i10 % 128;
                            if (i10 % 2 != 0) {
                                int i11 = 25 / 0;
                            }
                        } catch (Throwable th) {
                            kb.m3855(m4187(ViewConfiguration.getDoubleTapTimeout() >> 16, (char) (Color.argb(0, 0, 0, 0) + 9344), 18 - ImageFormat.getBitsPerPixel(0)).intern(), m4187(TextUtils.getOffsetAfter("", 0) + 19, (char) (19648 - KeyEvent.normalizeMetaState(0)), 23 - TextUtils.indexOf("", "", 0)).intern(), th, false);
                        }
                    }
                });
            }
            if (r11.isEmpty()) {
                super.m4217(jSONObject, null, t);
                return;
            }
        }
        if (!this.f3050.f3063) {
            m4173(t, r11);
            super.m4217(jSONObject, (WebView) r11.get(0), t);
            return;
        }
        s.m4069().post(new Runnable() {
            public final void run() {
                w.this.m4173(t, r11);
                w.super.m4217(jSONObject, (WebView) r11.get(0), t);
            }
        });
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m4179(T t) {
        ab abVar;
        if (this.f3050.f3068) {
            abVar = this.f3052.get(t);
        } else {
            abVar = this.f3051;
        }
        return abVar.m311(t);
    }
}
