package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qt1 extends z55 implements o82 {
    public final /* synthetic */ byte l;
    public long[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public long r;
    public boolean s;
    public /* synthetic */ Object t;
    public Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qt1(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.l = b;
        this.v = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.l;
        Object obj2 = this.v;
        switch (b) {
            case 0:
                qt1 qt1Var = new qt1((byte) 0, g11Var, (rt1) obj2);
                qt1Var.t = obj;
                return qt1Var;
            case 1:
                qt1 qt1Var2 = new qt1((byte) 1, g11Var, (rt1) obj2);
                qt1Var2.t = obj;
                return qt1Var2;
            case 2:
                qt1 qt1Var3 = new qt1((byte) 2, g11Var, (id5) obj2);
                qt1Var3.t = obj;
                return qt1Var3;
            default:
                qt1 qt1Var4 = new qt1((byte) 3, g11Var, (vp6) obj2);
                qt1Var4.t = obj;
                return qt1Var4;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        gn5 gn5Var = (gn5) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((qt1) create(gn5Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0219  */
    /* JADX WARN: Code duplicated, block: B:85:0x0267 A[DONT_INVERT, PHI: r1 r3 r4 r5 r8
  0x0267: PHI (r1v6 com.aibrowser.runtime.gn5) = (r1v4 com.aibrowser.runtime.gn5), (r1v8 com.aibrowser.runtime.gn5) binds: [B:76:0x0217, B:84:0x0262] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r3v4 long[]) = (r3v2 long[]), (r3v6 long[]) binds: [B:76:0x0217, B:84:0x0262] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r4v4 int) = (r4v2 int), (r4v6 int) binds: [B:76:0x0217, B:84:0x0262] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:76:0x0217, B:84:0x0262] A[DONT_GENERATE, DONT_INLINE]
  0x0267: PHI (r8v4 com.aibrowser.runtime.rt1) = (r8v2 com.aibrowser.runtime.rt1), (r8v6 com.aibrowser.runtime.rt1) binds: [B:76:0x0217, B:84:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0269  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0068 -> B:22:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x006a -> B:15:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0085 -> B:19:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00fc -> B:43:0x013c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00fe -> B:36:0x010f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0115 -> B:40:0x0133). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x018a -> B:64:0x01ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x018c -> B:57:0x019d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01a3 -> B:61:0x01c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0217 -> B:85:0x0267). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0219 -> B:78:0x022c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0232 -> B:82:0x025d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qt1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
