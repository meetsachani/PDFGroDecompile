package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseStaticResourceTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {}, m = "invokeSuspend")
public final class k$k0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6646b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$k0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$k0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$k0 k_k0 = new k$k0(this.d, eyd3oxazgv, this.e, this.f);
        k_k0.c = obj;
        return k_k0;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String text;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.f6646b == 0) {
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
                        Ref$ObjectRef ref$ObjectRef = this.e;
                        String cWbN6pumKk = C6939OooO0oO.cWbN6pumKk(xmlPullParser, "creativeType");
                        T t = null;
                        if (cWbN6pumKk != null) {
                            if (C8337OooOOo0.o0ooOOo(cWbN6pumKk, "image/", true)) {
                                t = i.Image;
                            } else if (OooOO0.o0Oo0oo(cWbN6pumKk, "javascript", true)) {
                                t = i.JS;
                            }
                        }
                        ref$ObjectRef.element = t;
                    } else if (C6939OooO0oO.OooO0oO(this.d) && (text = this.d.getText()) != null && !OooOO0.o0000Ooo(text)) {
                        String text2 = this.d.getText();
                        C8255OooO0o0.OooOO0o(text2, "text");
                        this.f.element = OooOO0.o0000ooO(text2).toString();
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
