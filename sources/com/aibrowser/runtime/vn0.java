package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vn0 {
    public int k;
    public Object l;

    public vn0(byte b) {
        switch (b) {
            case 1:
                break;
            default:
                this.l = new uw();
                break;
        }
    }

    public abstract int A();

    public abstract long B();

    public void C(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            int i = this.k;
            if (cArr.length + i < fx.a) {
                this.k = i + cArr.length;
                ((uw) this.l).addLast(cArr);
            }
        }
    }

    public abstract boolean D(int i);

    public void E() throws aq2 {
        boolean zD;
        do {
            int iZ = z();
            if (iZ == 0) {
                return;
            }
            int i = this.k;
            if (i >= 100) {
                throw new aq2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.k = i + 1;
            zD = D(iZ);
            this.k--;
        } while (zD);
    }

    public char[] F(int i) {
        char[] cArr;
        synchronized (this) {
            uw uwVar = (uw) this.l;
            cArr = null;
            char[] cArr2 = (char[]) (uwVar.isEmpty() ? null : uwVar.removeLast());
            if (cArr2 != null) {
                this.k -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }

    public abstract void a(int i);

    public abstract int c();

    public abstract boolean d();

    public abstract mw6 g(mw6 mw6Var, List list);

    public abstract d14 h(sv6 sv6Var, d14 d14Var);

    public abstract void i(int i);

    public abstract int j(int i);

    public abstract boolean k();

    public abstract uf0 l();

    public abstract double m();

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();

    public vn0(int i) {
        this.k = i;
    }

    public void e(sv6 sv6Var) {
    }

    public void f(sv6 sv6Var) {
    }
}
