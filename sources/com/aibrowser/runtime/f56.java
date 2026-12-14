package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f56 {
    public static final oj0 a = new oj0(3, null, 3);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(com.aibrowser.runtime.d36 r5, boolean r6, com.aibrowser.runtime.uo4 r7, com.aibrowser.runtime.s10 r8) {
        /*
            boolean r0 = r8 instanceof com.aibrowser.runtime.v46
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.v46 r0 = (com.aibrowser.runtime.v46) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.v46 r0 = new com.aibrowser.runtime.v46
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.n
            int r1 = r0.o
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.m
            com.aibrowser.runtime.uo4 r6 = r0.l
            com.aibrowser.runtime.d36 r7 = r0.k
            com.aibrowser.runtime.et2.M(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r5)
            r5 = 0
            return r5
        L36:
            com.aibrowser.runtime.et2.M(r8)
        L39:
            r0.k = r5
            r0.l = r7
            r0.m = r6
            r0.o = r2
            java.lang.Object r8 = r5.b(r7, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r8 != r1) goto L4a
            return r1
        L4a:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            r1 = 0
            boolean r3 = f(r8, r6, r1)
            if (r3 == 0) goto L39
            java.util.List r5 = r8.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f56.a(com.aibrowser.runtime.d36, boolean, com.aibrowser.runtime.uo4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static /* synthetic */ Object b(d36 d36Var, s10 s10Var, int i) {
        return a(d36Var, (i & 1) != 0, (i & 2) != 0 ? uo4.l : uo4.k, s10Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(com.aibrowser.runtime.d36 r5, com.aibrowser.runtime.uo4 r6, com.aibrowser.runtime.s10 r7) {
        /*
            boolean r0 = r7 instanceof com.aibrowser.runtime.w46
            if (r0 == 0) goto L13
            r0 = r7
            com.aibrowser.runtime.w46 r0 = (com.aibrowser.runtime.w46) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.w46 r0 = new com.aibrowser.runtime.w46
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.m
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            com.aibrowser.runtime.uo4 r5 = r0.l
            com.aibrowser.runtime.d36 r6 = r0.k
            com.aibrowser.runtime.et2.M(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L45
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r5)
            r5 = 0
            return r5
        L33:
            com.aibrowser.runtime.et2.M(r7)
        L36:
            r0.k = r5
            r0.l = r6
            r0.n = r2
            java.lang.Object r7 = r5.b(r6, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r7 != r1) goto L45
            return r1
        L45:
            com.aibrowser.runtime.to4 r7 = (com.aibrowser.runtime.to4) r7
            r1 = 0
            boolean r3 = f(r7, r1, r2)
            if (r3 == 0) goto L36
            java.util.List r5 = r7.a
            java.lang.Object r5 = r5.get(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f56.c(com.aibrowser.runtime.d36, com.aibrowser.runtime.uo4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[LOOP:0: B:19:0x004a->B:20:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[LOOP:1: B:22:0x005e->B:26:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(com.aibrowser.runtime.d36 r7, com.aibrowser.runtime.h11 r8) {
        /*
            boolean r0 = r8 instanceof com.aibrowser.runtime.x46
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.x46 r0 = (com.aibrowser.runtime.x46) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.aibrowser.runtime.x46 r0 = new com.aibrowser.runtime.x46
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.l
            int r1 = r0.m
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            com.aibrowser.runtime.d36 r7 = r0.k
            com.aibrowser.runtime.et2.M(r8)
            goto L40
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            r7 = 0
            return r7
        L2e:
            com.aibrowser.runtime.et2.M(r8)
        L31:
            r0.k = r7
            r0.m = r2
            com.aibrowser.runtime.uo4 r8 = com.aibrowser.runtime.uo4.l
            java.lang.Object r8 = r7.b(r8, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r8 != r1) goto L40
            return r1
        L40:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            java.util.List r1 = r8.a
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L4a:
            if (r5 >= r3) goto L58
            java.lang.Object r6 = r1.get(r5)
            com.aibrowser.runtime.ap4 r6 = (com.aibrowser.runtime.ap4) r6
            r6.a()
            int r5 = r5 + 1
            goto L4a
        L58:
            java.util.List r8 = r8.a
            int r1 = r8.size()
        L5e:
            if (r4 >= r1) goto L6e
            java.lang.Object r3 = r8.get(r4)
            com.aibrowser.runtime.ap4 r3 = (com.aibrowser.runtime.ap4) r3
            boolean r3 = r3.d
            if (r3 == 0) goto L6b
            goto L31
        L6b:
            int r4 = r4 + 1
            goto L5e
        L6e:
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f56.d(com.aibrowser.runtime.d36, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public static Object e(fp4 fp4Var, k82 k82Var, g11 g11Var) {
        Object objE = qp2.E(new j7(fp4Var, a, k82Var, null, (byte) 11), g11Var);
        return objE == e31.k ? objE : nm6.a;
    }

    public static final boolean f(to4 to4Var, boolean z, boolean z2) {
        if (z2) {
            List list = to4Var.a;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    if ((to4Var.d & 33) != 0) {
                        break;
                    }
                    return false;
                }
                if (((ap4) list.get(i)).i != 2) {
                    break;
                }
                i++;
            }
        }
        List list2 = to4Var.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ap4 ap4Var = (ap4) list2.get(i2);
            if (!(z ? qu2.k(ap4Var) : qu2.l(ap4Var))) {
                return false;
            }
        }
        return true;
    }

    public static vx5 g(d31 d31Var, bt2 bt2Var, o82 o82Var) {
        return qp2.U(d31Var, null, g31.n, new b0(bt2Var, o82Var, null, (byte) 9), 1);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x039d  */
    /* JADX WARN: Code duplicated, block: B:102:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:104:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:106:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:109:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x017b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0196  */
    /* JADX WARN: Code duplicated, block: B:29:0x019b  */
    /* JADX WARN: Code duplicated, block: B:32:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0225  */
    /* JADX WARN: Code duplicated, block: B:46:0x0231  */
    /* JADX WARN: Code duplicated, block: B:48:0x0235  */
    /* JADX WARN: Code duplicated, block: B:49:0x023c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0240  */
    /* JADX WARN: Code duplicated, block: B:54:0x0248  */
    /* JADX WARN: Code duplicated, block: B:55:0x0258  */
    /* JADX WARN: Code duplicated, block: B:57:0x026c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x026e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0270  */
    /* JADX WARN: Code duplicated, block: B:61:0x027b  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x0312  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x031d  */
    /* JADX WARN: Code duplicated, block: B:83:0x033b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0351  */
    /* JADX WARN: Code duplicated, block: B:89:0x0378  */
    /* JADX WARN: Code duplicated, block: B:92:0x0384  */
    /* JADX WARN: Code duplicated, block: B:94:0x0388  */
    /* JADX WARN: Code duplicated, block: B:96:0x0395  */
    /* JADX WARN: Code duplicated, block: B:98:0x0399  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14, types: [com.aibrowser.runtime.ap4] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r27v1, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aibrowser.runtime.g11, com.aibrowser.runtime.u21] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v31, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r5v34, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    public static final Object h(d36 d36Var, d31 d31Var, ys4 ys4Var, p82 p82Var, k82 k82Var, s10 s10Var) throws Throwable {
        c56 c56Var;
        d31 d31Var2;
        ys4 ys4Var2;
        ?? r5;
        p82 p82Var2;
        k82 k82Var2;
        byte b;
        Object objB;
        k82 k82Var3;
        k82 k82Var4;
        ap4 ap4Var;
        vx5 vx5VarU;
        ys4 ys4Var3;
        Object objI;
        d36 d36Var2;
        bt2 bt2Var;
        d31 d31Var3;
        k82 k82Var5;
        p82 p82Var3;
        ys4 ys4Var4;
        Object objJ;
        p82 p82Var4;
        k82 k82Var6;
        d31 d31Var4;
        k82 k82Var7;
        k82 k82Var8;
        ap4 ap4VarA;
        ys4 ys4Var5;
        vx5 vx5VarG;
        vx5 vx5Var;
        Object objF;
        k82 k82Var9;
        p82 p82Var5;
        d36 d36Var3;
        k82 k82Var10;
        k82 k82Var11;
        ap4 ap4Var2;
        bt2 bt2Var2;
        ui3 ui3Var;
        g11 g11Var;
        ys4 ys4Var6;
        d31 d31Var5;
        ap4 ap4Var3;
        g11 g11Var2;
        vx5 vx5VarU2;
        ys4 ys4Var7;
        k82 k82Var12;
        Object objI2;
        bt2 bt2Var3;
        ap4 ap4Var4;
        k82 k82Var13;
        k82 k82Var14;
        ap4 ap4Var5;
        ys4 ys4Var8;
        d31 d31Var6;
        k82 k82Var15;
        d36 d36Var4;
        bt2 bt2Var4;
        ap4 ap4Var6;
        k82 k82Var16;
        k82 k82Var17;
        d31 d31Var7;
        k82 k82Var18;
        ?? r13;
        ?? r6;
        k82 k82Var19;
        ui3 ui3Var2;
        Object objA;
        bt2 bt2Var5;
        d31 d31Var8;
        ?? r7;
        d36 d36Var5 = d36Var;
        if (s10Var instanceof c56) {
            c56Var = (c56) s10Var;
            int i = c56Var.u;
            if ((i & Integer.MIN_VALUE) != 0) {
                c56Var.u = i - Integer.MIN_VALUE;
            } else {
                c56Var = new c56(s10Var);
            }
        } else {
            c56Var = new c56(s10Var);
        }
        Object objJ2 = c56Var.t;
        int i2 = c56Var.u;
        g31 g31Var = g31.n;
        uo4 uo4Var = uo4.l;
        ti3 ti3Var = ti3.a;
        oj0 oj0Var = a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (i2) {
            case 0:
                et2.M(objJ2);
                c56Var.k = d36Var5;
                d31Var2 = d31Var;
                c56Var.l = d31Var2;
                ys4Var2 = ys4Var;
                c56Var.m = ys4Var2;
                r5 = 0;
                c56Var.n = null;
                c56Var.o = null;
                p82Var2 = p82Var;
                c56Var.p = p82Var2;
                k82Var2 = k82Var;
                c56Var.q = k82Var2;
                b = 1;
                c56Var.u = 1;
                objB = b(d36Var5, c56Var, 3);
                if (objB != e31Var) {
                    k82Var3 = null;
                    k82Var4 = null;
                    ap4 ap4Var7 = (ap4) objB;
                    ap4Var7.a();
                    ap4Var = ap4Var7;
                    vx5VarU = qp2.U(d31Var2, r5, g31Var, new a56(ys4Var2, r5, b), b);
                    if (p82Var2 != oj0Var) {
                        ys4 ys4Var9 = ys4Var2;
                        ys4Var3 = ys4Var9;
                        g(d31Var2, vx5VarU, new y46(p82Var2, ys4Var9, ap4Var, r5, (byte) 1));
                    } else {
                        ys4Var3 = ys4Var2;
                    }
                    if (k82Var3 == null) {
                        c56Var.k = d36Var5;
                        c56Var.l = d31Var2;
                        c56Var.m = ys4Var3;
                        c56Var.n = k82Var4;
                        c56Var.o = k82Var3;
                        c56Var.p = p82Var2;
                        c56Var.q = k82Var2;
                        c56Var.r = vx5VarU;
                        c56Var.u = 2;
                        objJ = j(d36Var5, uo4Var, c56Var);
                        if (objJ != e31Var) {
                            d36Var2 = d36Var5;
                            bt2Var = vx5VarU;
                            p82Var4 = p82Var2;
                            k82Var6 = k82Var3;
                            d31Var4 = d31Var2;
                            objJ2 = objJ;
                            k82Var7 = k82Var2;
                            k82Var8 = k82Var4;
                            ap4VarA = (ap4) objJ2;
                            ys4 ys4Var10 = ys4Var3;
                            p82Var3 = p82Var4;
                            ys4Var5 = ys4Var10;
                            if (ap4VarA == null) {
                                vx5VarG = g(d31Var4, bt2Var, new z46(ys4Var5, null, (byte) 3));
                            } else {
                                ap4VarA.a();
                                vx5VarG = g(d31Var4, bt2Var, new z46(ys4Var5, null, (byte) 4));
                            }
                            if (ap4VarA != null) {
                                if (k82Var8 == null) {
                                    c56Var.k = d36Var2;
                                    c56Var.l = d31Var4;
                                    c56Var.m = ys4Var5;
                                    c56Var.n = k82Var8;
                                    c56Var.o = k82Var6;
                                    c56Var.p = p82Var3;
                                    c56Var.q = k82Var7;
                                    c56Var.r = ap4VarA;
                                    c56Var.s = vx5VarG;
                                    c56Var.u = 5;
                                    vx5Var = vx5VarG;
                                    objF = d36Var2.f(d36Var2.d().a(), new hl5(ap4VarA, null), c56Var);
                                    if (objF != e31Var) {
                                        p82 p82Var6 = p82Var3;
                                        k82Var9 = k82Var8;
                                        p82Var5 = p82Var6;
                                        d36Var3 = d36Var2;
                                        k82Var10 = k82Var6;
                                        k82Var11 = k82Var7;
                                        ap4Var2 = ap4VarA;
                                        objJ2 = objF;
                                        bt2Var2 = vx5Var;
                                        ap4Var3 = (ap4) objJ2;
                                        if (ap4Var3 != null) {
                                            g11Var2 = null;
                                            vx5VarU2 = qp2.U(d31Var4, null, g31Var, new mg(bt2Var2, ys4Var5, g11Var2, (byte) 7), 1);
                                            if (p82Var5 != oj0Var) {
                                                ys4 ys4Var11 = ys4Var5;
                                                p82 p82Var7 = p82Var5;
                                                ys4Var7 = ys4Var11;
                                                k82Var12 = null;
                                                g(d31Var4, vx5VarU2, new y46(p82Var7, ys4Var11, ap4Var3, g11Var2, (byte) 2));
                                            } else {
                                                ys4Var7 = ys4Var5;
                                                k82Var12 = null;
                                            }
                                            if (k82Var10 == null) {
                                                c56Var.k = d31Var4;
                                                c56Var.l = ys4Var7;
                                                c56Var.m = k82Var9;
                                                c56Var.n = k82Var11;
                                                c56Var.o = vx5VarU2;
                                                c56Var.p = ap4Var2;
                                                c56Var.q = k82Var12;
                                                c56Var.r = k82Var12;
                                                c56Var.s = k82Var12;
                                                c56Var.u = 6;
                                                objJ2 = j(d36Var3, uo4Var, c56Var);
                                                if (objJ2 != e31Var) {
                                                    ap4 ap4Var8 = ap4Var2;
                                                    bt2Var4 = vx5VarU2;
                                                    ap4Var6 = ap4Var8;
                                                    k82Var16 = k82Var11;
                                                    k82Var17 = k82Var9;
                                                    d31Var7 = d31Var4;
                                                    k82Var18 = k82Var12;
                                                    r6 = k82Var18;
                                                    r13 = (ap4) objJ2;
                                                    if (r13 != 0) {
                                                        r13.a();
                                                        g(d31Var7, bt2Var4, new z46(ys4Var7, r6, (byte) 5));
                                                        k82Var17.A(new c34(r13.c));
                                                        return nm6Var;
                                                    }
                                                    g(d31Var7, bt2Var4, new z46(ys4Var7, r6, (byte) 6));
                                                    if (k82Var16 != null) {
                                                        k82Var16.A(new c34(ap4Var6.c));
                                                        return nm6Var;
                                                    }
                                                }
                                            } else {
                                                c56Var.k = d36Var3;
                                                c56Var.l = d31Var4;
                                                c56Var.m = ys4Var7;
                                                c56Var.n = k82Var9;
                                                c56Var.o = k82Var10;
                                                c56Var.p = k82Var11;
                                                c56Var.q = vx5VarU2;
                                                c56Var.r = ap4Var2;
                                                c56Var.s = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x032f: IPUT (r26v2 ?? I:??[OBJECT, ARRAY]), (r2v2 'c56Var' com.aibrowser.runtime.c56) (LINE:816) com.aibrowser.runtime.c56.s java.lang.Object in method: com.aibrowser.runtime.f56.h(com.aibrowser.runtime.d36, com.aibrowser.runtime.d31, com.aibrowser.runtime.ys4, com.aibrowser.runtime.p82, com.aibrowser.runtime.k82, com.aibrowser.runtime.s10):java.lang.Object, file: classes.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v2 ??
                                                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 1002
                                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f56.h(com.aibrowser.runtime.d36, com.aibrowser.runtime.d31, com.aibrowser.runtime.ys4, com.aibrowser.runtime.p82, com.aibrowser.runtime.k82, com.aibrowser.runtime.s10):java.lang.Object");
                                            }

                                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                            public static final Object i(d36 d36Var, uo4 uo4Var, h11 h11Var) throws Throwable {
                                                d56 d56Var;
                                                m15 m15Var;
                                                if (h11Var instanceof d56) {
                                                    d56Var = (d56) h11Var;
                                                    int i = d56Var.m;
                                                    if ((i & Integer.MIN_VALUE) != 0) {
                                                        d56Var.m = i - Integer.MIN_VALUE;
                                                    } else {
                                                        d56Var = new d56(h11Var);
                                                    }
                                                } else {
                                                    d56Var = new d56(h11Var);
                                                }
                                                Object obj = d56Var.l;
                                                int i2 = d56Var.m;
                                                g11 g11Var = null;
                                                try {
                                                    if (i2 == 0) {
                                                        et2.M(obj);
                                                        m15 m15Var2 = new m15();
                                                        m15Var2.k = ri3.a;
                                                        long jB = d36Var.d().b();
                                                        o82 xi3Var = new xi3(uo4Var, m15Var2, g11Var, (byte) 2);
                                                        d56Var.k = m15Var2;
                                                        d56Var.m = 1;
                                                        Object objE = d36Var.e(jB, xi3Var, d56Var);
                                                        Object obj2 = e31.k;
                                                        if (objE == obj2) {
                                                            return obj2;
                                                        }
                                                        m15Var = m15Var2;
                                                    } else {
                                                        if (i2 != 1) {
                                                            lw.r("call to 'resume' before 'invoke' with coroutine");
                                                            return null;
                                                        }
                                                        m15Var = d56Var.k;
                                                        et2.M(obj);
                                                    }
                                                    return m15Var.k;
                                                } catch (vo4 unused) {
                                                    return ti3.a;
                                                }
                                            }

                                            /* JADX WARN: Code duplicated, block: B:24:0x0070  */
                                            /* JADX WARN: Code duplicated, block: B:28:0x0083  */
                                            /* JADX WARN: Code duplicated, block: B:30:0x008f  */
                                            /* JADX WARN: Code duplicated, block: B:44:0x00cd A[LOOP:1: B:23:0x006e->B:44:0x00cd, LOOP_END] */
                                            /* JADX WARN: Code duplicated, block: B:50:0x007c A[SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0031). Please report as a decompilation issue!!! */
                                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                                */
                                            public static final java.lang.Object j(com.aibrowser.runtime.d36 r17, com.aibrowser.runtime.uo4 r18, com.aibrowser.runtime.s10 r19) {
                                                /*
                                                    Method dump skipped, instruction units count: 213
                                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f56.j(com.aibrowser.runtime.d36, com.aibrowser.runtime.uo4, com.aibrowser.runtime.s10):java.lang.Object");
                                            }
                                        }
