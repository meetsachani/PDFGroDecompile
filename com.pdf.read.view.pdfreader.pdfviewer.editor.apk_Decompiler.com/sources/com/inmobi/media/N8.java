package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class N8 {
    public static ViewGroup.LayoutParams a(D7 d7, ViewGroup viewGroup) {
        C8255OooO0o0.OooOOO0(d7, "asset");
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        E7 e7 = d7.d;
        Point point = e7.a;
        Point point2 = e7.c;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(a(point.x), a(point.y));
        if (viewGroup instanceof J7) {
            I7 i7 = new I7(a(point.x), a(point.y));
            int a = a(point2.x);
            int a2 = a(point2.y);
            i7.a = a;
            i7.f4365b = a2;
            return i7;
        } else if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a(point.x), a(point.y));
            layoutParams2.setMargins(a(point2.x), a(point2.y), 0, 0);
            return layoutParams2;
        } else if (viewGroup instanceof AbsListView) {
            return new AbsListView.LayoutParams(a(point.x), a(point.y));
        } else {
            if (viewGroup instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(point.x), a(point.y));
                layoutParams3.setMargins(a(point2.x), a(point2.y), 0, 0);
                return layoutParams3;
            }
            HashMap hashMap = C5784d9.c;
            return layoutParams;
        }
    }

    public static int a(int i) {
        int i2;
        if ((((Context) C5784d9.e.get()) instanceof InMobiAdActivity) || (i2 = C5784d9.f) == 0) {
            return i;
        }
        return (int) (((((double) i2) * 1.0d) / ((double) C5784d9.g)) * ((double) i));
    }

    public static void a(Context context, ImageView imageView) {
        if (imageView.getDrawable() == null) {
            float f = N3.d().c;
            C6014t3 t3Var = new C6014t3(context, (byte) 0, (C5810f5) null);
            t3Var.layout(0, 0, (int) (((float) a(40)) * f), (int) (((float) a(40)) * f));
            Bitmap createBitmap = Bitmap.createBitmap((int) (((float) a(40)) * f), (int) (((float) a(40)) * f), Bitmap.Config.ARGB_8888);
            C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
            t3Var.draw(new Canvas(createBitmap));
            imageView.setImageBitmap(createBitmap);
        }
    }

    public static final void a(TextView textView, ArrayList arrayList) {
        HashMap hashMap = C5784d9.c;
        int paintFlags = textView.getPaintFlags();
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            int hashCode = str.hashCode();
            if (hashCode != -1178781136) {
                if (hashCode != -1026963764) {
                    if (hashCode != -891985998) {
                        if (hashCode == 3029637 && str.equals(TtmlNode.BOLD)) {
                            i |= 1;
                        }
                    } else if (str.equals("strike")) {
                        paintFlags |= 16;
                    }
                } else if (str.equals(TtmlNode.UNDERLINE)) {
                    paintFlags |= 8;
                }
            } else if (str.equals(TtmlNode.ITALIC)) {
                i |= 2;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, i);
        textView.setPaintFlags(paintFlags);
    }

    public static void a(View view, E7 e7) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        int parseColor = Color.parseColor("#00000000");
        try {
            parseColor = Color.parseColor(e7.a());
        } catch (IllegalArgumentException e) {
            HashMap hashMap = C5784d9.c;
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
        view.setBackgroundColor(parseColor);
        if ("line".equals(e7.e)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(parseColor);
            if ("curved".equals(e7.f)) {
                gradientDrawable.setCornerRadius(e7.h);
            }
            int parseColor2 = Color.parseColor("#ff000000");
            try {
                String str = e7.i;
                Locale locale = Locale.US;
                C8255OooO0o0.OooOO0o(locale, "US");
                String lowerCase = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                parseColor2 = Color.parseColor(lowerCase);
            } catch (IllegalArgumentException e2) {
                HashMap hashMap2 = C5784d9.c;
                C6058w5 w5Var2 = C6058w5.a;
                C6058w5.d.a(new C5777d2(e2));
            }
            gradientDrawable.setStroke(1, parseColor2);
            view.setBackground(gradientDrawable);
        }
    }

    public static final void a(View view) {
        HashMap hashMap = C5784d9.c;
        view.setBackground((Drawable) null);
    }
}
