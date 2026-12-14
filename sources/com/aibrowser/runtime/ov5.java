package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ov5 extends z55 implements o82 {
    public long[] l;
    public int m;
    public int n;
    public byte o;
    public /* synthetic */ Object p;
    public final /* synthetic */ pv5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov5(pv5 pv5Var, g11 g11Var) {
        super(2, g11Var);
        this.q = pv5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ov5 ov5Var = new ov5(this.q, g11Var);
        ov5Var.p = obj;
        return ov5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ov5) create((gn5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:26:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0095
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            com.aibrowser.runtime.pv5 r1 = r0.q
            long r2 = r1.k
            long r4 = r1.m
            long r6 = r1.l
            byte r8 = r0.o
            r9 = 0
            r12 = 64
            r13 = 3
            r14 = 2
            r16 = 0
            r18 = 1
            r10 = 1
            com.aibrowser.runtime.e31 r11 = com.aibrowser.runtime.e31.k
            if (r8 == 0) goto L4b
            if (r8 == r10) goto L3c
            if (r8 == r14) goto L32
            if (r8 != r13) goto L2c
            int r1 = r0.m
            java.lang.Object r6 = r0.p
            com.aibrowser.runtime.gn5 r6 = (com.aibrowser.runtime.gn5) r6
            com.aibrowser.runtime.et2.M(r23)
            r7 = r13
            goto Lbe
        L2c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r0)
            return r9
        L32:
            int r1 = r0.m
            java.lang.Object r8 = r0.p
            com.aibrowser.runtime.gn5 r8 = (com.aibrowser.runtime.gn5) r8
            com.aibrowser.runtime.et2.M(r23)
            goto L93
        L3c:
            int r1 = r0.n
            int r8 = r0.m
            long[] r15 = r0.l
            java.lang.Object r13 = r0.p
            com.aibrowser.runtime.gn5 r13 = (com.aibrowser.runtime.gn5) r13
            com.aibrowser.runtime.et2.M(r23)
            int r8 = r8 + r10
            goto L59
        L4b:
            com.aibrowser.runtime.et2.M(r23)
            java.lang.Object r8 = r0.p
            r13 = r8
            com.aibrowser.runtime.gn5 r13 = (com.aibrowser.runtime.gn5) r13
            long[] r15 = r1.n
            if (r15 == 0) goto L70
            int r1 = r15.length
            r8 = 0
        L59:
            if (r8 >= r1) goto L70
            r2 = r15[r8]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.p = r13
            r0.l = r15
            r0.m = r8
            r0.n = r1
            r0.o = r10
            r13.c(r4, r0)
            return r11
        L70:
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 == 0) goto L96
            r8 = r13
            r1 = 0
        L76:
            if (r1 >= r12) goto L95
            long r20 = r18 << r1
            long r20 = r6 & r20
            int r13 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r13 == 0) goto L93
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.p = r8
            r0.l = r9
            r0.m = r1
            r0.o = r14
            r8.c(r2, r0)
            return r11
        L93:
            int r1 = r1 + r10
            goto L76
        L95:
            r13 = r8
        L96:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lc1
            r6 = r13
            r15 = 0
        L9c:
            if (r15 >= r12) goto Lc1
            long r7 = r18 << r15
            long r7 = r7 & r2
            int r1 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbc
            long r1 = (long) r15
            long r4 = r4 + r1
            r1 = 64
            long r4 = r4 + r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r4)
            r0.p = r6
            r0.l = r9
            r0.m = r15
            r7 = 3
            r0.o = r7
            r6.c(r1, r0)
            return r11
        Lbc:
            r7 = 3
            r1 = r15
        Lbe:
            int r15 = r1 + 1
            goto L9c
        Lc1:
            com.aibrowser.runtime.nm6 r0 = com.aibrowser.runtime.nm6.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ov5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
