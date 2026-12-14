package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 implements u21, Serializable {
    public final u21 k;
    public final s21 l;

    public mt0(s21 s21Var, u21 u21Var) {
        u21Var.getClass();
        this.k = u21Var;
        this.l = s21Var;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        t21Var.getClass();
        s21 s21Var = this.l;
        s21 s21VarB0 = s21Var.b0(t21Var);
        u21 u21Var = this.k;
        if (s21VarB0 != null) {
            return u21Var;
        }
        u21 u21VarJ = u21Var.J(t21Var);
        if (u21VarJ == u21Var) {
            return this;
        }
        return u21VarJ == iq1.k ? s21Var : new mt0(s21Var, u21VarJ);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(this.k.S(o82Var, obj), this.l);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        u21Var.getClass();
        return u21Var == iq1.k ? this : (u21) u21Var.S(new tv0((byte) 18), this);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        t21Var.getClass();
        while (true) {
            s21 s21VarB0 = this.l.b0(t21Var);
            if (s21VarB0 != null) {
                return s21VarB0;
            }
            u21 u21Var = this.k;
            if (!(u21Var instanceof mt0)) {
                return u21Var.b0(t21Var);
            }
            this = (mt0) u21Var;
        }
    }

    public final boolean equals(Object obj) {
        boolean zO;
        if (this == obj) {
            return true;
        }
        if (obj instanceof mt0) {
            mt0 mt0Var = (mt0) obj;
            int i = 2;
            mt0 mt0Var2 = mt0Var;
            int i2 = 2;
            while (true) {
                u21 u21Var = mt0Var2.k;
                mt0Var2 = u21Var instanceof mt0 ? (mt0) u21Var : null;
                if (mt0Var2 == null) {
                    break;
                }
                i2++;
            }
            mt0 mt0Var3 = this;
            while (true) {
                u21 u21Var2 = mt0Var3.k;
                mt0Var3 = u21Var2 instanceof mt0 ? (mt0) u21Var2 : null;
                if (mt0Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    s21 s21Var = this.l;
                    if (!qp2.o(mt0Var.b0(s21Var.getKey()), s21Var)) {
                        zO = false;
                        break;
                    }
                    u21 u21Var3 = this.k;
                    if (!(u21Var3 instanceof mt0)) {
                        u21Var3.getClass();
                        s21 s21Var2 = (s21) u21Var3;
                        zO = qp2.o(mt0Var.b0(s21Var2.getKey()), s21Var2);
                        break;
                    }
                    this = (mt0) u21Var3;
                }
                if (zO) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.l.hashCode() + this.k.hashCode();
    }

    public final String toString() {
        return l8.j(new StringBuilder("["), (String) S(new gk((byte) 8), ""), ']');
    }
}
