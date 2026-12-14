package com.aibrowser.runtime;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class w32 extends kq3 implements ux0, d24, oq3, xm6, hc1 {
    public boolean A;
    public boolean B;
    public final int C;
    public tb5 D;
    public final boolean y;
    public final o82 z;

    public w32(int i, o82 o82Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        o82Var = (i2 & 4) != 0 ? null : o82Var;
        this.y = z;
        this.z = o82Var;
        this.C = i;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        k32 k32Var;
        int iOrdinal = j1().ordinal();
        if (iOrdinal == 0) {
            k32Var = (k32) ((sd) t60.R(this)).getFocusOwner();
            k32Var.b(8, true, false);
            if (this.y) {
                k32Var.a.C();
            }
            k32Var.d.a();
        } else if (iOrdinal == 1) {
            h32 focusOwner = ((sd) t60.R(this)).getFocusOwner();
            w32 w32VarB = oj8.b(this);
            if (w32VarB != null && w32VarB.y) {
                k32 k32Var2 = (k32) focusOwner;
                k32Var2.a.C();
                k32Var2.d.a();
            }
        } else if (iOrdinal == 2) {
            k32Var = (k32) ((sd) t60.R(this)).getFocusOwner();
            k32Var.b(8, true, false);
            if (this.y) {
                k32Var.a.C();
            }
            k32Var.d.a();
        } else if (iOrdinal != 3) {
            lw.q();
            return;
        }
        tb5 tb5Var = this.D;
        if (tb5Var != null) {
            ((kr) tb5Var).M();
        }
        this.D = null;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        if (j1().b()) {
            ((k32) ((sd) t60.R(this)).getFocusOwner()).b(8, true, true);
        }
    }

    public final boolean e1(int i) {
        int iOrdinal = mj8.c(this, i).ordinal();
        if (iOrdinal == 0) {
            return mj8.d(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        lw.q();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void f1(s32 s32Var, s32 s32Var2) {
        jz3 jz3Var;
        o82 o82Var;
        k32 k32Var = (k32) ((sd) t60.R(this)).getFocusOwner();
        w32 w32VarF = k32Var.f();
        if (!s32Var.equals(s32Var2) && (o82Var = this.z) != null) {
            o82Var.invoke(s32Var, s32Var2);
        }
        kq3 kq3Var = this.k;
        if (!kq3Var.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var2 = this.k;
        i63 i63VarQ = t60.Q(this);
        while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 5120) != 0) {
                while (kq3Var2 != null) {
                    int i = kq3Var2.m;
                    if ((i & 5120) != 0) {
                        if (kq3Var2 != kq3Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? M = kq3Var2;
                            ?? nu3Var = 0;
                            while (M != 0) {
                                if (M instanceof y22) {
                                    y22 y22Var = (y22) M;
                                    if (w32VarF == k32Var.f()) {
                                        y22Var.D(s32Var2);
                                    }
                                } else if ((M.m & 4096) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var3 = ((ic1) M).z;
                                    int i2 = 0;
                                    M = M;
                                    nu3Var = nu3Var;
                                    while (kq3Var3 != null) {
                                        if ((kq3Var3.m & 4096) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nu3Var = nu3Var;
                                                M = kq3Var3;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var3);
                                            }
                                        }
                                        kq3Var3 = kq3Var3.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                    }
                    kq3Var2 = kq3Var2.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var2 = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final m32 g1() {
        boolean z;
        jz3 jz3Var;
        m32 m32Var = new m32();
        int i = this.C;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((im2) ((km2) ((jm2) t60.s(this, ay0.m))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                lw.r("Unknown Focusability");
                return null;
            }
            z = false;
        }
        m32Var.d(z);
        kq3 kq3Var = this.k;
        if (!kq3Var.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var2 = this.k;
        i63 i63VarQ = t60.Q(this);
        loop0: while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 3072) != 0) {
                while (kq3Var2 != null) {
                    int i2 = kq3Var2.m;
                    if ((i2 & 3072) != 0) {
                        if (kq3Var2 != kq3Var && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? nu3Var = 0;
                            ?? M = kq3Var2;
                            while (M != 0) {
                                if (M instanceof n32) {
                                    ((n32) M).r(m32Var);
                                } else if ((M.m & 2048) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var3 = ((ic1) M).z;
                                    int i3 = 0;
                                    while (kq3Var3 != null) {
                                        if ((kq3Var3.m & 2048) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                M = M;
                                                nu3Var = nu3Var;
                                                nu3Var = nu3Var;
                                                M = kq3Var3;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var3);
                                            }
                                        } else {
                                            M = M;
                                            nu3Var = nu3Var;
                                        }
                                        kq3Var3 = kq3Var3.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i3 == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                    }
                    kq3Var2 = kq3Var2.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var2 = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
        return m32Var;
    }

    public final c15 h1(o53 o53Var) {
        c15 c15VarF = g1().f();
        if (c15VarF != pm8.p) {
            return o53Var == null ? c15VarF : c15VarF.k(o53Var.f(t60.P(this), 0L));
        }
        return o53Var != null ? o53Var.g(t60.P(this), false) : fo2.c(0L, fo2.D(t60.P(this).m));
    }

    public final r93 i1() {
        jz3 jz3Var;
        Object obj;
        if (!this.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var = this.k.o;
        i63 i63VarQ = t60.Q(this);
        loop0: while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 8388640) != 0) {
                while (kq3Var != null) {
                    int i = kq3Var.m;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(kq3Var instanceof r93)) {
                                if (kq3Var instanceof ic1) {
                                    kq3Var = null;
                                    for (kq3 kq3Var2 = ((ic1) kq3Var).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if (kq3Var2 instanceof r93) {
                                            kq3Var = kq3Var2;
                                        }
                                    }
                                } else {
                                    kq3Var = null;
                                }
                            }
                            r93 r93Var = (r93) kq3Var;
                            if (r93Var != null) {
                                return r93Var;
                            }
                        } else if ((i & 32) == 0) {
                            continue;
                        } else {
                            if (kq3Var instanceof oq3) {
                                obj = kq3Var;
                            } else if (kq3Var instanceof ic1) {
                                obj = null;
                                for (kq3 kq3Var3 = ((ic1) kq3Var).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if (kq3Var3 instanceof oq3) {
                                        obj = kq3Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            oq3 oq3Var = (oq3) obj;
                            if (oq3Var != null) {
                                dr8 dr8VarA0 = oq3Var.a0();
                                px4 px4Var = ok7.a;
                                if (dr8VarA0.a(px4Var)) {
                                    return (r93) oq3Var.a0().b(px4Var);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    kq3Var = kq3Var.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
        return null;
    }

    public final s32 j1() {
        w32 w32VarF;
        jz3 jz3Var;
        boolean z = this.x;
        s32 s32Var = s32.m;
        if (!z || (w32VarF = ((k32) ((sd) t60.R(this)).getFocusOwner()).f()) == null) {
            return s32Var;
        }
        if (this == w32VarF) {
            return s32.k;
        }
        if (w32VarF.x) {
            if (!w32VarF.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var = w32VarF.k.o;
            i63 i63VarQ = t60.Q(w32VarF);
            while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 1024) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 1024) != 0) {
                            kq3 kq3VarM = kq3Var;
                            nu3 nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof w32) {
                                    if (this == ((w32) kq3VarM)) {
                                        return s32.l;
                                    }
                                } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                    int i = 0;
                                    for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if ((kq3Var2.m & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                kq3VarM = kq3Var2;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var = kq3Var.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
            }
        }
        return s32Var;
    }

    public final void k1() {
        int iOrdinal = j1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                lw.q();
                return;
            }
        }
        m15 m15Var = new m15();
        fo2.z(this, new f8(m15Var, this, (byte) 24));
        Object obj = m15Var.k;
        if (obj == null) {
            qp2.m0("focusProperties");
            throw null;
        }
        if (((l32) obj).b()) {
            return;
        }
        ((k32) ((sd) t60.R(this)).getFocusOwner()).b(8, true, true);
    }

    public final boolean l1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return g1().b() ? e1(i) : c98.f(this, i, new fd(i, (byte) 4));
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        k1();
    }

    @Override // com.aibrowser.runtime.xm6
    public final void R0() {
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
    }
}
