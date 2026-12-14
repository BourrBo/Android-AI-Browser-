package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 extends x26 implements o82 {
    public Object[] k;
    public en0 l;
    public byte[] m;
    public int n;
    public int o;
    public int p;
    public byte q;
    public /* synthetic */ Object r;
    public final /* synthetic */ e12[] s;
    public final /* synthetic */ p82 t;
    public final /* synthetic */ f12 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(g11 g11Var, f12 f12Var, p82 p82Var, e12[] e12VarArr) {
        super(2, g11Var);
        this.s = e12VarArr;
        this.t = p82Var;
        this.u = f12Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        lt0 lt0Var = new lt0(g11Var, this.u, this.t, this.s);
        lt0Var.r = obj;
        return lt0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((lt0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba A[DONT_INVERT, EDGE_INSN: B:32:0x00ba->B:18:0x0077 BREAK  A[LOOP:0: B:25:0x009b->B:38:?]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[LOOP:0: B:25:0x009b->B:38:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d4 -> B:18:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.lt0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
