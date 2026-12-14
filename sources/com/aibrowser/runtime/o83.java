package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o83 implements z72 {
    public final /* synthetic */ byte k;
    public final q83 l;

    public /* synthetic */ o83(q83 q83Var, byte b) {
        this.k = b;
        this.l = q83Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        q83 q83Var = this.l;
        switch (b) {
            case 0:
                Class<?>[] declaredClasses = q83Var.o.a.getDeclaredClasses();
                declaredClasses.getClass();
                return is0.n1(hn5.Q(hn5.O(new fz1(ix.r0(declaredClasses), false, hb3.v), hb3.w)));
            case 1:
                List listB = q83Var.o.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (((g25) obj).a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iT = il3.T(js0.p0(arrayList, 10));
                if (iT < 16) {
                    iT = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((g25) obj2).c(), obj2);
                }
                return linkedHashMap;
            default:
                return ko5.C(q83Var.a(), q83Var.f());
        }
    }
}
