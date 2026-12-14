package com.aibrowser.runtime;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r16 implements um3 {
    public final um3 b;
    public final gk6 c;
    public HashMap d;
    public final o36 e;

    public r16(um3 um3Var, gk6 gk6Var) {
        um3Var.getClass();
        gk6Var.getClass();
        this.b = um3Var;
        new o36(new nz2(gk6Var, (byte) 15));
        this.c = new gk6(ac8.d(gk6Var.a));
        this.e = new o36(new nz2(this, (byte) 16));
    }

    @Override // com.aibrowser.runtime.um3
    public final Set a() {
        return this.b.a();
    }

    @Override // com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        pq0 pq0VarB = this.b.b(cv3Var, ez3Var);
        if (pq0VarB != null) {
            return (pq0) h(pq0VarB);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return (Collection) this.e.getValue();
    }

    @Override // com.aibrowser.runtime.um3
    public final Set d() {
        return this.b.d();
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return i(this.b.e(cv3Var, ez3Var));
    }

    @Override // com.aibrowser.runtime.um3
    public final Set f() {
        return this.b.f();
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return i(this.b.g(cv3Var, ez3Var));
    }

    public final f91 h(f91 f91Var) {
        gk6 gk6Var = this.c;
        if (gk6Var.a.e()) {
            return f91Var;
        }
        HashMap map = this.d;
        if (map == null) {
            map = new HashMap();
            this.d = map;
        }
        Object objG = map.get(f91Var);
        if (objG == null) {
            if (!(f91Var instanceof q16)) {
                lw.i("Unknown descriptor in scope: ", f91Var);
                return null;
            }
            objG = ((q16) f91Var).g(gk6Var);
            if (objG == null) {
                lw.x("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ", f91Var, " substitution fails");
                return null;
            }
            map.put(f91Var, objG);
        }
        return (f91) objG;
    }

    public final Collection i(Collection collection) {
        if (this.c.a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((f91) it.next()));
        }
        return linkedHashSet;
    }
}
