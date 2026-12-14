package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hs1 {
    public final l71 a;
    public final oi b;
    public final bv3 c;
    public final pu2 d;
    public final mz4 e;

    public hs1(l71 l71Var, oi oiVar) {
        l71Var.getClass();
        oiVar.getClass();
        this.a = l71Var;
        this.b = oiVar;
        this.c = new bv3();
        this.d = qu2.a(new t4((byte) 22));
        y16 y16VarB = vp2.b();
        za1 za1Var = ui1.a;
        e11 e11VarJ = qp2.j(t60.L(y16VarB, qa1.m));
        byte b = 1;
        this.e = qp2.i0(new v12(new d45((Object) new gm2(l71Var.a(), this), (byte) 18), new x51(3, null, b), b), e11VarJ, qq5.a, new kj5(7));
    }

    public final r91 a(String str) {
        Object a65Var;
        fs4 fs4Var = fs4.k;
        if (str == null) {
            return new r91(new xl4(), fs4Var);
        }
        try {
            byte[] bArrA = this.b.a(str);
            try {
                a65Var = (xl4) this.d.a(xl4.Companion.serializer(), q06.S(bArrA));
                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
            } catch (Throwable th) {
                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
                throw th;
            }
        } catch (Throwable th2) {
            a65Var = new a65(th2);
        }
        return b65.a(a65Var) == null ? new r91((xl4) a65Var, fs4Var) : new r91(new xl4(), fs4.l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h11 h11Var) {
        xr1 xr1Var;
        if (h11Var instanceof xr1) {
            xr1Var = (xr1) h11Var;
            int i = xr1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                xr1Var.n = i - Integer.MIN_VALUE;
            } else {
                xr1Var = new xr1(this, h11Var);
            }
        } else {
            xr1Var = new xr1(this, h11Var);
        }
        Object objS = xr1Var.l;
        int i2 = xr1Var.n;
        if (i2 == 0) {
            et2.M(objS);
            e12 e12VarA = this.a.a();
            xr1Var.k = this;
            xr1Var.n = 1;
            objS = b91.s(e12VarA, xr1Var);
            e31 e31Var = e31.k;
            if (objS == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = xr1Var.k;
            et2.M(objS);
        }
        return this.a((String) objS).a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(h11 h11Var) throws Throwable {
        yr1 yr1Var;
        yu3 yu3Var;
        Object objB;
        Throwable th;
        yu3 yu3Var2;
        xl4 xl4VarA;
        if (h11Var instanceof yr1) {
            yr1Var = (yr1) h11Var;
            int i = yr1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yr1Var.n = i - Integer.MIN_VALUE;
            } else {
                yr1Var = new yr1(this, h11Var);
            }
        } else {
            yr1Var = new yr1(this, h11Var);
        }
        Object obj = yr1Var.l;
        int i2 = yr1Var.n;
        Object obj2 = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj);
                yu3Var = this.c;
                yr1Var.k = yu3Var;
                yr1Var.n = 1;
                if (yu3Var.a(yr1Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    yu3 yu3Var3 = yr1Var.k;
                    try {
                        et2.M(obj);
                        objB = obj;
                        yu3Var = yu3Var3;
                        xl4VarA = xl4.a((xl4) objB, new nj5(), null, 2);
                        yr1Var.k = yu3Var;
                        yr1Var.n = 3;
                        if (g(xl4VarA, yr1Var) != obj2) {
                            yu3Var2 = yu3Var;
                        }
                        return obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        yu3Var2 = yu3Var3;
                    }
                } else {
                    if (i2 != 3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yu3Var2 = yr1Var.k;
                    try {
                        et2.M(obj);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                yu3Var2.b(null);
                throw th;
            }
            yu3 yu3Var4 = yr1Var.k;
            et2.M(obj);
            yu3Var = yu3Var4;
            yu3Var2.b(null);
            return nm6.a;
            yr1Var.k = yu3Var;
            yr1Var.n = 2;
            objB = b(yr1Var);
            if (objB != obj2) {
                xl4VarA = xl4.a((xl4) objB, new nj5(), null, 2);
                yr1Var.k = yu3Var;
                yr1Var.n = 3;
                if (g(xl4VarA, yr1Var) != obj2) {
                    yu3Var2 = yu3Var;
                    yu3Var2.b(null);
                    return nm6.a;
                }
            }
            return obj2;
        } catch (Throwable th4) {
            yu3 yu3Var5 = yu3Var;
            th = th4;
            yu3Var2 = yu3Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.aibrowser.runtime.nj5] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aibrowser.runtime.nj5] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aibrowser.runtime.hs1] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aibrowser.runtime.nj5] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.aibrowser.runtime.yu3] */
    public final Object d(nj5 nj5Var, h11 h11Var) throws Throwable {
        es1 es1Var;
        Throwable th;
        ?? r8;
        ?? r1;
        yu3 yu3Var;
        ?? r2;
        xl4 xl4VarA;
        ?? r9;
        if (h11Var instanceof es1) {
            es1Var = (es1) h11Var;
            int i = es1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                es1Var.o = i - Integer.MIN_VALUE;
            } else {
                es1Var = new es1(this, h11Var);
            }
        } else {
            es1Var = new es1(this, h11Var);
        }
        Object objB = es1Var.m;
        int i2 = es1Var.o;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(objB);
                es1Var.k = nj5Var;
                bv3 bv3Var = this.c;
                es1Var.l = bv3Var;
                es1Var.o = 1;
                if (bv3Var.a(es1Var) != e31Var) {
                    r1 = nj5Var;
                    yu3Var = bv3Var;
                }
                return e31Var;
            }
            if (i2 == 1) {
                yu3 yu3Var2 = es1Var.l;
                nj5 nj5Var2 = es1Var.k;
                et2.M(objB);
                r1 = nj5Var2;
                yu3Var = yu3Var2;
            } else {
                if (i2 == 2) {
                    yu3 yu3Var3 = es1Var.l;
                    nj5 nj5Var3 = es1Var.k;
                    et2.M(objB);
                    r2 = nj5Var3;
                    nj5Var = yu3Var3;
                    xl4VarA = xl4.a((xl4) objB, r2, null, 2);
                    es1Var.k = null;
                    es1Var.l = nj5Var;
                    es1Var.o = 3;
                    if (g(xl4VarA, es1Var) != e31Var) {
                        r9 = nj5Var;
                    }
                    return e31Var;
                }
                if (i2 != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r8 = es1Var.l;
                try {
                    et2.M(objB);
                    r9 = r8;
                } catch (Throwable th2) {
                    th = th2;
                    r8.b(null);
                    throw th;
                }
            }
            r9.b(null);
            return nm6.a;
            es1Var.k = r1;
            es1Var.l = yu3Var;
            es1Var.o = 2;
            objB = b(es1Var);
            r2 = r1;
            nj5Var = yu3Var;
            if (objB != e31Var) {
                xl4VarA = xl4.a((xl4) objB, r2, null, 2);
                es1Var.k = null;
                es1Var.l = nj5Var;
                es1Var.o = 3;
                if (g(xl4VarA, es1Var) != e31Var) {
                    r9 = nj5Var;
                    r9.b(null);
                    return nm6.a;
                }
            }
            return e31Var;
        } catch (Throwable th3) {
            ?? r7 = nj5Var;
            th = th3;
            r8 = r7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:21:0x0044, B:36:0x008e, B:38:0x009e, B:41:0x00a5, B:43:0x00ab, B:46:0x00b4, B:47:0x00bb, B:48:0x00bc, B:50:0x00c3, B:49:0x00c0), top: B:66:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(String str, it5 it5Var, h11 h11Var) throws Throwable {
        fs1 fs1Var;
        it5 it5Var2;
        yu3 yu3Var;
        String str2;
        yu3 yu3Var2;
        it5 it5Var3;
        yu3 yu3Var3;
        LinkedHashMap linkedHashMap;
        xl4 xl4VarA;
        if (h11Var instanceof fs1) {
            fs1Var = (fs1) h11Var;
            int i = fs1Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs1Var.p = i - Integer.MIN_VALUE;
            } else {
                fs1Var = new fs1(this, h11Var);
            }
        } else {
            fs1Var = new fs1(this, h11Var);
        }
        Object objB = fs1Var.n;
        int i2 = fs1Var.p;
        Object obj = e31.k;
        try {
            if (i2 == 0) {
                et2.M(objB);
                String strB = ft5.b(str);
                if (strB == null) {
                    lw.n("A valid site host is required.");
                    return null;
                }
                it5Var2 = it5Var;
                fs1Var.k = it5Var2;
                fs1Var.l = strB;
                yu3Var = this.c;
                fs1Var.m = yu3Var;
                fs1Var.p = 1;
                if (yu3Var.a(fs1Var) != obj) {
                    str2 = strB;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    yu3Var3 = fs1Var.m;
                    str2 = fs1Var.l;
                    it5Var3 = fs1Var.k;
                    try {
                        et2.M(objB);
                        xl4 xl4Var = (xl4) objB;
                        Map map = xl4Var.a.t;
                        map.getClass();
                        linkedHashMap = new LinkedHashMap(map);
                        if (it5Var3 != null || it5Var3.c()) {
                            linkedHashMap.remove(str2);
                        } else {
                            if (!linkedHashMap.containsKey(str2) && linkedHashMap.size() >= 1000) {
                                throw new IllegalArgumentException("The site-protection limit has been reached.");
                            }
                            linkedHashMap.put(str2, it5Var3);
                        }
                        xl4VarA = xl4.a(xl4Var, nj5.a(xl4Var.a, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, il3.Y(linkedHashMap), 524287), null, 2);
                        fs1Var.k = null;
                        fs1Var.l = null;
                        fs1Var.m = yu3Var3;
                        fs1Var.p = 3;
                        if (g(xl4VarA, fs1Var) != obj) {
                            yu3Var2 = yu3Var3;
                            yu3Var2.b(null);
                            return nm6.a;
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        yu3Var2 = yu3Var3;
                    }
                } else {
                    if (i2 != 3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yu3Var2 = fs1Var.m;
                    try {
                        et2.M(objB);
                        yu3Var2.b(null);
                        return nm6.a;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                yu3Var2.b(null);
                throw th;
            }
            yu3 yu3Var4 = fs1Var.m;
            str2 = fs1Var.l;
            it5 it5Var4 = fs1Var.k;
            et2.M(objB);
            yu3Var = yu3Var4;
            it5Var2 = it5Var4;
            fs1Var.k = it5Var2;
            fs1Var.l = str2;
            fs1Var.m = yu3Var;
            fs1Var.p = 2;
            objB = b(fs1Var);
            if (objB != obj) {
                yu3 yu3Var5 = yu3Var;
                it5Var3 = it5Var2;
                yu3Var3 = yu3Var5;
                xl4 xl4Var2 = (xl4) objB;
                Map map2 = xl4Var2.a.t;
                map2.getClass();
                linkedHashMap = new LinkedHashMap(map2);
                if (it5Var3 != null) {
                    linkedHashMap.remove(str2);
                } else {
                    linkedHashMap.remove(str2);
                }
                xl4VarA = xl4.a(xl4Var2, nj5.a(xl4Var2.a, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, il3.Y(linkedHashMap), 524287), null, 2);
                fs1Var.k = null;
                fs1Var.l = null;
                fs1Var.m = yu3Var3;
                fs1Var.p = 3;
                if (g(xl4VarA, fs1Var) != obj) {
                    yu3Var2 = yu3Var3;
                    yu3Var2.b(null);
                    return nm6.a;
                }
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            yu3Var2 = yu3Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007f A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:21:0x003e, B:37:0x0079, B:39:0x007f, B:42:0x0096, B:34:0x006c), top: B:51:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:21:0x003e, B:37:0x0079, B:39:0x007f, B:42:0x0096, B:34:0x006c), top: B:51:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        if (g(r10, r0) == r6) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aibrowser.runtime.hs1] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.aibrowser.runtime.yu3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.util.List r9, com.aibrowser.runtime.h11 r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aibrowser.runtime.gs1
            if (r0 == 0) goto L13
            r0 = r10
            com.aibrowser.runtime.gs1 r0 = (com.aibrowser.runtime.gs1) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.gs1 r0 = new com.aibrowser.runtime.gs1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.m
            int r1 = r0.o
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L4f
            if (r1 == r4) goto L47
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            com.aibrowser.runtime.yu3 r8 = r0.l
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.lang.Throwable -> L31
            goto L9b
        L31:
            r9 = move-exception
            goto La3
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            return r5
        L3a:
            com.aibrowser.runtime.yu3 r9 = r0.l
            java.util.List r1 = r0.k
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.lang.Throwable -> L42
            goto L79
        L42:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto La3
        L47:
            com.aibrowser.runtime.yu3 r9 = r0.l
            java.util.List r1 = r0.k
            com.aibrowser.runtime.et2.M(r10)
            goto L6c
        L4f:
            com.aibrowser.runtime.et2.M(r10)
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L5b
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L5b:
            r0.k = r9
            com.aibrowser.runtime.bv3 r10 = r8.c
            r0.l = r10
            r0.o = r4
            java.lang.Object r1 = r10.a(r0)
            if (r1 != r6) goto L6a
            goto L95
        L6a:
            r1 = r9
            r9 = r10
        L6c:
            r0.k = r1     // Catch: java.lang.Throwable -> L42
            r0.l = r9     // Catch: java.lang.Throwable -> L42
            r0.o = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r8.b(r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto L79
            goto L95
        L79:
            com.aibrowser.runtime.xl4 r10 = (com.aibrowser.runtime.xl4) r10     // Catch: java.lang.Throwable -> L42
            java.lang.String r3 = r10.b     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L96
            java.lang.Object r1 = com.aibrowser.runtime.is0.D0(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L42
            com.aibrowser.runtime.xl4 r10 = com.aibrowser.runtime.xl4.a(r10, r5, r1, r4)     // Catch: java.lang.Throwable -> L42
            r0.k = r5     // Catch: java.lang.Throwable -> L42
            r0.l = r9     // Catch: java.lang.Throwable -> L42
            r0.o = r2     // Catch: java.lang.Throwable -> L42
            java.lang.Object r8 = r8.g(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r8 != r6) goto L9a
        L95:
            return r6
        L96:
            boolean r4 = r1.contains(r3)     // Catch: java.lang.Throwable -> L42
        L9a:
            r8 = r9
        L9b:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L31
            r8.b(r5)
            return r9
        La3:
            r8.b(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.hs1.f(java.util.List, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final Object g(xl4 xl4Var, h11 h11Var) {
        byte[] bArrT = q06.T(this.d.b(xl4.Companion.serializer(), xl4.a(xl4Var, nj5.a(xl4Var.a, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 983039), null, 2)));
        try {
            String strB = this.b.b(bArrT);
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            Object objB = this.a.b(strB, h11Var);
            return objB == e31.k ? objB : nm6.a;
        } catch (Throwable th) {
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            throw th;
        }
    }
}
