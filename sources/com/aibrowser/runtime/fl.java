package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fl extends a53 implements k82 {
    public static final fl m = new fl(1, (byte) 0);
    public static final fl n = new fl(1, (byte) 1);
    public static final fl o = new fl(1, (byte) 2);
    public static final fl p = new fl(1, (byte) 3);
    public static final fl q = new fl(1, (byte) 4);
    public static final fl r = new fl(1, (byte) 5);
    public static final fl s = new fl(1, (byte) 6);
    public final /* synthetic */ byte l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(int i, byte b) {
        super(i);
        this.l = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        switch (this.l) {
            case 0:
                return null;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 3:
                long jA = ps0.a(((ps0) obj).a, at0.x);
                return new sm(ps0.c(jA), ps0.g(jA), ps0.f(jA), ps0.d(jA));
            case 4:
                long j = ((wf6) obj).a;
                return new qm(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                qm qmVar = (qm) obj;
                return new wf6(qu2.f(qmVar.a, qmVar.b));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new eo2((((long) ((int) (((eo2) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
            default:
                return new eo2((((long) ((int) (((eo2) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
        }
    }
}
