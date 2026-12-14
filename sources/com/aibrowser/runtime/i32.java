package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i32 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ i32(int i, Collection collection) {
        this.k = (byte) 2;
        this.l = i;
        this.m = collection;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean zL1;
        byte b = this.k;
        Object obj2 = this.m;
        int i = this.l;
        switch (b) {
            case 0:
                zL1 = ((w32) obj).l1(i);
                ((m15) obj2).k = Boolean.valueOf(zL1);
                break;
            case 1:
                ia3 ia3Var = (ia3) obj;
                ra1 ra1Var = ((d83) obj2).a;
                jv5 jv5VarS = qu2.s();
                qu2.G(jv5VarS, qu2.z(jv5VarS), jv5VarS != null ? jv5VarS.e() : null);
                ra1Var.getClass();
                int i2 = ia3Var.a;
                if (i2 == -1) {
                    i2 = 2;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    ia3Var.b(i + i3);
                }
                return nm6.a;
            default:
                zL1 = ((List) obj).addAll(i, (Collection) obj2);
                break;
        }
        return Boolean.valueOf(zL1);
    }

    public /* synthetic */ i32(Object obj, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = i;
    }
}
