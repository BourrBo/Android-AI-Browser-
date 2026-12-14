package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class k52 implements Comparable {
    public static final k52 l;
    public static final k52 m;
    public static final k52 n;
    public static final k52 o;
    public static final k52 p;
    public final int k;

    static {
        k52 k52Var = new k52(100);
        k52 k52Var2 = new k52(200);
        k52 k52Var3 = new k52(300);
        k52 k52Var4 = new k52(400);
        k52 k52Var5 = new k52(500);
        k52 k52Var6 = new k52(600);
        l = k52Var6;
        k52 k52Var7 = new k52(700);
        k52 k52Var8 = new k52(800);
        k52 k52Var9 = new k52(900);
        m = k52Var4;
        n = k52Var5;
        o = k52Var6;
        p = k52Var7;
        qp2.W(k52Var, k52Var2, k52Var3, k52Var4, k52Var5, k52Var6, k52Var7, k52Var8, k52Var9);
    }

    public k52(int i) {
        this.k = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        sl2.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return qp2.A(this.k, ((k52) obj).k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k52) {
            return this.k == ((k52) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k;
    }

    public final String toString() {
        return ps4.i("FontWeight(weight=", this.k, ")");
    }
}
