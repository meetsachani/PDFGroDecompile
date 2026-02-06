package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000oOo.C1341OooO0Oo;
import oOOO0O0O.o0000oOo.C1347OooOO0O;
import oOOO0O0O.o0000oOo.C1360SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3", f = "FontListFontFamilyTypefaceAdapter.kt", l = {115}, m = "invokeSuspend")
final class FontListFontFamilyTypefaceAdapter$preload$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ List<C1360SJowARcXwM> $asyncLoads;
    final /* synthetic */ C1347OooOO0O $resourceLoader;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C1341OooO0Oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FontListFontFamilyTypefaceAdapter$preload$3(List<C1360SJowARcXwM> list, C1341OooO0Oo oooO0Oo, C1347OooOO0O oooOO0O, C9872eyd3OXAZgV<? super FontListFontFamilyTypefaceAdapter$preload$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$asyncLoads = list;
        this.this$0 = oooO0Oo;
        this.$resourceLoader = oooOO0O;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FontListFontFamilyTypefaceAdapter$preload$3 fontListFontFamilyTypefaceAdapter$preload$3 = new FontListFontFamilyTypefaceAdapter$preload$3(this.$asyncLoads, this.this$0, this.$resourceLoader, eyd3oxazgv);
        fontListFontFamilyTypefaceAdapter$preload$3.L$0 = obj;
        return fontListFontFamilyTypefaceAdapter$preload$3;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
            List<C1360SJowARcXwM> list = this.$asyncLoads;
            HashSet hashSet = new HashSet(list.size());
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1360SJowARcXwM sJowARcXwM = list.get(i2);
                C2371HISPj7KHQ7.OooOo00(sJowARcXwM);
                if (hashSet.add((Object) null)) {
                    arrayList.add(sJowARcXwM);
                }
            }
            C1341OooO0Oo oooO0Oo = this.this$0;
            C1347OooOO0O oooOO0O = this.$resourceLoader;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C2371HISPj7KHQ7.OooOo00(arrayList.get(i3));
                arrayList2.add(HISPj7KHQ7.HISPj7KHQ7(oooOo0, (C9869SJowARcXwM) null, new FontListFontFamilyTypefaceAdapter$preload$3$2$1(oooO0Oo, (C1360SJowARcXwM) null, oooOO0O, (C9872eyd3OXAZgV<? super FontListFontFamilyTypefaceAdapter$preload$3$2$1>) null), 3));
            }
            this.label = 1;
            if (HISPj7KHQ7.R7N8DF4OVS(arrayList2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FontListFontFamilyTypefaceAdapter$preload$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
