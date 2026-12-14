package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vh5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ String l;

    public /* synthetic */ vh5(String str, byte b) {
        this.k = b;
        this.l = str;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    mb6.b(this.l, qt5.a, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
            default:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z92Var3.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, z92Var3, 0, 24576, 245758);
                }
                break;
        }
        return nm6Var;
    }
}
