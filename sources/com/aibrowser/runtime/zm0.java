package com.aibrowser.runtime;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zm0 implements um3 {
    public final String b;
    public final um3[] c;

    public zm0(String str, um3[] um3VarArr) {
        this.b = str;
        this.c = um3VarArr;
    }

    @Override // com.aibrowser.runtime.um3
    public final Set a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (um3 um3Var : this.c) {
            ns0.s0(linkedHashSet, um3Var.a());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        pq0 pq0Var = null;
        for (um3 um3Var : this.c) {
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
        um3[] um3VarArr = this.c;
        int length = um3VarArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return um3VarArr[0].c(hf1Var, k82Var);
        }
        Collection collectionA = null;
        for (um3 um3Var : um3VarArr) {
            collectionA = ss7.a(collectionA, um3Var.c(hf1Var, k82Var));
        }
        return collectionA == null ? sq1.k : collectionA;
    }

    @Override // com.aibrowser.runtime.um3
    public final Set d() {
        um3[] um3VarArr = this.c;
        um3VarArr.getClass();
        return pq8.a(um3VarArr.length == 0 ? lq1.k : new kx(um3VarArr, (byte) 0));
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        um3[] um3VarArr = this.c;
        int length = um3VarArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return um3VarArr[0].e(cv3Var, ez3Var);
        }
        Collection collectionA = null;
        for (um3 um3Var : um3VarArr) {
            collectionA = ss7.a(collectionA, um3Var.e(cv3Var, ez3Var));
        }
        return collectionA == null ? sq1.k : collectionA;
    }

    @Override // com.aibrowser.runtime.um3
    public final Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (um3 um3Var : this.c) {
            ns0.s0(linkedHashSet, um3Var.f());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        um3[] um3VarArr = this.c;
        int length = um3VarArr.length;
        if (length == 0) {
            return lq1.k;
        }
        if (length == 1) {
            return um3VarArr[0].g(cv3Var, ez3Var);
        }
        Collection collectionA = null;
        for (um3 um3Var : um3VarArr) {
            collectionA = ss7.a(collectionA, um3Var.g(cv3Var, ez3Var));
        }
        return collectionA == null ? sq1.k : collectionA;
    }

    public final String toString() {
        return this.b;
    }
}
