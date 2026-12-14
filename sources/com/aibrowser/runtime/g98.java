package com.aibrowser.runtime;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g98 {
    public static final void a(final yt0 yt0Var, final lq3 lq3Var, final boolean z, final jc6 jc6Var, final x03 x03Var, final jt jtVar, ed0 ed0Var, final int i, char c, le5 le5Var, z92 z92Var, final int i2) {
        final ed0 ed0Var2;
        final le5 le5Var2;
        final ed0 lw5Var;
        final le5 le5VarA;
        int i3;
        Object obj;
        z92Var.X(1568790509);
        int i4 = i2 | (z92Var.f(yt0Var) ? 4 : 2) | (z92Var.f(lq3Var) ? 32 : 16) | (z92Var.g(z) ? 256 : 128) | 27648 | (z92Var.f(jc6Var) ? 131072 : 65536) | (z92Var.f(jtVar) ? 8388608 : 4194304) | 905969664;
        int i5 = (z92Var.d(i) ? (char) 256 : (char) 128) | 11318;
        if (z92Var.N(i4 & 1, ((306783379 & i4) == 306783378 && ((i5 == true ? 1 : 0) & 9363) == 9362) ? false : true)) {
            z92Var.S();
            if ((i2 & 1) == 0 || z92Var.x()) {
                lw5Var = new lw5(ps0.b);
                le5VarA = ys7.a(z92Var);
                c = 8226;
                i3 = (i5 == true ? 1 : 0) & (-57345);
            } else {
                z92Var.Q();
                lw5Var = ed0Var;
                le5VarA = le5Var;
                i3 = ((i5 == true ? 1 : 0) & (-57345)) == true ? 1 : 0;
                c = c;
            }
            z92Var.q();
            ku3 ku3VarE = ip2.E(Character.valueOf(c), z92Var);
            zn1 zn1Var = i20.a;
            Object obj2 = (Context) z92Var.j(ie.b);
            Executor executor = (Executor) z92Var.j(i20.a);
            boolean zF = z92Var.f(obj2);
            Object objK = z92Var.K();
            Object obj3 = dx0.a;
            Object obj4 = objK;
            if (zF || objK == obj3) {
                Object obj5 = (ao4) i20.b.A(obj2);
                z92Var.g0(obj5);
                obj4 = obj5;
            }
            ao4 ao4Var = (ao4) obj4;
            boolean zF2 = z92Var.f(ao4Var);
            Object objK2 = z92Var.K();
            Object obj6 = objK2;
            if (zF2 || objK2 == obj3) {
                Object objA = ip2.A(new ox5((ao4Var.d() ? 1 : 0) | (ao4Var.c() ? 2 : 0)));
                z92Var.g0(objA);
                obj6 = objA;
            }
            ku3 ku3Var = (ku3) obj6;
            boolean zF3 = z92Var.f(ao4Var);
            Object objK3 = z92Var.K();
            Object obj7 = objK3;
            if (zF3 || objK3 == obj3) {
                Object o35Var = new o35(executor);
                z92Var.g0(o35Var);
                obj7 = o35Var;
            }
            Object obj8 = (o35) obj7;
            boolean zH = z92Var.h(obj8) | z92Var.h(ao4Var) | z92Var.f(ku3Var);
            Object objK4 = z92Var.K();
            Object obj9 = objK4;
            if (zH || objK4 == obj3) {
                Object p6Var = new p6(obj8, (Object) ao4Var, (Object) ku3Var, (byte) 5);
                z92Var.g0(p6Var);
                obj9 = p6Var;
            }
            rl3.f(obj8, (k82) obj9, z92Var);
            ox5 ox5Var = (ox5) ku3Var.getValue();
            int i6 = ox5Var.a;
            ku3 ku3VarE2 = ip2.E(new wb6(i), z92Var);
            ku3 ku3VarE3 = ip2.E(ox5Var, z92Var);
            Object objK5 = z92Var.K();
            if (objK5 == obj3) {
                Object hj5Var = new hj5(new b8(ku3VarE, (byte) 2), new b8(ku3VarE2, (byte) 3), new b8(ku3VarE3, (byte) 4));
                z92Var.g0(hj5Var);
                obj = hj5Var;
            } else {
                obj = objK5;
            }
            final hj5 hj5Var2 = (hj5) obj;
            boolean zH2 = z92Var.h(hj5Var2);
            Object objK6 = z92Var.K();
            Object d20Var = null;
            boolean z2 = false;
            Object obj10 = objK6;
            if (zH2 || objK6 == obj3) {
                Object g20Var = new g20(hj5Var2, (g11) (z2 ? 1 : 0), (byte) 0);
                z92Var.g0(g20Var);
                obj10 = g20Var;
            }
            rl3.i((o82) obj10, z92Var, hj5Var2);
            boolean z3 = i == 1 || i == 3;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zG = z92Var.g(z3) | z92Var.h(hj5Var2);
            Object objK7 = z92Var.K();
            Object obj11 = objK7;
            if (zG || objK7 == obj3) {
                Object g20Var2 = new g20(z3, hj5Var2, (g11) null);
                z92Var.g0(g20Var2);
                obj11 = g20Var2;
            }
            rl3.i((o82) obj11, z92Var, boolValueOf);
            boolean zF4 = ((i3 & 896) == 256) | z92Var.f(hj5Var2);
            Object objK8 = z92Var.K();
            if (zF4 || objK8 == obj3) {
                if (i == 1 || i == 3) {
                    d20Var = hj5Var2.c;
                } else if (i == 2) {
                    d20Var = new d20(ku3VarE, (byte) 0);
                }
                z92Var.g0(d20Var);
                objK8 = d20Var;
            }
            final cs0 cs0Var = (cs0) objK8;
            Object objK9 = z92Var.K();
            Object obj12 = objK9;
            if (objK9 == obj3) {
                Object w1Var = new w1((byte) 28);
                z92Var.g0(w1Var);
                obj12 = w1Var;
            }
            lq3 lq3VarA = jm5.a(lq3Var, false, (k82) obj12);
            Object objK10 = z92Var.K();
            Object obj13 = objK10;
            if (objK10 == obj3) {
                Object obj14 = th.n;
                z92Var.g0(obj14);
                obj13 = obj14;
            }
            final lq3 lq3VarY0 = qp2.d0(lq3VarA, (k82) obj13).y0(hj5Var2.d);
            b(ds3.e0(135148049, new o82() { // from class: com.aibrowser.runtime.e20
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj15, Object obj16) {
                    z92 z92Var2 = (z92) obj15;
                    int iIntValue = ((Integer) obj16).intValue();
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                        z20.a(yt0Var, lq3VarY0, z, hj5Var2.b, jc6Var, x03Var, jtVar, qe0.u, lw5Var, cs0Var, le5VarA, true, z92Var2, 100663296);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, 6);
            ed0Var2 = lw5Var;
            le5Var2 = le5VarA;
        } else {
            z92Var.Q();
            ed0Var2 = ed0Var;
            le5Var2 = le5Var;
        }
        final char c2 = c;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var, z, jc6Var, x03Var, jtVar, ed0Var2, i, c2, le5Var2, i2) { // from class: com.aibrowser.runtime.f20
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ boolean m;
                public final /* synthetic */ jc6 n;
                public final /* synthetic */ x03 o;
                public final /* synthetic */ jt p;
                public final /* synthetic */ ed0 q;
                public final /* synthetic */ int r;
                public final /* synthetic */ char s;
                public final /* synthetic */ le5 t;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj15, Object obj16) {
                    ((Integer) obj16).getClass();
                    int iZ = hw2.z(1572865);
                    g98.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (z92) obj15, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(1141174275);
        byte b = 1;
        if (z92Var.N(i & 1, (i & 3) != 2)) {
            zn1 zn1Var = ay0.r;
            boolean zF = z92Var.f((lc6) z92Var.j(zn1Var));
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new h20();
                z92Var.g0(objK);
            }
            b91.f(zn1Var.a((h20) objK), mv0Var, z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ta(mv0Var, i, b);
        }
    }

    public abstract d75 c(xi6 xi6Var, w43 w43Var);
}
