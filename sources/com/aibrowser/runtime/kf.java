package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kf extends z55 implements o82 {
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ mf n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(mf mfVar, g11 g11Var) {
        super(2, g11Var);
        this.n = mfVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        kf kfVar = new kf(this.n, g11Var);
        kfVar.m = obj;
        return kfVar;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((kf) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:1: B:24:0x0079->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0091 A[EDGE_INSN: B:43:0x0091->B:30:0x0091 BREAK  A[LOOP:1: B:24:0x0079->B:28:0x008d], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004c -> B:17:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.l
            r1 = 2
            r2 = 0
            com.aibrowser.runtime.mf r3 = r12.n
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L25
            if (r0 == r4) goto L1d
            if (r0 != r1) goto L17
            java.lang.Object r0 = r12.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r13)
            goto L4f
        L17:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r12)
            return r2
        L1d:
            java.lang.Object r0 = r12.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r13)
            goto L38
        L25:
            com.aibrowser.runtime.et2.M(r13)
            java.lang.Object r13 = r12.m
            r0 = r13
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            r12.m = r0
            r12.l = r4
            java.lang.Object r13 = com.aibrowser.runtime.f56.b(r0, r12, r1)
            if (r13 != r5) goto L38
            goto L4e
        L38:
            com.aibrowser.runtime.ap4 r13 = (com.aibrowser.runtime.ap4) r13
            long r6 = r13.a
            r3.h = r6
            long r6 = r13.c
            r3.b = r6
        L42:
            r12.m = r0
            r12.l = r1
            com.aibrowser.runtime.uo4 r13 = com.aibrowser.runtime.uo4.l
            java.lang.Object r13 = r0.b(r13, r12)
            if (r13 != r5) goto L4f
        L4e:
            return r5
        L4f:
            com.aibrowser.runtime.to4 r13 = (com.aibrowser.runtime.to4) r13
            java.util.List r13 = r13.a
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = r13.size()
            r4.<init>(r6)
            int r6 = r13.size()
            r7 = 0
            r8 = r7
        L62:
            if (r8 >= r6) goto L75
            java.lang.Object r9 = r13.get(r8)
            r10 = r9
            com.aibrowser.runtime.ap4 r10 = (com.aibrowser.runtime.ap4) r10
            boolean r10 = r10.d
            if (r10 == 0) goto L72
            r4.add(r9)
        L72:
            int r8 = r8 + 1
            goto L62
        L75:
            int r13 = r4.size()
        L79:
            if (r7 >= r13) goto L90
            java.lang.Object r6 = r4.get(r7)
            r8 = r6
            com.aibrowser.runtime.ap4 r8 = (com.aibrowser.runtime.ap4) r8
            long r8 = r8.a
            long r10 = r3.h
            boolean r8 = com.aibrowser.runtime.ao2.r(r8, r10)
            if (r8 == 0) goto L8d
            goto L91
        L8d:
            int r7 = r7 + 1
            goto L79
        L90:
            r6 = r2
        L91:
            com.aibrowser.runtime.ap4 r6 = (com.aibrowser.runtime.ap4) r6
            if (r6 != 0) goto L9c
            java.lang.Object r13 = com.aibrowser.runtime.is0.F0(r4)
            r6 = r13
            com.aibrowser.runtime.ap4 r6 = (com.aibrowser.runtime.ap4) r6
        L9c:
            if (r6 == 0) goto La6
            long r7 = r6.a
            r3.h = r7
            long r6 = r6.c
            r3.b = r6
        La6:
            boolean r13 = r4.isEmpty()
            if (r13 == 0) goto L42
            r12 = -1
            r3.h = r12
            com.aibrowser.runtime.nm6 r12 = com.aibrowser.runtime.nm6.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.kf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
