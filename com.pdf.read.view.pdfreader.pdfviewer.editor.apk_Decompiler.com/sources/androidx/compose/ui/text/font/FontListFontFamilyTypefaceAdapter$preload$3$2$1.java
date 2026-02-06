package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000oOo.C1341OooO0Oo;
import oOOO0O0O.o0000oOo.C1347OooOO0O;
import oOOO0O0O.o0000oOo.C1360SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {105}, m = "invokeSuspend")
public final class FontListFontFamilyTypefaceAdapter$preload$3$2$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object> {
    final /* synthetic */ C1360SJowARcXwM $font;
    final /* synthetic */ C1347OooOO0O $resourceLoader;
    int label;
    final /* synthetic */ C1341OooO0Oo this$0;

    @C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {107}, m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Object>, Object> {
        final /* synthetic */ C1360SJowARcXwM $font;
        final /* synthetic */ C1347OooOO0O $resourceLoader;
        int label;

        {
            this.$resourceLoader = r2;
        }

        public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1((C1360SJowARcXwM) null, this.$resourceLoader, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                AnonymousClass1 r6 = new Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object>(this.$resourceLoader, (C1360SJowARcXwM) null, (C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    final /* synthetic */ C1360SJowARcXwM $font;
                    final /* synthetic */ C1347OooOO0O $resourceLoader;
                    int label;

                    {
                        this.$resourceLoader = r1;
                    }

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        return 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public FontListFontFamilyTypefaceAdapter$preload$3$2$1(C1341OooO0Oo oooO0Oo, C1360SJowARcXwM sJowARcXwM, C1347OooOO0O oooOO0O, C9872eyd3OXAZgV<? super FontListFontFamilyTypefaceAdapter$preload$3$2$1> eyd3oxazgv) {
                            super(2, eyd3oxazgv);
                            this.this$0 = oooO0Oo;
                            this.$resourceLoader = oooOO0O;
                        }

                        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                            return new FontListFontFamilyTypefaceAdapter$preload$3$2$1(this.this$0, (C1360SJowARcXwM) null, this.$resourceLoader, eyd3oxazgv);
                        }

                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                                HISPj7KHQ7 HISPj7KHQ7 = this.this$0.asyncTypefaceCache;
                                C1347OooOO0O oooOO0O = this.$resourceLoader;
                                AnonymousClass1 r3 = new AnonymousClass1((C1360SJowARcXwM) null, oooOO0O, (C9872eyd3OXAZgV<? super AnonymousClass1>) null);
                                this.label = 1;
                                obj = HISPj7KHQ7.HISPj7KHQ7(oooOO0O, true, r3, this);
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (i == 1) {
                                Wja3o2vx62.Wja3o2vx62(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            return obj;
                        }

                        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
                            return ((FontListFontFamilyTypefaceAdapter$preload$3$2$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
                        }
                    }
