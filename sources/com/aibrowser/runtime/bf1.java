package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bf1 implements k82 {
    public final /* synthetic */ byte k;
    public final uq3 l;

    public bf1(uq3 uq3Var, xy4 xy4Var, zr5 zr5Var, qs2 qs2Var) {
        this.k = (byte) 2;
        this.l = uq3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        uq3 uq3Var = this.l;
        switch (b) {
            case 0:
                zs3 zs3Var = (zs3) obj;
                zs3Var.getClass();
                List<tj6> listL0 = uq3Var.l0();
                listL0.getClass();
                ArrayList arrayList = new ArrayList(js0.p0(listL0, 10));
                for (tj6 tj6Var : listL0) {
                    tj6Var.getClass();
                    arrayList.add(new c03(zs3Var, tj6Var));
                }
                return arrayList;
            case 1:
                ((zs3) obj).getClass();
                Collection collectionD = uq3Var.m().d();
                collectionD.getClass();
                Collection collection = collectionD;
                ArrayList arrayList2 = new ArrayList(js0.p0(collection, 10));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new cf1((s43) it.next(), 0));
                }
                return arrayList2;
            default:
                ((x43) obj).getClass();
                tf1.f(uq3Var);
                return null;
        }
    }

    public /* synthetic */ bf1(uq3 uq3Var, byte b) {
        this.k = b;
        this.l = uq3Var;
    }
}
