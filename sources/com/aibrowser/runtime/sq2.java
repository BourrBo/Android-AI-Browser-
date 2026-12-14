package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sq2 implements z72 {
    public final /* synthetic */ byte k;
    public final tq2 l;

    public /* synthetic */ sq2(tq2 tq2Var, byte b) {
        this.k = b;
        this.l = tq2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        tq2 tq2Var = this.l;
        switch (b) {
            case 0:
                return is0.L0(tq2Var.g(), "", "<init>(", ")V", lf1.w, 24);
            case 1:
                return uy2.a(tq2Var.m);
            case 2:
                kk2 kk2VarO1 = is0.o1(tq2Var.n);
                ArrayList arrayList = new ArrayList(js0.p0(kk2VarO1, 10));
                Iterator it = kk2VarO1.iterator();
                while (true) {
                    x0 x0Var = (x0) it;
                    if (!((Iterator) x0Var.m).hasNext()) {
                        return arrayList;
                    }
                    jk2 jk2Var = (jk2) x0Var.next();
                    int i = jk2Var.a;
                    Method method = (Method) jk2Var.b;
                    method.getClass();
                    arrayList.add(new uq2(tq2Var, method, i));
                }
                break;
            case 3:
                Class clsM = hw2.m(tq2Var.m);
                List list = tq2Var.n;
                ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new hn(clsM, arrayList2, fn.l, gn.k, tq2Var.n);
            default:
                Class clsM2 = hw2.m(tq2Var.m);
                List list2 = tq2Var.n;
                ArrayList arrayList3 = new ArrayList(js0.p0(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Method) it3.next()).getName());
                }
                return new hn(clsM2, arrayList3, fn.k, gn.k, tq2Var.n);
        }
    }
}
