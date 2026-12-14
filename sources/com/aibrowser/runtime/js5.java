package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class js5 {
    public final bv3 a = new bv3();
    public final d45 b = new d45((byte) 6);
    public final d45 c = new d45((Object) new is5(2, null), (byte) 26);

    public js5(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.l).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aibrowser.runtime.js5] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(com.aibrowser.runtime.k82 r7, com.aibrowser.runtime.h11 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aibrowser.runtime.gs5
            if (r0 == 0) goto L13
            r0 = r8
            com.aibrowser.runtime.gs5 r0 = (com.aibrowser.runtime.gs5) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.gs5 r0 = new com.aibrowser.runtime.gs5
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.m
            int r1 = r0.o
            r2 = 2
            r3 = 1
            r4 = 0
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.k
            com.aibrowser.runtime.yu3 r6 = (com.aibrowser.runtime.yu3) r6
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r4
        L37:
            com.aibrowser.runtime.bv3 r6 = r0.l
            java.lang.Object r7 = r0.k
            com.aibrowser.runtime.k82 r7 = (com.aibrowser.runtime.k82) r7
            com.aibrowser.runtime.et2.M(r8)
            goto L53
        L41:
            com.aibrowser.runtime.et2.M(r8)
            r0.k = r7
            com.aibrowser.runtime.bv3 r6 = r6.a
            r0.l = r6
            r0.o = r3
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.k = r6     // Catch: java.lang.Throwable -> L2f
            r0.l = r4     // Catch: java.lang.Throwable -> L2f
            r0.o = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.A(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.b(r4)
            return r8
        L64:
            r6.b(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.js5.b(com.aibrowser.runtime.k82, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(o82 o82Var, h11 h11Var) throws Throwable {
        hs5 hs5Var;
        bv3 bv3Var;
        boolean z;
        Throwable th;
        if (h11Var instanceof hs5) {
            hs5Var = (hs5) h11Var;
            int i = hs5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hs5Var.o = i - Integer.MIN_VALUE;
            } else {
                hs5Var = new hs5(this, h11Var);
            }
        } else {
            hs5Var = new hs5(this, h11Var);
        }
        Object obj = hs5Var.m;
        int i2 = hs5Var.o;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = hs5Var.l;
            bv3Var = hs5Var.k;
            try {
                et2.M(obj);
                if (z) {
                    bv3Var.b(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    bv3Var.b(null);
                }
                throw th;
            }
        }
        et2.M(obj);
        bv3 bv3Var2 = this.a;
        boolean zG = bv3Var2.g();
        try {
            Object objValueOf = Boolean.valueOf(zG);
            hs5Var.k = bv3Var2;
            hs5Var.l = zG;
            hs5Var.o = 1;
            Object objInvoke = o82Var.invoke(objValueOf, hs5Var);
            Object obj2 = e31.k;
            if (objInvoke == obj2) {
                return obj2;
            }
            bv3Var = bv3Var2;
            z = zG;
            obj = objInvoke;
            if (z) {
                bv3Var.b(null);
            }
            return obj;
        } catch (Throwable th3) {
            bv3Var = bv3Var2;
            z = zG;
            th = th3;
            if (z) {
                bv3Var.b(null);
            }
            throw th;
        }
    }
}
