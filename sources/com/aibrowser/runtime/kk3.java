package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kk3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ String l;
    public final /* synthetic */ z72 m;

    public /* synthetic */ kk3(z72 z72Var, String str) {
        this.k = (byte) 3;
        this.m = z72Var;
        this.l = str;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws mi2 {
        byte b = this.k;
        z72 z72Var = this.m;
        String str = this.l;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    rl3.a(null, this.l, this.m, null, z92Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                lr7.a(hw2.z(1), z72Var, (z92) obj, str);
                break;
            case 2:
                ((Integer) obj2).getClass();
                lm7.a(hw2.z(1), z72Var, (z92) obj, str);
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    y75.l(this.m, null, !j06.o0(str), null, null, null, am7.t, z92Var2, 805306368, 506);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ kk3(String str, z72 z72Var) {
        this.k = (byte) 0;
        this.l = str;
        this.m = z72Var;
    }

    public /* synthetic */ kk3(String str, z72 z72Var, int i, byte b) {
        this.k = b;
        this.l = str;
        this.m = z72Var;
    }
}
