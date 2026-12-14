package com.aibrowser.runtime;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o61 implements k51 {
    public final oy1 k;
    public final d31 l;
    public int o;
    public vx5 p;
    public final u51 r;
    public final o36 s;
    public final o36 t;
    public final u51 u;
    public final d45 m = new d45((Object) new c0(this, null), (byte) 26);
    public final bv3 n = new bv3();
    public final p61 q = new p61();

    public o61(oy1 oy1Var, List list, hq3 hq3Var, d31 d31Var) {
        this.k = oy1Var;
        this.l = d31Var;
        this.r = new u51(this, list);
        final byte b = 0;
        this.s = new o36(new z72(this) { // from class: com.aibrowser.runtime.p51
            public final /* synthetic */ o61 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() throws IOException {
                byte b2 = b;
                o61 o61Var = this.l;
                switch (b2) {
                    case 0:
                        oy1 oy1Var2 = o61Var.k;
                        File canonicalFile = ((File) oy1Var2.b.a()).getCanonicalFile();
                        synchronized (oy1.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = oy1.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new ry1(canonicalFile, (js5) oy1Var2.a.A(canonicalFile), new ai(canonicalFile, (byte) 6));
                    default:
                        return ((ry1) o61Var.s.getValue()).b;
                }
            }
        });
        final byte b2 = 1;
        this.t = new o36(new z72(this) { // from class: com.aibrowser.runtime.p51
            public final /* synthetic */ o61 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() throws IOException {
                byte b3 = b2;
                o61 o61Var = this.l;
                switch (b3) {
                    case 0:
                        oy1 oy1Var2 = o61Var.k;
                        File canonicalFile = ((File) oy1Var2.b.a()).getCanonicalFile();
                        synchronized (oy1.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = oy1.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new ry1(canonicalFile, (js5) oy1Var2.a.A(canonicalFile), new ai(canonicalFile, (byte) 6));
                    default:
                        return ((ry1) o61Var.s.getValue()).b;
                }
            }
        });
        this.u = new u51(d31Var, new b6(this, (byte) 8), new tv0((byte) 22), new gn0((byte) 3, null, this));
    }

    @Override // com.aibrowser.runtime.k51
    public final Object a(o82 o82Var, h11 h11Var) {
        sn6 sn6Var = (sn6) h11Var.getContext().b0(wz7.x);
        if (sn6Var != null) {
            sn6Var.c(this);
        }
        return qp2.o0(new sn6(sn6Var, this), new dm(this, o82Var, null, (byte) 2), h11Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h11 h11Var) {
        a61 a61Var;
        bv3 bv3Var;
        if (h11Var instanceof a61) {
            a61Var = (a61) h11Var;
            int i = a61Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                a61Var.n = i - Integer.MIN_VALUE;
            } else {
                a61Var = new a61(this, h11Var);
            }
        } else {
            a61Var = new a61(this, h11Var);
        }
        Object obj = a61Var.l;
        int i2 = a61Var.n;
        if (i2 == 0) {
            et2.M(obj);
            bv3 bv3Var2 = this.n;
            a61Var.k = bv3Var2;
            a61Var.n = 1;
            Object objA = bv3Var2.a(a61Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            bv3Var = bv3Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3Var = a61Var.k;
            et2.M(obj);
        }
        try {
            int i3 = this.o - 1;
            this.o = i3;
            if (i3 == 0) {
                vx5 vx5Var = this.p;
                if (vx5Var != null) {
                    vx5Var.a(null);
                }
                this.p = null;
            }
            return nm6.a;
        } finally {
            bv3Var.b(null);
        }
    }

    public final js5 c() {
        return (js5) this.t.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ho3 ho3Var, h11 h11Var) {
        b61 b61Var;
        du0 du0Var;
        if (h11Var instanceof b61) {
            b61Var = (b61) h11Var;
            int i = b61Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                b61Var.n = i - Integer.MIN_VALUE;
            } else {
                b61Var = new b61(this, h11Var);
            }
        } else {
            b61Var = new b61(this, h11Var);
        }
        Object a65Var = b61Var.l;
        int i2 = b61Var.n;
        if (i2 == 0) {
            et2.M(a65Var);
            du0 du0Var2 = ho3Var.b;
            try {
                u21 u21VarT = ho3Var.d.T(b61Var.getContext());
                c61 c61Var = new c61(this, ho3Var, null);
                b61Var.k = du0Var2;
                b61Var.n = 1;
                Object objO0 = qp2.o0(u21VarT, c61Var, b61Var);
                e31 e31Var = e31.k;
                if (objO0 == e31Var) {
                    return e31Var;
                }
                a65Var = objO0;
                du0Var = du0Var2;
            } catch (Throwable th) {
                th = th;
                du0Var = du0Var2;
                a65Var = new a65(th);
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            du0Var = b61Var.k;
            try {
                et2.M(a65Var);
            } catch (Throwable th2) {
                th = th2;
                a65Var = new a65(th);
            }
        }
        Throwable thA = b65.a(a65Var);
        if (thA == null) {
            du0Var.V(a65Var);
        } else {
            du0Var.getClass();
            du0Var.V(new ku0(thA, false));
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(h11 h11Var) {
        d61 d61Var;
        bv3 bv3Var;
        if (h11Var instanceof d61) {
            d61Var = (d61) h11Var;
            int i = d61Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                d61Var.n = i - Integer.MIN_VALUE;
            } else {
                d61Var = new d61(this, h11Var);
            }
        } else {
            d61Var = new d61(this, h11Var);
        }
        Object obj = d61Var.l;
        int i2 = d61Var.n;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            bv3 bv3Var2 = this.n;
            d61Var.k = bv3Var2;
            d61Var.n = 1;
            Object objA = bv3Var2.a(d61Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            bv3Var = bv3Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3Var = d61Var.k;
            et2.M(obj);
        }
        try {
            int i3 = this.o + 1;
            this.o = i3;
            if (i3 == 1) {
                this.p = qp2.U(this.l, null, null, new e61(this, g11Var, (byte) 0), 3);
            }
            return nm6.a;
        } finally {
            bv3Var.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r1.w(r0) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(com.aibrowser.runtime.h11 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.aibrowser.runtime.f61
            if (r0 == 0) goto L13
            r0 = r7
            com.aibrowser.runtime.f61 r0 = (com.aibrowser.runtime.f61) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.f61 r0 = new com.aibrowser.runtime.f61
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.l
            int r1 = r0.n
            r2 = 2
            r3 = 1
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            int r0 = r0.k
            com.aibrowser.runtime.et2.M(r7)     // Catch: java.lang.Throwable -> L2c
            goto L5c
        L2c:
            r7 = move-exception
            goto L63
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            r6 = 0
            return r6
        L35:
            com.aibrowser.runtime.et2.M(r7)
            goto L49
        L39:
            com.aibrowser.runtime.et2.M(r7)
            com.aibrowser.runtime.js5 r7 = r6.c()
            r0.n = r3
            java.lang.Integer r7 = r7.a()
            if (r7 != r4) goto L49
            goto L5b
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            com.aibrowser.runtime.u51 r1 = r6.r     // Catch: java.lang.Throwable -> L5f
            r0.k = r7     // Catch: java.lang.Throwable -> L5f
            r0.n = r2     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r6 = r1.w(r0)     // Catch: java.lang.Throwable -> L5f
            if (r6 != r4) goto L5c
        L5b:
            return r4
        L5c:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        L5f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L63:
            com.aibrowser.runtime.az4 r1 = new com.aibrowser.runtime.az4
            r1.<init>(r7, r0)
            com.aibrowser.runtime.p61 r6 = r6.q
            r6.c(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.o61.f(com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r11 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r11 == r7) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(boolean r10, com.aibrowser.runtime.g11 r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.aibrowser.runtime.g61
            if (r0 == 0) goto L13
            r0 = r11
            com.aibrowser.runtime.g61 r0 = (com.aibrowser.runtime.g61) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.g61 r0 = new com.aibrowser.runtime.g61
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.m
            int r1 = r0.o
            com.aibrowser.runtime.p61 r2 = r9.q
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            com.aibrowser.runtime.e31 r7 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            com.aibrowser.runtime.et2.M(r11)
            goto La3
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            return r6
        L37:
            com.aibrowser.runtime.et2.M(r11)
            goto L8b
        L3b:
            boolean r10 = r0.k
            com.aibrowser.runtime.sy5 r1 = r0.l
            com.aibrowser.runtime.et2.M(r11)
            goto L5f
        L43:
            com.aibrowser.runtime.et2.M(r11)
            com.aibrowser.runtime.sy5 r1 = r2.b()
            boolean r11 = r1 instanceof com.aibrowser.runtime.cm6
            if (r11 != 0) goto Lb7
            com.aibrowser.runtime.js5 r11 = r9.c()
            r0.l = r1
            r0.k = r10
            r0.o = r5
            java.lang.Integer r11 = r11.a()
            if (r11 != r7) goto L5f
            goto La2
        L5f:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            boolean r5 = r1 instanceof com.aibrowser.runtime.e51
            if (r5 == 0) goto L6f
            r8 = r1
            com.aibrowser.runtime.e51 r8 = (com.aibrowser.runtime.e51) r8
            int r8 = r8.a
            goto L70
        L6f:
            r8 = -1
        L70:
            if (r5 == 0) goto L75
            if (r11 != r8) goto L75
            return r1
        L75:
            if (r10 == 0) goto L8e
            com.aibrowser.runtime.js5 r10 = r9.c()
            com.aibrowser.runtime.h61 r11 = new com.aibrowser.runtime.h61
            r11.<init>(r9, r6)
            r0.l = r6
            r0.o = r4
            java.lang.Object r11 = r10.b(r11, r0)
            if (r11 != r7) goto L8b
            goto La2
        L8b:
            com.aibrowser.runtime.gh4 r11 = (com.aibrowser.runtime.gh4) r11
            goto La5
        L8e:
            com.aibrowser.runtime.js5 r10 = r9.c()
            com.aibrowser.runtime.i61 r11 = new com.aibrowser.runtime.i61
            r1 = 0
            r11.<init>(r9, r8, r6, r1)
            r0.l = r6
            r0.o = r3
            java.lang.Object r11 = r10.c(r11, r0)
            if (r11 != r7) goto La3
        La2:
            return r7
        La3:
            com.aibrowser.runtime.gh4 r11 = (com.aibrowser.runtime.gh4) r11
        La5:
            java.lang.Object r9 = r11.k
            com.aibrowser.runtime.sy5 r9 = (com.aibrowser.runtime.sy5) r9
            java.lang.Object r10 = r11.l
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb6
            r2.c(r9)
        Lb6:
            return r9
        Lb7:
            java.lang.String r9 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            com.aibrowser.runtime.lw.r(r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.o61.g(boolean, com.aibrowser.runtime.g11):java.lang.Object");
    }

    @Override // com.aibrowser.runtime.k51
    public final e12 getData() {
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1 A[Catch: i31 -> 0x0098, TryCatch #0 {i31 -> 0x0098, blocks: (B:36:0x0093, B:68:0x0121, B:41:0x009d, B:65:0x0106, B:44:0x00a7, B:60:0x00eb, B:47:0x00ad, B:55:0x00d1, B:56:0x00d5, B:51:0x00b7, B:62:0x00f7), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011e, code lost:
    
        if (r11 == r6) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(boolean r10, com.aibrowser.runtime.h11 r11) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.o61.h(boolean, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z, h11 h11Var) throws Throwable {
        m61 m61Var;
        k15 k15Var;
        if (h11Var instanceof m61) {
            m61Var = (m61) h11Var;
            int i = m61Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                m61Var.n = i - Integer.MIN_VALUE;
            } else {
                m61Var = new m61(this, h11Var);
            }
        } else {
            m61Var = new m61(this, h11Var);
        }
        Object obj2 = m61Var.l;
        int i2 = m61Var.n;
        if (i2 == 0) {
            et2.M(obj2);
            k15 k15Var2 = new k15();
            ry1 ry1Var = (ry1) this.s.getValue();
            n61 n61Var = new n61(k15Var2, this, obj, z, null);
            m61Var.k = k15Var2;
            m61Var.n = 1;
            Object objB = ry1Var.b(n61Var, m61Var);
            e31 e31Var = e31.k;
            if (objB == e31Var) {
                return e31Var;
            }
            k15Var = k15Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k15Var = m61Var.k;
            et2.M(obj2);
        }
        return new Integer(k15Var.k);
    }
}
