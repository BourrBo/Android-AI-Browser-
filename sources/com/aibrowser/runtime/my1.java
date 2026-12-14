package com.aibrowser.runtime;

import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class my1 extends x26 implements k82 {
    public FileInputStream k;
    public byte l;
    public final /* synthetic */ ny1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my1(ny1 ny1Var, g11 g11Var) {
        super(1, g11Var);
        this.m = ny1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((my1) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new my1(this.m, g11Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        if (r9 == r5) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
        /*
            r8 = this;
            byte r0 = r8.l
            r1 = 2
            r2 = 1
            com.aibrowser.runtime.ny1 r3 = r8.m
            r4 = 0
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L25
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L17
            java.io.FileInputStream r8 = r8.k
            com.aibrowser.runtime.et2.M(r9)     // Catch: java.lang.Throwable -> L15
            goto L61
        L15:
            r9 = move-exception
            goto L6b
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            return r4
        L1d:
            java.io.FileInputStream r0 = r8.k
            com.aibrowser.runtime.et2.M(r9)     // Catch: java.lang.Throwable -> L23
            goto L3a
        L23:
            r9 = move-exception
            goto L3e
        L25:
            com.aibrowser.runtime.et2.M(r9)
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L44
            java.io.File r9 = r3.a     // Catch: java.io.FileNotFoundException -> L44
            r0.<init>(r9)     // Catch: java.io.FileNotFoundException -> L44
            r8.k = r0     // Catch: java.lang.Throwable -> L23
            r8.l = r2     // Catch: java.lang.Throwable -> L23
            com.aibrowser.runtime.yt3 r9 = com.aibrowser.runtime.hq3.n(r0)     // Catch: java.lang.Throwable -> L23
            if (r9 != r5) goto L3a
            goto L5d
        L3a:
            com.aibrowser.runtime.t60.r(r0, r4)     // Catch: java.io.FileNotFoundException -> L44
            return r9
        L3e:
            throw r9     // Catch: java.lang.Throwable -> L3f
        L3f:
            r6 = move-exception
            com.aibrowser.runtime.t60.r(r0, r9)     // Catch: java.io.FileNotFoundException -> L44
            throw r6     // Catch: java.io.FileNotFoundException -> L44
        L44:
            java.io.File r9 = r3.a
            boolean r9 = r9.exists()
            if (r9 == 0) goto L82
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L65
            java.io.File r0 = r3.a     // Catch: java.lang.Exception -> L65
            r9.<init>(r0)     // Catch: java.lang.Exception -> L65
            r8.k = r9     // Catch: java.lang.Throwable -> L67
            r8.l = r1     // Catch: java.lang.Throwable -> L67
            com.aibrowser.runtime.yt3 r8 = com.aibrowser.runtime.hq3.n(r9)     // Catch: java.lang.Throwable -> L67
            if (r8 != r5) goto L5e
        L5d:
            return r5
        L5e:
            r7 = r9
            r9 = r8
            r8 = r7
        L61:
            com.aibrowser.runtime.t60.r(r8, r4)     // Catch: java.lang.Exception -> L65
            goto L87
        L65:
            r8 = move-exception
            goto L71
        L67:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L6b:
            throw r9     // Catch: java.lang.Throwable -> L6c
        L6c:
            r0 = move-exception
            com.aibrowser.runtime.t60.r(r8, r9)     // Catch: java.lang.Exception -> L65
            throw r0     // Catch: java.lang.Exception -> L65
        L71:
            boolean r9 = r8 instanceof java.io.FileNotFoundException
            if (r9 == 0) goto L81
            java.io.File r9 = r3.a
            java.lang.String r9 = r9.getParent()
            java.io.FileNotFoundException r8 = (java.io.FileNotFoundException) r8
            java.lang.Exception r8 = com.aibrowser.runtime.zf8.a(r9, r8)
        L81:
            throw r8
        L82:
            com.aibrowser.runtime.yt3 r9 = new com.aibrowser.runtime.yt3
            r9.<init>(r2)
        L87:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.my1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
