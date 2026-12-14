package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dm extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                dm dmVar = new dm((rg6) this.n, (ku3) obj2, g11Var, (byte) 0);
                dmVar.m = obj;
                return dmVar;
            case 1:
                dm dmVar2 = new dm((f12) this.n, (hn0) obj2, g11Var, (byte) 1);
                dmVar2.m = obj;
                return dmVar2;
            case 2:
                dm dmVar3 = new dm((o61) this.n, (o82) obj2, g11Var, (byte) 2);
                dmVar3.m = obj;
                return dmVar3;
            case 3:
                return new dm((byte) 3, g11Var, (rd0) obj2);
            case 4:
                dm dmVar4 = new dm((x05) this.n, (tj) obj2, g11Var, (byte) 4);
                dmVar4.m = obj;
                return dmVar4;
            default:
                return new dm((byte) 5, g11Var, (g83) obj2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((dm) create((bu4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((dm) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((dm) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((dm) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((dm) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((dm) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b8 */
    /* JADX WARN: Code duplicated, block: B:124:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4 A[Catch: all -> 0x00b8, TryCatch #2 {, blocks: (B:37:0x00b4, B:47:0x00dc, B:49:0x00e4, B:50:0x00f1, B:57:0x0101, B:44:0x00ce, B:59:0x0104, B:61:0x0109, B:62:0x010a, B:43:0x00c8, B:51:0x00f2, B:53:0x00f8), top: B:126:0x00a8, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #1 {all -> 0x0108, blocks: (B:51:0x00f2, B:53:0x00f8), top: B:124:0x00f2, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0104 A[Catch: all -> 0x00b8, TryCatch #2 {, blocks: (B:37:0x00b4, B:47:0x00dc, B:49:0x00e4, B:50:0x00f1, B:57:0x0101, B:44:0x00ce, B:59:0x0104, B:61:0x0109, B:62:0x010a, B:43:0x00c8, B:51:0x00f2, B:53:0x00f8), top: B:126:0x00a8, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:53:0x00f8, B:56:0x0100], limit reached: 141 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00d8 -> B:47:0x00dc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.dm.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.o = obj;
    }
}
