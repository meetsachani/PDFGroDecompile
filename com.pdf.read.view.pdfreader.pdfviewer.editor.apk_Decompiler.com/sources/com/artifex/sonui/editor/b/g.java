package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;
import java.util.ArrayList;
import java.util.Random;

public class g extends h {
    private ArrayList<Integer> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<Integer> f3950b = new ArrayList<>();

    public g(String str, View view, View view2, int i) {
        super(str, view, view2, i);
        Random random = new Random();
        int i2 = 0;
        while (true) {
            int nextInt = random.nextInt((this.e.equals("horz") ? this.f : this.g) / 25);
            this.a.add(new Integer(i2));
            this.f3950b.add(new Integer(nextInt));
            i2 += nextInt;
            if (this.e.equals("horz")) {
                if (i2 >= this.f) {
                    return;
                }
            } else if (i2 >= this.g) {
                return;
            }
        }
    }

    public void a(float f) {
        Path.Direction direction;
        float f2;
        float f3;
        float f4;
        float f5;
        Path path = new Path();
        for (int i = 0; i < this.a.size(); i++) {
            int intValue = this.a.get(i).intValue();
            float intValue2 = ((float) this.f3950b.get(i).intValue()) * f;
            if (this.e.equals("horz")) {
                float f6 = (float) intValue;
                direction = Path.Direction.CW;
                f2 = intValue2 + f6;
                f5 = 0.0f;
                f3 = (float) this.g;
                f4 = f6;
            } else if (this.e.equals("vert")) {
                float f7 = (float) intValue;
                direction = Path.Direction.CW;
                f2 = (float) this.f;
                f4 = 0.0f;
                f3 = intValue2 + f7;
                f5 = f7;
            }
            path.addRect(f5, f4, f3, f2, direction);
        }
        this.d.setClipPath(path);
        this.d.invalidate();
    }
}
