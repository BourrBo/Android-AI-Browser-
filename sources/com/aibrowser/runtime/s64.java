package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s64 {
    public na4 a;

    public static boolean a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!ei0.class.isInstance((th0) it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract String b();

    public abstract void c(p64 p64Var, List list);

    public void d(na4 na4Var) {
        this.a = na4Var;
    }
}
