package com.bytedance.sdk.component.vDE.Is.Is.Is;

import com.bytedance.sdk.component.vDE.Is.EM;
import com.bytedance.sdk.component.vDE.Is.vDE;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

public class Is extends EM {
    public static volatile nO Is;
    private ExecutorService EM;
    private List<vDE> Eq = new CopyOnWriteArrayList();
    private List<vDE> vDE = new CopyOnWriteArrayList();

    public Is(ExecutorService executorService) {
        this.EM = executorService;
    }

    public List<vDE> EM() {
        return this.Eq;
    }

    public List<vDE> Eq() {
        return this.vDE;
    }

    public int Is() {
        return 0;
    }

    public boolean eV() {
        return (Is == null || Is.Is() == null) ? false : true;
    }

    public ExecutorService vDE() {
        ExecutorService Is2 = Is != null ? Is.Is() : null;
        return Is2 != null ? Is2 : this.EM;
    }

    public void Is(int i) {
    }

    public static void Is(nO nOVar) {
        Is = nOVar;
    }
}
