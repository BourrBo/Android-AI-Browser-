package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/eh4;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/fh4;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class eh4 extends sq3 {
    public final dh4 k;
    public final bb l;
    public final s01 m;
    public final float n;
    public final g50 o;

    public eh4(dh4 dh4Var, bb bbVar, s01 s01Var, float f, g50 g50Var) {
        this.k = dh4Var;
        this.l = bbVar;
        this.m = s01Var;
        this.n = f;
        this.o = g50Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        fh4 fh4Var = new fh4();
        fh4Var.y = this.k;
        fh4Var.z = true;
        fh4Var.A = this.l;
        fh4Var.B = this.m;
        fh4Var.C = this.n;
        fh4Var.D = this.o;
        return fh4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        fh4 fh4Var = (fh4) kq3Var;
        boolean z = fh4Var.z;
        dh4 dh4Var = this.k;
        boolean z2 = (z && kt5.a(fh4Var.y.h(), dh4Var.h())) ? false : true;
        fh4Var.y = dh4Var;
        fh4Var.z = true;
        fh4Var.A = this.l;
        fh4Var.B = this.m;
        fh4Var.C = this.n;
        fh4Var.D = this.o;
        if (z2) {
            ip2.y(fh4Var);
        }
        t60.D(fh4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh4)) {
            return false;
        }
        eh4 eh4Var = (eh4) obj;
        return qp2.o(this.k, eh4Var.k) && qp2.o(this.l, eh4Var.l) && qp2.o(this.m, eh4Var.m) && Float.compare(this.n, eh4Var.n) == 0 && qp2.o(this.o, eh4Var.o);
    }

    public final int hashCode() {
        int iB = l8.b(this.n, (this.m.hashCode() + ((this.l.hashCode() + gt2.f(this.k.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        g50 g50Var = this.o;
        return iB + (g50Var == null ? 0 : g50Var.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.k + ", sizeToIntrinsics=true, alignment=" + this.l + ", contentScale=" + this.m + ", alpha=" + this.n + ", colorFilter=" + this.o + ")";
    }
}
