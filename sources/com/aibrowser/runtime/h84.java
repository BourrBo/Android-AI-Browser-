package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h84 {
    public static final zn1 a = new zn1(new si2((byte) 22), (byte) 1);
    public static final zn1 b = new zn1(new si2((byte) 23), (byte) 1);

    public static final j84 a(z92 z92Var) {
        f84 f84Var = (f84) z92Var.j(a);
        boolean zF = z92Var.f(f84Var);
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (zF || objK == obj) {
            objK = new j84(f84Var);
            z92Var.g0(objK);
        }
        j84 j84Var = (j84) objK;
        boolean zH = z92Var.h(j84Var);
        Object objK2 = z92Var.K();
        if (zH || objK2 == obj) {
            objK2 = new pb0(j84Var, (byte) 1);
            z92Var.g0(objK2);
        }
        rl3.f(j84Var, (k82) objK2, z92Var);
        return j84Var;
    }

    public static final g84 b(z4 z4Var, j84 j84Var, k82 k82Var, z92 z92Var, int i, int i2) {
        k82Var.getClass();
        if ((i2 & 2) != 0) {
            j84Var = a(z92Var);
        }
        Object obj = j84Var;
        l84 l84Var = (l84) z92Var.j(b);
        ku3 ku3VarE = ip2.E(z4Var, z92Var);
        ku3 ku3VarE2 = ip2.E(k82Var, z92Var);
        boolean zF = z92Var.f(l84Var) | ((((i & 112) ^ 48) > 32 && z92Var.f(obj)) || (i & 48) == 32);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = new g84(new wb0(l84Var, obj, ku3VarE, ku3VarE2, (byte) 11));
            z92Var.g0(objK);
        }
        return (g84) objK;
    }

    public static final g84 c(z92 z92Var) {
        g5 g5Var = new g5((byte) 1);
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = new ov3((byte) 13);
            z92Var.g0(objK);
        }
        return b(g5Var, null, (k82) objK, z92Var, 384, 2);
    }
}
