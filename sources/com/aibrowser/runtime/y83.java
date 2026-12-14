package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y83 extends f93 {
    public final k25 n;
    public final s83 o;
    public final zh3 p;
    public final el1 q;

    public y83(o oVar, k25 k25Var, s83 s83Var) {
        super(oVar, null);
        this.n = k25Var;
        this.o = s83Var;
        ci3 ci3Var = ((is2) oVar.l).a;
        this.p = new zh3(ci3Var, new nz2(oVar, this, (byte) 8));
        this.q = ci3Var.c(new a2(this, oVar, (byte) 10));
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return v(cv3Var, null);
    }

    @Override // com.aibrowser.runtime.c93, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        if (!hf1Var.a(hf1.l | hf1.e)) {
            return lq1.k;
        }
        Iterable iterable = (Iterable) this.d.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            f91 f91Var = (f91) obj;
            if (f91Var instanceof uq3) {
                cv3 name = ((uq3) f91Var).getName();
                name.getClass();
                if (((Boolean) k82Var.A(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.c93, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.c93
    public final Set h(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        if (!hf1Var.a(hf1.e)) {
            return sq1.k;
        }
        Set set = (Set) this.p.a();
        if (set == null) {
            this.n.getClass();
            return new LinkedHashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(cv3.e((String) it.next()));
        }
        return hashSet;
    }

    @Override // com.aibrowser.runtime.c93
    public final f91 q() {
        return this.o;
    }

    public final uq3 v(cv3 cv3Var, a25 a25Var) {
        cv3 cv3Var2 = kx5.a;
        cv3Var.getClass();
        String strB = cv3Var.b();
        strB.getClass();
        if (strB.length() <= 0 || cv3Var.l) {
            return null;
        }
        Set set = (Set) this.p.a();
        if (a25Var == null && set != null && !set.contains(cv3Var.b())) {
            return null;
        }
        return (uq3) this.q.A(new u83(cv3Var, a25Var));
    }
}
