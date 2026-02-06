package com.f.a;

import android.content.Context;
import android.util.Log;
import com.squareup.picasso.Picasso;
import java.lang.reflect.Method;
import java.util.Locale;
import oOOO0O0O.o0O0oOo.C3934BsUTWEAMAI;
import oOOO0O0O.o0O0oOo.C3936HISPj7KHQ7;
import oOOO0O0O.o0O0oOo.C3939eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    private static b$a a;

    public static C3936HISPj7KHQ7 HISPj7KHQ7(Context context) {
        b$a b_a;
        int[] iArr = HISPj7KHQ7.HISPj7KHQ7;
        if (a == null) {
            Class<Picasso> cls = Picasso.class;
            try {
                int i = Picasso.HISPj7KHQ7;
            } catch (Exception unused) {
                cls = null;
            }
            if (cls != null) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Method method = declaredMethods[i2];
                    if (method.getName().equals("with")) {
                        b_a = b$a.Picasso252;
                        break;
                    } else if (method.getName().equals("get")) {
                        b_a = b$a.Picasso271828;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            b_a = b$a.None;
            a = b_a;
            Locale locale = Locale.ENGLISH;
            b$a b_a2 = a;
            Log.d("PicassoCompat", "Picasso detected: '" + b_a2 + "'");
        }
        int i3 = iArr[a.ordinal()];
        if (i3 == 1) {
            return new C3939eyd3OXAZgV(context);
        }
        if (i3 == 2) {
            return new C3934BsUTWEAMAI(context);
        }
        throw new RuntimeException("Add Picasso to your project");
    }
}
