package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class r5 implements y82, Serializable {
    public final Object k;
    public final Class l;
    public final String m;
    public final String n;
    public final boolean o;
    public final byte p;
    public final int q;

    /* JADX WARN: Multi-variable type inference failed */
    public r5(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.k = obj;
        this.l = cls;
        this.m = str;
        this.n = str2;
        this.o = (i2 & 1) == 1;
        this.p = i;
        this.q = i2 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) obj;
        return this.o == r5Var.o && this.p == r5Var.p && this.q == r5Var.q && qp2.o(this.k, r5Var.k) && qp2.o(this.l, r5Var.l) && this.m.equals(r5Var.m) && this.n.equals(r5Var.n);
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        return this.p;
    }

    public final int hashCode() {
        Object obj = this.k;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.l;
        return ((((ps4.c(ps4.c((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31, this.m, 31), this.n, 31) + (this.o ? 1231 : 1237)) * 31) + this.p) * 31) + this.q;
    }

    public final String toString() {
        return f35.a.i(this);
    }

    public r5(int i, Class cls, String str, String str2, int i2) {
        this(i, dk0.k, cls, str, str2, i2);
    }
}
