package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kt implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ kt(ct ctVar, String str, boolean z, int i) {
        this.k = (byte) 0;
        this.n = ctVar;
        this.o = str;
        this.l = z;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.m;
        Object obj3 = this.o;
        Object obj4 = this.n;
        boolean z = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                c88.b((ct) obj4, (String) obj3, z, (z92) obj, hw2.z(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                g85.g((xu) obj4, z, (k82) obj3, (z92) obj, hw2.z(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                rk7.a((s80) obj4, z, (z01) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                t68.c(z, (i55) obj4, (y96) obj3, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ kt(Object obj, boolean z, Object obj2, int i, byte b) {
        this.k = b;
        this.n = obj;
        this.l = z;
        this.o = obj2;
        this.m = i;
    }

    public /* synthetic */ kt(boolean z, i55 i55Var, y96 y96Var, int i) {
        this.k = (byte) 3;
        this.l = z;
        this.n = i55Var;
        this.o = y96Var;
        this.m = i;
    }
}
