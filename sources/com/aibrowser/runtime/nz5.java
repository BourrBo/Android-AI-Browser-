package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nz5 extends vm3 {
    public static final /* synthetic */ yz2[] f = {new xu4(nz5.class, "functions", "getFunctions()Ljava/util/List;", 0), new xu4(nz5.class, "properties", "getProperties()Ljava/util/List;", 0)};
    public final hg1 b;
    public final boolean c;
    public final ai3 d;
    public final ai3 e;

    public nz5(ci3 ci3Var, hg1 hg1Var, boolean z) {
        ci3Var.getClass();
        this.b = hg1Var;
        this.c = z;
        this.d = new ai3(ci3Var, new mz5(this, (byte) 0));
        this.e = new ai3(ci3Var, new mz5(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        yz2[] yz2VarArr = f;
        return is0.T0((List) c48.a(this.d, yz2VarArr[0]), (List) c48.a(this.e, yz2VarArr[1]));
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        List list = (List) c48.a(this.e, f[1]);
        qu5 qu5Var = new qu5();
        for (Object obj : list) {
            if (qp2.o(((su4) obj).getName(), cv3Var)) {
                qu5Var.add(obj);
            }
        }
        return qu5Var;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        List list = (List) c48.a(this.d, f[0]);
        qu5 qu5Var = new qu5();
        for (Object obj : list) {
            if (qp2.o(((ur5) obj).getName(), cv3Var)) {
                qu5Var.add(obj);
            }
        }
        return qu5Var;
    }
}
