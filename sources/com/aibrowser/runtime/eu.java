package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eu implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ eu(l73 l73Var, int i, Object obj, int i2) {
        this.k = (byte) 3;
        this.m = l73Var;
        this.l = i;
        this.n = obj;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                t75.f((vs) obj4, (hv) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                t75.i((yt) obj4, (rr) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                uc0.Q((m46) obj4, (k36) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((l73) obj4).e(i, obj3, (z92) obj, hw2.z(1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                int iZ = hw2.z(i | 1);
                y24.a(iZ, (z72) obj4, (z92) obj, (String) obj3);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).intValue();
                ir7.e((z72) obj4, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                bt7.k((g53) obj4, (z72) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ eu(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = i;
    }
}
