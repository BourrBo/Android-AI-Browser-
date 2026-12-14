package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f04 extends z55 implements o82 {
    public Object l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ z72 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(z72 z72Var, g11 g11Var) {
        super(2, g11Var);
        this.o = z72Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        f04 f04Var = new f04(this.o, g11Var);
        f04Var.n = obj;
        return f04Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((f04) create((gn5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0034 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r4.m
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            if (r0 != r2) goto L12
            java.lang.Object r0 = r4.l
            java.lang.Object r3 = r4.n
            com.aibrowser.runtime.gn5 r3 = (com.aibrowser.runtime.gn5) r3
            com.aibrowser.runtime.et2.M(r5)
            goto L35
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r4)
            return r1
        L18:
            com.aibrowser.runtime.et2.M(r5)
            java.lang.Object r5 = r4.n
            com.aibrowser.runtime.gn5 r5 = (com.aibrowser.runtime.gn5) r5
            r3 = r5
        L20:
            com.aibrowser.runtime.z72 r5 = r4.o
            java.lang.Object r5 = r5.a()
            if (r5 == 0) goto L34
            r4.n = r3
            r4.l = r5
            r4.m = r2
            r3.c(r5, r4)
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            return r4
        L34:
            r0 = r1
        L35:
            if (r0 != 0) goto L20
            com.aibrowser.runtime.nm6 r4 = com.aibrowser.runtime.nm6.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.f04.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
