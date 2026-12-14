package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class av5 {
    public final bv3 a = new bv3();
    public final hi4 b = ip2.A(null);

    public static Object b(av5 av5Var, String str, x26 x26Var) {
        av5Var.getClass();
        return av5Var.a(new yu5(str, su5.k), x26Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r9 == r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aibrowser.runtime.av5] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.aibrowser.runtime.yu5 r8, com.aibrowser.runtime.h11 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aibrowser.runtime.zu5
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.zu5 r0 = (com.aibrowser.runtime.zu5) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.zu5 r0 = new com.aibrowser.runtime.zu5
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.m
            int r1 = r0.o
            com.aibrowser.runtime.hi4 r2 = r7.b
            r3 = 2
            r4 = 1
            r5 = 0
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            com.aibrowser.runtime.yu3 r7 = r0.l
            com.aibrowser.runtime.et2.M(r9)     // Catch: java.lang.Throwable -> L2f
            goto L72
        L2f:
            r8 = move-exception
            goto L7b
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r5
        L37:
            com.aibrowser.runtime.yu3 r7 = r0.l
            com.aibrowser.runtime.yu5 r8 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L51
        L3f:
            com.aibrowser.runtime.et2.M(r9)
            r0.k = r8
            com.aibrowser.runtime.bv3 r7 = r7.a
            r0.l = r7
            r0.o = r4
            java.lang.Object r9 = r7.a(r0)
            if (r9 != r6) goto L51
            goto L71
        L51:
            r0.k = r8     // Catch: java.lang.Throwable -> L2f
            r0.l = r7     // Catch: java.lang.Throwable -> L2f
            r0.o = r3     // Catch: java.lang.Throwable -> L2f
            com.aibrowser.runtime.jl0 r9 = new com.aibrowser.runtime.jl0     // Catch: java.lang.Throwable -> L2f
            com.aibrowser.runtime.g11 r0 = com.aibrowser.runtime.vp2.n(r0)     // Catch: java.lang.Throwable -> L2f
            r9.<init>(r4, r0)     // Catch: java.lang.Throwable -> L2f
            r9.t()     // Catch: java.lang.Throwable -> L2f
            com.aibrowser.runtime.xu5 r0 = new com.aibrowser.runtime.xu5     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L2f
            r2.setValue(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.p()     // Catch: java.lang.Throwable -> L2f
            if (r9 != r6) goto L72
        L71:
            return r6
        L72:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L79
            r7.b(r5)
            return r9
        L79:
            r8 = move-exception
            goto L7f
        L7b:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L79
            throw r8     // Catch: java.lang.Throwable -> L79
        L7f:
            r7.b(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.av5.a(com.aibrowser.runtime.yu5, com.aibrowser.runtime.h11):java.lang.Object");
    }
}
