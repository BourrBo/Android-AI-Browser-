package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e36 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e36(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new e36((byte) 0, g11Var, (f36) obj2);
            default:
                return new e36((byte) 1, g11Var, (y96) obj2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((e36) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                long j = ((c34) obj).a;
                return new e36((byte) 1, (g11) obj2, (y96) this.m).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r8 == r3) goto L24;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.k
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.e31 r3 = com.aibrowser.runtime.e31.k
            java.lang.Object r4 = r8.m
            r5 = 1
            r6 = 2
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            switch(r0) {
                case 0: goto L55;
                default: goto L10;
            }
        L10:
            com.aibrowser.runtime.y96 r4 = (com.aibrowser.runtime.y96) r4
            byte r0 = r8.l
            if (r0 == 0) goto L27
            if (r0 == r5) goto L23
            if (r0 != r6) goto L1f
            com.aibrowser.runtime.et2.M(r9)
        L1d:
            r1 = r7
            goto L54
        L1f:
            com.aibrowser.runtime.lw.r(r2)
            goto L54
        L23:
            com.aibrowser.runtime.et2.M(r9)
            goto L33
        L27:
            com.aibrowser.runtime.et2.M(r9)
            r8.l = r5
            java.lang.Object r9 = r4.t(r8)
            if (r9 != r3) goto L33
            goto L53
        L33:
            com.aibrowser.runtime.gh4 r9 = r4.f()
            if (r9 == 0) goto L1d
            java.lang.Object r0 = r9.k
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r9.l
            com.aibrowser.runtime.zb6 r9 = (com.aibrowser.runtime.zb6) r9
            long r1 = r9.a
            com.aibrowser.runtime.fo4 r9 = r4.j
            if (r9 == 0) goto L1d
            r8.l = r6
            java.lang.Object r8 = r9.d(r0, r1, r8)
            if (r8 != r3) goto L50
            goto L51
        L50:
            r8 = r7
        L51:
            if (r8 != r3) goto L1d
        L53:
            r1 = r3
        L54:
            return r1
        L55:
            com.aibrowser.runtime.f36 r4 = (com.aibrowser.runtime.f36) r4
            byte r0 = r8.l
            if (r0 == 0) goto L68
            if (r0 == r5) goto L64
            if (r0 != r6) goto L60
            goto L64
        L60:
            com.aibrowser.runtime.lw.r(r2)
            goto L78
        L64:
            com.aibrowser.runtime.et2.M(r9)
            goto L77
        L68:
            com.aibrowser.runtime.et2.M(r9)
            androidx.compose.ui.input.pointer.PointerInputEventHandler r9 = r4.A
            r8.l = r6
            java.lang.Object r8 = r9.invoke(r4, r8)
            if (r8 != r3) goto L77
            r1 = r3
            goto L78
        L77:
            r1 = r7
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.e36.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
