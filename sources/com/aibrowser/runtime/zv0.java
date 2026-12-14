package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zv0 implements o82 {
    public static final zv0 l = new zv0(0);
    public static final zv0 m = new zv0(1);
    public static final zv0 n = new zv0(2);
    public static final zv0 o = new zv0(3);
    public static final zv0 p = new zv0(4);
    public static final zv0 q = new zv0(5);
    public final /* synthetic */ byte k;

    public /* synthetic */ zv0(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        String str;
        w82 w82Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                }
                return nm6Var;
            case 3:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                }
                return nm6Var;
            case 4:
                long j = ((ps0) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(rl3.X(j));
            default:
                q2 q2Var = (q2) obj;
                q2 q2Var2 = (q2) obj2;
                if (q2Var == null || (str = q2Var.a) == null) {
                    str = q2Var2.a;
                }
                if (q2Var == null || (w82Var = q2Var.b) == null) {
                    w82Var = q2Var2.b;
                }
                return new q2(str, w82Var);
        }
    }
}
