package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vs4 extends z55 implements o82 {
    public final /* synthetic */ byte l = 0;
    public byte m;
    public /* synthetic */ Object n;
    public Object o;
    public Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs4(yf yfVar, sr3 sr3Var, i76 i76Var, g11 g11Var) {
        super(2, g11Var);
        this.o = yfVar;
        this.p = sr3Var;
        this.q = i76Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                vs4 vs4Var = new vs4((qh0) this.p, (m20) obj2, g11Var);
                vs4Var.n = obj;
                return vs4Var;
            case 1:
                vs4 vs4Var2 = new vs4((yf) this.o, (sr3) this.p, (i76) obj2, g11Var);
                vs4Var2.n = obj;
                return vs4Var2;
            default:
                vs4 vs4Var3 = new vs4((u06) obj2, g11Var);
                vs4Var3.n = obj;
                return vs4Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        d36 d36Var = (d36) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((vs4) create(d36Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:235:0x0408  */
    /* JADX WARN: Code duplicated, block: B:237:0x0418  */
    /* JADX WARN: Code duplicated, block: B:287:0x0420 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x041d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x023e -> B:138:0x0241). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:231:0x03fa -> B:233:0x03fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d1 -> B:38:0x00d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:235:0x0408
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.vs4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs4(qh0 qh0Var, m20 m20Var, g11 g11Var) {
        super(2, g11Var);
        this.p = qh0Var;
        this.q = m20Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs4(u06 u06Var, g11 g11Var) {
        super(2, g11Var);
        this.q = u06Var;
    }
}
