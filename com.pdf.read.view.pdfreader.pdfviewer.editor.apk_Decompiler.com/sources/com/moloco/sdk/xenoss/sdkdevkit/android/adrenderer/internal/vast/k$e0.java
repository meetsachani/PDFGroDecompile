package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.ironsource.s;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseMediaFileTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {}, m = "invokeSuspend")
public final class k$e0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6634b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ Ref$ObjectRef h;
    public final /* synthetic */ Ref$ObjectRef i;
    public final /* synthetic */ Ref$ObjectRef j;
    public final /* synthetic */ Ref$ObjectRef k;
    public final /* synthetic */ Ref$ObjectRef l;
    public final /* synthetic */ Ref$ObjectRef m;
    public final /* synthetic */ Ref$ObjectRef n;
    public final /* synthetic */ Ref$ObjectRef o;
    public final /* synthetic */ Ref$ObjectRef p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$e0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, Ref$ObjectRef ref$ObjectRef6, Ref$ObjectRef ref$ObjectRef7, Ref$ObjectRef ref$ObjectRef8, Ref$ObjectRef ref$ObjectRef9, Ref$ObjectRef ref$ObjectRef10, Ref$ObjectRef ref$ObjectRef11, Ref$ObjectRef ref$ObjectRef12) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = ref$ObjectRef4;
        this.i = ref$ObjectRef5;
        this.j = ref$ObjectRef6;
        this.k = ref$ObjectRef7;
        this.l = ref$ObjectRef8;
        this.m = ref$ObjectRef9;
        this.n = ref$ObjectRef10;
        this.o = ref$ObjectRef11;
        this.p = ref$ObjectRef12;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$e0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        XmlPullParser xmlPullParser = this.d;
        Ref$ObjectRef ref$ObjectRef = this.e;
        Ref$ObjectRef ref$ObjectRef2 = this.f;
        Ref$ObjectRef ref$ObjectRef3 = this.g;
        Ref$ObjectRef ref$ObjectRef4 = this.h;
        Ref$ObjectRef ref$ObjectRef5 = this.i;
        Ref$ObjectRef ref$ObjectRef6 = this.j;
        Ref$ObjectRef ref$ObjectRef7 = this.k;
        Ref$ObjectRef ref$ObjectRef8 = this.l;
        Ref$ObjectRef ref$ObjectRef9 = this.m;
        Ref$ObjectRef ref$ObjectRef10 = this.n;
        Ref$ObjectRef ref$ObjectRef11 = this.o;
        Ref$ObjectRef ref$ObjectRef12 = this.p;
        k$e0 k_e0 = r1;
        k$e0 k_e02 = new k$e0(xmlPullParser, eyd3oxazgv, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4, ref$ObjectRef5, ref$ObjectRef6, ref$ObjectRef7, ref$ObjectRef8, ref$ObjectRef9, ref$ObjectRef10, ref$ObjectRef11, ref$ObjectRef12);
        k_e0.c = obj;
        return k_e0;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String text;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.f6634b == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6887OooO0oo.OooOo((C8365OooOo0) this.c);
            if (C6939OooO0oO.OooO0O0(this.d)) {
                this.d.nextTag();
            }
            if (C6939OooO0oO.DxDJysLV5r(this.d)) {
                return Unit.INSTANCE;
            }
            if (C6939OooO0oO.OooO0o0(this.d)) {
                int depth = this.d.getDepth();
                while (this.d.getDepth() >= depth) {
                    int depth2 = this.d.getDepth() - depth;
                    if (depth2 != 0) {
                        if (depth2 == 1) {
                            C6939OooO0oO.OooO0o0(this.d);
                        }
                    } else if (C6939OooO0oO.OooO0o0(this.d)) {
                        XmlPullParser xmlPullParser = this.d;
                        this.e.element = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "id");
                        this.f.element = Boolean.valueOf(C8255OooO0o0.OooO0o(C6939OooO0oO.cWbN6pumKk(xmlPullParser, s.g), "progressive"));
                        this.g.element = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "type");
                        Ref$ObjectRef ref$ObjectRef = this.h;
                        String cWbN6pumKk = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "width");
                        T t = null;
                        ref$ObjectRef.element = cWbN6pumKk != null ? C8337OooOOo0.o0ooOoO(cWbN6pumKk) : null;
                        Ref$ObjectRef ref$ObjectRef2 = this.i;
                        String cWbN6pumKk2 = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "height");
                        ref$ObjectRef2.element = cWbN6pumKk2 != null ? C8337OooOOo0.o0ooOoO(cWbN6pumKk2) : null;
                        this.j.element = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "codec");
                        Ref$ObjectRef ref$ObjectRef3 = this.k;
                        String cWbN6pumKk3 = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "bitrate");
                        ref$ObjectRef3.element = cWbN6pumKk3 != null ? C8337OooOOo0.o0ooOoO(cWbN6pumKk3) : null;
                        Ref$ObjectRef ref$ObjectRef4 = this.l;
                        String cWbN6pumKk4 = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "minBitrate");
                        ref$ObjectRef4.element = cWbN6pumKk4 != null ? C8337OooOOo0.o0ooOoO(cWbN6pumKk4) : null;
                        Ref$ObjectRef ref$ObjectRef5 = this.m;
                        String cWbN6pumKk5 = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "maxBitrate");
                        ref$ObjectRef5.element = cWbN6pumKk5 != null ? C8337OooOOo0.o0ooOoO(cWbN6pumKk5) : null;
                        Ref$ObjectRef ref$ObjectRef6 = this.n;
                        String cWbN6pumKk6 = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "scalable");
                        if (cWbN6pumKk6 != null) {
                            t = Boolean.valueOf(Boolean.parseBoolean(cWbN6pumKk6));
                        }
                        ref$ObjectRef6.element = t;
                        this.o.element = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "apiFramework");
                    } else if (C6939OooO0oO.OooO0oO(this.d) && (text = this.d.getText()) != null && !OooOO0.o0000Ooo(text)) {
                        String text2 = this.d.getText();
                        C8255OooO0o0.OooOO0o(text2, "text");
                        this.p.element = OooOO0.o0000ooO(text2).toString();
                    } else if (C6939OooO0oO.SJowARcXwM(this.d)) {
                        return Unit.INSTANCE;
                    }
                    this.d.next();
                }
                return Unit.INSTANCE;
            }
            throw new XmlPullParserException("iterateCurrentTagEvents call is allowed only for START_TAG event");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
