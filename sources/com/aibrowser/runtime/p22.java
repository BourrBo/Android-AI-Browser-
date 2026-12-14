package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p22 extends x26 implements o82 {
    public final /* synthetic */ byte k = 2;
    public byte l;
    public /* synthetic */ Object m;
    public Object n;
    public Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(rq5 rq5Var, e12 e12Var, hu3 hu3Var, Object obj, g11 g11Var) {
        super(2, g11Var);
        this.n = rq5Var;
        this.o = e12Var;
        this.p = hu3Var;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                return new p22((rq5) this.n, (e12) this.o, (hu3) obj2, this.m, g11Var);
            case 1:
                p22 p22Var = new p22((ku3) this.o, (gl2) obj2, g11Var);
                p22Var.m = obj;
                return p22Var;
            default:
                return new p22((bv3) obj2, (o82) this.m, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                return ((p22) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 1:
                ((p22) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31.k;
            default:
                return ((p22) create(d31Var, g11Var)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.aibrowser.runtime.o82] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.aibrowser.runtime.f12, com.aibrowser.runtime.hu3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.aibrowser.runtime.e12, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00df -> B:37:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00fb -> B:37:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.p22.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(bv3 bv3Var, o82 o82Var, g11 g11Var) {
        super(2, g11Var);
        this.p = bv3Var;
        this.m = o82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p22(ku3 ku3Var, gl2 gl2Var, g11 g11Var) {
        super(2, g11Var);
        this.o = ku3Var;
        this.p = gl2Var;
    }
}
