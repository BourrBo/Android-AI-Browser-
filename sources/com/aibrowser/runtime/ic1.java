package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ic1 extends kq3 {
    public final int y = rz3.e(this);
    public kq3 z;

    @Override // com.aibrowser.runtime.kq3
    public final void U0() {
        super.U0();
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.d1(this.r);
            if (!kq3Var.x) {
                kq3Var.U0();
            }
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void V0() {
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.V0();
        }
        super.V0();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Z0() {
        super.Z0();
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.Z0();
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void a1() {
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.a1();
        }
        super.a1();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void b1() {
        super.b1();
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.b1();
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void c1(kq3 kq3Var) {
        this.k = kq3Var;
        for (kq3 kq3Var2 = this.z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
            kq3Var2.c1(kq3Var);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void d1(qz3 qz3Var) {
        this.r = qz3Var;
        for (kq3 kq3Var = this.z; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.d1(qz3Var);
        }
    }

    public final hc1 e1(hc1 hc1Var) {
        kq3 kq3Var = ((kq3) hc1Var).k;
        if (kq3Var != hc1Var) {
            kq3 kq3Var2 = hc1Var instanceof kq3 ? (kq3) hc1Var : null;
            kq3 kq3Var3 = kq3Var2 != null ? kq3Var2.o : null;
            if (kq3Var != this.k || !qp2.o(kq3Var3, this)) {
                lw.r("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (kq3Var.x) {
                rl2.b("Cannot delegate to an already attached node");
            }
            kq3Var.c1(this.k);
            int i = this.m;
            int iF = rz3.f(kq3Var);
            kq3Var.m = iF;
            int i2 = this.m;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof z53)) {
                rl2.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + kq3Var);
            }
            kq3Var.p = this.z;
            this.z = kq3Var;
            kq3Var.o = this;
            g1(iF | this.m, false);
            if (this.x) {
                if (i3 == 0 || (i & 2) != 0) {
                    d1(this.r);
                } else {
                    jz3 jz3Var = t60.Q(this).P;
                    this.k.d1(null);
                    jz3Var.g();
                }
                kq3Var.U0();
                kq3Var.a1();
                if (!kq3Var.x) {
                    rl2.b("autoInvalidateInsertedNode called on unattached node");
                }
                rz3.a(kq3Var, -1, 1);
            }
        }
        return hc1Var;
    }

    public final void f1(hc1 hc1Var) {
        kq3 kq3Var = null;
        for (kq3 kq3Var2 = this.z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
            if (kq3Var2 == hc1Var) {
                boolean z = kq3Var2.x;
                if (z) {
                    pt3 pt3Var = rz3.a;
                    if (!z) {
                        rl2.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    rz3.a(kq3Var2, -1, 2);
                    kq3Var2.b1();
                    kq3Var2.V0();
                }
                kq3Var2.c1(kq3Var2);
                kq3Var2.n = 0;
                kq3 kq3Var3 = kq3Var2.p;
                if (kq3Var == null) {
                    this.z = kq3Var3;
                } else {
                    kq3Var.p = kq3Var3;
                }
                kq3Var2.p = null;
                kq3Var2.o = null;
                int i = this.m;
                int iF = rz3.f(this);
                g1(iF, true);
                if (this.x && (i & 2) != 0 && (iF & 2) == 0) {
                    jz3 jz3Var = t60.Q(this).P;
                    this.k.d1(null);
                    jz3Var.g();
                    return;
                }
                return;
            }
            kq3Var = kq3Var2;
        }
        lw.i("Could not find delegate: ", hc1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void g1(int i, boolean z) {
        kq3 kq3Var;
        int i2 = this.m;
        this.m = i;
        if (i2 != i) {
            kq3 kq3Var2 = this.k;
            if (kq3Var2 == this) {
                this.n = i;
            }
            boolean z2 = this.x;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.m;
                    r2.m = i;
                    if (r2 == kq3Var2) {
                        break;
                    } else {
                        r2 = r2.o;
                    }
                }
                if (z && r2 == kq3Var2) {
                    i = rz3.f(kq3Var2);
                    kq3Var2.m = i;
                }
                int i3 = i | ((r2 == 0 || (kq3Var = r2.p) == null) ? 0 : kq3Var.n);
                for (?? r3 = r2; r3 != 0; r3 = r3.o) {
                    i3 |= r3.m;
                    r3.n = i3;
                }
            }
        }
    }
}
