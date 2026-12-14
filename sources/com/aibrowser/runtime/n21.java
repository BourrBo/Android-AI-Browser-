package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/n21;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/q21;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class n21 extends sq3 {
    public final yf6 k;
    public final bb6 l;
    public final uc3 m;
    public final boolean n;
    public final boolean o;
    public final k34 p;
    public final y96 q;
    public final rj2 r;
    public final o32 s;

    public n21(yf6 yf6Var, bb6 bb6Var, uc3 uc3Var, boolean z, boolean z2, k34 k34Var, y96 y96Var, rj2 rj2Var, o32 o32Var) {
        this.k = yf6Var;
        this.l = bb6Var;
        this.m = uc3Var;
        this.n = z;
        this.o = z2;
        this.p = k34Var;
        this.q = y96Var;
        this.r = rj2Var;
        this.s = o32Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        q21 q21Var = new q21();
        q21Var.A = this.k;
        q21Var.B = this.l;
        q21Var.C = this.m;
        q21Var.D = this.n;
        q21Var.E = this.o;
        q21Var.F = this.p;
        y96 y96Var = this.q;
        q21Var.G = y96Var;
        q21Var.H = this.r;
        q21Var.I = this.s;
        y96Var.g = new o21(q21Var, (byte) 3);
        return q21Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        q21 q21Var = (q21) kq3Var;
        boolean z = q21Var.D;
        boolean z2 = q21Var.E;
        rj2 rj2Var = q21Var.H;
        y96 y96Var = q21Var.G;
        q21Var.A = this.k;
        bb6 bb6Var = this.l;
        q21Var.B = bb6Var;
        q21Var.C = this.m;
        boolean z3 = this.n;
        q21Var.D = z3;
        q21Var.F = this.p;
        y96 y96Var2 = this.q;
        q21Var.G = y96Var2;
        rj2 rj2Var2 = this.r;
        q21Var.H = rj2Var2;
        q21Var.I = this.s;
        if (z3 != z || z3 != z || !qp2.o(rj2Var2, rj2Var) || this.o != z2 || !zb6.d(bb6Var.b)) {
            hw2.q(q21Var);
        }
        if (y96Var2 != y96Var) {
            y96Var2.g = new s6(q21Var, (byte) 19);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n21) {
            n21 n21Var = (n21) obj;
            if (this.k.equals(n21Var.k) && qp2.o(this.l, n21Var.l) && this.m == n21Var.m && this.n == n21Var.n && this.o == n21Var.o && this.p.equals(n21Var.p) && this.q == n21Var.q && qp2.o(this.r, n21Var.r) && qp2.o(this.s, n21Var.s)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.s.hashCode() + ((this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + gt2.f(gt2.f(gt2.f((this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.n), 31, this.o)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.k + ", value=" + this.l + ", state=" + this.m + ", readOnly=false, enabled=" + this.n + ", isPassword=" + this.o + ", offsetMapping=" + this.p + ", manager=" + this.q + ", imeOptions=" + this.r + ", focusRequester=" + this.s + ")";
    }
}
