package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nj6 {
    public static final lj6 k;
    public static final jj6 l;
    public static final mj6 m;
    public static final kj6 n;
    public static final /* synthetic */ nj6[] o;

    static {
        lj6 lj6Var = new lj6();
        k = lj6Var;
        jj6 jj6Var = new jj6();
        l = jj6Var;
        mj6 mj6Var = new mj6();
        m = mj6Var;
        kj6 kj6Var = new kj6();
        n = kj6Var;
        o = new nj6[]{lj6Var, jj6Var, mj6Var, kj6Var};
    }

    public static nj6 b(pn6 pn6Var) {
        pn6Var.getClass();
        if (pn6Var.p0()) {
            return l;
        }
        return q38.a(zs8.v.N0(), dj8.a(pn6Var), wi6.b) ? n : m;
    }

    public static nj6 valueOf(String str) {
        return (nj6) Enum.valueOf(nj6.class, str);
    }

    public static nj6[] values() {
        return (nj6[]) o.clone();
    }

    public nj6 a(pn6 pn6Var) {
        pn6Var.getClass();
        return b(pn6Var);
    }
}
