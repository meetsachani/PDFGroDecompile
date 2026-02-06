package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class R1 {
    public final String a;

    public R1(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "tableName");
        C8255OooO0o0.OooOOO0(str2, "tableSchema");
        this.a = str;
        try {
            C6042v3.a.a(str, str2);
        } catch (Exception unused) {
        }
    }

    public abstract Object a(ContentValues contentValues);

    public final void a(Object obj) {
        try {
            C6042v3.a(this.a, b(obj));
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public abstract ContentValues b(Object obj);

    public final void b(Object obj, String str, String[] strArr) {
        try {
            C6042v3.b(this.a, b(obj), str, strArr);
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public final void a(Object obj, String str, String[] strArr) {
        try {
            C6042v3.a(this.a, b(obj), str, strArr);
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public final Object b(String str, String[] strArr) {
        try {
            List<ContentValues> b2 = C6042v3.b(this.a, (String[]) null, str, strArr, (String) null, (String) null, (String) null, (String) null);
            if (!b2.isEmpty()) {
                return a(b2.get(0));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList a(R1 r1, String str, String[] strArr, String str2, String str3, String str4, Integer num, int i) {
        R1 r12 = r1;
        String str5 = null;
        String str6 = (i & 1) != 0 ? null : str;
        String[] strArr2 = (i & 2) != 0 ? null : strArr;
        String str7 = (i & 4) != 0 ? null : str2;
        String str8 = (i & 8) != 0 ? null : str3;
        String str9 = (i & 16) != 0 ? null : str4;
        Integer num2 = (i & 32) != 0 ? null : num;
        r1.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            String str10 = r12.a;
            if (num2 != null) {
                str5 = num2.toString();
            }
            List<ContentValues> b2 = C6042v3.b(str10, (String[]) null, str6, strArr2, str7, str8, str9, str5);
            if (b2.isEmpty()) {
                return arrayList;
            }
            for (ContentValues a2 : b2) {
                arrayList.add(r1.a(a2));
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static int a(R1 r1) {
        r1.getClass();
        try {
            return C6042v3.a(r1.a, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int a(String str, String[] strArr) {
        try {
            return C6042v3.a(this.a, str, strArr);
        } catch (Exception unused) {
            return 0;
        }
    }
}
