package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o30 extends z55 implements o82 {
    public uo4 l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ d31 o;
    public final /* synthetic */ ff6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o30(d31 d31Var, ff6 ff6Var, g11 g11Var) {
        super(2, g11Var);
        this.o = d31Var;
        this.p = ff6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        o30 o30Var = new o30(this.o, this.p, g11Var);
        o30Var.n = obj;
        return o30Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        ((o30) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
        return e31.k;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = r7.m
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            if (r0 != r2) goto L12
            com.aibrowser.runtime.uo4 r0 = r7.l
            java.lang.Object r3 = r7.n
            com.aibrowser.runtime.d36 r3 = (com.aibrowser.runtime.d36) r3
            com.aibrowser.runtime.et2.M(r8)
            goto L31
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r1
        L18:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r7.n
            com.aibrowser.runtime.d36 r8 = (com.aibrowser.runtime.d36) r8
            com.aibrowser.runtime.uo4 r0 = com.aibrowser.runtime.uo4.l
            r3 = r8
        L22:
            r7.n = r3
            r7.l = r0
            r7.m = r2
            java.lang.Object r8 = r3.b(r0, r7)
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r8 != r4) goto L31
            return r4
        L31:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            java.util.List r4 = r8.a
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            com.aibrowser.runtime.ap4 r4 = (com.aibrowser.runtime.ap4) r4
            int r4 = r4.i
            r5 = 2
            if (r4 != r5) goto L22
            int r8 = r8.f
            r4 = 4
            com.aibrowser.runtime.ff6 r6 = r7.p
            if (r8 != r4) goto L54
            com.aibrowser.runtime.j30 r8 = new com.aibrowser.runtime.j30
            r8.<init>(r6, r1, r5)
            r4 = 3
            com.aibrowser.runtime.d31 r5 = r7.o
            com.aibrowser.runtime.qp2.U(r5, r1, r1, r8, r4)
            goto L22
        L54:
            r4 = 5
            if (r8 != r4) goto L22
            r6.a()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.o30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
