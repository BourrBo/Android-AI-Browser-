package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wr3 extends x26 implements o82 {
    public i15 k;
    public i15 l;
    public int m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ j15 p;
    public final /* synthetic */ m15 q;
    public final /* synthetic */ m15 r;
    public final /* synthetic */ float s;
    public final /* synthetic */ yr3 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ hf5 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr3(j15 j15Var, m15 m15Var, m15 m15Var2, float f, yr3 yr3Var, float f2, hf5 hf5Var, g11 g11Var) {
        super(2, g11Var);
        this.p = j15Var;
        this.q = m15Var;
        this.r = m15Var2;
        this.s = f;
        this.t = yr3Var;
        this.u = f2;
        this.v = hf5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        wr3 wr3Var = new wr3(this.p, this.q, this.r, this.s, this.t, this.u, this.v, g11Var);
        wr3Var.o = obj;
        return wr3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((wr3) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007a  */
    /* JADX WARN: Code duplicated, block: B:17:0x009a  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:26:0x0156  */
    /* JADX WARN: Code duplicated, block: B:28:0x015a  */
    /* JADX WARN: Code duplicated, block: B:29:0x015d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0163  */
    /* JADX WARN: Code duplicated, block: B:35:0x0186  */
    /* JADX WARN: Code duplicated, block: B:39:0x0199  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0186 -> B:36:0x0187). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0199 -> B:38:0x0194). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.wr3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
