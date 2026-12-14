package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tt0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tt0(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new tt0((byte) 0, g11Var, (ra6) this.m);
            case 1:
                return new tt0((byte) 1, g11Var, (yj3) this.m);
            case 2:
                tt0 tt0Var = new tt0(2, g11Var);
                tt0Var.m = obj;
                return tt0Var;
            default:
                return new tt0((byte) 3, g11Var, (y96) this.m);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                long j = ((c34) obj).a;
                return new tt0((byte) 0, (g11) obj2, (ra6) this.m).invokeSuspend(nm6Var);
            case 1:
                ((tt0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
            case 2:
                return ((tt0) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((tt0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:201:0x040e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0412  */
    /* JADX WARN: Code duplicated, block: B:208:0x0420  */
    /* JADX WARN: Code duplicated, block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:207:0x041e -> B:201:0x040e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x043c -> B:211:0x043f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:203:0x0412
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r49) {
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.tt0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tt0(int i, g11 g11Var) {
        super(i, g11Var);
        this.k = (byte) 2;
    }
}
