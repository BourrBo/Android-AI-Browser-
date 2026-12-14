package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cm1 {
    public static final float a = 0.125f / 18.0f;

    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1 A[LOOP:0: B:24:0x009d->B:28:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6 A[EDGE_INSN: B:65:0x00b6->B:30:0x00b6 BREAK  A[LOOP:0: B:24:0x009d->B:28:0x00b1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0089 -> B:23:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(com.aibrowser.runtime.d36 r17, com.aibrowser.runtime.ap4 r18, com.aibrowser.runtime.uo4 r19, com.aibrowser.runtime.s10 r20) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.a(com.aibrowser.runtime.d36, com.aibrowser.runtime.ap4, com.aibrowser.runtime.uo4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[LOOP:0: B:23:0x0067->B:27:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x007f A[EDGE_INSN: B:54:0x007f->B:29:0x007f BREAK  A[LOOP:0: B:23:0x0067->B:27:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005a -> B:22:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(com.aibrowser.runtime.d36 r12, long r13, com.aibrowser.runtime.h11 r15) {
        /*
            boolean r0 = r15 instanceof com.aibrowser.runtime.tl1
            if (r0 == 0) goto L13
            r0 = r15
            com.aibrowser.runtime.tl1 r0 = (com.aibrowser.runtime.tl1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.tl1 r0 = new com.aibrowser.runtime.tl1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.m
            int r1 = r0.n
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2d
            com.aibrowser.runtime.l15 r12 = r0.l
            com.aibrowser.runtime.d36 r13 = r0.k
            com.aibrowser.runtime.et2.M(r15)
            r11 = r13
            r13 = r12
            r12 = r11
            goto L5d
        L2d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r12)
            return r3
        L33:
            com.aibrowser.runtime.et2.M(r15)
            com.aibrowser.runtime.f36 r15 = r12.o
            com.aibrowser.runtime.to4 r15 = r15.C
            boolean r15 = i(r15, r13)
            if (r15 == 0) goto L42
            goto Lc2
        L42:
            com.aibrowser.runtime.l15 r15 = new com.aibrowser.runtime.l15
            r15.<init>()
            r15.k = r13
        L49:
            r0.k = r12
            r0.l = r15
            r0.n = r2
            com.aibrowser.runtime.uo4 r13 = com.aibrowser.runtime.uo4.l
            java.lang.Object r13 = r12.b(r13, r0)
            com.aibrowser.runtime.e31 r14 = com.aibrowser.runtime.e31.k
            if (r13 != r14) goto L5a
            return r14
        L5a:
            r11 = r15
            r15 = r13
            r13 = r11
        L5d:
            com.aibrowser.runtime.to4 r15 = (com.aibrowser.runtime.to4) r15
            java.util.List r14 = r15.a
            int r1 = r14.size()
            r4 = 0
            r5 = r4
        L67:
            if (r5 >= r1) goto L7e
            java.lang.Object r6 = r14.get(r5)
            r7 = r6
            com.aibrowser.runtime.ap4 r7 = (com.aibrowser.runtime.ap4) r7
            long r7 = r7.a
            long r9 = r13.k
            boolean r7 = com.aibrowser.runtime.ao2.r(r7, r9)
            if (r7 == 0) goto L7b
            goto L7f
        L7b:
            int r5 = r5 + 1
            goto L67
        L7e:
            r6 = r3
        L7f:
            com.aibrowser.runtime.ap4 r6 = (com.aibrowser.runtime.ap4) r6
            if (r6 != 0) goto L85
            r6 = r3
            goto Lb9
        L85:
            boolean r14 = com.aibrowser.runtime.qu2.n(r6)
            if (r14 == 0) goto Lad
            java.util.List r14 = r15.a
            int r15 = r14.size()
        L91:
            if (r4 >= r15) goto La2
            java.lang.Object r1 = r14.get(r4)
            r5 = r1
            com.aibrowser.runtime.ap4 r5 = (com.aibrowser.runtime.ap4) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L9f
            goto La3
        L9f:
            int r4 = r4 + 1
            goto L91
        La2:
            r1 = r3
        La3:
            com.aibrowser.runtime.ap4 r1 = (com.aibrowser.runtime.ap4) r1
            if (r1 != 0) goto La8
            goto Lb9
        La8:
            long r14 = r1.a
            r13.k = r14
            goto Lc3
        Lad:
            long r14 = com.aibrowser.runtime.qu2.C(r6, r2)
            r4 = 0
            boolean r14 = com.aibrowser.runtime.c34.b(r14, r4)
            if (r14 != 0) goto Lc3
        Lb9:
            if (r6 == 0) goto Lc2
            boolean r12 = r6.c()
            if (r12 != 0) goto Lc2
            return r6
        Lc2:
            return r3
        Lc3:
            r15 = r13
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.b(com.aibrowser.runtime.d36, long, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf A[LOOP:0: B:26:0x00ba->B:30:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8 A[EDGE_INSN: B:68:0x00d8->B:32:0x00d8 BREAK  A[LOOP:0: B:26:0x00ba->B:30:0x00cf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x016c -> B:62:0x0172). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(com.aibrowser.runtime.d36 r18, long r19, int r21, com.aibrowser.runtime.sc0 r22, com.aibrowser.runtime.s10 r23) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.c(com.aibrowser.runtime.d36, long, int, com.aibrowser.runtime.sc0, com.aibrowser.runtime.s10):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.aibrowser.runtime.m15] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public static final Object d(d36 d36Var, long j, h11 h11Var) {
        vl1 vl1Var;
        Object obj;
        ap4 ap4Var;
        i15 i15Var;
        if (h11Var instanceof vl1) {
            vl1Var = (vl1) h11Var;
            int i = vl1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vl1Var.o = i - Integer.MIN_VALUE;
            } else {
                vl1Var = new vl1(h11Var);
            }
        } else {
            vl1Var = new vl1(h11Var);
        }
        Object obj2 = vl1Var.n;
        int i2 = vl1Var.o;
        try {
            if (i2 == 0) {
                et2.M(obj2);
                if (!i(d36Var.o.C, j)) {
                    List list = d36Var.o.C.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (ao2.r(((ap4) obj).a, j)) {
                            break;
                        }
                        i3++;
                    }
                    ap4Var = (ap4) obj;
                    if (ap4Var != null) {
                        m15 m15Var = new m15();
                        m15 m15Var2 = new m15();
                        m15Var2.k = ap4Var;
                        long jB = d36Var.d().b();
                        i15 i15Var2 = new i15();
                        o82 wl1Var = new wl1(i15Var2, m15Var2, m15Var, null);
                        vl1Var.k = ap4Var;
                        vl1Var.l = m15Var;
                        vl1Var.m = i15Var2;
                        vl1Var.o = 1;
                        Object objE = d36Var.e(jB, wl1Var, vl1Var);
                        Object obj3 = e31.k;
                        if (objE == obj3) {
                            return obj3;
                        }
                        i15Var = i15Var2;
                        j = m15Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i15Var = vl1Var.m;
            m15 m15Var3 = vl1Var.l;
            ap4Var = vl1Var.k;
            et2.M(obj2);
            j = m15Var3;
            if (i15Var.k) {
                ap4 ap4Var2 = (ap4) j.k;
                return ap4Var2 == null ? ap4Var : ap4Var2;
            }
            return null;
        } catch (vo4 unused) {
            ap4 ap4Var3 = (ap4) j.k;
            return ap4Var3 == null ? ap4Var : ap4Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[LOOP:0: B:26:0x00b6->B:30:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[EDGE_INSN: B:68:0x00d4->B:32:0x00d4 BREAK  A[LOOP:0: B:26:0x00b6->B:30:0x00cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x015f -> B:62:0x0165). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(com.aibrowser.runtime.d36 r18, long r19, com.aibrowser.runtime.aq4 r21, com.aibrowser.runtime.s10 r22) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.e(com.aibrowser.runtime.d36, long, com.aibrowser.runtime.aq4, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final Object f(fp4 fp4Var, k82 k82Var, z72 z72Var, z72 z72Var2, o82 o82Var, h11 h11Var) {
        Object objJ = he.j(fp4Var, new yl1(new xx0((byte) 14), new z50((Object) k82Var, (byte) 11), o82Var, z72Var2, new i8(z72Var, (byte) 3), (g11) null), h11Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objJ != e31Var) {
            objJ = nm6Var;
        }
        return objJ == e31Var ? objJ : nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(com.aibrowser.runtime.d36 r4, long r5, com.aibrowser.runtime.k82 r7, com.aibrowser.runtime.h11 r8) {
        /*
            boolean r0 = r8 instanceof com.aibrowser.runtime.zl1
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.zl1 r0 = (com.aibrowser.runtime.zl1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.zl1 r0 = new com.aibrowser.runtime.zl1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.m
            int r1 = r0.n
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            com.aibrowser.runtime.k82 r4 = r0.l
            com.aibrowser.runtime.d36 r5 = r0.k
            com.aibrowser.runtime.et2.M(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r4)
            r4 = 0
            return r4
        L32:
            com.aibrowser.runtime.et2.M(r8)
        L35:
            r0.k = r4
            r0.l = r7
            r0.n = r2
            java.lang.Object r8 = b(r4, r5, r0)
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r8 != r5) goto L44
            return r5
        L44:
            com.aibrowser.runtime.ap4 r8 = (com.aibrowser.runtime.ap4) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = com.aibrowser.runtime.qu2.n(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.A(r8)
            long r5 = r8.a
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.g(com.aibrowser.runtime.d36, long, com.aibrowser.runtime.k82, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[LOOP:0: B:24:0x0085->B:28:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x009e A[EDGE_INSN: B:72:0x009e->B:30:0x009e BREAK  A[LOOP:0: B:24:0x0085->B:28:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(com.aibrowser.runtime.d36 r17, long r18, com.aibrowser.runtime.f0 r20, com.aibrowser.runtime.s10 r21) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.h(com.aibrowser.runtime.d36, long, com.aibrowser.runtime.f0, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final boolean i(to4 to4Var, long j) {
        Object obj;
        List list = to4Var.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (ao2.r(((ap4) obj).a, j)) {
                break;
            }
            i++;
        }
        ap4 ap4Var = (ap4) obj;
        if (ap4Var != null && ap4Var.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float j(as6 as6Var, int i) {
        return i == 2 ? as6Var.f() * a : as6Var.f();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0453 -> B:92:0x0401). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0491 -> B:165:0x0600). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x05ea -> B:162:0x05f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x061a -> B:86:0x03da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0688 -> B:179:0x0691). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x024c -> B:32:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x02ef -> B:32:0x0250). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0347 -> B:78:0x03b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x03a1 -> B:75:0x03a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18961. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object k(com.aibrowser.runtime.d36 r28, com.aibrowser.runtime.ap4 r29, com.aibrowser.runtime.xx0 r30, com.aibrowser.runtime.z50 r31, com.aibrowser.runtime.o82 r32, com.aibrowser.runtime.z72 r33, com.aibrowser.runtime.i8 r34, com.aibrowser.runtime.s10 r35) {
        /*
            Method dump skipped, instruction units count: 1896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.cm1.k(com.aibrowser.runtime.d36, com.aibrowser.runtime.ap4, com.aibrowser.runtime.xx0, com.aibrowser.runtime.z50, com.aibrowser.runtime.o82, com.aibrowser.runtime.z72, com.aibrowser.runtime.i8, com.aibrowser.runtime.s10):java.lang.Object");
    }
}
