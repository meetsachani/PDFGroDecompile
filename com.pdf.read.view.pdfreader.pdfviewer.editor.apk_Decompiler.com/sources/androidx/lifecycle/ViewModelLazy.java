package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class ViewModelLazy<VM extends ViewModel> implements C8218SJowARcXwM {
    private VM cached;
    private final Function0<CreationExtras> extrasProducer;
    private final Function0<ViewModelProvider.Factory> factoryProducer;
    private final Function0<ViewModelStore> storeProducer;
    private final KClass<VM> viewModelClass;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(KClass<VM> kClass, Function0<? extends ViewModelStore> function0, Function0<? extends ViewModelProvider.Factory> function02) {
        this(kClass, function0, function02, (Function0) null, 8, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(kClass, "viewModelClass");
        C8255OooO0o0.OooOOO0(function0, "storeProducer");
        C8255OooO0o0.OooOOO0(function02, "factoryProducer");
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    public ViewModelLazy(KClass<VM> kClass, Function0<? extends ViewModelStore> function0, Function0<? extends ViewModelProvider.Factory> function02, Function0<? extends CreationExtras> function03) {
        C8255OooO0o0.OooOOO0(kClass, "viewModelClass");
        C8255OooO0o0.OooOOO0(function0, "storeProducer");
        C8255OooO0o0.OooOOO0(function02, "factoryProducer");
        C8255OooO0o0.OooOOO0(function03, "extrasProducer");
        this.viewModelClass = kClass;
        this.storeProducer = function0;
        this.factoryProducer = function02;
        this.extrasProducer = function03;
    }

    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = ViewModelProvider.Companion.create(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).get(this.viewModelClass);
        this.cached = vm2;
        return vm2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModelLazy(KClass kClass, Function0 function0, Function0 function02, Function0 function03, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(kClass, function0, function02, (i & 8) != 0 ? AnonymousClass1.INSTANCE : function03);
    }
}
