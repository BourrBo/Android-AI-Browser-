package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class by3 extends kq3 implements dh6, ux3 {
    public by3 A;
    public final String B;
    public ux3 y;
    public xx3 z;

    public by3(ux3 ux3Var, xx3 xx3Var) {
        this.y = ux3Var;
        this.z = xx3Var == null ? new xx3() : xx3Var;
        this.B = "com.aibrowser.runtime.by3";
    }

    @Override // com.aibrowser.runtime.ux3
    public final long A0(int i, long j, long j2) {
        long jA0 = this.y.A0(i, j, j2);
        by3 by3VarF1 = this.x ? f1() : null;
        return c34.f(jA0, by3VarF1 != null ? by3VarF1.A0(i, c34.f(j, jA0), c34.e(j2, jA0)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 == r5) goto L27;
     */
    @Override // com.aibrowser.runtime.ux3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q(long r7, com.aibrowser.runtime.g11 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.aibrowser.runtime.ay3
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.ay3 r0 = (com.aibrowser.runtime.ay3) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L1a
        L13:
            com.aibrowser.runtime.ay3 r0 = new com.aibrowser.runtime.ay3
            com.aibrowser.runtime.h11 r9 = (com.aibrowser.runtime.h11) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.l
            int r1 = r0.n
            r2 = 0
            r3 = 2
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r6 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L6e
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r2
        L35:
            long r7 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L53
        L3b:
            com.aibrowser.runtime.et2.M(r9)
            boolean r9 = r6.x
            if (r9 == 0) goto L46
            com.aibrowser.runtime.by3 r2 = r6.f1()
        L46:
            if (r2 == 0) goto L5a
            r0.k = r7
            r0.n = r4
            java.lang.Object r9 = r2.Q(r7, r0)
            if (r9 != r5) goto L53
            goto L6c
        L53:
            com.aibrowser.runtime.sq6 r9 = (com.aibrowser.runtime.sq6) r9
            long r1 = r9.j()
            goto L5c
        L5a:
            r1 = 0
        L5c:
            com.aibrowser.runtime.ux3 r6 = r6.y
            long r7 = com.aibrowser.runtime.sq6.f(r7, r1)
            r0.k = r1
            r0.n = r3
            java.lang.Object r9 = r6.Q(r7, r0)
            if (r9 != r5) goto L6d
        L6c:
            return r5
        L6d:
            r6 = r1
        L6e:
            com.aibrowser.runtime.sq6 r9 = (com.aibrowser.runtime.sq6) r9
            long r8 = r9.j()
            long r6 = com.aibrowser.runtime.sq6.g(r6, r8)
            com.aibrowser.runtime.sq6 r6 = com.aibrowser.runtime.sq6.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.by3.Q(long, com.aibrowser.runtime.g11):java.lang.Object");
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        xx3 xx3Var = this.z;
        xx3Var.a = this;
        xx3Var.b = null;
        this.A = null;
        xx3Var.c = new ai(this, (byte) 20);
        xx3Var.d = S0();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        m15 m15Var = new m15();
        fo2.F(this, new jw3(m15Var, (byte) 1));
        by3 by3Var = (by3) ((dh6) m15Var.k);
        this.A = by3Var;
        xx3 xx3Var = this.z;
        xx3Var.b = by3Var;
        if (xx3Var.a == this) {
            xx3Var.a = null;
            xx3Var.d = null;
            xx3Var.c = t60.G;
        }
    }

    @Override // com.aibrowser.runtime.ux3
    public final long d0(long j, int i) {
        by3 by3VarF1 = this.x ? f1() : null;
        long jD0 = by3VarF1 != null ? by3VarF1.d0(j, i) : 0L;
        return c34.f(jD0, this.y.d0(c34.e(j, jD0), i));
    }

    public final d31 e1() {
        by3 by3VarF1 = f1();
        d31 d31VarE1 = by3VarF1 != null ? by3VarF1.e1() : null;
        if (d31VarE1 != null && qp2.R(d31VarE1)) {
            return d31VarE1;
        }
        d31 d31Var = this.z.d;
        if (d31Var != null) {
            return d31Var;
        }
        lw.r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final by3 f1() {
        jz3 jz3Var;
        dh6 dh6Var = null;
        if (!this.x) {
            return null;
        }
        if (!this.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var = this.k.o;
        i63 i63VarQ = t60.Q(this);
        loop0: while (i63VarQ != null) {
            if ((i63VarQ.P.f.n & 262144) != 0) {
                while (kq3Var != null) {
                    if ((kq3Var.m & 262144) != 0) {
                        kq3 kq3VarM = kq3Var;
                        nu3 nu3Var = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof dh6) {
                                dh6 dh6Var2 = (dh6) kq3VarM;
                                if (qp2.o(this.B, dh6Var2.q()) && by3.class == dh6Var2.getClass()) {
                                    dh6Var = dh6Var2;
                                    break loop0;
                                }
                            }
                            if ((kq3VarM.m & 262144) != 0 && (kq3VarM instanceof ic1)) {
                                int i = 0;
                                for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                    if ((kq3Var2.m & 262144) != 0) {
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
        return (by3) dh6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.aibrowser.runtime.ux3
    public final Object k0(long j, long j2, g11 g11Var) {
        zx3 zx3Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (g11Var instanceof zx3) {
            zx3Var = (zx3) g11Var;
            int i = zx3Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                zx3Var.o = i - Integer.MIN_VALUE;
            } else {
                zx3Var = new zx3(this, (h11) g11Var);
            }
        } else {
            zx3Var = new zx3(this, (h11) g11Var);
        }
        zx3 zx3Var2 = zx3Var;
        Object objK0 = zx3Var2.m;
        int i2 = zx3Var2.o;
        by3 by3VarF1 = null;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objK0);
            ux3 ux3Var = this.y;
            zx3Var2.k = j;
            zx3Var2.l = j2;
            zx3Var2.o = 1;
            objK0 = ux3Var.k0(j, j2, zx3Var2);
            if (objK0 != e31Var) {
                j3 = j;
                j4 = j2;
            }
            return e31Var;
        }
        if (i2 == 1) {
            j4 = zx3Var2.l;
            j3 = zx3Var2.k;
            et2.M(objK0);
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = zx3Var2.k;
            et2.M(objK0);
        }
        j6 = ((sq6) objK0).j();
        j5 = j7;
        return sq6.a(sq6.g(j5, j6));
        j5 = ((sq6) objK0).j();
        boolean z = this.x;
        if (!z) {
            by3VarF1 = this.A;
        } else if (z) {
            by3VarF1 = f1();
        }
        if (by3VarF1 != null) {
            long jG = sq6.g(j3, j5);
            long jF = sq6.f(j4, j5);
            zx3Var2.k = j5;
            zx3Var2.o = 2;
            objK0 = by3VarF1.k0(jG, jF, zx3Var2);
            if (objK0 != e31Var) {
                j7 = j5;
                j6 = ((sq6) objK0).j();
                j5 = j7;
            }
            return e31Var;
        }
        j6 = 0;
        return sq6.a(sq6.g(j5, j6));
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return this.B;
    }
}
