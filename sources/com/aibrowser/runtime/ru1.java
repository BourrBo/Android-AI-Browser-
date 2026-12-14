package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ru1 implements um3 {
    public final String b;

    public ru1(su1 su1Var, String... strArr) {
        String str = su1Var.k;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.b = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // com.aibrowser.runtime.um3
    public Set a() {
        return sq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    public pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return new iu1(cv3.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{cv3Var}, 1))));
    }

    @Override // com.aibrowser.runtime.um3
    public Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    public Set d() {
        return sq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    public Set f() {
        return sq1.k;
    }

    @Override // com.aibrowser.runtime.um3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        iu1 iu1Var = xu1.c;
        iu1Var.getClass();
        mu1 mu1Var = new mu1(iu1Var, null, pm8.m, cv3.g("<Error function>"), 1, qw5.h);
        tu1 tu1VarC = xu1.c(vu1.o, new String[0]);
        fq3 fq3Var = fq3.n;
        uf1 uf1Var = vf1.e;
        lq1 lq1Var = lq1.k;
        mu1Var.x0(null, null, lq1Var, lq1Var, lq1Var, tu1VarC, fq3Var, uf1Var);
        return hw2.w(mu1Var);
    }

    @Override // com.aibrowser.runtime.um3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return xu1.f;
    }

    public String toString() {
        return l8.j(new StringBuilder("ErrorScope{"), this.b, '}');
    }
}
