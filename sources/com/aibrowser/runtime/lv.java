package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lv {
    public final nj5 a;
    public final boolean b;
    public final hv c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final nr g;
    public final jr h;

    public lv(nj5 nj5Var, boolean z, hv hvVar, boolean z2, boolean z3, boolean z4, nr nrVar, jr jrVar) {
        nj5Var.getClass();
        hvVar.getClass();
        jrVar.getClass();
        this.a = nj5Var;
        this.b = z;
        this.c = hvVar;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = nrVar;
        this.h = jrVar;
    }

    public final boolean a() {
        return (!b() || this.d || this.e || this.f || this.h != jr.k) ? false : true;
    }

    public final boolean b() {
        if (!this.b) {
            return false;
        }
        av avVar = av.a;
        hv hvVar = this.c;
        return (qp2.o(hvVar, avVar) || qp2.o(hvVar, fv.a)) && this.h == jr.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv)) {
            return false;
        }
        lv lvVar = (lv) obj;
        return qp2.o(this.a, lvVar.a) && this.b == lvVar.b && qp2.o(this.c, lvVar.c) && this.d == lvVar.d && this.e == lvVar.e && this.f == lvVar.f && this.g == lvVar.g && this.h == lvVar.h;
    }

    public final int hashCode() {
        int iF = gt2.f(gt2.f(gt2.f((this.c.hashCode() + gt2.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f);
        nr nrVar = this.g;
        return this.h.hashCode() + ((iF + (nrVar == null ? 0 : nrVar.hashCode())) * 31);
    }

    public final String toString() {
        return "AppShellUiState(settings=" + this.a + ", isReady=" + this.b + ", lockPhase=" + this.c + ", coordinatorShield=" + this.d + ", transitionShield=" + this.e + ", actionShield=" + this.f + ", actionResult=" + this.g + ", resetState=" + this.h + ")";
    }
}
