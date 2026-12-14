package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gs8 {
    public static final void a(z72 z72Var, z72 z72Var2, j24 j24Var, z92 z92Var, int i) {
        j24 j24Var2;
        j24 j24Var3;
        int i2;
        z72Var.getClass();
        z72Var2.getClass();
        z92Var.X(-1294086150);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.h(z72Var2) ? 32 : 16) | 128;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    j24Var3 = (j24) vp2.B(f35.a.b(j24.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                    i2 = i3 & (-897);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-897);
                j24Var3 = j24Var;
            }
            z92Var.q();
            ku3 ku3VarY = qp2.y(j24Var3.e, z92Var);
            boolean zH = z92Var.h(j24Var3);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new rm1(j24Var3, (byte) 17);
                z92Var.g0(objK);
            }
            k82 k82Var = (k82) objK;
            k82Var.getClass();
            g84 g84VarB = h84.b(new a5((byte) 3), null, k82Var, z92Var, 0, 2);
            i24 i24Var = (i24) ku3VarY.getValue();
            boolean zH2 = z92Var.h(g84VarB);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new p73(g84VarB, (byte) 9);
                z92Var.g0(objK2);
            }
            z72 z72Var3 = (z72) objK2;
            boolean zH3 = z92Var.h(j24Var3) | ((i2 & 112) == 32);
            Object objK3 = z92Var.K();
            if (zH3 || objK3 == wz7Var) {
                objK3 = new m73(j24Var3, z72Var2, (byte) 5);
                z92Var.g0(objK3);
            }
            b(i24Var, z72Var, z72Var3, (z72) objK3, z92Var, 8 | ((i2 << 3) & 112));
            j24Var2 = j24Var3;
        } else {
            z92Var.Q();
            j24Var2 = j24Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 15, i, z72Var, z72Var2, j24Var2);
        }
    }

    public static final void b(i24 i24Var, z72 z72Var, z72 z72Var2, z72 z72Var3, z92 z92Var, int i) {
        int i2;
        z92Var.X(1276861896);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(i24Var) : z92Var.h(i24Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(z72Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(z72Var3) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            hw2.b(null, null, null, null, null, 0, 0L, 0L, null, ds3.e0(1050388119, new h24(z72Var2, i24Var, z72Var3, z72Var), z92Var), z92Var, 805306368, 511);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new e30(i24Var, z72Var, z72Var2, z72Var3, i, (byte) 3);
        }
    }
}
