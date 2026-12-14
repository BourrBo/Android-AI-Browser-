package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xh6 extends x26 implements o82 {
    public z14[] k;
    public yh6 l;
    public uf6 m;
    public int n;
    public int o;
    public int p;
    public byte q;
    public final /* synthetic */ z14[] r;
    public final /* synthetic */ yh6 s;
    public final /* synthetic */ uf6 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh6(z14[] z14VarArr, yh6 yh6Var, uf6 uf6Var, g11 g11Var) {
        super(2, g11Var);
        this.r = z14VarArr;
        this.s = yh6Var;
        this.t = uf6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new xh6(this.r, this.s, this.t, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((xh6) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.q
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.p
            int r4 = r11.o
            int r5 = r11.n
            com.aibrowser.runtime.uf6 r6 = r11.m
            com.aibrowser.runtime.yh6 r7 = r11.l
            com.aibrowser.runtime.z14[] r8 = r11.k
            com.aibrowser.runtime.et2.M(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r11)
            return r1
        L21:
            com.aibrowser.runtime.et2.M(r12)
            com.aibrowser.runtime.z14[] r12 = r11.r
            int r0 = r12.length
            r4 = 0
            com.aibrowser.runtime.yh6 r5 = r11.s
            com.aibrowser.runtime.uf6 r6 = r11.t
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            com.aibrowser.runtime.e31 r10 = com.aibrowser.runtime.e31.k
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.k = r8
            r11.l = r7
            r11.m = r6
            r11.n = r9
            r11.o = r4
            r11.p = r0
            r11.q = r2
            java.lang.Object r12 = r7.f(r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            com.aibrowser.runtime.bv1.p()
            return r1
        L5d:
            r11.k = r8
            r11.l = r7
            r11.m = r6
            r11.n = r9
            r11.o = r4
            r11.p = r0
            r11.q = r3
            java.lang.Object r12 = r7.e(r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            com.aibrowser.runtime.nm6 r11 = com.aibrowser.runtime.nm6.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.xh6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
