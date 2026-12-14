package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xi3 extends z55 implements o82 {
    public final /* synthetic */ byte l;
    public byte m;
    public /* synthetic */ Object n;
    public Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xi3(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.l = b;
        this.o = obj;
        this.p = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                xi3 xi3Var = new xi3((i76) obj2, g11Var);
                xi3Var.n = obj;
                return xi3Var;
            case 1:
                xi3 xi3Var2 = new xi3((rl5) this.o, (uk5) obj2, g11Var, (byte) 1);
                xi3Var2.n = obj;
                return xi3Var2;
            default:
                xi3 xi3Var3 = new xi3((uo4) this.o, (m15) obj2, g11Var, (byte) 2);
                xi3Var3.n = obj;
                return xi3Var3;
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
        return ((xi3) create(d36Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[LOOP:2: B:23:0x0079->B:29:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[LOOP:1: B:16:0x005b->B:42:0x00ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x009c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00aa -> B:35:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0191 -> B:81:0x0195). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.xi3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(i76 i76Var, g11 g11Var) {
        super(2, g11Var);
        this.l = (byte) 0;
        this.p = i76Var;
    }
}
