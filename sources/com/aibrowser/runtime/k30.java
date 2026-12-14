package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k30 extends z55 implements o82 {
    public final /* synthetic */ byte l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k30(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.l = b;
        this.o = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                k30 k30Var = new k30((byte) 0, g11Var, (uo4) obj2);
                k30Var.n = obj;
                return k30Var;
            case 1:
                k30 k30Var2 = new k30((byte) 1, g11Var, (k82) obj2);
                k30Var2.n = obj;
                return k30Var2;
            default:
                k30 k30Var3 = new k30((byte) 2, g11Var, (ra6) obj2);
                k30Var3.n = obj;
                return k30Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        d36 d36Var = (d36) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                return ((k30) create(d36Var, g11Var)).invokeSuspend(nm6Var);
            case 1:
                ((k30) create(d36Var, g11Var)).invokeSuspend(nm6Var);
                return e31Var;
            default:
                ((k30) create(d36Var, g11Var)).invokeSuspend(nm6Var);
                return e31Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0031 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0065 -> B:25:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0043
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.l
            com.aibrowser.runtime.uo4 r1 = com.aibrowser.runtime.uo4.k
            java.lang.Object r2 = r7.o
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            r6 = 1
            switch(r0) {
                case 0: goto L7b;
                case 1: goto L43;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r7.m
            if (r0 == 0) goto L21
            if (r0 != r6) goto L1d
            java.lang.Object r0 = r7.n
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r8)
            goto L35
        L1d:
            com.aibrowser.runtime.lw.r(r4)
            goto L34
        L21:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r7.n
            com.aibrowser.runtime.d36 r8 = (com.aibrowser.runtime.d36) r8
            r0 = r8
        L29:
            r7.n = r0
            r7.m = r6
            java.lang.Object r8 = r0.b(r1, r7)
            if (r8 != r5) goto L35
            r3 = r5
        L34:
            return r3
        L35:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            r3 = r2
            com.aibrowser.runtime.ra6 r3 = (com.aibrowser.runtime.ra6) r3
            boolean r8 = com.aibrowser.runtime.il5.b(r8)
            r8 = r8 ^ r6
            r3.x(r8)
            goto L29
        L43:
            boolean r0 = r7.m
            if (r0 == 0) goto L55
            if (r0 != r6) goto L51
            java.lang.Object r0 = r7.n
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r8)
            goto L69
        L51:
            com.aibrowser.runtime.lw.r(r4)
            goto L68
        L55:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r7.n
            com.aibrowser.runtime.d36 r8 = (com.aibrowser.runtime.d36) r8
            r0 = r8
        L5d:
            r7.n = r0
            r7.m = r6
            java.lang.Object r8 = r0.b(r1, r7)
            if (r8 != r5) goto L69
            r3 = r5
        L68:
            return r3
        L69:
            com.aibrowser.runtime.to4 r8 = (com.aibrowser.runtime.to4) r8
            r3 = r2
            com.aibrowser.runtime.k82 r3 = (com.aibrowser.runtime.k82) r3
            boolean r8 = com.aibrowser.runtime.il5.b(r8)
            r8 = r8 ^ r6
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r3.A(r8)
            goto L5d
        L7b:
            boolean r0 = r7.m
            if (r0 == 0) goto L8a
            if (r0 != r6) goto L85
            com.aibrowser.runtime.et2.M(r8)
            goto L9c
        L85:
            com.aibrowser.runtime.lw.r(r4)
            r8 = r3
            goto L9c
        L8a:
            com.aibrowser.runtime.et2.M(r8)
            java.lang.Object r8 = r7.n
            com.aibrowser.runtime.d36 r8 = (com.aibrowser.runtime.d36) r8
            com.aibrowser.runtime.uo4 r2 = (com.aibrowser.runtime.uo4) r2
            r7.m = r6
            java.lang.Object r8 = com.aibrowser.runtime.f56.j(r8, r2, r7)
            if (r8 != r5) goto L9c
            r8 = r5
        L9c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.k30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
