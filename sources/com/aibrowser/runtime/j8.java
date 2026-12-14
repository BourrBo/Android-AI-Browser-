package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j8 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ j8(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        z72 z72Var = this.l;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    ym7.a(this.l, null, false, null, null, xk7.e, z92Var, 1572864, 62);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                qk7.d(z72Var, (z92) obj, hw2.z(1));
                break;
            case 2:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, fl7.d, z92Var2, 805306368, 510);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                jm7.e(z72Var, (z92) obj, hw2.z(1));
                break;
            case 4:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, jl7.a, z92Var3, 805306368, 510);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                xm7.e(z72Var, (z92) obj, hw2.z(1));
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    ym7.a(this.l, null, false, null, null, wl7.a, z92Var4, 1572864, 62);
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    z92Var5.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, yl7.a, z92Var5, 805306368, 510);
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    z92Var6.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, am7.q, z92Var6, 805306368, 510);
                }
                break;
            case lo8.a /* 9 */:
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!z92Var7.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    z92Var7.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, pj6.b, z92Var7, 805306368, 510);
                }
                break;
            default:
                z92 z92Var8 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!z92Var8.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    z92Var8.Q();
                } else {
                    y75.l(this.l, null, false, null, null, null, pj6.f, z92Var8, 805306368, 510);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ j8(z72 z72Var, int i, byte b) {
        this.k = b;
        this.l = z72Var;
    }
}
