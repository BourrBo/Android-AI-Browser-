package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sw1 implements p82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ w82 n;
    public final /* synthetic */ Object o;

    public /* synthetic */ sw1(z72 z72Var, boolean z, mo5 mo5Var, boolean z2) {
        this.n = z72Var;
        this.l = z;
        this.o = mo5Var;
        this.m = z2;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xx0 xx0Var = i63.c0;
        Object obj4 = this.o;
        w82 w82Var = this.n;
        switch (b) {
            case 0:
                k82 k82Var = (k82) w82Var;
                r90 r90Var = (r90) obj4;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarW = ds3.W(qt5.a, 16.0f);
                    la5 la5VarA = ka5.a(new pw(12.0f, new lw((byte) 0)), lr0.u, z92Var, 54);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var, la5VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var, numValueOf);
                    qu2.F(z92Var);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var, lq3VarD0);
                    y63 y63Var = new y63(1.0f, true);
                    gt0 gt0VarA = et0.a(new pw(6.0f, new lw((byte) 0)), lr0.x, z92Var, 6);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    lq3 lq3VarD1 = he.d0(z92Var, y63Var);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, gt0VarA);
                    qu2.M(tv0Var2, z92Var, zl4VarL2);
                    ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD1);
                    String str = r90Var.b;
                    zn1 zn1Var = bl6.a;
                    mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).h, z92Var, 0, 0, 131070);
                    mb6.b(r90Var.c, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    mb6.b(ao2.C(R.string.extensions_scope, new Object[]{"HTTPS pages (protocol guarded)"}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).l, z92Var, 0, 0, 131070);
                    mb6.b(ao2.C(R.string.extensions_version, new Object[]{"1.0.0"}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).o, z92Var, 0, 0, 131070);
                    z92Var.p(true);
                    j36.a(this.l, k82Var, null, this.m, null, z92Var, 0, 108);
                    z92Var.p(true);
                }
                break;
            default:
                z72 z72Var = (z72) w82Var;
                mo5 mo5Var = (mo5) obj4;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    boolean z = this.l;
                    y75.a(z72Var, null, !z, null, null, null, null, null, ds3.e0(452400376, new cu((byte) 3, z), z92Var2), z92Var2, 805306368, 506);
                    y75.l(mo5Var.e, null, false, null, null, null, pj6.m, z92Var2, 805306368, 510);
                    y75.l(mo5Var.f, null, false, null, null, null, pj6.n, z92Var2, 805306368, 510);
                    y75.l(mo5Var.g, null, false, null, null, null, pj6.o, z92Var2, 805306368, 510);
                    y75.l(mo5Var.k, null, false, null, null, null, pj6.p, z92Var2, 805306368, 510);
                    hm7.a(null, 0.0f, 0L, z92Var2, 0, 7);
                    String strB = ao2.B(R.string.settings_backup_and_restore, z92Var2);
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var2)).i, z92Var2, 0, 0, 131070);
                    mb6.b(ao2.B(R.string.settings_backup_description, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var2)).l, z92Var2, 0, 0, 131070);
                    la5 la5VarA2 = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var2, 6);
                    int iHashCode3 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL3 = z92Var2.l();
                    lq3 lq3VarD2 = he.d0(z92Var2, iq3.k);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, la5VarA2);
                    qu2.M(wz7.o, z92Var2, zl4VarL3);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode3));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD2);
                    z72 z72Var2 = mo5Var.i;
                    boolean z2 = !this.m;
                    y75.a(z72Var2, null, z2, null, null, null, null, null, pj6.q, z92Var2, 805306368, 506);
                    y75.l(mo5Var.j, null, z2, null, null, null, pj6.r, z92Var2, 805306368, 506);
                    z92Var2.p(true);
                    hm7.a(null, 0.0f, 0L, z92Var2, 0, 7);
                    y75.l(mo5Var.c, null, false, null, null, null, pj6.s, z92Var2, 805306368, 510);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ sw1(boolean z, k82 k82Var, boolean z2, r90 r90Var) {
        this.l = z;
        this.n = k82Var;
        this.m = z2;
        this.o = r90Var;
    }
}
