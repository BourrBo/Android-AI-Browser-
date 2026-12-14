package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class h21 implements am3 {
    public final /* synthetic */ uc3 a;
    public final /* synthetic */ y96 b;
    public final /* synthetic */ hv6 c;
    public final /* synthetic */ d31 d;
    public final /* synthetic */ k82 e;
    public final /* synthetic */ bb6 f;
    public final /* synthetic */ k34 g;
    public final /* synthetic */ wc1 h;
    public final /* synthetic */ t70 i;
    public final /* synthetic */ int j;

    public h21(uc3 uc3Var, y96 y96Var, hv6 hv6Var, d31 d31Var, k82 k82Var, bb6 bb6Var, k34 k34Var, wc1 wc1Var, t70 t70Var, int i) {
        this.a = uc3Var;
        this.b = y96Var;
        this.c = hv6Var;
        this.d = d31Var;
        this.e = k82Var;
        this.f = bb6Var;
        this.g = k34Var;
        this.h = wc1Var;
        this.i = t70Var;
        this.j = i;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        uc3 uc3Var = this.a;
        uc3Var.a.a(jp2Var.getLayoutDirection());
        s00 s00Var = uc3Var.a.g;
        if (s00Var != null) {
            return fo2.i(s00Var.c());
        }
        lw.r("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0294  */
    /* JADX WARN: Code duplicated, block: B:98:0x029a  */
    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        pb6 pb6Var;
        int iJ;
        s00 s00Var;
        pb6 pb6Var2;
        pb6 pb6Var3;
        s00 s00Var2;
        h21 h21Var;
        uc3 uc3Var;
        uc3 uc3Var2 = this.a;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            qb6 qb6VarD = uc3Var2.d();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            pb6 pb6Var4 = qb6VarD != null ? qb6VarD.a : null;
            f76 f76Var = uc3Var2.a;
            p53 layoutDirection = cm3Var.getLayoutDirection();
            boolean z = f76Var.c;
            int iO = Integer.MAX_VALUE;
            if (pb6Var4 != null) {
                hs3 hs3Var = pb6Var4.b;
                ob6 ob6Var = pb6Var4.a;
                an anVar = f76Var.a;
                jc6 jc6Var = f76Var.b;
                List list2 = f76Var.f;
                wc1 wc1Var = f76Var.d;
                g42 g42Var = f76Var.e;
                if (hs3Var.a.a()) {
                    pb6Var = pb6Var4;
                } else {
                    an anVar2 = ob6Var.a;
                    pb6 pb6Var5 = pb6Var4;
                    long j2 = ob6Var.j;
                    if (qp2.o(anVar2, anVar) && ob6Var.b.c(jc6Var) && qp2.o(ob6Var.c, list2) && ob6Var.d == Integer.MAX_VALUE && ob6Var.e == z && ob6Var.f == 1 && qp2.o(ob6Var.g, wc1Var) && ob6Var.h == layoutDirection && qp2.o(ob6Var.i, g42Var) && tz0.j(j) == tz0.j(j2) && (!z || (tz0.h(j) == tz0.h(j2) && tz0.g(j) == tz0.g(j2)))) {
                        pb6Var3 = new pb6(new ob6(ob6Var.a, f76Var.b, ob6Var.c, ob6Var.d, ob6Var.e, ob6Var.f, ob6Var.g, ob6Var.h, ob6Var.i, j), hs3Var, uz0.d(j, (((long) fo2.i(hs3Var.e)) & 4294967295L) | (((long) fo2.i(hs3Var.d)) << 32)));
                        pb6Var2 = pb6Var5;
                    } else {
                        pb6Var = pb6Var5;
                    }
                }
                f76Var.a(layoutDirection);
                iJ = tz0.j(j);
                if (z && tz0.d(j)) {
                    iO = tz0.h(j);
                }
                if (iJ != iO) {
                    s00Var2 = f76Var.g;
                    if (s00Var2 != null) {
                        lw.r("layoutIntrinsics must be called first");
                        return null;
                    }
                    iO = et2.o(fo2.i(s00Var2.c()), iJ, iO);
                }
                s00Var = f76Var.g;
                if (s00Var != null) {
                    lw.r("layoutIntrinsics must be called first");
                    return null;
                }
                hs3 hs3Var2 = new hs3(s00Var, rl3.G(0, iO, 0, tz0.g(j)), Integer.MAX_VALUE, 1);
                pb6Var2 = pb6Var;
                pb6Var3 = new pb6(new ob6(f76Var.a, f76Var.b, f76Var.f, Integer.MAX_VALUE, f76Var.c, 1, f76Var.d, layoutDirection, f76Var.e, j), hs3Var2, uz0.d(j, (((long) fo2.i(hs3Var2.d)) << 32) | (((long) fo2.i(hs3Var2.e)) & 4294967295L)));
            } else {
                pb6Var = pb6Var4;
                f76Var.a(layoutDirection);
                iJ = tz0.j(j);
                if (z) {
                    iO = tz0.h(j);
                }
                if (iJ != iO) {
                    s00Var2 = f76Var.g;
                    if (s00Var2 != null) {
                        lw.r("layoutIntrinsics must be called first");
                        return null;
                    }
                    iO = et2.o(fo2.i(s00Var2.c()), iJ, iO);
                }
                s00Var = f76Var.g;
                if (s00Var != null) {
                    lw.r("layoutIntrinsics must be called first");
                    return null;
                }
                hs3 hs3Var3 = new hs3(s00Var, rl3.G(0, iO, 0, tz0.g(j)), Integer.MAX_VALUE, 1);
                pb6Var2 = pb6Var;
                pb6Var3 = new pb6(new ob6(f76Var.a, f76Var.b, f76Var.f, Integer.MAX_VALUE, f76Var.c, 1, f76Var.d, layoutDirection, f76Var.e, j), hs3Var3, uz0.d(j, (((long) fo2.i(hs3Var3.d)) << 32) | (((long) fo2.i(hs3Var3.e)) & 4294967295L)));
            }
            long j3 = pb6Var3.c;
            Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            hs3 hs3Var4 = pb6Var3.b;
            hs3Var4.a.a();
            pb6 pb6Var6 = pb6Var2;
            if (qp2.o(pb6Var6, pb6Var3)) {
                h21Var = this;
                uc3Var = uc3Var2;
            } else {
                uc3Var = uc3Var2;
                uc3Var.i.setValue(new qb6(pb6Var3, qb6VarD != 0 ? qb6VarD.c : null));
                uc3Var.p = false;
                h21Var = this;
                y96 y96Var = h21Var.b;
                if (y96Var.i() && y96Var.h() && ((hc3) h21Var.c).a() && zb6.d(((zb6) uc3Var.A.getValue()).a) && zb6.d(((zb6) uc3Var.B.getValue()).a) && uc3Var.b()) {
                    if (!qp2.o(pb6Var6 != null ? pb6Var6.a.a : null, pb6Var3.a.a)) {
                        qp2.U(h21Var.d, null, null, new w(y96Var, h21Var.i, null, (byte) 26), 3);
                    }
                }
                h21Var.e.A(pb6Var3);
                pj6.o0(uc3Var, h21Var.f, h21Var.g);
            }
            uc3Var.g.setValue(new vk1(h21Var.h.S(h21Var.j == 1 ? fo2.i(hs3Var4.b(0)) : 0)));
            return cm3Var.Z(iIntValue, iIntValue2, il3.U(new gh4(fb.a, Integer.valueOf(Math.round(pb6Var3.d))), new gh4(fb.b, Integer.valueOf(Math.round(pb6Var3.e)))), new t4((byte) 18));
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }
}
