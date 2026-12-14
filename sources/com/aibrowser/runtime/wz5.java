package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wz5 extends he {
    public final ex0 T;
    public final nt2 U;
    public final my6 V;
    public final wz5[] W;
    public final lr0 X;
    public final vt2 Y;
    public boolean Z;
    public String a0;
    public String b0;

    public wz5(ex0 ex0Var, nt2 nt2Var, my6 my6Var, wz5[] wz5VarArr) {
        ex0Var.getClass();
        this.T = ex0Var;
        this.U = nt2Var;
        this.V = my6Var;
        this.W = wz5VarArr;
        this.X = nt2Var.b;
        this.Y = nt2Var.a;
        int iOrdinal = my6Var.ordinal();
        if (wz5VarArr != null) {
            wz5 wz5Var = wz5VarArr[iOrdinal];
            if (wz5Var == null && wz5Var == this) {
                return;
            }
            wz5VarArr[iOrdinal] = this;
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void B(byte b) {
        if (this.Z) {
            S(String.valueOf((int) b));
        } else {
            this.T.b(b);
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void C(char c) {
        S(String.valueOf(c));
    }

    @Override // com.aibrowser.runtime.he
    public final void D(double d) {
        if (this.Z) {
            S(String.valueOf(d));
        } else {
            ((ho2) this.T.b).j(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw qm8.a(Double.valueOf(d));
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void E(nn5 nn5Var, int i) {
        nn5Var.getClass();
        int iOrdinal = this.V.ordinal();
        ex0 ex0Var = this.T;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!ex0Var.a) {
                ex0Var.c(',');
            }
            ex0Var.a();
            return;
        }
        if (iOrdinal == 2) {
            if (ex0Var.a) {
                this.Z = true;
                ex0Var.a();
                return;
            }
            if (i % 2 == 0) {
                ex0Var.c(',');
                ex0Var.a();
            } else {
                ex0Var.c(':');
                ex0Var.h();
                z = false;
            }
            this.Z = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!ex0Var.a) {
                ex0Var.c(',');
            }
            ex0Var.a();
            b91.I(this.U, nn5Var);
            S(nn5Var.f(i));
            ex0Var.c(':');
            ex0Var.h();
            return;
        }
        if (i == 0) {
            this.Z = true;
        }
        if (i == 1) {
            ex0Var.c(',');
            ex0Var.h();
            this.Z = false;
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void F(nn5 nn5Var, int i) {
        nn5Var.getClass();
        S(nn5Var.f(i));
    }

    @Override // com.aibrowser.runtime.he
    public final void G(float f) {
        if (this.Z) {
            S(String.valueOf(f));
        } else {
            ((ho2) this.T.b).j(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw qm8.a(Float.valueOf(f));
        }
    }

    @Override // com.aibrowser.runtime.he
    public final he H(nn5 nn5Var) {
        nn5Var.getClass();
        boolean zB = xz5.b(nn5Var);
        my6 my6Var = this.V;
        nt2 nt2Var = this.U;
        ex0 gx0Var = this.T;
        if (zB) {
            if (!(gx0Var instanceof hx0)) {
                gx0Var = new hx0((ho2) gx0Var.b, this.Z);
            }
            return new wz5(gx0Var, nt2Var, my6Var, null);
        }
        if (xz5.a(nn5Var)) {
            if (!(gx0Var instanceof gx0)) {
                gx0Var = new gx0((ho2) gx0Var.b, this.Z);
            }
            return new wz5(gx0Var, nt2Var, my6Var, null);
        }
        if (this.a0 != null) {
            this.b0 = nn5Var.a();
        }
        return this;
    }

    @Override // com.aibrowser.runtime.he
    public final void J(int i) {
        if (this.Z) {
            S(String.valueOf(i));
        } else {
            this.T.d(i);
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void L(long j) {
        if (this.Z) {
            S(String.valueOf(j));
        } else {
            this.T.e(j);
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void N() {
        ex0 ex0Var = this.T;
        ex0Var.getClass();
        ((ho2) ex0Var.b).j("null");
    }

    @Override // com.aibrowser.runtime.he
    public final void O(nn5 nn5Var, int i, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        if (obj != null || this.Y.c) {
            super.O(nn5Var, i, zz2Var, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    @Override // com.aibrowser.runtime.he
    public final void Q(zz2 zz2Var, Object obj) {
        String strC;
        zz2 zz2VarA;
        zz2Var.getClass();
        nt2 nt2Var = this.U;
        boolean z = zz2Var instanceof k1;
        zp0 zp0Var = nt2Var.a.g;
        if (!z) {
            int iOrdinal = zp0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    et2 et2VarH = zz2Var.d().h();
                    strC = (qp2.o(et2VarH, s06.b) || qp2.o(et2VarH, s06.e)) ? ql7.c(nt2Var, zz2Var.d()) : null;
                } else if (iOrdinal != 2) {
                    lw.q();
                    return;
                }
            }
        } else if (zp0Var != zp0.k) {
        }
        if (z) {
            k1 k1Var = (k1) zz2Var;
            if (obj == null) {
                zu3.h("Value for serializer ", k1Var.d(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            zz2VarA = vl7.a(k1Var, this, obj);
        } else {
            zz2VarA = zz2Var;
        }
        if (strC != null) {
            ql7.a(nt2Var, zz2Var, zz2VarA, strC);
            ql7.b(zz2VarA.d().h());
            String strA = zz2VarA.d().a();
            this.a0 = strC;
            this.b0 = strA;
        }
        zz2VarA.a(this, obj);
    }

    @Override // com.aibrowser.runtime.he
    public final void R(short s) {
        if (this.Z) {
            S(String.valueOf((int) s));
        } else {
            this.T.f(s);
        }
    }

    @Override // com.aibrowser.runtime.he
    public final void S(String str) {
        str.getClass();
        this.T.g(str);
    }

    @Override // com.aibrowser.runtime.he
    public final void V(nn5 nn5Var) {
        nn5Var.getClass();
        ex0 ex0Var = this.T;
        ex0Var.getClass();
        ex0Var.a = false;
        ex0Var.c(this.V.l);
    }

    @Override // com.aibrowser.runtime.he
    public final lr0 Z() {
        return this.X;
    }

    @Override // com.aibrowser.runtime.he
    public final he k(nn5 nn5Var) {
        wz5 wz5Var;
        nn5Var.getClass();
        nt2 nt2Var = this.U;
        my6 my6VarN = qu2.N(nt2Var, nn5Var);
        char c = my6VarN.k;
        ex0 ex0Var = this.T;
        ex0Var.c(c);
        ex0Var.a = true;
        String str = this.a0;
        if (str != null) {
            String strA = this.b0;
            if (strA == null) {
                strA = nn5Var.a();
            }
            ex0Var.a();
            ex0Var.g(str);
            ex0Var.c(':');
            S(strA);
            this.a0 = null;
            this.b0 = null;
        }
        if (this.V == my6VarN) {
            return this;
        }
        wz5[] wz5VarArr = this.W;
        return (wz5VarArr == null || (wz5Var = wz5VarArr[my6VarN.ordinal()]) == null) ? new wz5(ex0Var, nt2Var, my6VarN, wz5VarArr) : wz5Var;
    }

    @Override // com.aibrowser.runtime.he
    public final boolean l0(nn5 nn5Var) {
        nn5Var.getClass();
        return this.Y.a;
    }

    @Override // com.aibrowser.runtime.he
    public final void z(boolean z) {
        if (this.Z) {
            S(String.valueOf(z));
        } else {
            ((ho2) this.T.b).j(String.valueOf(z));
        }
    }
}
