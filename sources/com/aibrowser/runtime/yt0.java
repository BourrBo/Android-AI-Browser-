package com.aibrowser.runtime;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yt0 {
    public static final yg4 j = new yg4();
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public yt0(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                Boolean bool = Boolean.FALSE;
                this.b = ip2.A(bool);
                this.c = new di4(1.0f);
                this.d = ip2.A(bool);
                this.e = new di4(1.0f);
                this.f = ip2.A(bool);
                this.g = ip2.A(new wf6(wf6.b));
                this.h = ip2.A(bool);
                this.i = ip2.A(new ps0(ps0.f));
                break;
            default:
                int length = "".length();
                long jD = fo2.d(length, length);
                this.b = new d14((byte) 22);
                this.c = new k76(new l76("", fo2.j(jD, "".length()), null, null, null, null, null, 124), null, null, 14);
                Boolean bool2 = Boolean.FALSE;
                this.d = ip2.A(bool2);
                this.e = ip2.A(new l76("", jD, null, null, null, null, null, 124));
                this.f = ip2.A(bool2);
                this.g = ip2.A(bool2);
                this.h = new ln3((Object) this, (byte) 16);
                this.i = new nu3(0, new hj[16]);
                break;
        }
    }

    public void a(k76 k76Var) {
        boolean z = ((nu3) k76Var.a().l).m > 0;
        boolean z2 = !zb6.c(k76Var.p, ((k76) this.c).p);
        boolean zO = true ^ qp2.o(k76Var.m, ((k76) this.c).m);
        if (z) {
            g(d(), k76.h(k76Var, 0L, null, 15), k76Var.a(), i86.l);
        }
        k(k76Var, z, z2, zO);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x017c  */
    /* JADX WARN: Code duplicated, block: B:50:0x018b  */
    public void b(o oVar, boolean z, i86 i86Var) {
        int iG;
        l76 l76VarD = d();
        if (((nu3) ((k76) this.c).a().l).m == 0 && zb6.c(l76VarD.n, ((k76) this.c).p)) {
            if (qp2.o(l76VarD.o, ((k76) this.c).q) && qp2.o(l76VarD.p, ((k76) this.c).s) && qp2.o(l76VarD.k, ((k76) this.c).r)) {
                return;
            }
            l76 l76VarD2 = d();
            String string = ((k76) this.c).l.toString();
            k76 k76Var = (k76) this.c;
            long j2 = k76Var.p;
            zb6 zb6Var = k76Var.q;
            l(l76VarD2, new l76(string, j2, zb6Var, k76Var.s, y68.b(zb6Var, k76Var.r), null, l76VarD.l, 32), z);
            return;
        }
        boolean z2 = false;
        boolean z3 = ((nu3) ((k76) this.c).a().l).m != 0;
        String string2 = ((k76) this.c).l.toString();
        k76 k76Var2 = (k76) this.c;
        long j3 = k76Var2.p;
        zb6 zb6Var2 = k76Var2.q;
        l76 l76Var = new l76(string2, j3, zb6Var2, k76Var2.s, y68.b(zb6Var2, k76Var2.r), null, y68.c((k76) this.c), 32);
        if (oVar == null) {
            if (z3 && z) {
                z2 = true;
            }
            l(l76VarD, l76Var, z2);
            g(l76VarD, l76Var, ((k76) this.c).a(), i86Var);
            return;
        }
        k76 k76Var3 = new k76(l76Var, ((k76) this.c).a(), null, 8);
        if (((nu3) k76Var3.a().l).m == 1) {
            cn0 cn0Var = (cn0) ((nu3) k76Var3.a().l).k[0];
            if (zb6.e(fo2.d(cn0Var.a, cn0Var.b)) == 1 && zb6.d(k76Var3.p)) {
                int i = ((wb6) ((b8) oVar.m).a()).a;
                if (i != 1) {
                    if (i == 3) {
                        int i2 = ((ox5) ((b8) oVar.n).a()).a;
                        if (!((cn0) ((nu3) k76Var3.a().l).k[0]).e ? (i2 & 1) != 0 : (i2 & 2) != 0) {
                            cn0 cn0Var2 = (cn0) ((nu3) k76Var3.a().l).k[0];
                            iG = zb6.g(fo2.d(cn0Var2.a, cn0Var2.b));
                            if (((ei4) oVar.o).g() != iG) {
                                ((lf4) oVar.l).a();
                                oVar.K(iG);
                            }
                        }
                    }
                    oVar.K(-1);
                } else {
                    cn0 cn0Var3 = (cn0) ((nu3) k76Var3.a().l).k[0];
                    iG = zb6.g(fo2.d(cn0Var3.a, cn0Var3.b));
                    if (((ei4) oVar.o).g() != iG) {
                        ((lf4) oVar.l).a();
                        oVar.K(iG);
                    }
                }
            } else {
                oVar.K(-1);
            }
        } else {
            oVar.K(-1);
        }
        boolean zR = q06.R(k76Var3.l, l76Var);
        boolean z4 = !zR;
        boolean zC = zb6.c(k76Var3.p, l76Var.n);
        boolean z5 = !zC;
        za6 za6Var = l76Var.l;
        boolean zO = qp2.o(k76Var3.m, za6Var != null ? za6Var.a : null);
        boolean z6 = !zO;
        if (zR && zC && zO) {
            l(l76VarD, k76.h(k76Var3, 0L, l76Var.o, 13), z);
        } else {
            k(k76Var3, z4, z5, z6);
        }
        g(l76VarD, d(), k76Var3.a(), i86Var);
    }

    public void c() {
        ((hi4) this.d).setValue(Boolean.FALSE);
        i(false);
    }

    public l76 d() {
        return (l76) ((hi4) this.e).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r8 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(com.aibrowser.runtime.wg4 r7, com.aibrowser.runtime.h11 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aibrowser.runtime.wt0
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.wt0 r0 = (com.aibrowser.runtime.wt0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.aibrowser.runtime.wt0 r0 = new com.aibrowser.runtime.wt0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.k
            int r1 = r0.m
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L33
            if (r1 == r4) goto L2f
            if (r1 != r3) goto L29
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Exception -> L79
            goto L76
        L29:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r2
        L2f:
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Exception -> L79
            goto L5f
        L33:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r6.g
            java.util.concurrent.atomic.AtomicInteger r8 = (java.util.concurrent.atomic.AtomicInteger) r8
            int r8 = r8.get()
            r1 = -1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r8 != r1) goto L6d
            r0.m = r4     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = r6.e     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.x75 r8 = (com.aibrowser.runtime.x75) r8     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.d31 r8 = r8.e()     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.e11 r8 = (com.aibrowser.runtime.e11) r8     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.u21 r8 = r8.k     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.w r1 = new com.aibrowser.runtime.w     // Catch: java.lang.Exception -> L79
            r3 = 22
            r1.<init>(r6, r7, r2, r3)     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = com.aibrowser.runtime.qp2.o0(r8, r1, r0)     // Catch: java.lang.Exception -> L79
            if (r8 != r5) goto L5f
            goto L75
        L5f:
            r7 = r8
            com.aibrowser.runtime.ah4 r7 = (com.aibrowser.runtime.ah4) r7     // Catch: java.lang.Exception -> L79
            java.lang.Object r6 = r6.h     // Catch: java.lang.Exception -> L79
            java.util.concurrent.atomic.AtomicBoolean r6 = (java.util.concurrent.atomic.AtomicBoolean) r6     // Catch: java.lang.Exception -> L79
            r7 = 0
            r6.compareAndSet(r7, r4)     // Catch: java.lang.Exception -> L79
            com.aibrowser.runtime.ah4 r8 = (com.aibrowser.runtime.ah4) r8     // Catch: java.lang.Exception -> L79
            return r8
        L6d:
            r0.m = r3     // Catch: java.lang.Exception -> L79
            java.lang.Object r8 = r6.f(r7, r8, r0)     // Catch: java.lang.Exception -> L79
            if (r8 != r5) goto L76
        L75:
            return r5
        L76:
            com.aibrowser.runtime.ah4 r8 = (com.aibrowser.runtime.ah4) r8     // Catch: java.lang.Exception -> L79
            return r8
        L79:
            r6 = move-exception
            com.aibrowser.runtime.xg4 r7 = new com.aibrowser.runtime.xg4
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yt0.e(com.aibrowser.runtime.wg4, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (com.aibrowser.runtime.qp2.o0(r8, r9, r0) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(com.aibrowser.runtime.wg4 r7, int r8, com.aibrowser.runtime.h11 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.aibrowser.runtime.xt0
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.xt0 r0 = (com.aibrowser.runtime.xt0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.xt0 r0 = new com.aibrowser.runtime.xt0
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.l
            int r1 = r0.n
            r2 = 0
            r3 = 2
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L37
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            com.aibrowser.runtime.ah4 r7 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L6a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r2
        L33:
            com.aibrowser.runtime.et2.M(r9)
            goto L4b
        L37:
            com.aibrowser.runtime.et2.M(r9)
            java.lang.Object r9 = r6.f
            com.aibrowser.runtime.s85 r9 = (com.aibrowser.runtime.s85) r9
            java.lang.Object r1 = r6.d
            com.aibrowser.runtime.ce3 r1 = (com.aibrowser.runtime.ce3) r1
            r0.n = r4
            java.lang.Object r9 = com.aibrowser.runtime.rn7.a(r7, r9, r8, r1, r0)
            if (r9 != r5) goto L4b
            goto L69
        L4b:
            r7 = r9
            com.aibrowser.runtime.ah4 r7 = (com.aibrowser.runtime.ah4) r7
            java.lang.Object r8 = r6.e
            com.aibrowser.runtime.x75 r8 = (com.aibrowser.runtime.x75) r8
            com.aibrowser.runtime.d31 r8 = r8.e()
            com.aibrowser.runtime.e11 r8 = (com.aibrowser.runtime.e11) r8
            com.aibrowser.runtime.u21 r8 = r8.k
            com.aibrowser.runtime.vt0 r9 = new com.aibrowser.runtime.vt0
            r9.<init>(r6, r2, r4)
            r0.k = r7
            r0.n = r3
            java.lang.Object r8 = com.aibrowser.runtime.qp2.o0(r8, r9, r0)
            if (r8 != r5) goto L6a
        L69:
            return r5
        L6a:
            java.lang.Object r6 = r6.c
            com.aibrowser.runtime.q50 r6 = (com.aibrowser.runtime.q50) r6
            com.aibrowser.runtime.ld1 r6 = r6.a
            boolean r6 = r6.b
            if (r6 == 0) goto L77
            com.aibrowser.runtime.yg4 r6 = com.aibrowser.runtime.yt0.j
            return r6
        L77:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yt0.f(com.aibrowser.runtime.wg4, int, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public void g(l76 l76Var, l76 l76Var2, eh0 eh0Var, i86 i86Var) {
        d14 d14Var = (d14) this.b;
        int iOrdinal = i86Var.ordinal();
        if (iOrdinal == 0) {
            p78.b(d14Var, l76Var, l76Var2, eh0Var, true);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                p78.b(d14Var, l76Var, l76Var2, eh0Var, false);
                return;
            } else {
                bv1.p();
                return;
            }
        }
        ((hi4) d14Var.m).setValue(null);
        d14 d14Var2 = (d14) d14Var.l;
        ((cw5) d14Var2.l).clear();
        ((cw5) d14Var2.m).clear();
    }

    public void h(boolean z) {
        ((hi4) this.g).setValue(Boolean.valueOf(z));
    }

    public void i(boolean z) {
        ((hi4) this.f).setValue(Boolean.valueOf(z));
    }

    public k76 j() {
        hi4 hi4Var = (hi4) this.d;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            boolean zBooleanValue = ((Boolean) hi4Var.getValue()).booleanValue();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            if (zBooleanValue) {
                ul2.c("TextFieldState does not support concurrent or nested editing.");
            }
            hi4Var.setValue(Boolean.TRUE);
            return new k76(d(), null, null, 14);
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    public void k(k76 k76Var, boolean z, boolean z2, boolean z3) {
        l76 l76VarH = k76.h((k76) this.c, 0L, null, 15);
        if (z || z3) {
            this.c = new k76(new l76(k76Var.l.toString(), k76Var.p, null, null, null, null, y68.c(k76Var), 60), null, null, 14);
        } else if (z2) {
            k76 k76Var2 = (k76) this.c;
            long j2 = k76Var.p;
            int i = zb6.c;
            k76Var2.g(fo2.d((int) (j2 >> 32), (int) (j2 & 4294967295L)));
        }
        if (z || z2 || !qp2.o(l76VarH.o, k76Var.q)) {
            ((k76) this.c).f(null);
        }
        l(l76VarH, k76.h((k76) this.c, 0L, null, 15), true);
    }

    public void l(l76 l76Var, l76 l76Var2, boolean z) {
        ((hi4) this.e).setValue(l76Var2);
        nu3 nu3Var = (nu3) this.i;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            hj hjVar = (hj) objArr[i2];
            boolean z2 = (!z || q06.R(l76Var.m, l76Var2) || l76Var.o == null) ? false : true;
            eh0 eh0Var = hjVar.a;
            long j2 = l76Var.n;
            zb6 zb6Var = l76Var.o;
            long j3 = l76Var2.n;
            zb6 zb6Var2 = l76Var2.o;
            if (z2) {
                eh0Var.i0().restartInput((View) eh0Var.l);
            } else if (!zb6.c(j2, j3) || !qp2.o(zb6Var, zb6Var2)) {
                eh0Var.i0().updateSelection((View) eh0Var.l, zb6.g(j3), zb6.f(j3), zb6Var2 != null ? zb6.g(zb6Var2.a) : -1, zb6Var2 != null ? zb6.f(zb6Var2.a) : -1);
            }
        }
        i(false);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                jv5 jv5VarS = qu2.s();
                k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
                jv5 jv5VarZ = qu2.z(jv5VarS);
                try {
                    return "TextFieldState(selection=" + zb6.i(d().n) + ", text=\"" + ((Object) d().m) + "\")";
                } finally {
                    qu2.G(jv5VarS, jv5VarZ, k82VarE);
                }
            default:
                return super.toString();
        }
    }

    public yt0(String[] strArr, q50 q50Var, ce3 ce3Var) {
        this.a = (byte) 0;
        this.b = strArr;
        this.c = q50Var;
        this.d = ce3Var;
        x75 x75Var = q50Var.c;
        this.e = x75Var;
        this.f = q50Var.b;
        this.g = new AtomicInteger(-1);
        this.h = new AtomicBoolean(false);
        this.i = qp2.U(x75Var.e(), null, null, new vt0(this, null, (byte) 0), 3);
        q50Var.d(new s6(this, (byte) 14));
    }
}
