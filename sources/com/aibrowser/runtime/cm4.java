package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class cm4 extends bm4 {
    public final yl4 n;
    public Object o;
    public boolean p;
    public int q;

    public cm4(yl4 yl4Var, kh6[] kh6VarArr) {
        super(yl4Var.l, kh6VarArr);
        this.n = yl4Var;
        this.q = yl4Var.n;
    }

    public final void c(int i, jh6 jh6Var, Object obj, int i2) {
        int i3 = i2 * 5;
        kh6[] kh6VarArr = this.k;
        if (i3 <= 30) {
            int iW = 1 << ip2.w(i, i3);
            if (jh6Var.h(iW)) {
                kh6VarArr[i2].a(jh6Var.d, Integer.bitCount(jh6Var.a) * 2, jh6Var.f(iW));
                this.l = i2;
                return;
            } else {
                int iT = jh6Var.t(iW);
                jh6 jh6VarS = jh6Var.s(iT);
                kh6VarArr[i2].a(jh6Var.d, Integer.bitCount(jh6Var.a) * 2, iT);
                c(i, jh6VarS, obj, i2 + 1);
                return;
            }
        }
        kh6 kh6Var = kh6VarArr[i2];
        Object[] objArr = jh6Var.d;
        kh6Var.a(objArr, objArr.length, 0);
        while (true) {
            kh6 kh6Var2 = kh6VarArr[i2];
            if (qp2.o(kh6Var2.k[kh6Var2.m], obj)) {
                this.l = i2;
                return;
            } else {
                kh6VarArr[i2].m += 2;
            }
        }
    }

    @Override // com.aibrowser.runtime.bm4, java.util.Iterator
    public final Object next() {
        if (this.n.n != this.q) {
            lw.c();
            return null;
        }
        if (!this.m) {
            zu3.r();
            return null;
        }
        kh6 kh6Var = this.k[this.l];
        this.o = kh6Var.k[kh6Var.m];
        this.p = true;
        return super.next();
    }

    @Override // com.aibrowser.runtime.bm4, java.util.Iterator
    public final void remove() {
        if (!this.p) {
            throw new IllegalStateException();
        }
        boolean z = this.m;
        yl4 yl4Var = this.n;
        if (!z) {
            pj6.Q(yl4Var).remove(this.o);
        } else {
            if (!z) {
                zu3.r();
                return;
            }
            kh6 kh6Var = this.k[this.l];
            Object obj = kh6Var.k[kh6Var.m];
            pj6.Q(yl4Var).remove(this.o);
            c(obj != null ? obj.hashCode() : 0, yl4Var.l, obj, 0);
        }
        this.o = null;
        this.p = false;
        this.q = yl4Var.n;
    }
}
