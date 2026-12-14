package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c9 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ c9(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(int i, g11 g11Var) {
        oy5 oy5Var;
        if (g11Var instanceof oy5) {
            oy5Var = (oy5) g11Var;
            int i2 = oy5Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oy5Var.m = i2 - Integer.MIN_VALUE;
            } else {
                oy5Var = new oy5(this, g11Var);
            }
        } else {
            oy5Var = new oy5(this, g11Var);
        }
        Object obj = oy5Var.k;
        int i3 = oy5Var.m;
        nm6 nm6Var = nm6.a;
        if (i3 != 0) {
            if (i3 == 1) {
                et2.M(obj);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        if (i > 0) {
            i15 i15Var = (i15) this.l;
            if (!i15Var.k) {
                i15Var.k = true;
                f12 f12Var = (f12) this.m;
                oy5Var.m = 1;
                Object objD = f12Var.d(pq5.k, oy5Var);
                e31 e31Var = e31.k;
                if (objD == e31Var) {
                    return e31Var;
                }
            }
        }
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[LOOP:0: B:34:0x00a5->B:48:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:1: B:26:0x0076->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object b(ba baVar, g11 g11Var) {
        x91 x91Var;
        Iterator itListIterator;
        f12 f12Var;
        Iterable iterableA;
        Iterator it;
        z9 z9Var;
        z9 z9Var2;
        n9 n9Var = (n9) this.l;
        f12 f12Var2 = (f12) this.m;
        if (g11Var instanceof x91) {
            x91Var = (x91) g11Var;
            int i = x91Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                x91Var.o = i - Integer.MIN_VALUE;
            } else {
                x91Var = new x91(this, g11Var);
            }
        } else {
            x91Var = new x91(this, g11Var);
        }
        Object obj = x91Var.m;
        int i2 = x91Var.o;
        aa aaVar = aa.a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (i2 != 0) {
            if (i2 == 1) {
                it = x91Var.l;
                f12 f12Var3 = x91Var.k;
                et2.M(obj);
                f12Var2 = f12Var3;
                while (it.hasNext()) {
                    z9Var = new z9((String) it.next());
                    x91Var.k = f12Var2;
                    x91Var.l = it;
                    x91Var.o = 1;
                    if (f12Var2.d(z9Var, x91Var) == e31Var) {
                        return e31Var;
                    }
                }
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
            itListIterator = x91Var.l;
            f12Var = x91Var.k;
            et2.M(obj);
            while (itListIterator.hasNext()) {
                z9Var2 = new z9((String) itListIterator.next());
                x91Var.k = f12Var;
                x91Var.l = itListIterator;
                x91Var.o = 2;
                if (f12Var.d(z9Var2, x91Var) == e31Var) {
                    return e31Var;
                }
            }
            x91Var.k = null;
            x91Var.l = null;
            x91Var.o = 3;
            if (f12Var2.d(aaVar, x91Var) == e31Var) {
                return e31Var;
            }
            return nm6Var;
        }
        et2.M(obj);
        if (baVar instanceof z9) {
            String str = ((z9) baVar).a;
            str.getClass();
            if (n9Var.c >= 1500) {
                iterableA = lq1.k;
            } else {
                n9Var.b.append(str);
                iterableA = n9Var.a(true);
            }
            it = iterableA.iterator();
            while (it.hasNext()) {
                z9Var = new z9((String) it.next());
                x91Var.k = f12Var2;
                x91Var.l = it;
                x91Var.o = 1;
                if (f12Var2.d(z9Var, x91Var) == e31Var) {
                    return e31Var;
                }
            }
            return nm6Var;
        }
        if (!qp2.o(baVar, aaVar)) {
            bv1.p();
            return null;
        }
        itListIterator = n9Var.a(false).listIterator(0);
        f12Var = f12Var2;
        while (itListIterator.hasNext()) {
            z9Var2 = new z9((String) itListIterator.next());
            x91Var.k = f12Var;
            x91Var.l = itListIterator;
            x91Var.o = 2;
            if (f12Var.d(z9Var2, x91Var) == e31Var) {
                return e31Var;
            }
        }
        x91Var.k = null;
        x91Var.l = null;
        x91Var.o = 3;
        if (f12Var2.d(aaVar, x91Var) == e31Var) {
            return e31Var;
        }
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x032b  */
    /* JADX WARN: Code duplicated, block: B:103:0x034b  */
    /* JADX WARN: Code duplicated, block: B:109:0x037b  */
    /* JADX WARN: Code duplicated, block: B:111:0x037f  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ab A[PHI: r2 r7 r8
  0x03ab: PHI (r2v48 com.aibrowser.runtime.d31) = (r2v43 com.aibrowser.runtime.d31), (r2v49 com.aibrowser.runtime.d31), (r2v49 com.aibrowser.runtime.d31) binds: [B:110:0x037d, B:116:0x03a6, B:117:0x03a8] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r7v52 com.aibrowser.runtime.bg4) = (r7v47 com.aibrowser.runtime.bg4), (r7v54 com.aibrowser.runtime.bg4), (r7v54 com.aibrowser.runtime.bg4) binds: [B:110:0x037d, B:116:0x03a6, B:117:0x03a8] A[DONT_GENERATE, DONT_INLINE]
  0x03ab: PHI (r8v44 com.aibrowser.runtime.mg3) = (r8v41 com.aibrowser.runtime.mg3), (r8v46 com.aibrowser.runtime.mg3), (r8v46 com.aibrowser.runtime.mg3) binds: [B:110:0x037d, B:116:0x03a6, B:117:0x03a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x03be  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e1 A[Catch: all -> 0x008c, PHI: r0 r2 r7 r8 r13
  0x03e1: PHI (r0v45 com.aibrowser.runtime.cg4) = (r0v41 com.aibrowser.runtime.cg4), (r0v50 com.aibrowser.runtime.cg4) binds: [B:132:0x03dd, B:20:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r2v52 com.aibrowser.runtime.ng3) = (r2v47 com.aibrowser.runtime.ng3), (r2v54 com.aibrowser.runtime.ng3) binds: [B:132:0x03dd, B:20:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r7v57 com.aibrowser.runtime.d31) = (r7v51 com.aibrowser.runtime.d31), (r7v60 com.aibrowser.runtime.d31) binds: [B:132:0x03dd, B:20:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r8v49 com.aibrowser.runtime.bg4) = (r8v43 com.aibrowser.runtime.bg4), (r8v52 com.aibrowser.runtime.bg4) binds: [B:132:0x03dd, B:20:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x03e1: PHI (r13v61 com.aibrowser.runtime.yu3) = (r13v56 com.aibrowser.runtime.yu3), (r13v63 com.aibrowser.runtime.yu3) binds: [B:132:0x03dd, B:20:0x008f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x008c, blocks: (B:16:0x0086, B:134:0x03e1), top: B:175:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:140:0x040a  */
    /* JADX WARN: Code duplicated, block: B:141:0x040e  */
    /* JADX WARN: Code duplicated, block: B:144:0x042b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0457  */
    /* JADX WARN: Code duplicated, block: B:152:0x045b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0472  */
    /* JADX WARN: Code duplicated, block: B:159:0x0485  */
    /* JADX WARN: Code duplicated, block: B:55:0x0233  */
    /* JADX WARN: Code duplicated, block: B:58:0x0240  */
    /* JADX WARN: Code duplicated, block: B:59:0x0245  */
    /* JADX WARN: Code duplicated, block: B:62:0x0264  */
    /* JADX WARN: Code duplicated, block: B:68:0x0295  */
    /* JADX WARN: Code duplicated, block: B:70:0x029a  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c5 A[PHI: r2 r7 r8
  0x02c5: PHI (r2v26 com.aibrowser.runtime.d31) = (r2v21 com.aibrowser.runtime.d31), (r2v27 com.aibrowser.runtime.d31), (r2v27 com.aibrowser.runtime.d31) binds: [B:69:0x0298, B:75:0x02c0, B:76:0x02c2] A[DONT_GENERATE, DONT_INLINE]
  0x02c5: PHI (r7v29 com.aibrowser.runtime.bg4) = (r7v24 com.aibrowser.runtime.bg4), (r7v31 com.aibrowser.runtime.bg4), (r7v31 com.aibrowser.runtime.bg4) binds: [B:69:0x0298, B:75:0x02c0, B:76:0x02c2] A[DONT_GENERATE, DONT_INLINE]
  0x02c5: PHI (r8v26 com.aibrowser.runtime.mg3) = (r8v19 com.aibrowser.runtime.mg3), (r8v27 com.aibrowser.runtime.mg3), (r8v27 com.aibrowser.runtime.mg3) binds: [B:69:0x0298, B:75:0x02c0, B:76:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:89:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:96:0x0316  */
    /* JADX WARN: Code duplicated, block: B:99:0x0327  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0395, code lost:
    
        if (r13.a(r1) == r6) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02af, code lost:
    
        if (r13.a(r1) == r6) goto L154;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aibrowser.runtime.c9] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r13v14, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r13v38, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v65, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v89 */
    /* JADX WARN: Type inference failed for: r13v90 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(com.aibrowser.runtime.g11 r14) {
        /*
            Method dump skipped, instruction units count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.c9.c(com.aibrowser.runtime.g11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0237  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0137  */
    /* JADX WARN: Code duplicated, block: B:88:0x01da  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0220, code lost:
    
        if (r2.d(r1, r3) == r5) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r1.d(r0, r3) == r5) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.aibrowser.runtime.f12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.Object r28, com.aibrowser.runtime.g11 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 874
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.c9.d(java.lang.Object, com.aibrowser.runtime.g11):java.lang.Object");
    }
}
