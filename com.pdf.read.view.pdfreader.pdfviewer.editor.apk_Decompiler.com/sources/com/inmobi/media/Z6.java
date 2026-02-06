package com.inmobi.media;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;

public final class Z6 {
    public final Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4453b = "Z6";
    public float c;
    public float d;
    public float e;
    public float f;
    public int g = -1;
    public int h = -1;
    public float i;
    public JSONArray j;
    public MotionEvent k;
    public int l = Integer.MAX_VALUE;

    public Z6(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "mListener");
        this.a = ya;
    }

    public final void a(MotionEvent motionEvent) {
        float f2;
        float f3;
        float f4;
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            C8255OooO0o0.OooOO0o(this.f4453b, "TAG");
            motionEvent.toString();
            this.g = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.j = new JSONArray();
            JSONArray jSONArray = new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c(motionEvent.getX())), Integer.valueOf(C6083y2.c(motionEvent.getY()))));
            JSONArray jSONArray2 = this.j;
            if (jSONArray2 != null) {
                jSONArray2.put(jSONArray);
            }
        } else if (actionMasked != 1) {
            float f5 = 0.0f;
            if (actionMasked == 2) {
                JSONArray jSONArray3 = this.j;
                int i2 = this.g;
                if (i2 != -1 && this.h != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i2);
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.h);
                    if (findPointerIndex >= 0) {
                        f2 = motionEvent.getX(findPointerIndex);
                        f3 = motionEvent.getY(findPointerIndex);
                    } else {
                        C6058w5 w5Var = C6058w5.a;
                        StringBuilder sb = new StringBuilder("Index for mPtrID1=");
                        OooOOO0.OooOOOo(sb, this.g, " is ", findPointerIndex, " | Pointer count=");
                        sb.append(motionEvent.getPointerCount());
                        C6058w5.d.a(new C5777d2(new IllegalArgumentException(sb.toString())));
                        f3 = 0.0f;
                        f2 = 0.0f;
                    }
                    if (findPointerIndex2 >= 0) {
                        float x = motionEvent.getX(findPointerIndex2);
                        f5 = motionEvent.getY(findPointerIndex2);
                        f4 = x;
                    } else {
                        C6058w5 w5Var2 = C6058w5.a;
                        StringBuilder sb2 = new StringBuilder("Index for mPtrID1=");
                        OooOOO0.OooOOOo(sb2, this.h, " is ", findPointerIndex2, " | Pointer count=");
                        sb2.append(motionEvent.getPointerCount());
                        C6058w5.d.a(new C5777d2(new IllegalArgumentException(sb2.toString())));
                        f4 = 0.0f;
                    }
                    float degrees = ((float) Math.toDegrees((double) (((float) Math.atan2((double) (this.d - this.f), (double) (this.c - this.e))) - ((float) Math.atan2((double) (f5 - f3), (double) (f4 - f2)))))) % ((float) 360);
                    if (degrees < -180.0f) {
                        degrees += 360.0f;
                    }
                    if (degrees > 180.0f) {
                        degrees -= 360.0f;
                    }
                    this.i = Math.abs(degrees);
                } else if (i2 != -1 && jSONArray3 != null && jSONArray3.length() > 0 && jSONArray3.length() < 50) {
                    try {
                        int c2 = C6083y2.c(motionEvent.getX());
                        int c3 = C6083y2.c(motionEvent.getY());
                        JSONArray jSONArray4 = jSONArray3.getJSONArray(jSONArray3.length() - 1);
                        JSONArray jSONArray5 = new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(c2), Integer.valueOf(c3)));
                        float f6 = ((float) jSONArray4.getInt(0)) - ((float) jSONArray5.getInt(0));
                        float f7 = ((float) jSONArray4.getInt(1)) - ((float) jSONArray5.getInt(1));
                        if (((int) Math.sqrt((double) ((f7 * f7) + (f6 * f6)))) > 100) {
                            jSONArray3.put(jSONArray5);
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else if (actionMasked == 3) {
                C8255OooO0o0.OooOO0o(this.f4453b, "TAG");
                motionEvent.toString();
                this.g = -1;
                this.h = -1;
            } else if (actionMasked == 5) {
                C8255OooO0o0.OooOO0o(this.f4453b, "TAG");
                motionEvent.toString();
                this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.k = MotionEvent.obtain(motionEvent);
                int findPointerIndex3 = motionEvent.findPointerIndex(this.g);
                int findPointerIndex4 = motionEvent.findPointerIndex(this.h);
                if (findPointerIndex3 >= 0) {
                    this.e = motionEvent.getX(findPointerIndex3);
                    this.f = motionEvent.getY(findPointerIndex3);
                } else {
                    C6058w5 w5Var3 = C6058w5.a;
                    StringBuilder sb3 = new StringBuilder("Index for mPtrID1=");
                    OooOOO0.OooOOOo(sb3, this.g, " is ", findPointerIndex3, " | Pointer count=");
                    sb3.append(motionEvent.getPointerCount());
                    C6058w5.d.a(new C5777d2(new IllegalArgumentException(sb3.toString())));
                }
                if (findPointerIndex4 >= 0) {
                    this.c = motionEvent.getX(findPointerIndex4);
                    this.d = motionEvent.getY(findPointerIndex4);
                } else {
                    C6058w5 w5Var4 = C6058w5.a;
                    StringBuilder sb4 = new StringBuilder("Index for mPtrID2=");
                    OooOOO0.OooOOOo(sb4, this.h, " is ", findPointerIndex4, " | Pointer count=");
                    sb4.append(motionEvent.getPointerCount());
                    C6058w5.d.a(new C5777d2(new IllegalArgumentException(sb4.toString())));
                }
                float f8 = this.e - this.c;
                float f9 = this.f - this.d;
                this.l = (int) Math.sqrt((double) ((f9 * f9) + (f8 * f8)));
            } else if (actionMasked == 6) {
                C8255OooO0o0.OooOO0o(this.f4453b, "TAG");
                motionEvent.toString();
                this.h = -1;
                if (this.i > 30.0f) {
                    MotionEvent motionEvent2 = this.k;
                    if (motionEvent2 != null) {
                        Ya ya = this.a;
                        if (!ya.getRenderingConfig().getSupportedGestures().contains(3)) {
                            C5810f5 f5Var = ya.i;
                            if (f5Var != null) {
                                String str = Ya.P0;
                                C8255OooO0o0.OooOO0o(str, "TAG");
                                ((C5825g5) f5Var).c(str, "Rotation gesture is disabled from config");
                            }
                        } else {
                            C5810f5 f5Var2 = ya.i;
                            if (f5Var2 != null) {
                                String str2 = Ya.P0;
                                StringBuilder a2 = C5871j6.a(str2, "TAG", " Rotation detected ");
                                a2.append(this.i);
                                a2.append(" \n ");
                                a2.append(motionEvent2);
                                a2.append(" \n ");
                                a2.append(motionEvent);
                                ((C5825g5) f5Var2).a(str2, oOOO0O0O.oO0oOo00.OooOO0O.Oooooo0(a2.toString()));
                            }
                            JSONArray jSONArray6 = new JSONArray();
                            jSONArray6.put(new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c(motionEvent2.getX())), Integer.valueOf(C6083y2.c(motionEvent2.getY())))));
                            jSONArray6.put(new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c(motionEvent2.getX(1))), Integer.valueOf(C6083y2.c(motionEvent2.getY(1))))));
                            jSONArray6.put(new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c(motionEvent.getX())), Integer.valueOf(C6083y2.c(motionEvent.getY())))));
                            jSONArray6.put(new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c(motionEvent.getX(1))), Integer.valueOf(C6083y2.c(motionEvent.getY(1))))));
                            ya.b("window.imraidview.onGestureDetected('3', '" + jSONArray6 + "');");
                        }
                    }
                    this.i = 0.0f;
                }
                float x2 = motionEvent.getX() - motionEvent.getX(1);
                float y = motionEvent.getY() - motionEvent.getY(1);
                if (Math.abs(((int) Math.sqrt((double) ((y * y) + (x2 * x2)))) - this.l) > 500) {
                    MotionEvent motionEvent3 = this.k;
                    if (motionEvent3 != null) {
                        Ya ya2 = this.a;
                        if (!ya2.getRenderingConfig().getSupportedGestures().contains(4)) {
                            C5810f5 f5Var3 = ya2.i;
                            if (f5Var3 != null) {
                                String str3 = Ya.P0;
                                C8255OooO0o0.OooOO0o(str3, "TAG");
                                ((C5825g5) f5Var3).c(str3, "Pinch gesture is disabled from config");
                            }
                        } else {
                            C5810f5 f5Var4 = ya2.i;
                            if (f5Var4 != null) {
                                String str4 = Ya.P0;
                                C8255OooO0o0.OooOO0o(str4, "TAG");
                                ((C5825g5) f5Var4).a(str4, oOOO0O0O.oO0oOo00.OooOO0O.Oooooo0(" onScaleDetected\n " + motionEvent3 + " \n " + motionEvent));
                            }
                            JSONArray jSONArray7 = new JSONArray();
                            float f10 = (float) 2;
                            jSONArray7.put(new JSONArray(OooOO0O.o00Ooo(Integer.valueOf(C6083y2.c((motionEvent.getX(1) + motionEvent.getX()) / f10)), Integer.valueOf(C6083y2.c((motionEvent.getY(1) + motionEvent.getY()) / f10)))));
                            ya2.b("window.imraidview.onGestureDetected('4', '" + jSONArray7 + "');");
                        }
                    }
                    this.l = Integer.MAX_VALUE;
                }
            }
        } else {
            C8255OooO0o0.OooOO0o(this.f4453b, "TAG");
            motionEvent.toString();
            this.g = -1;
            JSONArray jSONArray8 = this.j;
            if (jSONArray8 != null && jSONArray8.length() > 5) {
                Ya ya3 = this.a;
                if (!ya3.getRenderingConfig().getSupportedGestures().contains(2)) {
                    C5810f5 f5Var5 = ya3.i;
                    if (f5Var5 != null) {
                        String str5 = Ya.P0;
                        C8255OooO0o0.OooOO0o(str5, "TAG");
                        ((C5825g5) f5Var5).c(str5, "Pan gesture is disabled from config");
                    }
                } else {
                    C5810f5 f5Var6 = ya3.i;
                    if (f5Var6 != null) {
                        String str6 = Ya.P0;
                        StringBuilder a3 = C5871j6.a(str6, "TAG", "onPanDetected\n ");
                        JSONArray jSONArray9 = this.j;
                        a3.append(jSONArray9 != null ? Integer.valueOf(jSONArray9.length()) : null);
                        a3.append(" \n ");
                        a3.append(this.j);
                        ((C5825g5) f5Var6).a(str6, oOOO0O0O.oO0oOo00.OooOO0O.Oooooo0(a3.toString()));
                    }
                    ya3.b("window.imraidview.onGestureDetected('2', '" + this.j + "');");
                }
                this.j = new JSONArray();
            }
        }
    }
}
