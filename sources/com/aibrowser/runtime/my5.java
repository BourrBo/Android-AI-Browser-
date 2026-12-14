package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class my5 implements hq6 {
    public final hq6 k;
    public final long l;

    public my5(hq6 hq6Var, long j) {
        this.k = hq6Var;
        this.l = j;
    }

    @Override // com.aibrowser.runtime.hq6
    public final boolean a() {
        return this.k.a();
    }

    @Override // com.aibrowser.runtime.hq6
    public final long b(tm tmVar, tm tmVar2, tm tmVar3) {
        return this.k.b(tmVar, tmVar2, tmVar3) + this.l;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        long j2 = this.l;
        return j < j2 ? tmVar : this.k.c(j - j2, tmVar, tmVar2, tmVar3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof my5)) {
            return false;
        }
        my5 my5Var = (my5) obj;
        return my5Var.l == this.l && qp2.o(my5Var.k, this.k);
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        long j2 = this.l;
        return j < j2 ? tmVar3 : this.k.f(j - j2, tmVar, tmVar2, tmVar3);
    }

    public final int hashCode() {
        return Long.hashCode(this.l) + (this.k.hashCode() * 31);
    }
}
