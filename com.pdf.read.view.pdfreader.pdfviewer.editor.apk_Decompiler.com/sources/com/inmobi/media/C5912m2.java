package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.m2  reason: case insensitive filesystem */
public final class C5912m2 extends Handler {
    public C5810f5 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5912m2(Looper looper) {
        super(looper);
        C8255OooO0o0.OooOOO0(looper, "looper");
    }

    public final void a(C5852i2 i2Var) {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            String f = C6027u2.f();
            ((C5825g5) f5Var).a(f, OooOOO0.OooO0OO(C5871j6.a(f, "access$getTAG$p(...)", "Retry attemps exhausted for click ("), i2Var.f4511b, ')'));
        }
        b(i2Var);
        C6027u2.a.a(i2Var, "RETRY_EXHAUSTED");
        C5867j2 b2 = Db.b();
        b2.getClass();
        C8255OooO0o0.OooOOO0(i2Var, "click");
        b2.a("id = ?", new String[]{String.valueOf(i2Var.a)});
        C6027u2.e.remove(i2Var);
    }

    public final void b(C5852i2 i2Var) {
        int o0000oo = OooOO0.o0000oo(i2Var, C6027u2.e);
        if (-1 != o0000oo) {
            int i = 0;
            C5852i2 i2Var2 = (C5852i2) C6027u2.e.get(o0000oo == C6027u2.e.size() + -1 ? 0 : o0000oo + 1);
            Message obtain = Message.obtain();
            obtain.what = i2Var2.e ? 3 : 2;
            obtain.obj = i2Var2;
            AdConfig.ImaiConfig c = C6027u2.g;
            if (c != null) {
                i = c.getPingInterval();
            }
            long j = (long) (i * 1000);
            if (System.currentTimeMillis() - i2Var2.g < j) {
                sendMessageDelayed(obtain, j);
            } else {
                sendMessage(obtain);
            }
        }
    }

    public final void handleMessage(Message message) {
        Message message2 = message;
        C8255OooO0o0.OooOOO0(message2, "msg");
        if (C6027u2.h.get()) {
            try {
                int i = message2.what;
                int i2 = 3;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                C5810f5 f5Var = this.a;
                                if (f5Var != null) {
                                    String f = C6027u2.f();
                                    C8255OooO0o0.OooOO0o(f, "access$getTAG$p(...)");
                                    ((C5825g5) f5Var).b(f, "Unhandled message ( " + message2.what + " ) in pingHandler");
                                    return;
                                }
                                return;
                            }
                            Object obj = message2.obj;
                            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                            C5852i2 i2Var = (C5852i2) obj;
                            C5810f5 f5Var2 = this.a;
                            if (f5Var2 != null) {
                                String f2 = C6027u2.f();
                                C8255OooO0o0.OooOO0o(f2, "access$getTAG$p(...)");
                                ((C5825g5) f5Var2).a(f2, "Processing click (" + i2Var.f4511b + ") completed");
                            }
                            C6027u2.b(C6027u2.a, i2Var);
                            C5867j2 b2 = Db.b();
                            b2.getClass();
                            b2.a("id = ?", new String[]{String.valueOf(i2Var.a)});
                            C6027u2.e.remove(i2Var);
                            if (C6027u2.e.isEmpty()) {
                                C5867j2 b3 = Db.b();
                                b3.getClass();
                                if (R1.a((R1) b3) == 0) {
                                    C5810f5 f5Var3 = this.a;
                                    if (f5Var3 != null) {
                                        String f3 = C6027u2.f();
                                        C8255OooO0o0.OooOO0o(f3, "access$getTAG$p(...)");
                                        ((C5825g5) f5Var3).a(f3, "Done processing all clicks!");
                                    }
                                    C6027u2.f.set(false);
                                    return;
                                }
                                Message obtain = Message.obtain();
                                obtain.what = 1;
                                sendMessage(obtain);
                                return;
                            }
                            C5852i2 i2Var2 = (C5852i2) C6027u2.e.get(0);
                            Message obtain2 = Message.obtain();
                            if (i2Var2 == null || !i2Var2.e) {
                                i2 = 2;
                            }
                            obtain2.what = i2;
                            obtain2.obj = i2Var2;
                            sendMessage(obtain2);
                        } else if (C5964p9.a(false) != null) {
                            C6027u2.f.set(false);
                            C6027u2.a(C6027u2.a);
                        } else {
                            Object obj2 = message2.obj;
                            AdConfig.ImaiConfig c = C6027u2.g;
                            if (obj2 instanceof C5852i2) {
                                if (c != null) {
                                    if (((C5852i2) obj2).f != 0) {
                                        C5852i2 i2Var3 = (C5852i2) obj2;
                                        long pingCacheExpiry = c.getPingCacheExpiry();
                                        i2Var3.getClass();
                                        if (System.currentTimeMillis() - i2Var3.h <= pingCacheExpiry * ((long) 1000)) {
                                            int maxRetries = (c.getMaxRetries() - ((C5852i2) obj2).f) + 1;
                                            if (maxRetries == 0) {
                                                C5810f5 f5Var4 = this.a;
                                                if (f5Var4 != null) {
                                                    String f4 = C6027u2.f();
                                                    C8255OooO0o0.OooOO0o(f4, "access$getTAG$p(...)");
                                                    ((C5825g5) f5Var4).a(f4, "Pinging click (" + ((C5852i2) obj2).f4511b + ") in WebView");
                                                }
                                            } else {
                                                C5810f5 f5Var5 = this.a;
                                                if (f5Var5 != null) {
                                                    String f5 = C6027u2.f();
                                                    C8255OooO0o0.OooOO0o(f5, "access$getTAG$p(...)");
                                                    ((C5825g5) f5Var5).b(f5, "Retry attempt #" + maxRetries + " for click (" + ((C5852i2) obj2).f4511b + ") using WebView");
                                                }
                                            }
                                            new C5942o2(new C5897l2(this), this.a).a((C5852i2) obj2);
                                            return;
                                        }
                                    }
                                    a((C5852i2) obj2);
                                    return;
                                }
                            }
                            C5810f5 f5Var6 = this.a;
                            if (f5Var6 != null) {
                                String f6 = C6027u2.f();
                                C8255OooO0o0.OooOO0o(f6, "access$getTAG$p(...)");
                                ((C5825g5) f5Var6).b(f6, "Unhandled message due to ImaiConfig Null");
                            }
                        }
                    } else if (C5964p9.a(false) != null) {
                        C6027u2.f.set(false);
                        C6027u2.a(C6027u2.a);
                    } else {
                        Object obj3 = message2.obj;
                        AdConfig.ImaiConfig c2 = C6027u2.g;
                        if (obj3 instanceof C5852i2) {
                            if (c2 != null) {
                                if (((C5852i2) obj3).f != 0) {
                                    C5852i2 i2Var4 = (C5852i2) obj3;
                                    long pingCacheExpiry2 = c2.getPingCacheExpiry();
                                    i2Var4.getClass();
                                    if (System.currentTimeMillis() - i2Var4.h <= pingCacheExpiry2 * ((long) 1000)) {
                                        int maxRetries2 = (c2.getMaxRetries() - ((C5852i2) obj3).f) + 1;
                                        if (maxRetries2 == 0) {
                                            C5810f5 f5Var7 = this.a;
                                            if (f5Var7 != null) {
                                                String f7 = C6027u2.f();
                                                C8255OooO0o0.OooOO0o(f7, "access$getTAG$p(...)");
                                                ((C5825g5) f5Var7).a(f7, "Pinging click (" + ((C5852i2) obj3).f4511b + ") over HTTP");
                                            }
                                        } else {
                                            C5810f5 f5Var8 = this.a;
                                            if (f5Var8 != null) {
                                                String f8 = C6027u2.f();
                                                C8255OooO0o0.OooOO0o(f8, "access$getTAG$p(...)");
                                                ((C5825g5) f5Var8).a(f8, "Retry attempt #" + maxRetries2 + " for click (" + ((C5852i2) obj3).f4511b + ") over HTTP");
                                            }
                                        }
                                        new C5957p2(new C5882k2(this), this.a).a((C5852i2) obj3);
                                        return;
                                    }
                                }
                                a((C5852i2) obj3);
                                return;
                            }
                        }
                        C5810f5 f5Var9 = this.a;
                        if (f5Var9 != null) {
                            String f9 = C6027u2.f();
                            C8255OooO0o0.OooOO0o(f9, "access$getTAG$p(...)");
                            ((C5825g5) f5Var9).b(f9, "Unhandled message due to ImaiConfig Null");
                        }
                    }
                } else if (C6027u2.a.g()) {
                    AdConfig.ImaiConfig c3 = C6027u2.g;
                    C5867j2 b4 = Db.b();
                    if (c3 == null) {
                        C5810f5 f5Var10 = this.a;
                        if (f5Var10 != null) {
                            String f10 = C6027u2.f();
                            C8255OooO0o0.OooOO0o(f10, "access$getTAG$p(...)");
                            ((C5825g5) f5Var10).b(f10, "Unhandled message due to ImaiConfig Null");
                            return;
                        }
                        return;
                    }
                    C6027u2.e = b4.a(c3.getMaxEventBatch(), c3.getPingInterval());
                    if (!C6027u2.e.isEmpty()) {
                        C5810f5 f5Var11 = this.a;
                        if (f5Var11 != null) {
                            String f11 = C6027u2.f();
                            C8255OooO0o0.OooOO0o(f11, "access$getTAG$p(...)");
                            ((C5825g5) f5Var11).a(f11, "Processing following click batch");
                        }
                        for (C5852i2 i2Var5 : C6027u2.e) {
                            C8255OooO0o0.OooOO0o(C6027u2.f(), "access$getTAG$p(...)");
                            String str = i2Var5.f4511b;
                        }
                        C5852i2 i2Var6 = (C5852i2) C6027u2.e.get(0);
                        Message obtain3 = Message.obtain();
                        if (!i2Var6.e) {
                            i2 = 2;
                        }
                        obtain3.what = i2;
                        obtain3.obj = i2Var6;
                        long currentTimeMillis = System.currentTimeMillis() - i2Var6.g;
                        if (currentTimeMillis < ((long) (c3.getPingInterval() * 1000))) {
                            sendMessageDelayed(obtain3, ((long) (c3.getPingInterval() * 1000)) - currentTimeMillis);
                        } else {
                            sendMessage(obtain3);
                        }
                    } else if (R1.a((R1) b4) == 0) {
                        C6027u2.f.set(false);
                    } else {
                        Message obtain4 = Message.obtain();
                        obtain4.what = 1;
                        sendMessageDelayed(obtain4, (long) (c3.getPingInterval() * 1000));
                    }
                }
            } catch (Exception e) {
                C5810f5 f5Var12 = this.a;
                if (f5Var12 != null) {
                    String f12 = C6027u2.f();
                    ((C5825g5) f5Var12).b(f12, Ed.a(e, C5871j6.a(f12, "access$getTAG$p(...)", "SDK encountered unexpected error in processing ping; ")));
                }
            }
        }
    }
}
