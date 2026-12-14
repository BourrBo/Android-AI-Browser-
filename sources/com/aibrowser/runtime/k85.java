package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k85 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ oz5 l;

    public /* synthetic */ k85(oz5 oz5Var, byte b) {
        this.k = b;
        this.l = oz5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        i85 i85Var;
        u85 u85Var;
        a95 a95Var;
        n95 n95Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        oz5 oz5Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof i85) {
                    i85Var = (i85) g11Var;
                    int i = i85Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        i85Var.l = i - Integer.MIN_VALUE;
                    } else {
                        i85Var = new i85(this, g11Var);
                    }
                } else {
                    i85Var = new i85(this, g11Var);
                }
                Object obj = i85Var.k;
                int i2 = i85Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    mj0 mj0Var = new mj0(f12Var, (byte) 8);
                    i85Var.l = 1;
                    return oz5Var.f0(mj0Var, i85Var) == e31Var ? e31Var : nm6Var;
                }
                if (i2 == 1) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (g11Var instanceof u85) {
                    u85Var = (u85) g11Var;
                    int i3 = u85Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        u85Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        u85Var = new u85(this, g11Var);
                    }
                } else {
                    u85Var = new u85(this, g11Var);
                }
                Object obj2 = u85Var.k;
                int i4 = u85Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    mj0 mj0Var2 = new mj0(f12Var, (byte) 10);
                    u85Var.l = 1;
                    return oz5Var.f0(mj0Var2, u85Var) == e31Var ? e31Var : nm6Var;
                }
                if (i4 == 1) {
                    et2.M(obj2);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (g11Var instanceof a95) {
                    a95Var = (a95) g11Var;
                    int i5 = a95Var.l;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        a95Var.l = i5 - Integer.MIN_VALUE;
                    } else {
                        a95Var = new a95(this, g11Var);
                    }
                } else {
                    a95Var = new a95(this, g11Var);
                }
                Object obj3 = a95Var.k;
                int i6 = a95Var.l;
                if (i6 == 0) {
                    et2.M(obj3);
                    mj0 mj0Var3 = new mj0(f12Var, (byte) 12);
                    a95Var.l = 1;
                    return oz5Var.f0(mj0Var3, a95Var) == e31Var ? e31Var : nm6Var;
                }
                if (i6 == 1) {
                    et2.M(obj3);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (g11Var instanceof n95) {
                    n95Var = (n95) g11Var;
                    int i7 = n95Var.l;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        n95Var.l = i7 - Integer.MIN_VALUE;
                    } else {
                        n95Var = new n95(this, g11Var);
                    }
                } else {
                    n95Var = new n95(this, g11Var);
                }
                Object obj4 = n95Var.k;
                int i8 = n95Var.l;
                if (i8 == 0) {
                    et2.M(obj4);
                    mj0 mj0Var4 = new mj0(f12Var, (byte) 14);
                    n95Var.l = 1;
                    return oz5Var.f0(mj0Var4, n95Var) == e31Var ? e31Var : nm6Var;
                }
                if (i8 == 1) {
                    et2.M(obj4);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
