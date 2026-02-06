package androidx.loader.app;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.io.PrintWriter;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.o00O0000.eyd3OXAZgV;

class LoaderManagerImpl$LoaderViewModel extends ViewModel {
    private static final ViewModelProvider.Factory FACTORY = new Object();
    private boolean mCreatingLoader = false;
    private C0789OooOOoo mLoaders = new C0789OooOOoo();

    public static LoaderManagerImpl$LoaderViewModel BsUTWEAMAI(ViewModelStore viewModelStore) {
        return (LoaderManagerImpl$LoaderViewModel) new ViewModelProvider(viewModelStore, FACTORY).get(LoaderManagerImpl$LoaderViewModel.class);
    }

    public final void DxDJysLV5r() {
        this.mCreatingLoader = false;
    }

    public final void OooO00o(int i) {
        C0789OooOOoo oooOOoo = this.mLoaders;
        oooOOoo.getClass();
        C0791OooOo00.DxDJysLV5r(oooOOoo, i);
    }

    public final void OooO0OO() {
        this.mCreatingLoader = true;
    }

    public final void OyIbF7L6XB(int i, eyd3OXAZgV eyd3oxazgv) {
        this.mLoaders.BsUTWEAMAI(i, eyd3oxazgv);
    }

    public final eyd3OXAZgV R7N8DF4OVS(int i) {
        C0789OooOOoo oooOOoo = this.mLoaders;
        oooOOoo.getClass();
        return (eyd3OXAZgV) C0791OooOo00.eyd3OXAZgV(oooOOoo, i);
    }

    public final void SJowARcXwM() {
        int cWbN6pumKk = this.mLoaders.cWbN6pumKk();
        for (int i = 0; i < cWbN6pumKk; i++) {
            ((eyd3OXAZgV) this.mLoaders.SJowARcXwM(i)).eyd3OXAZgV();
        }
    }

    public final void Wja3o2vx62(String str, PrintWriter printWriter, String[] strArr) {
        if (this.mLoaders.cWbN6pumKk() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i = 0; i < this.mLoaders.cWbN6pumKk(); i++) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.mLoaders.SJowARcXwM(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.mLoaders.DxDJysLV5r(i));
                printWriter.print(": ");
                printWriter.println(eyd3oxazgv.toString());
                eyd3oxazgv.Wja3o2vx62(str2, printWriter);
            }
        }
    }

    public final boolean cWbN6pumKk() {
        return this.mCreatingLoader;
    }

    public final void onCleared() {
        super.onCleared();
        int cWbN6pumKk = this.mLoaders.cWbN6pumKk();
        for (int i = 0; i < cWbN6pumKk; i++) {
            ((eyd3OXAZgV) this.mLoaders.SJowARcXwM(i)).HISPj7KHQ7();
        }
        this.mLoaders.Wja3o2vx62();
    }
}
