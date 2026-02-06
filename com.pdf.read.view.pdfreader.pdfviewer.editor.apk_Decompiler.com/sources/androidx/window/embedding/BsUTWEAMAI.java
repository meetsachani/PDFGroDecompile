package androidx.window.embedding;

import androidx.window.HISPj7KHQ7;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.o00o0O00.C2795cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI {
    /* access modifiers changed from: private */
    public final C2792R7N8DF4OVS consumerAdapter;
    private final ClassLoader loader;
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 safeWindowExtensionsProvider;
    private final WindowExtensions windowExtensions;

    public BsUTWEAMAI(ClassLoader classLoader, C2792R7N8DF4OVS r7n8df4ovs, WindowExtensions windowExtensions2) {
        this.loader = classLoader;
        this.consumerAdapter = r7n8df4ovs;
        this.windowExtensions = windowExtensions2;
        this.safeWindowExtensionsProvider = new HISPj7KHQ7(classLoader);
    }

    public static final Class HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        Class<?> loadClass = bsUTWEAMAI.loader.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(ACTIVIT…MBEDDING_COMPONENT_CLASS)");
        return loadClass;
    }

    public final boolean BsUTWEAMAI() {
        return C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddingRulesValid$1(this)) && C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new SafeActivityEmbeddingComponentProvider$isMethodIsActivityEmbeddedValid$1(this)) && C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackJavaConsumerValid$1(this)) && C5505OooOOO0.o0000OOO("Class ActivityRule is not valid", SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1.INSTANCE) && C5505OooOOO0.o0000OOO("Class SplitInfo is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1.INSTANCE) && C5505OooOOO0.o0000OOO("Class SplitPairRule is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1.INSTANCE) && C5505OooOOO0.o0000OOO("Class SplitPlaceholderRule is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleValid$1.INSTANCE);
    }

    public final ActivityEmbeddingComponent DxDJysLV5r() {
        boolean z = false;
        if (this.safeWindowExtensionsProvider.DxDJysLV5r() && C5505OooOOO0.o0000OOO("WindowExtensions#getActivityEmbeddingComponent is not valid", new SafeActivityEmbeddingComponentProvider$isActivityEmbeddingComponentValid$1(this))) {
            int HISPj7KHQ7 = C2795cWbN6pumKk.HISPj7KHQ7();
            if (HISPj7KHQ7 == 1) {
                z = BsUTWEAMAI();
            } else if (2 <= HISPj7KHQ7 && HISPj7KHQ7 <= Integer.MAX_VALUE && BsUTWEAMAI() && C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackWindowConsumerValid$1(this)) && C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new SafeActivityEmbeddingComponentProvider$isMethodClearSplitInfoCallbackValid$1(this)) && C5505OooOOO0.o0000OOO("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new SafeActivityEmbeddingComponentProvider$isMethodSplitAttributesCalculatorValid$1(this)) && C5505OooOOO0.o0000OOO("SplitInfo#getSplitAttributes is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1.INSTANCE) && C5505OooOOO0.o0000OOO("Class SplitAttributes is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1.INSTANCE) && C5505OooOOO0.o0000OOO("Class SplitAttributes.SplitType is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1.INSTANCE)) {
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        try {
            return this.windowExtensions.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
