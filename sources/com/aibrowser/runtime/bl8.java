package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bl8 {
    public static final void a(final dh4 dh4Var, final String str, final lq3 lq3Var, final s01 s01Var, z92 z92Var, final int i) {
        x30 x30Var = lr0.p;
        z92Var.X(1142754848);
        int i2 = (z92Var.h(dh4Var) ? 4 : 2) | i | (z92Var.f(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        int i3 = (z92Var.f(x30Var) ? 2048 : 1024) | i2;
        if ((i & 24576) == 0) {
            i3 |= z92Var.f(s01Var) ? 16384 : 8192;
        }
        int i4 = i3 | (z92Var.c(1.0f) ? 131072 : 65536) | (z92Var.f(null) ? 1048576 : 524288);
        if (z92Var.N(i4 & 1, (599187 & i4) != 599186)) {
            lq3 lq3VarA = iq3.k;
            wz7 wz7Var = dx0.a;
            if (str != null) {
                z92Var.W(1899222916);
                boolean z = (i4 & 112) == 32;
                Object objK = z92Var.K();
                if (z || objK == wz7Var) {
                    objK = new h30(str, (byte) 9);
                    z92Var.g0(objK);
                }
                lq3VarA = jm5.a(lq3VarA, false, (k82) objK);
                z92Var.p(false);
            } else {
                z92Var.W(1899381698);
                z92Var.p(false);
            }
            lq3 lq3VarD = fr7.d(he.p(lq3Var.y0(lq3VarA)), dh4Var, s01Var, null, 2);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = af.d;
                z92Var.g0(objK2);
            }
            am3 am3Var = (am3) objK2;
            int iHashCode = Long.hashCode(z92Var.T);
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarD);
            zl4 zl4VarL = z92Var.l();
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3Var);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ri2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    bl8.a(dh4Var, str, lq3Var, s01Var, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(xf xfVar, String str, lq3 lq3Var, z92 z92Var, int i, int i2) {
        s01 s01Var = (i2 & 16) != 0 ? r01.b : r01.c;
        boolean zF = z92Var.f(xfVar);
        Object objK = z92Var.K();
        if (zF || objK == dx0.a) {
            objK = o98.a(xfVar);
            z92Var.g0(objK);
        }
        a((a50) objK, str, lq3Var, s01Var, z92Var, (i & 896) | 8 | (i & 57344));
    }
}
