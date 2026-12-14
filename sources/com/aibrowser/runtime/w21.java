package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w21 extends n0 implements s21 {
    public static final v21 l = new v21(hq3.m, new t4(19));

    public w21() {
        super(hq3.m);
    }

    @Override // com.aibrowser.runtime.n0, com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        t21Var.getClass();
        if (t21Var instanceof v21) {
            v21 v21Var = (v21) t21Var;
            t21 t21Var2 = this.k;
            if ((t21Var2 != v21Var && v21Var.l != t21Var2) || ((s21) v21Var.k.A(this)) == null) {
                return this;
            }
        } else if (hq3.m != t21Var) {
            return this;
        }
        return iq1.k;
    }

    @Override // com.aibrowser.runtime.n0, com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        s21 s21Var;
        t21Var.getClass();
        if (t21Var instanceof v21) {
            v21 v21Var = (v21) t21Var;
            t21 t21Var2 = this.k;
            if ((t21Var2 == v21Var || v21Var.l == t21Var2) && (s21Var = (s21) v21Var.k.A(this)) != null) {
                return s21Var;
            }
        } else if (hq3.m == t21Var) {
            return this;
        }
        return null;
    }

    public void c0(u21 u21Var, Runnable runnable) {
        qa1.n.c0(u21Var, runnable);
    }

    public void f0(u21 u21Var, Runnable runnable) {
        he.h0(this, u21Var, runnable);
    }

    public boolean g0(u21 u21Var) {
        return !(this instanceof fm6);
    }

    public w21 h0(int i) {
        ip2.k(i);
        return new fe3(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + b91.z(this);
    }
}
