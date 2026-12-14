package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xx3 {
    public by3 a;
    public by3 b;
    public z72 c = new ai(this, 19);
    public d31 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r8, long r10, com.aibrowser.runtime.h11 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.aibrowser.runtime.vx3
            if (r0 == 0) goto L14
            r0 = r12
            com.aibrowser.runtime.vx3 r0 = (com.aibrowser.runtime.vx3) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.m = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            com.aibrowser.runtime.vx3 r0 = new com.aibrowser.runtime.vx3
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.k
            int r1 = r12.m
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            com.aibrowser.runtime.et2.M(r0)
            goto L70
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r2
        L31:
            com.aibrowser.runtime.et2.M(r0)
            goto L55
        L35:
            com.aibrowser.runtime.et2.M(r0)
            com.aibrowser.runtime.by3 r0 = r7.a
            if (r0 == 0) goto L41
            com.aibrowser.runtime.by3 r0 = r0.f1()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r0 != 0) goto L5c
            com.aibrowser.runtime.by3 r7 = r7.b
            if (r7 == 0) goto L76
            r12.m = r4
            java.lang.Object r0 = r7.k0(r8, r10, r12)
            if (r0 != r1) goto L55
            goto L6f
        L55:
            com.aibrowser.runtime.sq6 r0 = (com.aibrowser.runtime.sq6) r0
            long r5 = r0.j()
            goto L76
        L5c:
            com.aibrowser.runtime.by3 r7 = r7.a
            if (r7 == 0) goto L64
            com.aibrowser.runtime.by3 r2 = r7.f1()
        L64:
            r7 = r2
            if (r7 == 0) goto L76
            r12.m = r3
            java.lang.Object r0 = r7.k0(r8, r10, r12)
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            com.aibrowser.runtime.sq6 r0 = (com.aibrowser.runtime.sq6) r0
            long r5 = r0.j()
        L76:
            com.aibrowser.runtime.sq6 r7 = com.aibrowser.runtime.sq6.a(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.xx3.a(long, long, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, h11 h11Var) {
        wx3 wx3Var;
        long j2;
        if (h11Var instanceof wx3) {
            wx3Var = (wx3) h11Var;
            int i = wx3Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                wx3Var.m = i - Integer.MIN_VALUE;
            } else {
                wx3Var = new wx3(this, h11Var);
            }
        } else {
            wx3Var = new wx3(this, h11Var);
        }
        Object objQ = wx3Var.k;
        int i2 = wx3Var.m;
        if (i2 == 0) {
            et2.M(objQ);
            by3 by3Var = this.a;
            by3 by3VarF1 = by3Var != null ? by3Var.f1() : null;
            if (by3VarF1 != null) {
                wx3Var.m = 1;
                objQ = by3VarF1.Q(j, wx3Var);
                e31 e31Var = e31.k;
                if (objQ == e31Var) {
                    return e31Var;
                }
            } else {
                j2 = 0;
            }
            return sq6.a(j2);
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(objQ);
        j2 = ((sq6) objQ).j();
        return sq6.a(j2);
    }

    public final d31 c() {
        d31 d31Var = (d31) this.c.a();
        if (d31Var != null) {
            return d31Var;
        }
        lw.r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}
