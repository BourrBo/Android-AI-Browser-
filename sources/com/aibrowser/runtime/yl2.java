package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl2 extends vm3 {
    public final um3 b;

    public yl2(um3 um3Var) {
        um3Var.getClass();
        this.b = um3Var;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set a() {
        return this.b.a();
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        pq0 pq0VarB = this.b.b(cv3Var, ez3Var);
        if (pq0VarB != null) {
            uq3 uq3Var = pq0VarB instanceof uq3 ? (uq3) pq0VarB : null;
            if (uq3Var != null) {
                return uq3Var;
            }
            if (pq0VarB instanceof vg1) {
                return (vg1) pq0VarB;
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        int i = hf1.l & hf1Var.b;
        hf1 hf1Var2 = i == 0 ? null : new hf1(i, hf1Var.a);
        if (hf1Var2 == null) {
            return lq1.k;
        }
        Collection collectionC = this.b.c(hf1Var2, k82Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionC) {
            if (obj instanceof qq0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set d() {
        return this.b.d();
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set f() {
        return this.b.f();
    }

    public final String toString() {
        return "Classes from " + this.b;
    }
}
