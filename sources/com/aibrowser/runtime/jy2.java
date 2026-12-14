package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class jy2 implements z72 {
    public final /* synthetic */ byte k;
    public final ky2 l;

    public /* synthetic */ jy2(ky2 ky2Var, byte b) {
        this.k = b;
        this.l = ky2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ky2 ky2Var = this.l;
        switch (b) {
            case 0:
                boolean zE = ky2Var.e();
                if (zE) {
                    a35 a35Var = ky2Var.m;
                    yz2[] yz2VarArr = ky2.w;
                    yz2 yz2Var = yz2VarArr[10];
                    Object objA = a35Var.a();
                    objA.getClass();
                    a35 a35Var2 = ky2Var.o;
                    yz2 yz2Var2 = yz2VarArr[12];
                    Object objA2 = a35Var2.a();
                    objA2.getClass();
                    return is0.T0((Collection) objA, (Collection) objA2);
                }
                if (zE) {
                    bv1.p();
                    return null;
                }
                Collection collectionA = ky2Var.a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionA) {
                    if (!jx1.e((r25) obj)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                boolean zE2 = ky2Var.e();
                if (zE2) {
                    a35 a35Var3 = ky2Var.n;
                    yz2[] yz2VarArr2 = ky2.w;
                    yz2 yz2Var3 = yz2VarArr2[11];
                    Object objA3 = a35Var3.a();
                    objA3.getClass();
                    a35 a35Var4 = ky2Var.p;
                    yz2 yz2Var4 = yz2VarArr2[13];
                    Object objA4 = a35Var4.a();
                    objA4.getClass();
                    return is0.T0((Collection) objA3, (Collection) objA4);
                }
                if (zE2) {
                    bv1.p();
                    return null;
                }
                Collection collectionA2 = ky2Var.a();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : collectionA2) {
                    if (jx1.e((r25) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            default:
                a35 a35Var5 = ky2Var.m;
                yz2[] yz2VarArr3 = ky2.w;
                yz2 yz2Var5 = yz2VarArr3[10];
                Object objA5 = a35Var5.a();
                objA5.getClass();
                a35 a35Var6 = ky2Var.n;
                yz2 yz2Var6 = yz2VarArr3[11];
                Object objA6 = a35Var6.a();
                objA6.getClass();
                return is0.T0((Collection) objA5, (Collection) objA6);
        }
    }
}
