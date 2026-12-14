package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d53 {
    public static final pu2 d = qu2.a(new hn2((byte) 5));
    public static final im3 e;
    public final r34 a;
    public final g71 b;
    public final wr1 c;

    static {
        m35 m35Var = im3.d;
        e = oq8.a("application/json; charset=utf-8");
    }

    public d53(r34 r34Var, g71 g71Var, wr1 wr1Var) {
        r34Var.getClass();
        g71Var.getClass();
        wr1Var.getClass();
        this.a = r34Var;
        this.b = g71Var;
        this.c = wr1Var;
    }

    public static String b(v55 v55Var, long j) throws IOException {
        wd0 wd0VarW = v55Var.W();
        wd0VarW.I(1 + j);
        if (wd0VarW.q().l <= j) {
            return wd0VarW.O();
        }
        lw.u("Private server response is too large.");
        return null;
    }

    public static void c(zh2 zh2Var, zh2 zh2Var2) throws IOException {
        if (!qp2.o(zh2Var.d, zh2Var2.d)) {
            lw.u("Private server redirected to another host.");
        } else {
            if (zh2Var.e == zh2Var2.e) {
                return;
            }
            lw.u("Private server redirected to another port.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r9.b(r12, r1, r10, r0) == r8) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.aibrowser.runtime.f53 r10, java.lang.String r11, com.aibrowser.runtime.h11 r12) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.aibrowser.runtime.c53
            if (r0 == 0) goto L13
            r0 = r12
            com.aibrowser.runtime.c53 r0 = (com.aibrowser.runtime.c53) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            com.aibrowser.runtime.c53 r0 = new com.aibrowser.runtime.c53
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.n
            int r1 = r0.p
            java.lang.String r2 = "ai-browser-lan"
            com.aibrowser.runtime.wr1 r3 = r9.c
            r4 = 4
            r5 = 2
            r6 = 1
            r7 = 0
            com.aibrowser.runtime.e31 r8 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L51
            if (r1 == r6) goto L4b
            if (r1 == r5) goto L41
            r9 = 3
            if (r1 == r9) goto L3d
            if (r1 == r4) goto L37
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            return r7
        L37:
            java.lang.Throwable r9 = r0.l
            com.aibrowser.runtime.et2.M(r12)
            goto L8e
        L3d:
            com.aibrowser.runtime.et2.M(r12)
            goto L79
        L41:
            int r9 = r0.m
            com.aibrowser.runtime.et2.M(r12)     // Catch: java.lang.Throwable -> L47
            goto L79
        L47:
            r10 = move-exception
            r11 = r9
            r9 = r10
            goto L7d
        L4b:
            com.aibrowser.runtime.f53 r10 = r0.k
            com.aibrowser.runtime.et2.M(r12)
            goto L5f
        L51:
            com.aibrowser.runtime.et2.M(r12)
            r0.k = r10
            r0.p = r6
            java.lang.Object r11 = r3.d(r2, r11, r0)
            if (r11 != r8) goto L5f
            goto L8d
        L5f:
            r11 = 0
            com.aibrowser.runtime.g71 r9 = r9.b     // Catch: java.lang.Throwable -> L7c
            java.lang.String r12 = r10.a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r10.b     // Catch: java.lang.Throwable -> L7c
            java.util.Set r1 = com.aibrowser.runtime.hw2.w(r1)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r10 = r10.d     // Catch: java.lang.Throwable -> L7c
            r0.k = r7     // Catch: java.lang.Throwable -> L7c
            r0.m = r11     // Catch: java.lang.Throwable -> L7c
            r0.p = r5     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r9 = r9.b(r12, r1, r10, r0)     // Catch: java.lang.Throwable -> L7c
            if (r9 != r8) goto L79
            goto L8d
        L79:
            com.aibrowser.runtime.nm6 r9 = com.aibrowser.runtime.nm6.a
            return r9
        L7c:
            r9 = move-exception
        L7d:
            if (r11 != 0) goto L8e
            r0.k = r7
            r0.l = r9
            r0.m = r11
            r0.p = r4
            java.lang.Object r10 = r3.b(r2, r0)
            if (r10 != r8) goto L8e
        L8d:
            return r8
        L8e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.d53.a(com.aibrowser.runtime.f53, java.lang.String, com.aibrowser.runtime.h11):java.lang.Object");
    }
}
