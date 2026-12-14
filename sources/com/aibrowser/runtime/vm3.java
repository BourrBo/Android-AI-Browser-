package com.aibrowser.runtime;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vm3 implements um3 {
    @Override // com.aibrowser.runtime.um3
    public Set a() {
        Collection collectionC = c(hf1.p, lf1.t);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof ur5) {
                cv3 name = ((ur5) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return null;
    }

    @Override // com.aibrowser.runtime.um3
    public Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    public Set d() {
        return null;
    }

    @Override // com.aibrowser.runtime.um3
    public Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    public Set f() {
        Collection collectionC = c(hf1.q, lf1.t);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof ur5) {
                cv3 name = ((ur5) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return lq1.k;
    }
}
