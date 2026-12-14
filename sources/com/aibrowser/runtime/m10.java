package com.aibrowser.runtime;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m10 extends kq3 implements z53, ym1, km5, ep4, oq3, ii4, m53, ib2, y22, n32, q32, r84, zd0 {
    public HashSet A;
    public jq3 y;
    public l10 z;

    @Override // com.aibrowser.runtime.y22
    public final void D(s32 s32Var) {
        jq3 jq3Var = this.y;
        rl2.b("onFocusEvent called on wrong node");
        ps4.w(jq3Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.ep4
    public final boolean D0() {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((hp4) ((dp4) jq3Var)).b().getClass();
        return true;
    }

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return nq8.d((w53) jq3Var, gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return nq8.a((w53) jq3Var, gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((hp4) ((dp4) jq3Var)).b().D();
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return nq8.b((w53) jq3Var, gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void N() {
        t60.D(this);
    }

    @Override // com.aibrowser.runtime.ii4
    public final Object O0(Object obj) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return (sl) jq3Var;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void P() {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((hp4) ((dp4) jq3Var)).b().getClass();
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        hm5 hm5VarN0 = ((im5) jq3Var).N0();
        um5Var.getClass();
        hm5 hm5Var = (hm5) um5Var;
        du3 du3Var = hm5Var.k;
        if (hm5VarN0.m) {
            hm5Var.m = true;
        }
        if (hm5VarN0.n) {
            hm5Var.n = true;
        }
        du3 du3Var2 = hm5VarN0.k;
        Object[] objArr = du3Var2.b;
        Object[] objArr2 = du3Var2.c;
        long[] jArr = du3Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        tm5 tm5Var = (tm5) obj;
                        if (!du3Var.b(tm5Var)) {
                            du3Var.n(tm5Var, obj2);
                        } else if (obj2 instanceof q2) {
                            Object objG = du3Var.g(tm5Var);
                            objG.getClass();
                            q2 q2Var = (q2) objG;
                            String str = q2Var.a;
                            if (str == null) {
                                str = ((q2) obj2).a;
                            }
                            w82 w82Var = q2Var.b;
                            if (w82Var == null) {
                                w82Var = ((q2) obj2).b;
                            }
                            du3Var.n(tm5Var, new q2(str, w82Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        e1(true);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        f1();
    }

    @Override // com.aibrowser.runtime.zd0
    public final wc1 a() {
        return t60.Q(this).I;
    }

    @Override // com.aibrowser.runtime.oq3
    public final dr8 a0() {
        l10 l10Var = this.z;
        return l10Var != null ? l10Var : nq1.a;
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((p44) jq3Var).d(qz3Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return ((w53) jq3Var).e(cm3Var, vl3Var, j);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    public final void e1(boolean z) {
        t46 t46Var;
        nq3 modifierLocalManager;
        tt3 tt3Var;
        tt3 tt3Var2;
        if (!this.x) {
            rl2.b("initializeModifier called on unattached node");
        }
        jq3 jq3Var = this.y;
        if ((this.m & 32) != 0 && (jq3Var instanceof pq3)) {
            pq3 pq3Var = (pq3) jq3Var;
            l10 l10Var = this.z;
            if (l10Var != null) {
                qq3 qq3Var = (qq3) pq3Var;
                px4 px4Var = ac1.a;
                if (l10Var.a(px4Var)) {
                    l10Var.c(qq3Var);
                    nq3 modifierLocalManager2 = ((sd) t60.R(this)).getModifierLocalManager();
                    tt3 tt3Var3 = modifierLocalManager2.b;
                    if (tt3Var3 == null) {
                        tt3Var3 = new tt3();
                        modifierLocalManager2.b = tt3Var3;
                    }
                    tt3Var3.a(this);
                    tt3 tt3Var4 = modifierLocalManager2.c;
                    if (tt3Var4 == null) {
                        tt3Var4 = new tt3();
                        modifierLocalManager2.c = tt3Var4;
                    }
                    tt3Var4.a(px4Var);
                    modifierLocalManager2.a();
                } else {
                    this.z = new l10(pq3Var);
                    t46Var = t60.Q(this).P.e;
                    t46Var.getClass();
                    if (t46Var.y) {
                        modifierLocalManager = ((sd) t60.R(this)).getModifierLocalManager();
                        px4 px4Var2 = ac1.a;
                        tt3Var = modifierLocalManager.b;
                        if (tt3Var == null) {
                            tt3Var = new tt3();
                            modifierLocalManager.b = tt3Var;
                        }
                        tt3Var.a(this);
                        tt3Var2 = modifierLocalManager.c;
                        if (tt3Var2 == null) {
                            tt3Var2 = new tt3();
                            modifierLocalManager.c = tt3Var2;
                        }
                        tt3Var2.a(px4Var2);
                        modifierLocalManager.a();
                    }
                }
            } else {
                this.z = new l10(pq3Var);
                t46Var = t60.Q(this).P.e;
                t46Var.getClass();
                if (t46Var.y) {
                    modifierLocalManager = ((sd) t60.R(this)).getModifierLocalManager();
                    px4 px4Var3 = ac1.a;
                    tt3Var = modifierLocalManager.b;
                    if (tt3Var == null) {
                        tt3Var = new tt3();
                        modifierLocalManager.b = tt3Var;
                    }
                    tt3Var.a(this);
                    tt3Var2 = modifierLocalManager.c;
                    if (tt3Var2 == null) {
                        tt3Var2 = new tt3();
                        modifierLocalManager.c = tt3Var2;
                    }
                    tt3Var2.a(px4Var3);
                    modifierLocalManager.a();
                }
            }
        }
        if ((this.m & 4) != 0 && !z) {
            t60.O(this, 2).g1();
        }
        if ((this.m & 2) != 0) {
            t46 t46Var2 = t60.Q(this).P.e;
            t46Var2.getClass();
            if (t46Var2.y) {
                qz3 qz3Var = this.r;
                qz3Var.getClass();
                ((b63) qz3Var).B1(this);
                n84 n84Var = qz3Var.d0;
                if (n84Var != null) {
                    ((vc2) n84Var).c();
                }
            }
            if (!z) {
                t60.O(this, 2).g1();
                t60.Q(this).F();
            }
        }
        if (jq3Var instanceof u35) {
            ((u35) jq3Var).h0(t60.Q(this));
        }
        if ((this.m & 256) != 0 && (jq3Var instanceof p44)) {
            t46 t46Var3 = t60.Q(this).P.e;
            t46Var3.getClass();
            if (t46Var3.y) {
                t60.Q(this).F();
            }
        }
        if ((this.m & 16) != 0 && (jq3Var instanceof dp4)) {
            ((hp4) ((dp4) jq3Var)).b().J(this.r);
        }
        if ((this.m & 8) != 0) {
            ((sd) t60.R(this)).y();
        }
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        if (this.y instanceof dp4) {
            J();
        }
    }

    public final void f1() {
        if (!this.x) {
            rl2.b("unInitializeModifier called on unattached node");
        }
        jq3 jq3Var = this.y;
        if ((this.m & 32) != 0 && (jq3Var instanceof pq3)) {
            nq3 modifierLocalManager = ((sd) t60.R(this)).getModifierLocalManager();
            px4 px4Var = ac1.a;
            tt3 tt3Var = modifierLocalManager.d;
            if (tt3Var == null) {
                tt3Var = new tt3();
                modifierLocalManager.d = tt3Var;
            }
            tt3Var.a(t60.Q(this));
            tt3 tt3Var2 = modifierLocalManager.e;
            if (tt3Var2 == null) {
                tt3Var2 = new tt3();
                modifierLocalManager.e = tt3Var2;
            }
            tt3Var2.a(px4Var);
            modifierLocalManager.a();
        }
        if ((this.m & 8) != 0) {
            ((sd) t60.R(this)).y();
        }
    }

    public final void g1() {
        if (this.x) {
            this.A.clear();
            s84 snapshotObserver = ((sd) t60.R(this)).getSnapshotObserver();
            snapshotObserver.a.d(this, pj6.a, new s6(this, (byte) 5));
        }
    }

    @Override // com.aibrowser.runtime.zd0
    public final p53 getLayoutDirection() {
        return t60.Q(this).J;
    }

    @Override // com.aibrowser.runtime.zd0
    public final long h() {
        return fo2.D(t60.O(this, 128).m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.aibrowser.runtime.oq3
    public final Object i() {
        jz3 jz3Var;
        HashSet hashSet = this.A;
        px4 px4Var = ms7.a;
        hashSet.add(px4Var);
        if (!this.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var = this.k.o;
        i63 i63VarQ = t60.Q(this);
        while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 32) != 0) {
                while (kq3Var != null) {
                    if ((kq3Var.m & 32) != 0) {
                        ?? M = kq3Var;
                        ?? nu3Var = 0;
                        while (M != 0) {
                            if (M instanceof oq3) {
                                oq3 oq3Var = (oq3) M;
                                if (oq3Var.a0().a(px4Var)) {
                                    return oq3Var.a0().b(px4Var);
                                }
                            } else if ((M.m & 32) != 0 && (M instanceof ic1)) {
                                kq3 kq3Var2 = ((ic1) M).z;
                                int i = 0;
                                M = M;
                                nu3Var = nu3Var;
                                while (kq3Var2 != null) {
                                    if ((kq3Var2.m & 32) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nu3Var = nu3Var;
                                            M = kq3Var2;
                                        } else {
                                            if (nu3Var == 0) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (M != 0) {
                                                nu3Var.b(M);
                                                M = 0;
                                            }
                                            nu3Var.b(kq3Var2);
                                        }
                                    }
                                    kq3Var2 = kq3Var2.p;
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                if (i == 1) {
                                }
                            }
                            M = t60.M(nu3Var);
                        }
                    }
                    kq3Var = kq3Var.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
        return px4Var.a.a();
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((mk2) ((xm1) jq3Var)).a(k63Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        return nq8.c((w53) jq3Var, gj3Var, vl3Var, i);
    }

    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        jq3 jq3Var = this.y;
        jq3Var.getClass();
        ((hp4) ((dp4) jq3Var)).b().F(to4Var, uo4Var);
    }

    @Override // com.aibrowser.runtime.n32
    public final void r(l32 l32Var) {
        jq3 jq3Var = this.y;
        rl2.b("applyFocusProperties called on wrong node");
        ps4.w(jq3Var);
        throw null;
    }

    public final String toString() {
        return this.y.toString();
    }

    @Override // com.aibrowser.runtime.r84
    public final boolean z() {
        return this.x;
    }

    @Override // com.aibrowser.runtime.m53, com.aibrowser.runtime.dm3
    public final void b(long j) {
    }

    @Override // com.aibrowser.runtime.m53
    public final void j0(o53 o53Var) {
    }
}
