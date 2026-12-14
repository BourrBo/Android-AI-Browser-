package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b42 extends ic1 implements km5, ib2, ux0, d24, dh6 {
    public static final lr0 G = new lr0((byte) 13);
    public gt3 A;
    public final k82 B;
    public c32 C;
    public fa3 D;
    public qz3 E;
    public final w32 F;

    public b42(gt3 gt3Var, int i, k82 k82Var) {
        this.A = gt3Var;
        this.B = k82Var;
        w32 w32Var = new w32(i, new a42(2, this, b42.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 0), 10);
        e1(w32Var);
        this.F = w32Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        boolean zB = this.F.j1().b();
        yz2[] yz2VarArr = sm5.a;
        tm5 tm5Var = rm5.l;
        yz2 yz2Var = sm5.a[4];
        Boolean boolValueOf = Boolean.valueOf(zB);
        tm5Var.getClass();
        um5Var.a(tm5Var, boolValueOf);
        um5Var.a(gm5.w, new q2(null, new nd(0, this, b42.class, "requestFocus", "requestFocus()Z", 0, (byte) 2)));
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        fa3 fa3Var = this.D;
        if (fa3Var != null) {
            fa3Var.b();
        }
        this.D = null;
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.E = qz3Var;
        if (this.F.j1().b()) {
            if (!qz3Var.Y0().x) {
                i1();
                return;
            }
            qz3 qz3Var2 = this.E;
            if (qz3Var2 == null || !qz3Var2.Y0().x) {
                return;
            }
            i1();
        }
    }

    public final void h1(gt3 gt3Var, mo2 mo2Var) {
        if (!this.x) {
            gt3Var.b(mo2Var);
        } else {
            bt2 bt2Var = (bt2) ((e11) S0()).k.b0(lr0.G);
            qp2.U(S0(), null, null, new y(gt3Var, mo2Var, bt2Var != null ? bt2Var.j(new gl1(gt3Var, mo2Var, (byte) 2)) : null, (g11) null, (byte) 17), 3);
        }
    }

    public final void i1() {
        jz3 jz3Var;
        if (this.x) {
            if (!this.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var = this.k.o;
            i63 i63VarQ = t60.Q(this);
            while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 262144) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 262144) != 0) {
                            kq3 kq3VarM = kq3Var;
                            nu3 nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof dh6) {
                                    if (c42.y == ((dh6) kq3VarM).q()) {
                                        return;
                                    }
                                }
                                if ((kq3VarM.m & 262144) != 0 && (kq3VarM instanceof ic1)) {
                                    int i = 0;
                                    for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if ((kq3Var2.m & 262144) != 0) {
                                            i++;
                                            if (i == 1) {
                                                kq3VarM = kq3Var2;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var = kq3Var.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
            }
        }
    }

    public final void j1(gt3 gt3Var) {
        c32 c32Var;
        if (qp2.o(this.A, gt3Var)) {
            return;
        }
        gt3 gt3Var2 = this.A;
        if (gt3Var2 != null && (c32Var = this.C) != null) {
            gt3Var2.b(new d32(c32Var));
        }
        this.C = null;
        this.A = gt3Var;
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return G;
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        m15 m15Var = new m15();
        fo2.z(this, new f8(m15Var, this, (byte) 25));
        fa3 fa3Var = (fa3) m15Var.k;
        if (this.F.j1().b()) {
            fa3 fa3Var2 = this.D;
            if (fa3Var2 != null) {
                fa3Var2.b();
            }
            if (fa3Var != null) {
                fa3Var.a();
            } else {
                fa3Var = null;
            }
            this.D = fa3Var;
        }
    }

    public b42(gt3 gt3Var, x76 x76Var, int i) {
        this(gt3Var, 1, (i & 4) != 0 ? null : x76Var);
    }
}
