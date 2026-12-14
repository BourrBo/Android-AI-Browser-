package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i98 {
    public static final void a(eq4 eq4Var, mv0 mv0Var, ff6 ff6Var, mv0 mv0Var2, z92 z92Var, int i) {
        eq4 eq4Var2;
        int i2;
        ku3 ku3Var;
        z92Var.X(-1221877520);
        if ((i & 6) == 0) {
            eq4Var2 = eq4Var;
            i2 = (z92Var.f(eq4Var2) ? 4 : 2) | i;
        } else {
            eq4Var2 = eq4Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(ff6Var) : z92Var.h(ff6Var) ? 256 : 128;
        }
        int i3 = i & 3072;
        iq3 iq3Var = iq3.k;
        if (i3 == 0) {
            i2 |= z92Var.f(iq3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(null) ? 16384 : 8192;
        }
        boolean z = false;
        if ((i & 196608) == 0) {
            i2 |= z92Var.g(false) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.g(true) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= z92Var.g(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= z92Var.h(mv0Var2) ? 67108864 : 33554432;
        }
        int i4 = i2;
        if (z92Var.N(i4 & 1, (38347923 & i4) != 38347922)) {
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (objK == obj) {
                objK = rl3.A(z92Var);
                z92Var.g0(objK);
            }
            d31 d31Var = (d31) objK;
            Object objK2 = z92Var.K();
            if (objK2 == obj) {
                objK2 = ip2.A(Boolean.FALSE);
                z92Var.g0(objK2);
            }
            ku3 ku3Var2 = (ku3) objK2;
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, iq3Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            if (ff6Var.b()) {
                z92Var.W(-1891243071);
                ku3Var = ku3Var2;
                b(eq4Var2, ff6Var, d31Var, false, ku3Var, mv0Var, z92Var, (i4 & 14) | 196608 | ((i4 >> 3) & 112) | ((i4 >> 6) & 896) | ((i4 << 15) & 3670016));
                z92Var.p(false);
            } else {
                ku3Var = ku3Var2;
                z92Var.W(-1890863476);
                z92Var.p(false);
            }
            c(ff6Var, ku3Var, mv0Var2, z92Var, ((i4 >> 18) & 14) | 384 | ((i4 >> 3) & 112) | ((i4 >> 12) & 7168) | (57344 & (i4 << 3)) | ((i4 >> 9) & 458752));
            z92Var.p(true);
            if ((i4 & 896) == 256 || ((i4 & 512) != 0 && z92Var.h(ff6Var))) {
                z = true;
            }
            Object objK3 = z92Var.K();
            if (z || objK3 == obj) {
                objK3 = new f0(ff6Var, (byte) 13);
                z92Var.g0(objK3);
            }
            rl3.f(ff6Var, (k82) objK3, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new e30(eq4Var, mv0Var, ff6Var, mv0Var2, i);
        }
    }

    public static final void b(eq4 eq4Var, ff6 ff6Var, d31 d31Var, boolean z, ku3 ku3Var, mv0 mv0Var, z92 z92Var, int i) {
        eq4 eq4Var2;
        int i2;
        z92Var.X(-1413720282);
        if ((i & 6) == 0) {
            eq4Var2 = eq4Var;
            i2 = (z92Var.f(eq4Var2) ? 4 : 2) | i;
        } else {
            eq4Var2 = eq4Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(ff6Var) : z92Var.h(ff6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(d31Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.f(ku3Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.h(mv0Var) ? 1048576 : 524288;
        }
        if (z92Var.N(i2 & 1, (599187 & i2) != 599186)) {
            String strB = ao2.B(R.string.tooltip_description, z92Var);
            boolean zH = ((i2 & 112) == 32 || ((i2 & 64) != 0 && z92Var.h(ff6Var))) | ((i2 & 896) == 256) | z92Var.h(d31Var) | ((458752 & i2) == 131072);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new f30(ff6Var, d31Var, ku3Var, (byte) 0);
                z92Var.g0(objK);
            }
            int i3 = (i2 & 14) | 3072;
            uh.a(eq4Var2, (z72) objK, new fq4(z), ds3.e0(-1287705660, new i30(strB, mv0Var, (byte) 0), z92Var), z92Var, i3, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(eq4Var, ff6Var, d31Var, z, ku3Var, mv0Var, i);
        }
    }

    public static final void c(ff6 ff6Var, ku3 ku3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(1873232064);
        if ((i & 6) == 0) {
            i2 = (z92Var.g(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? z92Var.f(ff6Var) : z92Var.h(ff6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(ku3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.g(false) ? 2048 : 1024;
        }
        int i3 = i & 24576;
        iq3 iq3Var = iq3.k;
        if (i3 == 0) {
            i2 |= z92Var.f(iq3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.h(mv0Var) ? 131072 : 65536;
        }
        if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = rl3.A(z92Var);
                z92Var.g0(objK);
            }
            d31 d31Var = (d31) objK;
            lq3 lq3VarD0 = qp2.d0(b91.L(z26.a(z26.a(iq3Var, ff6Var, new n30(ff6Var, (byte) 0)), ff6Var, new n30(ff6Var, (byte) 1)).y0(new ki4(new p6(ao2.B(R.string.tooltip_label, z92Var), d31Var, ff6Var, (byte) 6))), new v(d31Var, ff6Var, (byte) 13)), new a2(ff6Var, ku3Var, (byte) 4));
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarD0);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD1);
            mv0Var.invoke(z92Var, Integer.valueOf((i2 >> 15) & 14));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa(ff6Var, ku3Var, mv0Var, i);
        }
    }

    public static final Object d(Set set, Object obj, Object obj2, Enum r4, boolean z) {
        Object obj3;
        if (!z) {
            if (r4 != null) {
                set = is0.n1(ko5.D(set, r4));
            }
            return is0.a1(set);
        }
        if (set.contains(obj)) {
            obj3 = obj;
        } else {
            obj3 = set.contains(obj2) ? obj2 : null;
        }
        if (qp2.o(obj3, obj) && qp2.o(r4, obj2)) {
            return null;
        }
        return r4 == null ? obj3 : r4;
    }
}
