package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t83 implements le4 {
    public final o a;
    public final xh3 b;

    public t83(is2 is2Var) {
        this.a = new o(is2Var, pm8.x, new kl2(null));
        this.b = new xh3(is2Var.a, new ConcurrentHashMap(3, 1.0f, 2), new dj6((byte) 14), (byte) 0);
    }

    @Override // com.aibrowser.runtime.le4
    public final boolean a(c62 c62Var) {
        c62Var.getClass();
        return false;
    }

    @Override // com.aibrowser.runtime.le4
    public final void b(c62 c62Var, ArrayList arrayList) {
        c62Var.getClass();
        arrayList.add(c(c62Var));
    }

    public final s83 c(c62 c62Var) throws Throwable {
        c62Var.getClass();
        Object objA = this.b.A(new yh3(c62Var, new h2((byte) 19, this, new k25(c62Var), false)));
        if (objA != null) {
            return (s83) objA;
        }
        xh3.d(3);
        throw null;
    }

    @Override // com.aibrowser.runtime.le4
    public final Collection s(c62 c62Var, k82 k82Var) {
        c62Var.getClass();
        List list = (List) c(c62Var).u.a();
        return list == null ? lq1.k : list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((is2) this.a.l).h;
    }
}
