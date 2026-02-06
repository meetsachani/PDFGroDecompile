package oOOO0O0O.oO0ooO0o;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0ooO0O.OooOo00;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8751Wja3o2vx62 extends C8752eyd3OXAZgV {
    public final Map HISPj7KHQ7;
    @NotNull
    private final Map<KClass<?>, Object> class2ContextualFactory;
    @NotNull
    private final Map<KClass<?>, Function1<String, C8600HISPj7KHQ7>> polyBase2DefaultDeserializerProvider;
    @NotNull
    private final Map<KClass<?>, Function1<?, KSerializer>> polyBase2DefaultSerializerProvider;
    @NotNull
    private final Map<KClass<?>, Map<String, KSerializer>> polyBase2NamedSerializers;

    public C8751Wja3o2vx62(Map map, Map map2, Map map3, Map map4, Map map5) {
        this.class2ContextualFactory = map;
        this.HISPj7KHQ7 = map2;
        this.polyBase2DefaultSerializerProvider = map3;
        this.polyBase2NamedSerializers = map4;
        this.polyBase2DefaultDeserializerProvider = map5;
    }

    public final C8600HISPj7KHQ7 DxDJysLV5r(String str, KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "baseClass");
        Map map = this.polyBase2NamedSerializers.get(kClass);
        KSerializer kSerializer = map != null ? (KSerializer) map.get(str) : null;
        if (!(kSerializer instanceof KSerializer)) {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        Function1<String, C8600HISPj7KHQ7> function1 = this.polyBase2DefaultDeserializerProvider.get(kClass);
        Function1 function12 = C8259OooOO0O.OoooO00(1, function1) ? function1 : null;
        if (function12 != null) {
            return (C8600HISPj7KHQ7) function12.invoke(str);
        }
        return null;
    }

    public final void HISPj7KHQ7(OooOo00 oooOo00) {
        for (Map.Entry next : this.class2ContextualFactory.entrySet()) {
            KClass kClass = (KClass) next.getKey();
            C2371HISPj7KHQ7.OooOo00(next.getValue());
        }
        for (Map.Entry entry : this.HISPj7KHQ7.entrySet()) {
            KClass kClass2 = (KClass) entry.getKey();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                KClass kClass3 = (KClass) entry2.getKey();
                KSerializer kSerializer = (KSerializer) entry2.getValue();
                C8255OooO0o0.OooOO0O(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C8255OooO0o0.OooOO0O(kClass3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                C8255OooO0o0.OooOO0O(kSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                oooOo00.HISPj7KHQ7(kClass2, kClass3, kSerializer);
            }
        }
        for (Map.Entry next2 : this.polyBase2DefaultSerializerProvider.entrySet()) {
            Function1 function1 = (Function1) next2.getValue();
            C8255OooO0o0.OooOO0O((KClass) next2.getKey(), "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            C8255OooO0o0.OooOO0O(function1, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            C8259OooOO0O.OooO0OO(1, function1);
            Function1 function12 = function1;
        }
        for (Map.Entry next3 : this.polyBase2DefaultDeserializerProvider.entrySet()) {
            Function1 function13 = (Function1) next3.getValue();
            C8255OooO0o0.OooOO0O((KClass) next3.getKey(), "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            C8255OooO0o0.OooOO0O(function13, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            C8259OooOO0O.OooO0OO(1, function13);
            Function1 function14 = function13;
        }
    }

    public final void Wja3o2vx62(KClass kClass, List list) {
        C8255OooO0o0.OooOOO0(kClass, "kClass");
        C8255OooO0o0.OooOOO0(list, "typeArgumentsSerializers");
        C2371HISPj7KHQ7.OooOo00(this.class2ContextualFactory.get(kClass));
    }

    public final KSerializer eyd3OXAZgV(KClass kClass, Object obj) {
        C8255OooO0o0.OooOOO0(kClass, "baseClass");
        C8255OooO0o0.OooOOO0(obj, "value");
        if (!kClass.isInstance(obj)) {
            return null;
        }
        Map map = (Map) this.HISPj7KHQ7.get(kClass);
        KSerializer kSerializer = map != null ? (KSerializer) map.get(C8256OooO0oO.Wja3o2vx62(obj.getClass())) : null;
        if (!(kSerializer instanceof KSerializer)) {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        Function1<?, KSerializer> function1 = this.polyBase2DefaultSerializerProvider.get(kClass);
        Function1 function12 = C8259OooOO0O.OoooO00(1, function1) ? function1 : null;
        if (function12 != null) {
            return (KSerializer) function12.invoke(obj);
        }
        return null;
    }
}
