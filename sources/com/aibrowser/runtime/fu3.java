package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu3 extends z55 implements o82 {
    public wt3 l;
    public gu3 m;
    public long[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public long s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ gu3 v;
    public final /* synthetic */ wt3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu3(gu3 gu3Var, wt3 wt3Var, g11 g11Var) {
        super(2, g11Var);
        this.v = gu3Var;
        this.w = wt3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        fu3 fu3Var = new fu3(this.v, this.w, g11Var);
        fu3Var.u = obj;
        return fu3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((fu3) create((gn5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = r0.t
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.r
            int r5 = r0.q
            long r6 = r0.s
            int r8 = r0.p
            int r9 = r0.o
            long[] r10 = r0.n
            com.aibrowser.runtime.gu3 r11 = r0.m
            com.aibrowser.runtime.wt3 r12 = r0.l
            java.lang.Object r13 = r0.u
            com.aibrowser.runtime.gn5 r13 = (com.aibrowser.runtime.gn5) r13
            com.aibrowser.runtime.et2.M(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r0)
            r0 = 0
            return r0
        L2c:
            com.aibrowser.runtime.et2.M(r21)
            java.lang.Object r1 = r0.u
            com.aibrowser.runtime.gn5 r1 = (com.aibrowser.runtime.gn5) r1
            com.aibrowser.runtime.gu3 r5 = r0.v
            com.aibrowser.runtime.eu3 r6 = r5.l
            long[] r6 = r6.a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            com.aibrowser.runtime.wt3 r8 = r0.w
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.l = r2
            com.aibrowser.runtime.eu3 r3 = r11.l
            java.lang.Object[] r3 = r3.b
            r2 = r3[r2]
            r0.u = r13
            r0.l = r12
            r0.m = r11
            r0.n = r10
            r0.o = r9
            r0.p = r8
            r0.s = r6
            r0.q = r5
            r0.r = r1
            r0.t = r4
            r13.c(r2, r0)
            com.aibrowser.runtime.e31 r0 = com.aibrowser.runtime.e31.k
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            com.aibrowser.runtime.nm6 r0 = com.aibrowser.runtime.nm6.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fu3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
