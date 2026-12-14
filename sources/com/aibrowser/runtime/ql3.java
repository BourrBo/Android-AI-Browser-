package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql3 {
    public static final zn1 a;

    static {
        new o36(new xx0((byte) 29));
        a = new zn1(new ol3((byte) 0), (byte) 1);
    }

    public static final void a(us0 us0Var, pr3 pr3Var, gq5 gq5Var, zk6 zk6Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(904511636);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(us0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(pr3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(gq5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(zk6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(mv0Var) ? 16384 : 8192;
        }
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            k75 k75VarA = i75.a(false, 0.0f, 7);
            long j = us0Var.a;
            boolean zE = z92Var.e(j);
            Object objK = z92Var.K();
            if (zE || objK == dx0.a) {
                objK = new dc6(j, ps0.b(0.4f, j));
                z92Var.g0(objK);
            }
            b91.g(new rx4[]{ws0.a.a(us0Var), a.a(pr3Var), lk2.a.a(k75VarA), hq5.a.a(gq5Var), ec6.a.a((dc6) objK), bl6.a.a(zk6Var)}, ds3.e0(-1750539308, new hf0(zk6Var, mv0Var, (byte) 1), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new pl3(us0Var, pr3Var, gq5Var, zk6Var, mv0Var, i, (byte) 0);
        }
    }

    public static final void b(us0 us0Var, gq5 gq5Var, zk6 zk6Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-449719819);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(us0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(gq5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(zk6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            a(us0Var, (pr3) z92Var.j(a), gq5Var, zk6Var, mv0Var, z92Var, (i4 & 57344) | i3 | (i4 & 896) | (i4 & 7168));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new hd3(us0Var, gq5Var, zk6Var, mv0Var, i, (byte) 1);
        }
    }
}
