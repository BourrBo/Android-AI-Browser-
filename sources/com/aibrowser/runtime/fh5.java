package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fh5 {
    public final z85 a;
    public final d14 b;
    public final eh0 c;
    public final wr1 d;
    public final xy5 e;
    public final xy5 f;
    public final xy5 g;
    public final xy5 h;
    public final xy5 i;
    public final xy5 j;
    public final xy5 k;
    public final k85 l;
    public final y85 m;
    public final mz4 n;
    public final mz4 o;
    public final mz4 p;
    public final mz4 q;
    public final mz4 r;
    public final mz4 s;
    public final mz4 t;

    public fh5(z85 z85Var, d14 d14Var, eh0 eh0Var, wr1 wr1Var) {
        wr1Var.getClass();
        this.a = z85Var;
        this.b = d14Var;
        this.c = eh0Var;
        this.d = wr1Var;
        xy5 xy5VarM = rl3.m("");
        this.e = xy5VarM;
        Boolean bool = Boolean.FALSE;
        xy5 xy5VarM2 = rl3.m(bool);
        this.f = xy5VarM2;
        xy5 xy5VarM3 = rl3.m(lz0.k);
        this.g = xy5VarM3;
        xy5 xy5VarM4 = rl3.m(bool);
        this.h = xy5VarM4;
        xy5 xy5VarM5 = rl3.m("");
        this.i = xy5VarM5;
        xy5 xy5VarM6 = rl3.m("");
        this.j = xy5VarM6;
        xy5 xy5VarM7 = rl3.m(null);
        this.k = xy5VarM7;
        this.l = new k85(fj8.a(((ag5) d14Var.l).a, new String[]{"search_connectors"}, new uc5((byte) 6)), (byte) 1);
        this.m = new y85(fj8.a(z85Var.a.a, new String[]{"search_health_samples"}, new uc5((byte) 9)), (byte) 0);
        this.n = qp2.q(xy5VarM);
        this.o = qp2.q(xy5VarM2);
        this.p = qp2.q(xy5VarM3);
        this.q = qp2.q(xy5VarM4);
        this.r = qp2.q(xy5VarM5);
        this.s = qp2.q(xy5VarM6);
        this.t = qp2.q(xy5VarM7);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h11 h11Var) {
        zg5 zg5Var;
        if (h11Var instanceof zg5) {
            zg5Var = (zg5) h11Var;
            int i = zg5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                zg5Var.m = i - Integer.MIN_VALUE;
            } else {
                zg5Var = new zg5(this, h11Var);
            }
        } else {
            zg5Var = new zg5(this, h11Var);
        }
        Object obj = zg5Var.k;
        int i2 = zg5Var.m;
        nm6 nm6Var = nm6.a;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            z85 z85Var = this.a;
            zg5Var.m = 1;
            Object objC = le8.c(zg5Var, new uc5((byte) 8), z85Var.a.a, false, true);
            e31 e31Var = e31.k;
            if (objC != e31Var) {
                objC = nm6Var;
            }
            if (objC != e31Var) {
                objC = nm6Var;
            }
            return objC == e31Var ? e31Var : nm6Var;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r11 == r8) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r10, com.aibrowser.runtime.h11 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.aibrowser.runtime.ah5
            if (r0 == 0) goto L13
            r0 = r11
            com.aibrowser.runtime.ah5 r0 = (com.aibrowser.runtime.ah5) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.ah5 r0 = new com.aibrowser.runtime.ah5
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.l
            int r1 = r0.n
            com.aibrowser.runtime.nm6 r2 = com.aibrowser.runtime.nm6.a
            r3 = 0
            com.aibrowser.runtime.d14 r4 = r9.b
            r5 = 3
            r6 = 2
            r7 = 1
            com.aibrowser.runtime.e31 r8 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L47
            if (r1 == r7) goto L41
            if (r1 == r6) goto L3b
            if (r1 != r5) goto L34
            java.lang.String r10 = r0.k
            com.aibrowser.runtime.et2.M(r11)
            goto L82
        L34:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            r9 = 0
            return r9
        L3b:
            java.lang.String r10 = r0.k
            com.aibrowser.runtime.et2.M(r11)
            goto L62
        L41:
            java.lang.String r10 = r0.k
            com.aibrowser.runtime.et2.M(r11)
            goto L55
        L47:
            com.aibrowser.runtime.et2.M(r11)
            r0.k = r10
            r0.n = r7
            java.lang.Object r11 = r4.Z0(r10, r3, r0)
            if (r11 != r8) goto L55
            goto L81
        L55:
            r0.k = r10
            r0.n = r6
            com.aibrowser.runtime.wr1 r11 = r9.d
            java.lang.Object r11 = r11.b(r10, r0)
            if (r11 != r8) goto L62
            goto L81
        L62:
            r0.k = r10
            r0.n = r5
            java.lang.Object r11 = r4.l
            com.aibrowser.runtime.ag5 r11 = (com.aibrowser.runtime.ag5) r11
            com.aibrowser.runtime.x75 r11 = r11.a
            com.aibrowser.runtime.h30 r1 = new com.aibrowser.runtime.h30
            r4 = 14
            r1.<init>(r10, r4)
            java.lang.Object r11 = com.aibrowser.runtime.le8.c(r0, r1, r11, r3, r7)
            if (r11 != r8) goto L7a
            goto L7b
        L7a:
            r11 = r2
        L7b:
            if (r11 != r8) goto L7e
            goto L7f
        L7e:
            r11 = r2
        L7f:
            if (r11 != r8) goto L82
        L81:
            return r8
        L82:
            com.aibrowser.runtime.xy5 r11 = r9.k
            java.lang.Object r11 = r11.getValue()
            boolean r10 = com.aibrowser.runtime.qp2.o(r11, r10)
            if (r10 == 0) goto L91
            r9.e()
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fh5.b(java.lang.String, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x024c  */
    /* JADX WARN: Code duplicated, block: B:119:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bf A[PHI: r0 r2 r4 r5 r7
  0x02bf: PHI (r0v8 ??) = (r0v7 ??), (r0v7 ??), (r0v56 ??) binds: [B:138:0x02bf, B:127:0x02bc, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x02bf: PHI (r2v5 ??) = (r2v4 ??), (r2v4 ??), (r2v29 ??) binds: [B:138:0x02bf, B:127:0x02bc, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x02bf: PHI (r4v8 java.lang.Object) = (r4v7 java.lang.Object), (r4v7 java.lang.Object), (r4v40 java.lang.Object) binds: [B:138:0x02bf, B:127:0x02bc, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x02bf: PHI (r5v5 ??) = (r5v4 ??), (r5v4 ??), (r5v26 ??) binds: [B:138:0x02bf, B:127:0x02bc, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x02bf: PHI (r7v5 ??) = (r7v4 ??), (r7v4 ??), (r7v35 ??) binds: [B:138:0x02bf, B:127:0x02bc, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:146:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b6 A[Catch: all -> 0x01e6, TRY_ENTER, TryCatch #5 {all -> 0x01e6, blocks: (B:68:0x01b6, B:70:0x01ba, B:79:0x01eb, B:80:0x01f2, B:81:0x01f3, B:84:0x0201), top: B:148:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ba A[Catch: all -> 0x01e6, TryCatch #5 {all -> 0x01e6, blocks: (B:68:0x01b6, B:70:0x01ba, B:79:0x01eb, B:80:0x01f2, B:81:0x01f3, B:84:0x0201), top: B:148:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01db  */
    /* JADX WARN: Code duplicated, block: B:79:0x01eb A[Catch: all -> 0x01e6, TryCatch #5 {all -> 0x01e6, blocks: (B:68:0x01b6, B:70:0x01ba, B:79:0x01eb, B:80:0x01f2, B:81:0x01f3, B:84:0x0201), top: B:148:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01f3 A[Catch: all -> 0x01e6, TRY_LEAVE, TryCatch #5 {all -> 0x01e6, blocks: (B:68:0x01b6, B:70:0x01ba, B:79:0x01eb, B:80:0x01f2, B:81:0x01f3, B:84:0x0201), top: B:148:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0216  */
    /* JADX WARN: Code duplicated, block: B:96:0x023f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0245 A[Catch: all -> 0x0248, TryCatch #7 {all -> 0x0248, blocks: (B:97:0x0241, B:99:0x0245, B:104:0x024d), top: B:151:0x0241 }] */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0266, code lost:
    
        if (r0 == r12) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02de, code lost:
    
        if (r1.b(r7, r11) == r12) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.aibrowser.runtime.xf5] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v56, types: [int] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aibrowser.runtime.wr1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [com.aibrowser.runtime.xf5] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [com.aibrowser.runtime.wf5, com.aibrowser.runtime.xf5, java.lang.Object, java.lang.String, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.aibrowser.runtime.wf5, com.aibrowser.runtime.xf5, java.lang.String, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.aibrowser.runtime.wf5, com.aibrowser.runtime.xf5, java.lang.String, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v16, types: [com.aibrowser.runtime.xf5] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v30, types: [com.aibrowser.runtime.xf5] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.aibrowser.runtime.xf5] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.aibrowser.runtime.xf5 r24, java.lang.String r25, com.aibrowser.runtime.wf5 r26, java.util.Set r27, java.lang.String r28, com.aibrowser.runtime.h11 r29) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fh5.c(com.aibrowser.runtime.xf5, java.lang.String, com.aibrowser.runtime.wf5, java.util.Set, java.lang.String, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(rg5 rg5Var, h11 h11Var) {
        ch5 ch5Var;
        if (h11Var instanceof ch5) {
            ch5Var = (ch5) h11Var;
            int i = ch5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ch5Var.m = i - Integer.MIN_VALUE;
            } else {
                ch5Var = new ch5(this, h11Var);
            }
        } else {
            ch5Var = new ch5(this, h11Var);
        }
        Object obj = ch5Var.k;
        int i2 = ch5Var.m;
        try {
            if (i2 == 0) {
                et2.M(obj);
                z85 z85Var = this.a;
                ch5Var.m = 1;
                Object objA = z85Var.a(rg5Var, ch5Var);
                e31 e31Var = e31.k;
                if (objA == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
        } catch (Throwable unused) {
        }
        return nm6.a;
    }

    public final void e() {
        this.e.j(null, "");
        Boolean bool = Boolean.FALSE;
        this.f.j(null, bool);
        this.h.j(null, bool);
        this.i.j(null, "");
        this.j.j(null, "");
        this.k.i(null);
        this.g.j(null, lz0.k);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:124:0x0218  */
    /* JADX WARN: Code duplicated, block: B:132:0x0235  */
    /* JADX WARN: Code duplicated, block: B:135:0x0241  */
    /* JADX WARN: Code duplicated, block: B:136:0x0243  */
    /* JADX WARN: Code duplicated, block: B:139:0x024a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0254  */
    /* JADX WARN: Code duplicated, block: B:146:0x0266  */
    /* JADX WARN: Code duplicated, block: B:147:0x0269  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x0198  */
    /* JADX WARN: Code duplicated, block: B:95:0x019a  */
    public final Object f(List list, h11 h11Var) {
        dh5 dh5Var;
        xf5 xf5Var;
        String strA;
        String string;
        String str;
        xf5 xf5Var2;
        List<xf5> list2;
        String str2;
        Set set;
        String str3;
        Set set2;
        List list3;
        Object next;
        xy5 xy5Var;
        String str4;
        String str5;
        String str6;
        Set set3;
        xf5 xf5Var3;
        List<xf5> list4;
        Set set4;
        String str7;
        String str8;
        xf5 xf5Var4;
        Object a65Var;
        String str9;
        String str10;
        Set set5;
        xf5 xf5Var5;
        xf5 xf5Var6;
        String str11;
        List list5;
        String str12;
        String str13;
        if (h11Var instanceof dh5) {
            dh5Var = (dh5) h11Var;
            int i = dh5Var.u;
            if ((i & Integer.MIN_VALUE) != 0) {
                dh5Var.u = i - Integer.MIN_VALUE;
            } else {
                dh5Var = new dh5(this, h11Var);
            }
        } else {
            dh5Var = new dh5(this, h11Var);
        }
        dh5 dh5Var2 = dh5Var;
        Object objO0 = dh5Var2.s;
        int i2 = dh5Var2.u;
        lz0 lz0Var = lz0.o;
        nm6 nm6Var = nm6.a;
        xy5 xy5Var2 = this.g;
        g11 g11Var = null;
        Object obj = e31.k;
        if (i2 == 0) {
            et2.M(objO0);
            String str14 = (String) this.k.getValue();
            if (str14 != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!qp2.o(((xf5) next).a, str14));
                xf5Var = (xf5) next;
            } else {
                xf5Var = null;
            }
            strA = et7.a((String) this.e.getValue());
            LinkedHashSet linkedHashSetN = bt7.N((String) this.j.getValue());
            String str15 = (String) this.i.getValue();
            if (str15 == null || (string = j06.K0(str15).toString()) == null || string.length() <= 0 || string.length() > 4096 || j06.g0(string, '\r') || j06.g0(string, '\n')) {
                string = null;
            }
            if (xf5Var != null) {
                xf5 xf5Var7 = xf5Var.f ? xf5Var : null;
                if (xf5Var7 != null) {
                    String str16 = xf5Var7.a;
                    dh5Var2.k = list;
                    dh5Var2.l = xf5Var;
                    dh5Var2.m = strA;
                    dh5Var2.n = linkedHashSetN;
                    dh5Var2.o = string;
                    dh5Var2.u = 1;
                    Object objC = this.d.c(str16, dh5Var2);
                    if (objC != obj) {
                        set2 = linkedHashSetN;
                        objO0 = objC;
                        list3 = list;
                    }
                }
                return obj;
            }
            str = string;
            xf5Var2 = xf5Var;
            list2 = list;
            str2 = strA;
            set = linkedHashSetN;
            str3 = null;
            if (str == null) {
                str = str3;
            }
            if (str2 != null && set != null && ((Boolean) this.f.getValue()).booleanValue()) {
                xy5Var = this.h;
                if (((Boolean) xy5Var.getValue()).booleanValue() || str != null) {
                    if (list2 != null || !list2.isEmpty()) {
                        for (xf5 xf5Var8 : list2) {
                            if (qp2.o(xf5Var8.c, str2)) {
                                str4 = xf5Var8.a;
                                if (xf5Var2 != null) {
                                    str5 = xf5Var2.a;
                                } else {
                                    str5 = null;
                                }
                                if (!qp2.o(str4, str5)) {
                                    xy5Var2.j(null, lz0Var);
                                    return nm6Var;
                                }
                            }
                        }
                    }
                    xy5Var2.j(null, lz0.l);
                    if (((Boolean) xy5Var.getValue()).booleanValue()) {
                        str6 = str;
                    } else {
                        str6 = null;
                    }
                    fg5 fg5Var = new fg5(str6, set);
                    try {
                        eh0 eh0Var = this.c;
                        dh5Var2.k = list2;
                        dh5Var2.l = xf5Var2;
                        dh5Var2.m = null;
                        dh5Var2.n = null;
                        dh5Var2.o = null;
                        dh5Var2.p = str;
                        dh5Var2.q = str2;
                        dh5Var2.r = set;
                        dh5Var2.u = 2;
                        try {
                            za1 za1Var = ui1.a;
                            set3 = set;
                            try {
                                xf5Var3 = xf5Var2;
                                try {
                                    objO0 = qp2.o0(qa1.m, new q6(str2, eh0Var, fg5Var, g11Var, (byte) 4), dh5Var2);
                                    if (objO0 != obj) {
                                        String str17 = str2;
                                        list4 = list2;
                                        set4 = set3;
                                        str7 = str;
                                        str8 = str17;
                                        xf5Var4 = xf5Var3;
                                        a65Var = (wf5) objO0;
                                        str9 = str8;
                                        str10 = str7;
                                        set5 = set4;
                                        xf5Var5 = xf5Var4;
                                        if (!(a65Var instanceof a65)) {
                                            dh5Var2.k = list4;
                                            dh5Var2.l = xf5Var5;
                                            dh5Var2.m = null;
                                            dh5Var2.n = null;
                                            dh5Var2.o = null;
                                            dh5Var2.p = null;
                                            dh5Var2.q = str9;
                                            dh5Var2.r = null;
                                            dh5Var2.u = 3;
                                            if (c(xf5Var5, str9, (wf5) a65Var, set5, str10, dh5Var2) == obj) {
                                                return obj;
                                            }
                                            xf5Var6 = xf5Var5;
                                            str11 = str9;
                                            list5 = list4;
                                            xf5 xf5Var9 = xf5Var6;
                                            str9 = str11;
                                            xf5Var5 = xf5Var9;
                                            a65Var = nm6Var;
                                            list4 = list5;
                                        }
                                        if (!(a65Var instanceof a65)) {
                                            e();
                                        }
                                        if (b65.a(a65Var) != null) {
                                            if (list4 == null) {
                                                for (xf5 xf5Var10 : list4) {
                                                    if (qp2.o(xf5Var10.c, str9)) {
                                                        str12 = xf5Var10.a;
                                                        if (xf5Var5 != null) {
                                                            str13 = xf5Var5.a;
                                                        } else {
                                                            str13 = null;
                                                        }
                                                        if (!qp2.o(str12, str13)) {
                                                        }
                                                    }
                                                }
                                                lz0Var = lz0.n;
                                            } else {
                                                while (r0.hasNext()) {
                                                    if (qp2.o(xf5Var10.c, str9)) {
                                                        str12 = xf5Var10.a;
                                                        if (xf5Var5 != null) {
                                                            str13 = xf5Var5.a;
                                                        } else {
                                                            str13 = null;
                                                        }
                                                        if (!qp2.o(str12, str13)) {
                                                        }
                                                    }
                                                }
                                                lz0Var = lz0.n;
                                            }
                                            xy5Var2.j(null, lz0Var);
                                        }
                                        return nm6Var;
                                    }
                                    return obj;
                                } catch (Throwable th) {
                                    th = th;
                                    String str18 = str2;
                                    list4 = list2;
                                    set4 = set3;
                                    str7 = str;
                                    str8 = str18;
                                    xf5Var4 = xf5Var3;
                                    a65Var = new a65(th);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                xf5Var3 = xf5Var2;
                                String str19 = str2;
                                list4 = list2;
                                set4 = set3;
                                str7 = str;
                                str8 = str19;
                                xf5Var4 = xf5Var3;
                                a65Var = new a65(th);
                                str9 = str8;
                                str10 = str7;
                                set5 = set4;
                                xf5Var5 = xf5Var4;
                                if (!(a65Var instanceof a65)) {
                                    dh5Var2.k = list4;
                                    dh5Var2.l = xf5Var5;
                                    dh5Var2.m = null;
                                    dh5Var2.n = null;
                                    dh5Var2.o = null;
                                    dh5Var2.p = null;
                                    dh5Var2.q = str9;
                                    dh5Var2.r = null;
                                    dh5Var2.u = 3;
                                    if (c(xf5Var5, str9, (wf5) a65Var, set5, str10, dh5Var2) == obj) {
                                        return obj;
                                    }
                                    xf5Var6 = xf5Var5;
                                    str11 = str9;
                                    list5 = list4;
                                    xf5 xf5Var11 = xf5Var6;
                                    str9 = str11;
                                    xf5Var5 = xf5Var11;
                                    a65Var = nm6Var;
                                    list4 = list5;
                                }
                                if (!(a65Var instanceof a65)) {
                                    e();
                                }
                                if (b65.a(a65Var) != null) {
                                    if (list4 == null) {
                                        while (r0.hasNext()) {
                                            if (qp2.o(xf5Var10.c, str9)) {
                                                str12 = xf5Var10.a;
                                                if (xf5Var5 != null) {
                                                    str13 = xf5Var5.a;
                                                } else {
                                                    str13 = null;
                                                }
                                                if (!qp2.o(str12, str13)) {
                                                }
                                            }
                                        }
                                        lz0Var = lz0.n;
                                    } else {
                                        while (r0.hasNext()) {
                                            if (qp2.o(xf5Var10.c, str9)) {
                                                str12 = xf5Var10.a;
                                                if (xf5Var5 != null) {
                                                    str13 = xf5Var5.a;
                                                } else {
                                                    str13 = null;
                                                }
                                                if (!qp2.o(str12, str13)) {
                                                }
                                            }
                                        }
                                        lz0Var = lz0.n;
                                    }
                                    xy5Var2.j(null, lz0Var);
                                }
                                return nm6Var;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            set3 = set;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        set3 = set;
                    }
                }
            }
            xy5Var2.j(null, lz0.m);
            return nm6Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set6 = dh5Var2.r;
                str11 = dh5Var2.q;
                xf5Var6 = dh5Var2.l;
                list5 = dh5Var2.k;
                try {
                    et2.M(objO0);
                    xf5 xf5Var12 = xf5Var6;
                    str9 = str11;
                    xf5Var5 = xf5Var12;
                    a65Var = nm6Var;
                } catch (Throwable th5) {
                    th = th5;
                    a65 a65Var2 = new a65(th);
                    xf5 xf5Var13 = xf5Var6;
                    str9 = str11;
                    xf5Var5 = xf5Var13;
                    a65Var = a65Var2;
                }
                list4 = list5;
                if (!(a65Var instanceof a65)) {
                    e();
                }
                if (b65.a(a65Var) != null) {
                    if (list4 == null && list4.isEmpty()) {
                        lz0Var = lz0.n;
                    } else {
                        while (r0.hasNext()) {
                            if (qp2.o(xf5Var10.c, str9)) {
                                str12 = xf5Var10.a;
                                if (xf5Var5 != null) {
                                    str13 = xf5Var5.a;
                                } else {
                                    str13 = null;
                                }
                                if (!qp2.o(str12, str13)) {
                                }
                            }
                        }
                        lz0Var = lz0.n;
                    }
                    xy5Var2.j(null, lz0Var);
                }
                return nm6Var;
            }
            set4 = dh5Var2.r;
            str8 = dh5Var2.q;
            str7 = dh5Var2.p;
            xf5Var4 = dh5Var2.l;
            list4 = dh5Var2.k;
            try {
                et2.M(objO0);
                a65Var = (wf5) objO0;
            } catch (Throwable th6) {
                th = th6;
                a65Var = new a65(th);
            }
            str9 = str8;
            str10 = str7;
            set5 = set4;
            xf5Var5 = xf5Var4;
            if (!(a65Var instanceof a65)) {
                try {
                    dh5Var2.k = list4;
                    dh5Var2.l = xf5Var5;
                    dh5Var2.m = null;
                    dh5Var2.n = null;
                    dh5Var2.o = null;
                    dh5Var2.p = null;
                    dh5Var2.q = str9;
                    dh5Var2.r = null;
                    dh5Var2.u = 3;
                    if (c(xf5Var5, str9, (wf5) a65Var, set5, str10, dh5Var2) == obj) {
                        return obj;
                    }
                    xf5Var6 = xf5Var5;
                    str11 = str9;
                    list5 = list4;
                    xf5 xf5Var14 = xf5Var6;
                    str9 = str11;
                    xf5Var5 = xf5Var14;
                    a65Var = nm6Var;
                    list4 = list5;
                } catch (Throwable th7) {
                    th = th7;
                    xf5Var6 = xf5Var5;
                    str11 = str9;
                    list5 = list4;
                    a65 a65Var3 = new a65(th);
                    xf5 xf5Var15 = xf5Var6;
                    str9 = str11;
                    xf5Var5 = xf5Var15;
                    a65Var = a65Var3;
                }
            }
            if (!(a65Var instanceof a65)) {
                e();
            }
            if (b65.a(a65Var) != null) {
                if (list4 == null) {
                    while (r0.hasNext()) {
                        if (qp2.o(xf5Var10.c, str9)) {
                            str12 = xf5Var10.a;
                            if (xf5Var5 != null) {
                                str13 = xf5Var5.a;
                            } else {
                                str13 = null;
                            }
                            if (!qp2.o(str12, str13)) {
                            }
                        }
                    }
                    lz0Var = lz0.n;
                } else {
                    while (r0.hasNext()) {
                        if (qp2.o(xf5Var10.c, str9)) {
                            str12 = xf5Var10.a;
                            if (xf5Var5 != null) {
                                str13 = xf5Var5.a;
                            } else {
                                str13 = null;
                            }
                            if (!qp2.o(str12, str13)) {
                            }
                        }
                    }
                    lz0Var = lz0.n;
                }
                xy5Var2.j(null, lz0Var);
            }
            return nm6Var;
        }
        string = dh5Var2.o;
        set2 = dh5Var2.n;
        strA = dh5Var2.m;
        xf5Var = dh5Var2.l;
        list3 = dh5Var2.k;
        et2.M(objO0);
        str3 = (String) objO0;
        Set set7 = set2;
        str = string;
        list2 = list3;
        xf5Var2 = xf5Var;
        str2 = strA;
        set = set7;
        if (str == null) {
            str = str3;
        }
        if (str2 != null) {
            xy5Var = this.h;
            if (((Boolean) xy5Var.getValue()).booleanValue()) {
            }
            if (list2 != null) {
                while (r14.hasNext()) {
                    if (qp2.o(xf5Var8.c, str2)) {
                        str4 = xf5Var8.a;
                        if (xf5Var2 != null) {
                            str5 = xf5Var2.a;
                        } else {
                            str5 = null;
                        }
                        if (!qp2.o(str4, str5)) {
                            xy5Var2.j(null, lz0Var);
                            return nm6Var;
                        }
                    }
                }
            } else {
                while (r14.hasNext()) {
                    if (qp2.o(xf5Var8.c, str2)) {
                        str4 = xf5Var8.a;
                        if (xf5Var2 != null) {
                            str5 = xf5Var2.a;
                        } else {
                            str5 = null;
                        }
                        if (!qp2.o(str4, str5)) {
                            xy5Var2.j(null, lz0Var);
                            return nm6Var;
                        }
                    }
                }
            }
            xy5Var2.j(null, lz0.l);
            if (((Boolean) xy5Var.getValue()).booleanValue()) {
                str6 = str;
            } else {
                str6 = null;
            }
            fg5 fg5Var2 = new fg5(str6, set);
            eh0 eh0Var2 = this.c;
            dh5Var2.k = list2;
            dh5Var2.l = xf5Var2;
            dh5Var2.m = null;
            dh5Var2.n = null;
            dh5Var2.o = null;
            dh5Var2.p = str;
            dh5Var2.q = str2;
            dh5Var2.r = set;
            dh5Var2.u = 2;
            za1 za1Var2 = ui1.a;
            set3 = set;
            xf5Var3 = xf5Var2;
            objO0 = qp2.o0(qa1.m, new q6(str2, eh0Var2, fg5Var2, g11Var, (byte) 4), dh5Var2);
            if (objO0 != obj) {
                String str110 = str2;
                list4 = list2;
                set4 = set3;
                str7 = str;
                str8 = str110;
                xf5Var4 = xf5Var3;
                a65Var = (wf5) objO0;
                str9 = str8;
                str10 = str7;
                set5 = set4;
                xf5Var5 = xf5Var4;
                if (!(a65Var instanceof a65)) {
                    dh5Var2.k = list4;
                    dh5Var2.l = xf5Var5;
                    dh5Var2.m = null;
                    dh5Var2.n = null;
                    dh5Var2.o = null;
                    dh5Var2.p = null;
                    dh5Var2.q = str9;
                    dh5Var2.r = null;
                    dh5Var2.u = 3;
                    if (c(xf5Var5, str9, (wf5) a65Var, set5, str10, dh5Var2) == obj) {
                        return obj;
                    }
                    xf5Var6 = xf5Var5;
                    str11 = str9;
                    list5 = list4;
                    xf5 xf5Var16 = xf5Var6;
                    str9 = str11;
                    xf5Var5 = xf5Var16;
                    a65Var = nm6Var;
                    list4 = list5;
                }
                if (!(a65Var instanceof a65)) {
                    e();
                }
                if (b65.a(a65Var) != null) {
                    if (list4 == null) {
                        while (r0.hasNext()) {
                            if (qp2.o(xf5Var10.c, str9)) {
                                str12 = xf5Var10.a;
                                if (xf5Var5 != null) {
                                    str13 = xf5Var5.a;
                                } else {
                                    str13 = null;
                                }
                                if (!qp2.o(str12, str13)) {
                                }
                            }
                        }
                        lz0Var = lz0.n;
                    } else {
                        while (r0.hasNext()) {
                            if (qp2.o(xf5Var10.c, str9)) {
                                str12 = xf5Var10.a;
                                if (xf5Var5 != null) {
                                    str13 = xf5Var5.a;
                                } else {
                                    str13 = null;
                                }
                                if (!qp2.o(str12, str13)) {
                                }
                            }
                        }
                        lz0Var = lz0.n;
                    }
                    xy5Var2.j(null, lz0Var);
                }
                return nm6Var;
            }
            return obj;
        }
        xy5Var2.j(null, lz0.m);
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r11 == r6) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(com.aibrowser.runtime.uf5 r9, java.util.List r10, com.aibrowser.runtime.h11 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.aibrowser.runtime.eh5
            if (r0 == 0) goto L13
            r0 = r11
            com.aibrowser.runtime.eh5 r0 = (com.aibrowser.runtime.eh5) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.eh5 r0 = new com.aibrowser.runtime.eh5
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.l
            int r1 = r0.n
            r2 = 2
            r3 = 1
            com.aibrowser.runtime.nm6 r4 = com.aibrowser.runtime.nm6.a
            r5 = 0
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L39
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2d
            com.aibrowser.runtime.et2.M(r11)
            return r4
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            return r5
        L33:
            com.aibrowser.runtime.uf5 r9 = r0.k
            com.aibrowser.runtime.et2.M(r11)
            goto L75
        L39:
            com.aibrowser.runtime.et2.M(r11)
            java.util.Iterator r10 = r10.iterator()
        L40:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L58
            java.lang.Object r11 = r10.next()
            r1 = r11
            com.aibrowser.runtime.xf5 r1 = (com.aibrowser.runtime.xf5) r1
            java.lang.String r1 = r1.a
            java.lang.String r7 = r9.a
            boolean r1 = com.aibrowser.runtime.qp2.o(r1, r7)
            if (r1 == 0) goto L40
            goto L59
        L58:
            r11 = r5
        L59:
            com.aibrowser.runtime.xf5 r11 = (com.aibrowser.runtime.xf5) r11
            if (r11 != 0) goto L5e
            goto L90
        L5e:
            boolean r10 = r9.b
            if (r10 == 0) goto L7f
            boolean r10 = r11.f
            if (r10 == 0) goto L7f
            java.lang.String r10 = r11.a
            r0.k = r9
            r0.n = r3
            com.aibrowser.runtime.wr1 r11 = r8.d
            java.io.Serializable r11 = r11.c(r10, r0)
            if (r11 != r6) goto L75
            goto L8f
        L75:
            if (r11 != 0) goto L7f
            com.aibrowser.runtime.xy5 r8 = r8.g
            com.aibrowser.runtime.lz0 r9 = com.aibrowser.runtime.lz0.p
            r8.j(r5, r9)
            return r4
        L7f:
            java.lang.String r10 = r9.a
            boolean r9 = r9.b
            r0.k = r5
            r0.n = r2
            com.aibrowser.runtime.d14 r8 = r8.b
            java.lang.Object r8 = r8.Z0(r10, r9, r0)
            if (r8 != r6) goto L90
        L8f:
            return r6
        L90:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fh5.g(com.aibrowser.runtime.uf5, java.util.List, com.aibrowser.runtime.h11):java.lang.Object");
    }
}
