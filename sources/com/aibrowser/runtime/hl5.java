package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl5 extends z55 implements o82 {
    public final /* synthetic */ byte l = 0;
    public long m;
    public boolean n;
    public /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl5(long j, l15 l15Var, g11 g11Var) {
        super(2, g11Var);
        this.m = j;
        this.p = l15Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                hl5 hl5Var = new hl5(this.m, (l15) obj2, g11Var);
                hl5Var.o = obj;
                return hl5Var;
            default:
                hl5 hl5Var2 = new hl5((ap4) obj2, g11Var);
                hl5Var2.o = obj;
                return hl5Var2;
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
        }
        return ((hl5) create(d36Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0043 -> B:13:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x0045
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.l
            java.lang.Object r1 = r9.p
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            r5 = 1
            switch(r0) {
                case 0: goto L51;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r9.n
            if (r0 == 0) goto L21
            if (r0 != r5) goto L1d
            long r0 = r9.m
            java.lang.Object r2 = r9.o
            com.aibrowser.runtime.d36 r2 = (com.aibrowser.runtime.d36) r2
            com.aibrowser.runtime.et2.M(r10)
            goto L47
        L1d:
            com.aibrowser.runtime.lw.r(r3)
            goto L50
        L21:
            com.aibrowser.runtime.et2.M(r10)
            java.lang.Object r10 = r9.o
            com.aibrowser.runtime.d36 r10 = (com.aibrowser.runtime.d36) r10
            com.aibrowser.runtime.ap4 r1 = (com.aibrowser.runtime.ap4) r1
            long r0 = r1.b
            com.aibrowser.runtime.as6 r2 = r10.d()
            r2.getClass()
            r2 = 40
            long r2 = r2 + r0
            r0 = r2
            r2 = r10
        L38:
            r9.o = r2
            r9.m = r0
            r9.n = r5
            r10 = 3
            java.lang.Object r10 = com.aibrowser.runtime.f56.b(r2, r9, r10)
            if (r10 != r4) goto L47
            r2 = r4
            goto L50
        L47:
            com.aibrowser.runtime.ap4 r10 = (com.aibrowser.runtime.ap4) r10
            long r6 = r10.b
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 < 0) goto L38
            r2 = r10
        L50:
            return r2
        L51:
            com.aibrowser.runtime.l15 r1 = (com.aibrowser.runtime.l15) r1
            boolean r0 = r9.n
            if (r0 == 0) goto L65
            if (r0 != r5) goto L61
            java.lang.Object r9 = r9.o
            com.aibrowser.runtime.d36 r9 = (com.aibrowser.runtime.d36) r9
            com.aibrowser.runtime.et2.M(r10)
            goto L84
        L61:
            com.aibrowser.runtime.lw.r(r3)
            goto Lb6
        L65:
            com.aibrowser.runtime.et2.M(r10)
            java.lang.Object r10 = r9.o
            com.aibrowser.runtime.d36 r10 = (com.aibrowser.runtime.d36) r10
            long r2 = r9.m
            com.aibrowser.runtime.aq4 r0 = new com.aibrowser.runtime.aq4
            r6 = 8
            r0.<init>(r1, r6)
            r9.o = r10
            r9.n = r5
            java.lang.Object r9 = com.aibrowser.runtime.cm1.e(r10, r2, r0, r9)
            if (r9 != r4) goto L81
            r2 = r4
            goto Lb6
        L81:
            r8 = r10
            r10 = r9
            r9 = r8
        L84:
            com.aibrowser.runtime.ap4 r10 = (com.aibrowser.runtime.ap4) r10
            if (r10 == 0) goto L9c
            long r0 = r1.k
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L9c
            com.aibrowser.runtime.bk1 r2 = com.aibrowser.runtime.bk1.l
            goto Lb6
        L9c:
            com.aibrowser.runtime.f36 r9 = r9.o
            com.aibrowser.runtime.to4 r9 = r9.C
            java.util.List r9 = r9.a
            java.lang.Object r9 = com.aibrowser.runtime.is0.D0(r9)
            com.aibrowser.runtime.ap4 r9 = (com.aibrowser.runtime.ap4) r9
            boolean r10 = com.aibrowser.runtime.qu2.n(r9)
            if (r10 == 0) goto Lb4
            r9.a()
            com.aibrowser.runtime.bk1 r2 = com.aibrowser.runtime.bk1.k
            goto Lb6
        Lb4:
            com.aibrowser.runtime.bk1 r2 = com.aibrowser.runtime.bk1.n
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.hl5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl5(ap4 ap4Var, g11 g11Var) {
        super(2, g11Var);
        this.p = ap4Var;
    }
}
