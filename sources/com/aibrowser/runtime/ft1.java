package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ft1 extends a53 implements k82 {
    public static final ft1 m = new ft1(1, (byte) 0);
    public static final ft1 n = new ft1(1, (byte) 1);
    public static final ft1 o = new ft1(1, (byte) 2);
    public static final ft1 p = new ft1(1, (byte) 3);
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ft1(int i, byte b) {
        super(i);
        this.l = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        switch (this.l) {
            case 0:
                return b91.R(0.0f, 0.0f, null, 7);
            case 1:
                long j = ((eo2) obj).a;
                return new vn2(0L);
            case 2:
                eo2 eo2Var = (eo2) obj;
                long j2 = eo2Var.a;
                return eo2Var;
            case 3:
                return jt1.d;
            case 4:
                return new eo2((((long) ((int) (((eo2) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
            default:
                return new eo2((((long) ((int) (((eo2) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
        }
    }
}
