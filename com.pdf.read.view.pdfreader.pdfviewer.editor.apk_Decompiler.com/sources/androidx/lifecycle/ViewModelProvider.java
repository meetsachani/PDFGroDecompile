package androidx.lifecycle;

import android.app.Application;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import androidx.lifecycle.viewmodel.ViewModelProviderImpl;
import androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory;
import androidx.lifecycle.viewmodel.internal.JvmViewModelProviders;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders;
import com.ironsource.d9;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.reflect.KClass;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public class ViewModelProvider {
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final CreationExtras.Key<String> VIEW_MODEL_KEY = ViewModelProviders.ViewModelKey.INSTANCE;
    private final ViewModelProviderImpl impl;

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ ViewModelProvider create$default(Companion companion, ViewModelStoreOwner viewModelStoreOwner, Factory factory, CreationExtras creationExtras, int i, Object obj) {
            if ((i & 2) != 0) {
                factory = ViewModelProviders.INSTANCE.getDefaultFactory$lifecycle_viewmodel_release(viewModelStoreOwner);
            }
            if ((i & 4) != 0) {
                creationExtras = ViewModelProviders.INSTANCE.getDefaultCreationExtras$lifecycle_viewmodel_release(viewModelStoreOwner);
            }
            return companion.create(viewModelStoreOwner, factory, creationExtras);
        }

        public final ViewModelProvider create(ViewModelStoreOwner viewModelStoreOwner, Factory factory, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(viewModelStoreOwner, "owner");
            C8255OooO0o0.OooOOO0(factory, "factory");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), factory, creationExtras);
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        public final ViewModelProvider create(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(viewModelStore, d9.h.U);
            C8255OooO0o0.OooOOO0(factory, "factory");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return new ViewModelProvider(viewModelStore, factory, creationExtras);
        }

        public static /* synthetic */ ViewModelProvider create$default(Companion companion, ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras, int i, Object obj) {
            if ((i & 2) != 0) {
                factory = DefaultViewModelProviderFactory.INSTANCE;
            }
            if ((i & 4) != 0) {
                creationExtras = CreationExtras.Empty.INSTANCE;
            }
            return companion.create(viewModelStore, factory, creationExtras);
        }
    }

    public interface Factory {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Factory from(ViewModelInitializer<?>... viewModelInitializerArr) {
                C8255OooO0o0.OooOOO0(viewModelInitializerArr, "initializers");
                return ViewModelProviders.INSTANCE.createInitializerFactory$lifecycle_viewmodel_release((ViewModelInitializer<?>[]) (ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
            }
        }

        static Factory from(ViewModelInitializer<?>... viewModelInitializerArr) {
            return Companion.from(viewModelInitializerArr);
        }

        <T extends ViewModel> T create(Class<T> cls) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            return ViewModelProviders.INSTANCE.unsupportedCreateViewModel$lifecycle_viewmodel_release();
        }

        <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return create(cls);
        }

        <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(kClass, "modelClass");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return create(OooO0O0.OooOO0o(kClass), creationExtras);
        }
    }

    public static class NewInstanceFactory implements Factory {
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        public static final CreationExtras.Key<String> VIEW_MODEL_KEY = ViewModelProviders.ViewModelKey.INSTANCE;
        /* access modifiers changed from: private */
        public static NewInstanceFactory _instance;

        public static final class Companion {
            private Companion() {
            }

            public static /* synthetic */ void getInstance$annotations() {
            }

            public final NewInstanceFactory getInstance() {
                if (NewInstanceFactory._instance == null) {
                    NewInstanceFactory._instance = new NewInstanceFactory();
                }
                NewInstanceFactory access$get_instance$cp = NewInstanceFactory._instance;
                C8255OooO0o0.OooOO0(access$get_instance$cp);
                return access$get_instance$cp;
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public static final NewInstanceFactory getInstance() {
            return Companion.getInstance();
        }

        public <T extends ViewModel> T create(Class<T> cls) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            return JvmViewModelProviders.INSTANCE.createViewModel(cls);
        }

        public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return create(cls);
        }

        public <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(kClass, "modelClass");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            return create(OooO0O0.OooOO0o(kClass), creationExtras);
        }
    }

    public static class OnRequeryFactory {
        public void onRequery(ViewModel viewModel) {
            C8255OooO0o0.OooOOO0(viewModel, "viewModel");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory) {
        this(viewModelStore, factory, (CreationExtras) null, 4, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(viewModelStore, d9.h.U);
        C8255OooO0o0.OooOOO0(factory, "factory");
    }

    public static final ViewModelProvider create(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
        return Companion.create(viewModelStore, factory, creationExtras);
    }

    public <T extends ViewModel> T get(Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        return get(C8256OooO0oO.Wja3o2vx62(cls));
    }

    public static class AndroidViewModelFactory extends NewInstanceFactory {
        public static final CreationExtras.Key<Application> APPLICATION_KEY = new ViewModelProvider$AndroidViewModelFactory$Companion$APPLICATION_KEY$1();
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        /* access modifiers changed from: private */
        public static AndroidViewModelFactory _instance;
        private final Application application;

        public static final class Companion {
            private Companion() {
            }

            public final AndroidViewModelFactory getInstance(Application application) {
                C8255OooO0o0.OooOOO0(application, "application");
                if (AndroidViewModelFactory._instance == null) {
                    AndroidViewModelFactory._instance = new AndroidViewModelFactory(application);
                }
                AndroidViewModelFactory access$get_instance$cp = AndroidViewModelFactory._instance;
                C8255OooO0o0.OooOO0(access$get_instance$cp);
                return access$get_instance$cp;
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        private AndroidViewModelFactory(Application application2, int i) {
            this.application = application2;
        }

        public static final AndroidViewModelFactory getInstance(Application application2) {
            return Companion.getInstance(application2);
        }

        public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            C8255OooO0o0.OooOOO0(creationExtras, "extras");
            if (this.application != null) {
                return create(cls);
            }
            Application application2 = (Application) creationExtras.get(APPLICATION_KEY);
            if (application2 != null) {
                return create(cls, application2);
            }
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public AndroidViewModelFactory() {
            this((Application) null, 0);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public AndroidViewModelFactory(Application application2) {
            this(application2, 0);
            C8255OooO0o0.OooOOO0(application2, "application");
        }

        public <T extends ViewModel> T create(Class<T> cls) {
            C8255OooO0o0.OooOOO0(cls, "modelClass");
            Application application2 = this.application;
            if (application2 != null) {
                return create(cls, application2);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        private final <T extends ViewModel> T create(Class<T> cls, Application application2) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                T t = (ViewModel) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application2});
                C8255OooO0o0.OooOO0o(t, "{\n                try {\n…          }\n            }");
                return t;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }
    }

    private ViewModelProvider(ViewModelProviderImpl viewModelProviderImpl) {
        this.impl = viewModelProviderImpl;
    }

    public static final ViewModelProvider create(ViewModelStoreOwner viewModelStoreOwner, Factory factory, CreationExtras creationExtras) {
        return Companion.create(viewModelStoreOwner, factory, creationExtras);
    }

    public final <T extends ViewModel> T get(KClass<T> kClass) {
        C8255OooO0o0.OooOOO0(kClass, "modelClass");
        return ViewModelProviderImpl.getViewModel$lifecycle_viewmodel_release$default(this.impl, kClass, (String) null, 2, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModelProvider(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(viewModelStore, factory, (i & 4) != 0 ? CreationExtras.Empty.INSTANCE : creationExtras);
    }

    public final <T extends ViewModel> T get(String str, KClass<T> kClass) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(kClass, "modelClass");
        return this.impl.getViewModel$lifecycle_viewmodel_release(kClass, str);
    }

    public <T extends ViewModel> T get(String str, Class<T> cls) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        return this.impl.getViewModel$lifecycle_viewmodel_release(C8256OooO0oO.Wja3o2vx62(cls), str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
        this(new ViewModelProviderImpl(viewModelStore, factory, creationExtras));
        C8255OooO0o0.OooOOO0(viewModelStore, d9.h.U);
        C8255OooO0o0.OooOOO0(factory, "factory");
        C8255OooO0o0.OooOOO0(creationExtras, "defaultCreationExtras");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ViewModelProvider(androidx.lifecycle.ViewModelStoreOwner r4) {
        /*
            r3 = this;
            java.lang.String r0 = "owner"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            androidx.lifecycle.ViewModelStore r0 = r4.getViewModelStore()
            androidx.lifecycle.viewmodel.internal.ViewModelProviders r1 = androidx.lifecycle.viewmodel.internal.ViewModelProviders.INSTANCE
            androidx.lifecycle.ViewModelProvider$Factory r2 = r1.getDefaultFactory$lifecycle_viewmodel_release(r4)
            androidx.lifecycle.viewmodel.CreationExtras r4 = r1.getDefaultCreationExtras$lifecycle_viewmodel_release(r4)
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.ViewModelProvider.<init>(androidx.lifecycle.ViewModelStoreOwner):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner, Factory factory) {
        this(viewModelStoreOwner.getViewModelStore(), factory, ViewModelProviders.INSTANCE.getDefaultCreationExtras$lifecycle_viewmodel_release(viewModelStoreOwner));
        C8255OooO0o0.OooOOO0(viewModelStoreOwner, "owner");
        C8255OooO0o0.OooOOO0(factory, "factory");
    }
}
