package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m63 {
    public final i63 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public mj3 q;
    public e63 d = e63.o;
    public final zl3 p = new zl3(this);

    public m63(i63 i63Var) {
        this.a = i63Var;
    }

    public final qz3 a() {
        return this.a.P.d;
    }

    public final void b() {
        e63 e63Var = this.a.Q.d;
        e63 e63Var2 = e63.m;
        e63 e63Var3 = e63.n;
        if (e63Var == e63Var2 || e63Var == e63Var3) {
            if (this.p.K) {
                f(true);
            } else {
                e(true);
            }
        }
        if (e63Var == e63Var3) {
            mj3 mj3Var = this.q;
            if (mj3Var == null || !mj3Var.q0()) {
                g(true);
            } else {
                h(true);
            }
        }
    }

    public final void c(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            i63 i63VarU = this.a.u();
            m63 m63Var = i63VarU != null ? i63VarU.Q : null;
            if (m63Var != null) {
                int i3 = m63Var.l;
                if (i == 0) {
                    m63Var.c(i3 - 1);
                } else {
                    m63Var.c(i3 + 1);
                }
            }
        }
    }

    public final void d(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            i63 i63VarU = this.a.u();
            m63 m63Var = i63VarU != null ? i63VarU.Q : null;
            if (m63Var != null) {
                int i3 = m63Var.o;
                if (i == 0) {
                    m63Var.d(i3 - 1);
                } else {
                    m63Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                c(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                c(this.l - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                c(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                c(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                d(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                d(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void i() {
        zl3 zl3Var = this.p;
        m63 m63Var = zl3Var.p;
        Object obj = zl3Var.B;
        i63 i63Var = this.a;
        if ((obj != null || m63Var.a().J() != null) && zl3Var.A) {
            zl3Var.A = false;
            zl3Var.B = m63Var.a().J();
            i63 i63VarU = i63Var.u();
            if (i63VarU != null) {
                i63.W(i63VarU, false, 7);
            }
        }
        mj3 mj3Var = this.q;
        if (mj3Var == null || !mj3Var.V0()) {
            return;
        }
        if (vp2.o(i63Var)) {
            i63 i63VarU2 = i63Var.u();
            if (i63VarU2 != null) {
                i63.W(i63VarU2, false, 7);
                return;
            }
            return;
        }
        i63 i63VarU3 = i63Var.u();
        if (i63VarU3 != null) {
            i63.U(i63VarU3, false, 7);
        }
    }
}
