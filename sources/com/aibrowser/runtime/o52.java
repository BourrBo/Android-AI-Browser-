package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o52 extends z55 implements o82 {
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ u21 n;
    public final /* synthetic */ o82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o52(u21 u21Var, o82 o82Var, g11 g11Var) {
        super(2, g11Var);
        this.n = u21Var;
        this.o = o82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        o52 o52Var = new o52(this.n, this.o, g11Var);
        o52Var.m = obj;
        return o52Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((o52) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r10 == r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        r0 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (com.aibrowser.runtime.he.h(r0, r1, r9) == r6) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.d36, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.d36, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.aibrowser.runtime.o82] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:12:0x0029). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006d -> B:12:0x0029). Please report as a decompilation issue!!! */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.l
            com.aibrowser.runtime.uo4 r1 = com.aibrowser.runtime.uo4.m
            com.aibrowser.runtime.u21 r2 = r9.n
            r3 = 3
            r4 = 2
            r5 = 1
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r0 == 0) goto L35
            if (r0 == r5) goto L2d
            if (r0 == r4) goto L22
            if (r0 != r3) goto L1b
            java.lang.Object r0 = r9.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r10)
            goto L29
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            r9 = 0
            return r9
        L22:
            java.lang.Object r0 = r9.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.util.concurrent.CancellationException -> L2b
        L29:
            r10 = r0
            goto L3c
        L2b:
            r10 = move-exception
            goto L5f
        L2d:
            java.lang.Object r0 = r9.m
            com.aibrowser.runtime.d36 r0 = (com.aibrowser.runtime.d36) r0
            com.aibrowser.runtime.et2.M(r10)     // Catch: java.util.concurrent.CancellationException -> L2b
            goto L50
        L35:
            com.aibrowser.runtime.et2.M(r10)
            java.lang.Object r10 = r9.m
            com.aibrowser.runtime.d36 r10 = (com.aibrowser.runtime.d36) r10
        L3c:
            boolean r0 = com.aibrowser.runtime.et2.F(r2)
            if (r0 == 0) goto L71
            com.aibrowser.runtime.o82 r0 = r9.o     // Catch: java.util.concurrent.CancellationException -> L5b
            r9.m = r10     // Catch: java.util.concurrent.CancellationException -> L5b
            r9.l = r5     // Catch: java.util.concurrent.CancellationException -> L5b
            java.lang.Object r0 = r0.invoke(r10, r9)     // Catch: java.util.concurrent.CancellationException -> L5b
            if (r0 != r6) goto L4f
            goto L6f
        L4f:
            r0 = r10
        L50:
            r9.m = r0     // Catch: java.util.concurrent.CancellationException -> L2b
            r9.l = r4     // Catch: java.util.concurrent.CancellationException -> L2b
            java.lang.Object r10 = com.aibrowser.runtime.he.h(r0, r1, r9)     // Catch: java.util.concurrent.CancellationException -> L2b
            if (r10 != r6) goto L29
            goto L6f
        L5b:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L5f:
            boolean r7 = com.aibrowser.runtime.et2.F(r2)
            if (r7 == 0) goto L70
            r9.m = r0
            r9.l = r3
            java.lang.Object r10 = com.aibrowser.runtime.he.h(r0, r1, r9)
            if (r10 != r6) goto L29
        L6f:
            return r6
        L70:
            throw r10
        L71:
            com.aibrowser.runtime.nm6 r9 = com.aibrowser.runtime.nm6.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.o52.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
