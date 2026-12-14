package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qh6 implements f12 {
    public final /* synthetic */ m15 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ f12 m;
    public final /* synthetic */ String[] n;
    public final /* synthetic */ int[] o;

    public qh6(m15 m15Var, boolean z, f12 f12Var, String[] strArr, int[] iArr) {
        this.k = m15Var;
        this.l = z;
        this.m = f12Var;
        this.n = strArr;
        this.o = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r9.d(r0, r3) == r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        if (r9.d(r0, r3) == r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
    
        return r10;
     */
    @Override // com.aibrowser.runtime.f12
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(int[] r17, com.aibrowser.runtime.g11 r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof com.aibrowser.runtime.ph6
            if (r3 == 0) goto L19
            r3 = r2
            com.aibrowser.runtime.ph6 r3 = (com.aibrowser.runtime.ph6) r3
            int r4 = r3.n
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.n = r4
            goto L1e
        L19:
            com.aibrowser.runtime.ph6 r3 = new com.aibrowser.runtime.ph6
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.l
            int r4 = r3.n
            r5 = 0
            com.aibrowser.runtime.m15 r6 = r0.k
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L3a
            if (r4 == r8) goto L34
            if (r4 != r7) goto L2e
            goto L34
        L2e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r0)
            return r5
        L34:
            int[] r0 = r3.k
            com.aibrowser.runtime.et2.M(r2)
            goto La1
        L3a:
            com.aibrowser.runtime.et2.M(r2)
            java.lang.Object r2 = r6.k
            java.lang.String[] r4 = r0.n
            com.aibrowser.runtime.f12 r9 = r0.m
            com.aibrowser.runtime.e31 r10 = com.aibrowser.runtime.e31.k
            if (r2 != 0) goto L5a
            boolean r0 = r0.l
            if (r0 == 0) goto La0
            java.util.Set r0 = com.aibrowser.runtime.ix.f1(r4)
            r3.k = r1
            r3.n = r8
            java.lang.Object r0 = r9.d(r0, r3)
            if (r0 != r10) goto La0
            goto L9f
        L5a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r8 = r4.length
            r11 = 0
            r12 = r11
        L62:
            if (r11 >= r8) goto L8b
            r13 = r4[r11]
            int r14 = r12 + 1
            java.lang.Object r15 = r6.k
            if (r15 == 0) goto L83
            int[] r15 = (int[]) r15
            r18 = r5
            int[] r5 = r0.o
            r5 = r5[r12]
            r12 = r15[r5]
            r5 = r1[r5]
            if (r12 == r5) goto L7d
            r2.add(r13)
        L7d:
            int r11 = r11 + 1
            r5 = r18
            r12 = r14
            goto L62
        L83:
            r18 = r5
            java.lang.String r0 = "Required value was null."
            com.aibrowser.runtime.lw.r(r0)
            return r18
        L8b:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La0
            java.util.Set r0 = com.aibrowser.runtime.is0.n1(r2)
            r3.k = r1
            r3.n = r7
            java.lang.Object r0 = r9.d(r0, r3)
            if (r0 != r10) goto La0
        L9f:
            return r10
        La0:
            r0 = r1
        La1:
            r6.k = r0
            com.aibrowser.runtime.nm6 r0 = com.aibrowser.runtime.nm6.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qh6.d(int[], com.aibrowser.runtime.g11):java.lang.Object");
    }
}
