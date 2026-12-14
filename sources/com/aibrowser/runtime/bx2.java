package com.aibrowser.runtime;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bx2 implements um3 {
    public static final /* synthetic */ yz2[] f = {new xu4(bx2.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)};
    public final o b;
    public final s83 c;
    public final y83 d;
    public final ai3 e;

    public bx2(o oVar, k25 k25Var, s83 s83Var) {
        this.b = oVar;
        this.c = s83Var;
        this.d = new y83(oVar, k25Var, s83Var);
        this.e = new ai3(((is2) oVar.l).a, new d2(this, (byte) 29));
    }

    @Override // com.aibrowser.runtime.um3
    public final Set a() {
        um3[] um3VarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (um3 um3Var : um3VarArrH) {
            ns0.s0(linkedHashSet, um3Var.a());
        }
        linkedHashSet.addAll(this.d.a());
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        i(cv3Var, ez3Var);
        y83 y83Var = this.d;
        y83Var.getClass();
        pq0 pq0Var = null;
        uq3 uq3VarV = y83Var.v(cv3Var, null);
        if (uq3VarV != null) {
            return uq3VarV;
        }
        for (um3 um3Var : h()) {
            pq0 pq0VarB = um3Var.b(cv3Var, ez3Var);
            if (pq0VarB != null) {
                if (!(pq0VarB instanceof qq0) || !((km3) pq0VarB).C()) {
                    return pq0VarB;
                }
                if (pq0Var == null) {
                    pq0Var = pq0VarB;
                }
            }
        }
        return pq0Var;
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        um3[] um3VarArrH = h();
        Collection collectionC = this.d.c(hf1Var, k82Var);
        for (um3 um3Var : um3VarArrH) {
            collectionC = ss7.a(collectionC, um3Var.c(hf1Var, k82Var));
        }
        return collectionC == null ? sq1.k : collectionC;
    }

    @Override // com.aibrowser.runtime.um3
    public final Set d() {
        um3[] um3VarArrH = h();
        um3VarArrH.getClass();
        HashSet hashSetA = pq8.a(um3VarArrH.length == 0 ? lq1.k : new kx(um3VarArrH, (byte) 0));
        if (hashSetA == null) {
            return null;
        }
        hashSetA.addAll(this.d.d());
        return hashSetA;
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        i(cv3Var, ez3Var);
        um3[] um3VarArrH = h();
        this.d.getClass();
        Collection collectionA = lq1.k;
        for (um3 um3Var : um3VarArrH) {
            collectionA = ss7.a(collectionA, um3Var.e(cv3Var, ez3Var));
        }
        return collectionA == null ? sq1.k : collectionA;
    }

    @Override // com.aibrowser.runtime.um3
    public final Set f() {
        um3[] um3VarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (um3 um3Var : um3VarArrH) {
            ns0.s0(linkedHashSet, um3Var.f());
        }
        linkedHashSet.addAll(this.d.f());
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        i(cv3Var, ez3Var);
        um3[] um3VarArrH = h();
        Collection collectionG = this.d.g(cv3Var, ez3Var);
        for (um3 um3Var : um3VarArrH) {
            collectionG = ss7.a(collectionG, um3Var.g(cv3Var, ez3Var));
        }
        return collectionG == null ? sq1.k : collectionG;
    }

    public final um3[] h() {
        return (um3[]) c48.a(this.e, f[0]);
    }

    public final void i(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        String str = this.c.o.a.a;
        cv3Var.b().getClass();
        str.getClass();
    }

    public final String toString() {
        return "scope for " + this.c;
    }
}
