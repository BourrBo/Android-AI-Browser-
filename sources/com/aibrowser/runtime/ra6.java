package com.aibrowser.runtime;

import android.content.ClipDescription;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ra6 {
    public final bg6 a;
    public final rb6 b;
    public wc1 c;
    public boolean d;
    public final ve6 e;
    public final d31 f;
    public final fo4 g;
    public fr0 h;
    public boolean i;
    public boolean j;
    public wd2 k;
    public z72 m;
    public z72 n;
    public final hi4 s;
    public final hi4 t;
    public final hi4 u;
    public qs5 v;
    public int w;
    public at4 x;
    public final pd1 y;
    public final qh0 z;
    public final hi4 l = ip2.A(Boolean.TRUE);
    public final hi4 o = ip2.A(new c34(9205357640488583168L));
    public final hi4 p = ip2.A(new c34(9205357640488583168L));
    public final hi4 q = ip2.A(null);
    public final hi4 r = ip2.A(ga6.k);

    public ra6(bg6 bg6Var, rb6 rb6Var, wc1 wc1Var, boolean z, boolean z2, ve6 ve6Var, d31 d31Var, fo4 fo4Var, fr0 fr0Var) {
        this.a = bg6Var;
        this.b = rb6Var;
        this.c = wc1Var;
        this.d = z2;
        this.e = ve6Var;
        this.f = d31Var;
        this.g = fo4Var;
        this.h = fr0Var;
        this.j = z;
        Boolean bool = Boolean.FALSE;
        this.s = ip2.A(bool);
        this.t = ip2.A(nc6.k);
        this.u = ip2.A(bool);
        this.w = -1;
        this.y = zv5.b(new m20(this, (byte) 3));
        this.z = new qh0(this.h);
    }

    public static final void f(l15 l15Var, l15 l15Var2, ra6 ra6Var) {
        if ((l15Var.k & 9223372034707292159L) != 9205357640488583168L) {
            l15Var.k = 9205357640488583168L;
            l15Var2.k = 9205357640488583168L;
            ra6Var.b();
        }
    }

    public static final void h(l15 l15Var, l15 l15Var2, ra6 ra6Var) {
        if ((l15Var.k & 9223372034707292159L) != 9205357640488583168L) {
            ra6Var.b();
            l15Var.k = 9205357640488583168L;
            l15Var2.k = 0L;
            ra6Var.w = -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(h11 h11Var) {
        qa6 qa6Var;
        c76 c76Var;
        vx5 vx5Var;
        c76 c76Var2;
        vx5 vx5Var2;
        if (h11Var instanceof qa6) {
            qa6Var = (qa6) h11Var;
            int i = qa6Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                qa6Var.m = i - Integer.MIN_VALUE;
            } else {
                qa6Var = new qa6(this, h11Var);
            }
        } else {
            qa6Var = new qa6(this, h11Var);
        }
        Object objE = qa6Var.k;
        int i2 = qa6Var.m;
        ve6 ve6Var = this.e;
        nc6 nc6Var = nc6.k;
        hi4 hi4Var = this.t;
        try {
            if (i2 == 0) {
                et2.M(objE);
                tu tuVar = new tu((byte) 17, null, this);
                qa6Var.m = 1;
                objE = qp2.E(tuVar, qa6Var);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(objE);
            }
            y(false);
            if (((nc6) hi4Var.getValue()) != nc6Var && (c76Var2 = ve6Var.a) != null && (vx5Var2 = c76Var2.E) != null) {
                vx5Var2.a(null);
                c76Var2.E = null;
            }
            return nm6.a;
        } catch (Throwable th) {
            y(false);
            if (((nc6) hi4Var.getValue()) != nc6Var && (c76Var = ve6Var.a) != null && (vx5Var = c76Var.E) != null) {
                vx5Var.a(null);
                c76Var.E = null;
            }
            throw th;
        }
    }

    public final nm6 B() {
        ClipDescription primaryClipDescription;
        qh0 qh0Var = this.z;
        fr0 fr0Var = (fr0) qh0Var.c;
        boolean z = false;
        if (l68.a(fr0Var).hasPrimaryClip() && (primaryClipDescription = l68.a(fr0Var).getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
            z = true;
        }
        qh0Var.b = z;
        return nm6.a;
    }

    public final void C(kd2 kd2Var, long j) {
        this.q.setValue(kd2Var);
        this.p.setValue(new c34(j));
    }

    public final long D(l76 l76Var, int i, int i2, boolean z, rk5 rk5Var, boolean z2, boolean z3, xd2 xd2Var) {
        long jD;
        wd2 wd2Var;
        long j = l76Var.n;
        zb6 zb6Var = new zb6(j);
        if (z3 || (!z2 && zb6.d(j))) {
            zb6Var = null;
        }
        pb6 pb6VarC = this.b.c();
        if (pb6VarC == null) {
            jD = zb6.b;
        } else if (zb6Var == null && qp2.o(rk5Var, lr0.K)) {
            jD = fo2.d(i, i2);
        } else {
            qs5 qs5VarC = au7.c(pb6VarC, i, i2, this.w, zb6Var != null ? zb6Var.a : zb6.b, zb6Var == null, z);
            if (zb6Var == null || qs5VarC.f(this.v)) {
                qk5 qk5VarA = rk5Var.a(qs5VarC);
                jD = fo2.d(qk5VarA.a.b, qk5VarA.b.b);
                this.v = qs5VarC;
                this.w = z ? i : i2;
            } else {
                jD = zb6Var.a;
            }
        }
        if (xd2Var != null && ((zb6.g(jD) != zb6.g(j) || zb6.f(jD) != zb6.f(j)) && (wd2Var = this.k) != null)) {
            ((tn4) wd2Var).a(xd2Var.a);
        }
        return jD;
    }

    public final c15 a(pb6 pb6Var, l76 l76Var) {
        float f;
        if (!zb6.d(l76Var.n)) {
            return c15.e;
        }
        c15 c15VarC = pb6Var.c((int) (l76Var.n >> 32));
        float fFloor = (float) Math.floor(this.c.m0(2.0f));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        if (pb6Var.a.h == p53.k) {
            f = (fFloor / 2.0f) + c15VarC.a;
        } else {
            f = c15VarC.c - (fFloor / 2.0f);
        }
        float f2 = fFloor / 2.0f;
        float f3 = ((int) (pb6Var.c >> 32)) - f2;
        if (f > f3) {
            f = f3;
        }
        if (f < f2) {
            f = f2;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
        return new c15(fFloor2 - f2, c15VarC.b, fFloor2 + f2, c15VarC.d);
    }

    public final void b() {
        this.q.setValue(null);
        this.p.setValue(new c34(9205357640488583168L));
        this.o.setValue(new c34(9205357640488583168L));
    }

    public final nm6 c(boolean z, x26 x26Var) {
        an anVar;
        bg6 bg6Var = this.a;
        if (zb6.d(bg6Var.d().n) || this.d) {
            anVar = null;
        } else {
            l76 l76VarD = bg6Var.d();
            anVar = new an(l76VarD.m.subSequence(zb6.g(l76VarD.n), zb6.f(l76VarD.n)).toString());
            if (z) {
                bg6Var.a();
            }
        }
        nm6 nm6Var = nm6.a;
        if (anVar == null) {
            return nm6Var;
        }
        ((zc) this.h).a(bd8.b(anVar));
        return nm6Var;
    }

    public final nm6 d(x26 x26Var) {
        an anVar;
        bg6 bg6Var = this.a;
        if (zb6.d(bg6Var.d().n) || !n() || this.d) {
            anVar = null;
        } else {
            l76 l76VarD = bg6Var.d();
            anVar = new an(l76VarD.m.subSequence(zb6.g(l76VarD.n), zb6.f(l76VarD.n)).toString());
            bg6Var.c(false);
        }
        nm6 nm6Var = nm6.a;
        if (anVar == null) {
            return nm6Var;
        }
        ((zc) this.h).a(bd8.b(anVar));
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(fp4 fp4Var, h11 h11Var) throws Throwable {
        ja6 ja6Var;
        l15 l15Var;
        Throwable th;
        l15 l15Var2;
        if (h11Var instanceof ja6) {
            ja6Var = (ja6) h11Var;
            int i = ja6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja6Var.o = i - Integer.MIN_VALUE;
            } else {
                ja6Var = new ja6(this, h11Var);
            }
        } else {
            ja6Var = new ja6(this, h11Var);
        }
        ja6 ja6Var2 = ja6Var;
        Object obj = ja6Var2.m;
        int i2 = ja6Var2.o;
        byte b = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l15Var2 = ja6Var2.l;
            l15Var = ja6Var2.k;
            try {
                et2.M(obj);
                f(l15Var, l15Var2, this);
                return nm6.a;
            } catch (Throwable th2) {
                th = th2;
                f(l15Var, l15Var2, this);
                throw th;
            }
        }
        et2.M(obj);
        l15 l15Var3 = new l15();
        l15Var3.k = 9205357640488583168L;
        l15 l15Var4 = new l15();
        l15Var4.k = 9205357640488583168L;
        try {
            vq5 vq5Var = new vq5(l15Var3, this, l15Var4, (byte) 5);
            fa6 fa6Var = new fa6(l15Var3, l15Var4, this, (byte) 1);
            fa6 fa6Var2 = new fa6(l15Var3, l15Var4, this, (byte) 2);
            fp5 fp5Var = new fp5(l15Var4, this, l15Var3, b);
            ja6Var2.k = l15Var3;
            ja6Var2.l = l15Var4;
            ja6Var2.o = 1;
            Object objF = cm1.f(fp4Var, vq5Var, fa6Var, fa6Var2, fp5Var, ja6Var2);
            e31 e31Var = e31.k;
            if (objF == e31Var) {
                return e31Var;
            }
            l15Var = l15Var3;
            l15Var2 = l15Var4;
            f(l15Var, l15Var2, this);
            return nm6.a;
        } catch (Throwable th3) {
            l15Var = l15Var3;
            th = th3;
            l15Var2 = l15Var4;
            f(l15Var, l15Var2, this);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object g(fp4 fp4Var, boolean z, h11 h11Var) throws Throwable {
        ka6 ka6Var;
        kd2 kd2Var;
        l15 l15Var;
        l15 l15Var2;
        l15 l15Var3;
        l15 l15Var4;
        if (h11Var instanceof ka6) {
            ka6Var = (ka6) h11Var;
            int i = ka6Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ka6Var.p = i - Integer.MIN_VALUE;
            } else {
                ka6Var = new ka6(this, h11Var);
            }
        } else {
            ka6Var = new ka6(this, h11Var);
        }
        ka6 ka6Var2 = ka6Var;
        Object obj = ka6Var2.n;
        int i2 = ka6Var2.p;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kd2Var = ka6Var2.m;
            l15Var3 = ka6Var2.l;
            l15Var4 = ka6Var2.k;
            try {
                et2.M(obj);
                if (m() == kd2Var) {
                    h(l15Var4, l15Var3, this);
                }
                return nm6.a;
            } catch (Throwable th) {
                th = th;
                if (m() == kd2Var) {
                    h(l15Var4, l15Var3, this);
                }
                throw th;
            }
        }
        et2.M(obj);
        l15 l15Var5 = new l15();
        l15Var5.k = 9205357640488583168L;
        l15 l15Var6 = new l15();
        l15Var6.k = 0L;
        kd2Var = z ? kd2.l : kd2.m;
        try {
            rn3 rn3Var = new rn3(kd2Var, l15Var5, l15Var6, this, z);
            fa6 fa6Var = new fa6(l15Var5, this, l15Var6, (byte) 3);
            fa6 fa6Var2 = new fa6(l15Var5, this, l15Var6, (byte) 0);
            l15Var4 = l15Var5;
            l15Var3 = l15Var6;
            try {
                ju juVar = new ju(kd2Var, l15Var3, l15Var4, this, z);
                l15Var2 = l15Var3;
                l15Var = l15Var4;
                try {
                    ka6Var2.k = l15Var;
                    ka6Var2.l = l15Var2;
                    ka6Var2.m = kd2Var;
                    ka6Var2.p = 1;
                    Object objF = cm1.f(fp4Var, rn3Var, fa6Var, fa6Var2, juVar, ka6Var2);
                    e31 e31Var = e31.k;
                    if (objF == e31Var) {
                        return e31Var;
                    }
                    l15Var3 = l15Var2;
                    l15Var4 = l15Var;
                    if (m() == kd2Var) {
                        h(l15Var4, l15Var3, this);
                    }
                    return nm6.a;
                } catch (Throwable th2) {
                    th = th2;
                    l15Var3 = l15Var2;
                    l15Var4 = l15Var;
                    if (m() == kd2Var) {
                        h(l15Var4, l15Var3, this);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (m() == kd2Var) {
                    h(l15Var4, l15Var3, this);
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            l15Var = l15Var5;
            l15Var2 = l15Var6;
        }
    }

    public final Object i(fp4 fp4Var, x26 x26Var) {
        Object objE1 = ((f36) fp4Var).e1(new k30((byte) 2, null, this), x26Var);
        return objE1 == e31.k ? objE1 : nm6.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if ((r0 != null ? com.aibrowser.runtime.ht7.a(r5, com.aibrowser.runtime.ht7.d(r0)) : false) != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.aibrowser.runtime.j86 j(boolean r12) {
        /*
            r11 = this;
            com.aibrowser.runtime.bg6 r0 = r11.a
            com.aibrowser.runtime.l76 r0 = r0.d()
            com.aibrowser.runtime.hi4 r1 = r11.s
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.aibrowser.runtime.ga6 r2 = r11.l()
            com.aibrowser.runtime.ga6 r3 = com.aibrowser.runtime.ga6.k
            r4 = 0
            if (r2 != r3) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = r4
        L1e:
            com.aibrowser.runtime.kd2 r3 = r11.m()
            if (r1 == 0) goto L8f
            if (r2 == 0) goto L8f
            long r1 = r0.n
            boolean r1 = com.aibrowser.runtime.zb6.d(r1)
            if (r1 == 0) goto L8f
            com.aibrowser.runtime.gh4 r1 = r0.p
            if (r1 != 0) goto L8f
            java.lang.CharSequence r0 = r0.m
            int r0 = r0.length()
            if (r0 <= 0) goto L8f
            com.aibrowser.runtime.kd2 r0 = com.aibrowser.runtime.kd2.k
            if (r3 == r0) goto L72
            com.aibrowser.runtime.jv5 r1 = com.aibrowser.runtime.qu2.s()
            if (r1 == 0) goto L4a
            com.aibrowser.runtime.k82 r0 = r1.e()
        L48:
            r2 = r0
            goto L4c
        L4a:
            r0 = 0
            goto L48
        L4c:
            com.aibrowser.runtime.jv5 r3 = com.aibrowser.runtime.qu2.z(r1)
            com.aibrowser.runtime.c15 r0 = r11.k()     // Catch: java.lang.Throwable -> L6c
            long r5 = r0.c()     // Catch: java.lang.Throwable -> L6c
            com.aibrowser.runtime.qu2.G(r1, r3, r2)
            com.aibrowser.runtime.o53 r0 = r11.r()
            if (r0 == 0) goto L69
            com.aibrowser.runtime.c15 r0 = com.aibrowser.runtime.ht7.d(r0)
            boolean r4 = com.aibrowser.runtime.ht7.a(r5, r0)
        L69:
            if (r4 == 0) goto L8f
            goto L72
        L6c:
            r0 = move-exception
            r11 = r0
            com.aibrowser.runtime.qu2.G(r1, r3, r2)
            throw r11
        L72:
            com.aibrowser.runtime.j86 r4 = new com.aibrowser.runtime.j86
            if (r12 == 0) goto L80
            com.aibrowser.runtime.c15 r11 = r11.k()
            long r11 = r11.c()
        L7e:
            r6 = r11
            goto L86
        L80:
            r11 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            goto L7e
        L86:
            com.aibrowser.runtime.i55 r9 = com.aibrowser.runtime.i55.k
            r10 = 0
            r5 = 1
            r8 = 0
            r4.<init>(r5, r6, r8, r9, r10)
            return r4
        L8f:
            com.aibrowser.runtime.j86 r11 = com.aibrowser.runtime.j86.f
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ra6.j(boolean):com.aibrowser.runtime.j86");
    }

    public final c15 k() {
        pb6 pb6VarC = this.b.c();
        return pb6VarC == null ? c15.e : a(pb6VarC, this.a.d());
    }

    public final ga6 l() {
        return (ga6) this.r.getValue();
    }

    public final kd2 m() {
        return (kd2) this.q.getValue();
    }

    public final boolean n() {
        return this.j;
    }

    public final long o() {
        hi4 hi4Var = this.p;
        if ((((c34) hi4Var.getValue()).a & 9223372034707292159L) == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        hi4 hi4Var2 = this.o;
        if ((((c34) hi4Var2.getValue()).a & 9223372034707292159L) == 9205357640488583168L) {
            return h78.b(this.b, ((c34) hi4Var.getValue()).a);
        }
        long j = ((c34) hi4Var.getValue()).a;
        long j2 = ((c34) hi4Var2.getValue()).a;
        o53 o53VarR = r();
        return c34.f(j, c34.e(j2, o53VarR != null ? o53VarR.e(0L) : 9205357640488583168L));
    }

    public final long p(boolean z) {
        long j;
        pb6 pb6VarC = this.b.c();
        if (pb6VarC == null) {
            return 0L;
        }
        long j2 = this.a.d().n;
        if (z) {
            int i = zb6.c;
            j = j2 >> 32;
        } else {
            int i2 = zb6.c;
            j = 4294967295L & j2;
        }
        return k78.c(pb6VarC, (int) j, z, zb6.h(j2));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    public final j86 q(boolean z, boolean z2) {
        int iMax;
        long j;
        o53 o53VarR;
        kd2 kd2Var = z ? kd2.l : kd2.m;
        pb6 pb6VarC = this.b.c();
        j86 j86Var = j86.f;
        if (pb6VarC == null) {
            return j86Var;
        }
        bg6 bg6Var = this.a;
        long j2 = bg6Var.d().n;
        if (zb6.d(j2)) {
            return j86Var;
        }
        long jP = p(z);
        if (l() == ga6.k) {
            if (m() != kd2Var) {
                o53 o53VarR2 = r();
                if (o53VarR2 != null ? ht7.a(jP, ht7.d(o53VarR2)) : false) {
                    if (bg6Var.d().p == null) {
                        if (z) {
                            iMax = (int) (j2 >> 32);
                        } else {
                            iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                        }
                        i55 i55VarA = pb6VarC.a(iMax);
                        boolean zH = zb6.h(j2);
                        if (z2) {
                            o53VarR = r();
                            if (o53VarR != null) {
                                jP = h78.a(jP, ht7.d(o53VarR));
                            }
                        } else {
                            jP = 9205357640488583168L;
                        }
                        long j3 = jP;
                        if (z) {
                            j = j2 >> 32;
                        } else {
                            j = j2 & 4294967295L;
                        }
                        return new j86(true, j3, hw2.p(pb6VarC, (int) j), i55VarA, zH);
                    }
                }
            } else if (bg6Var.d().p == null) {
                if (z) {
                    iMax = (int) (j2 >> 32);
                } else {
                    iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                }
                i55 i55VarA2 = pb6VarC.a(iMax);
                boolean zH2 = zb6.h(j2);
                if (z2) {
                    o53VarR = r();
                    if (o53VarR != null) {
                        jP = h78.a(jP, ht7.d(o53VarR));
                    }
                } else {
                    jP = 9205357640488583168L;
                }
                long j4 = jP;
                if (z) {
                    j = j2 >> 32;
                } else {
                    j = j2 & 4294967295L;
                }
                return new j86(true, j4, hw2.p(pb6VarC, (int) j), i55VarA2, zH2);
            }
        }
        return j86Var;
    }

    public final o53 r() {
        o53 o53VarE = this.b.e();
        if (o53VarE == null || !o53VarE.s()) {
            return null;
        }
        return o53VarE;
    }

    public final boolean s() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void t() {
        fo4 fo4Var = this.g;
        if (fo4Var == null) {
            return;
        }
        bg6 bg6Var = this.a;
        CharSequence charSequence = bg6Var.d().m;
        long j = bg6Var.d().n;
        if (charSequence.length() <= 0 || zb6.d(j)) {
            return;
        }
        qp2.U(this.f, null, g31.n, new cf(fo4Var, charSequence, j, this, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(boolean z, h11 h11Var) {
        na6 na6Var;
        if (h11Var instanceof na6) {
            na6Var = (na6) h11Var;
            int i = na6Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                na6Var.m = i - Integer.MIN_VALUE;
            } else {
                na6Var = new na6(this, h11Var);
            }
        } else {
            na6Var = new na6(this, h11Var);
        }
        Object obj = na6Var.k;
        int i2 = na6Var.m;
        nm6 nm6Var = nm6.a;
        Object obj2 = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            z72 z72Var = this.n;
            if (z72Var != null && z72Var.a() != null) {
                zu3.c();
                return null;
            }
            na6Var.m = 1;
            if (v(z, na6Var) == obj2) {
                return obj2;
            }
            return nm6Var;
        }
        if (i2 == 1) {
            et2.M(obj);
            return nm6Var;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                et2.M(obj);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        dr0 dr0Var = (dr0) obj;
        if (dr0Var != null) {
            dr0Var.a.getDescription();
            throw null;
        }
        na6Var.m = 3;
        if (v(false, na6Var) == obj2) {
            return obj2;
        }
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        if (r10 == r7) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(boolean r9, com.aibrowser.runtime.h11 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aibrowser.runtime.oa6
            if (r0 == 0) goto L13
            r0 = r10
            com.aibrowser.runtime.oa6 r0 = (com.aibrowser.runtime.oa6) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.oa6 r0 = new com.aibrowser.runtime.oa6
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.l
            int r1 = r0.n
            r2 = 0
            r3 = 0
            com.aibrowser.runtime.nm6 r4 = com.aibrowser.runtime.nm6.a
            r5 = 2
            r6 = 1
            com.aibrowser.runtime.e31 r7 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L36
            if (r1 != r5) goto L30
            boolean r9 = r0.k
            com.aibrowser.runtime.et2.M(r10)
            goto L7d
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            return r3
        L36:
            boolean r9 = r0.k
            com.aibrowser.runtime.et2.M(r10)
            goto L5e
        L3c:
            com.aibrowser.runtime.et2.M(r10)
            com.aibrowser.runtime.fr0 r10 = r8.h
            r0.k = r9
            r0.n = r6
            com.aibrowser.runtime.zc r10 = (com.aibrowser.runtime.zc) r10
            com.aibrowser.runtime.ad r10 = r10.a
            android.content.ClipboardManager r10 = r10.a()
            android.content.ClipData r10 = r10.getPrimaryClip()
            if (r10 == 0) goto L5a
            com.aibrowser.runtime.dr0 r1 = new com.aibrowser.runtime.dr0
            r1.<init>(r10)
            r10 = r1
            goto L5b
        L5a:
            r10 = r3
        L5b:
            if (r10 != r7) goto L5e
            goto L7c
        L5e:
            com.aibrowser.runtime.dr0 r10 = (com.aibrowser.runtime.dr0) r10
            if (r10 == 0) goto L89
            r0.k = r9
            r0.n = r5
            android.content.ClipData r10 = r10.a
            android.content.ClipData$Item r10 = r10.getItemAt(r2)
            if (r10 == 0) goto L79
            java.lang.CharSequence r10 = r10.getText()
            if (r10 == 0) goto L79
            java.lang.String r10 = r10.toString()
            goto L7a
        L79:
            r10 = r3
        L7a:
            if (r10 != r7) goto L7d
        L7c:
            return r7
        L7d:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L82
            goto L89
        L82:
            com.aibrowser.runtime.bg6 r8 = r8.a
            r0 = 10
            com.aibrowser.runtime.bg6.h(r8, r10, r2, r9, r0)
        L89:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ra6.v(boolean, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    public final boolean w(long j) {
        int iG;
        hk2 hk2Var;
        boolean z;
        fm5 fm5Var;
        int i;
        long jD;
        long j2;
        fm5 fm5Var2;
        zf6 zf6Var;
        pb6 pb6VarC = this.b.c();
        if (pb6VarC == null || (iG = pb6VarC.b.g(j)) == -1) {
            return false;
        }
        bg6 bg6Var = this.a;
        pd1 pd1Var = bg6Var.d;
        hi4 hi4Var = bg6Var.e;
        go2 go2Var = (pd1Var == null || (zf6Var = (zf6) pd1Var.getValue()) == null) ? null : zf6Var.b;
        long jA = go2Var != null ? go2Var.a(iG, false) : fo2.d(iG, iG);
        long jF = bg6Var.f(jA);
        if (zb6.d(jA) && zb6.d(jF)) {
            hk2Var = hk2.k;
        } else if (zb6.d(jA) || zb6.d(jF)) {
            hk2Var = (!zb6.d(jA) || zb6.d(jF)) ? hk2.n : hk2.l;
        } else {
            hk2Var = hk2.m;
        }
        int iOrdinal = hk2Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                z = false;
                if (iOrdinal == 2) {
                    c15 c15VarC = pb6VarC.c((int) (jF >> 32));
                    c15 c15VarC2 = pb6VarC.c((int) (jF & 4294967295L));
                    float fA = lq8.a(j, c15VarC);
                    float fA2 = lq8.a(j, c15VarC2);
                    if (fA == fA2 || fA >= fA2) {
                        j2 = jA & 4294967295L;
                    }
                    i = (int) j2;
                    fm5Var = null;
                } else if (iOrdinal != 3) {
                    bv1.p();
                    return false;
                }
            } else {
                z = false;
                c15 c15VarC3 = pb6VarC.c((int) (jF >> 32));
                c15 c15VarC4 = pb6VarC.c((int) (jF & 4294967295L));
                float fA3 = lq8.a(j, c15VarC3);
                float fA4 = lq8.a(j, c15VarC4);
                if (fA3 != fA4 && fA3 < fA4) {
                    wu6 wu6Var = wu6.k;
                    fm5Var2 = new fm5(wu6Var, wu6Var);
                } else {
                    wu6 wu6Var2 = wu6.l;
                    fm5Var2 = new fm5(wu6Var2, wu6Var2);
                }
                fm5Var = fm5Var2;
                i = (int) (jA >> 32);
            }
            jD = fo2.d(i, i);
            if (!zb6.c(jD, bg6Var.a.d().n) && (fm5Var == null || fm5Var.equals((fm5) hi4Var.getValue()))) {
                return z;
            }
            bg6Var.k(jD);
            if (fm5Var != null) {
                hi4Var.setValue(fm5Var);
            }
            return true;
        }
        z = false;
        j2 = jA >> 32;
        i = (int) j2;
        fm5Var = null;
        jD = fo2.d(i, i);
        if (!zb6.c(jD, bg6Var.a.d().n)) {
        }
        bg6Var.k(jD);
        if (fm5Var != null) {
            hi4Var.setValue(fm5Var);
        }
        return true;
    }

    public final void x(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void y(boolean z) {
        this.s.setValue(Boolean.valueOf(z));
    }

    public final void z(nc6 nc6Var) {
        this.t.setValue(nc6Var);
    }
}
