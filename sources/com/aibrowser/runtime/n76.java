package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/n76;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/r76;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class n76 extends sq3 {
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final rb6 n;
    public final bg6 o;
    public final ra6 p;
    public final ed0 q;
    public final boolean r;
    public final le5 s;
    public final c74 t;
    public final ve6 u;
    public final fo4 v;

    public n76(boolean z, boolean z2, boolean z3, rb6 rb6Var, bg6 bg6Var, ra6 ra6Var, ed0 ed0Var, boolean z4, le5 le5Var, c74 c74Var, ve6 ve6Var, fo4 fo4Var) {
        this.k = z;
        this.l = z2;
        this.m = z3;
        this.n = rb6Var;
        this.o = bg6Var;
        this.p = ra6Var;
        this.q = ed0Var;
        this.r = z4;
        this.s = le5Var;
        this.t = c74Var;
        this.u = ve6Var;
        this.v = fo4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new r76(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        bt2 bt2Var;
        r76 r76Var = (r76) kq3Var;
        boolean zH1 = r76Var.h1();
        boolean z = r76Var.A;
        bg6 bg6Var = r76Var.D;
        rb6 rb6Var = r76Var.C;
        ra6 ra6Var = r76Var.E;
        le5 le5Var = r76Var.H;
        boolean z2 = this.k;
        r76Var.A = z2;
        ra6 ra6Var2 = this.p;
        ra6Var2.i = z2;
        boolean z3 = this.l;
        r76Var.B = z3;
        rb6 rb6Var2 = this.n;
        r76Var.C = rb6Var2;
        bg6 bg6Var2 = this.o;
        r76Var.D = bg6Var2;
        r76Var.E = ra6Var2;
        r76Var.F = this.q;
        r76Var.G = this.r;
        le5 le5Var2 = this.s;
        r76Var.H = le5Var2;
        r76Var.I = this.t;
        ve6 ve6Var = this.u;
        r76Var.J = ve6Var;
        r76Var.K = this.v;
        g96 g96Var = r76Var.R;
        boolean z4 = z2 || z3 || this.m;
        bg6 bg6Var3 = g96Var.A;
        ra6 ra6Var3 = g96Var.B;
        rb6 rb6Var3 = g96Var.C;
        boolean z5 = g96Var.D;
        g96Var.A = bg6Var2;
        g96Var.B = ra6Var2;
        g96Var.C = rb6Var2;
        g96Var.D = z4;
        if (!qp2.o(bg6Var2, bg6Var3) || ra6Var2 != ra6Var3 || !qp2.o(rb6Var2, rb6Var3) || z4 != z5) {
            g96Var.h1();
        }
        c76 c76Var = r76Var.S;
        c76Var.A.a = null;
        c76Var.A = ve6Var;
        ve6Var.a = c76Var;
        ve6Var.b = c76Var.x ? se6.m : se6.l;
        if (!r76Var.h1()) {
            vx5 vx5Var = r76Var.M;
            if (vx5Var != null) {
                vx5Var.a(null);
            }
            r76Var.M = null;
            d41 d41Var = r76Var.L;
            if (d41Var != null && (bt2Var = (bt2) d41Var.b.getAndSet(null)) != null) {
                bt2Var.a(null);
            }
        } else if (!z || !qp2.o(bg6Var, bg6Var2) || !zH1) {
            r76Var.i1();
        }
        if (qp2.o(bg6Var, bg6Var2) && qp2.o(rb6Var, rb6Var2) && qp2.o(ra6Var, ra6Var2) && qp2.o(le5Var, le5Var2)) {
            return;
        }
        ip2.y(r76Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n76) {
            n76 n76Var = (n76) obj;
            if (this.k == n76Var.k && this.l == n76Var.l && this.m == n76Var.m && qp2.o(this.n, n76Var.n) && qp2.o(this.o, n76Var.o) && this.p == n76Var.p && qp2.o(this.q, n76Var.q) && this.r == n76Var.r && qp2.o(this.s, n76Var.s) && this.t == n76Var.t && qp2.o(this.u, n76Var.u) && qp2.o(this.v, n76Var.v)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.u.hashCode() + ((this.t.hashCode() + ((this.s.hashCode() + gt2.f((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + gt2.f(gt2.f(Boolean.hashCode(this.k) * 31, 31, this.l), 31, this.m)) * 31)) * 31)) * 31)) * 31, 31, this.r)) * 31)) * 31)) * 31;
        fo4 fo4Var = this.v;
        return iHashCode + (fo4Var == null ? 0 : fo4Var.hashCode());
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.k + ", isDragHovered=" + this.l + ", isTouchDragInProgress=" + this.m + ", textLayoutState=" + this.n + ", textFieldState=" + this.o + ", textFieldSelectionState=" + this.p + ", cursorBrush=" + this.q + ", writeable=" + this.r + ", scrollState=" + this.s + ", orientation=" + this.t + ", toolbarRequester=" + this.u + ", platformSelectionBehaviors=" + this.v + ")";
    }
}
