package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qb3 implements z72 {
    public final /* synthetic */ byte k;
    public final rb3 l;

    public /* synthetic */ qb3(rb3 rb3Var, byte b) {
        this.k = b;
        this.l = rb3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        rb3 rb3Var = this.l;
        switch (b) {
            case 0:
                yq3 yq3Var = rb3Var.m;
                yq3Var.s0();
                mx0 mx0Var = (mx0) yq3Var.u.getValue();
                c62 c62Var = rb3Var.n;
                mx0Var.getClass();
                c62Var.getClass();
                ArrayList arrayList = new ArrayList();
                mx0Var.b(c62Var, arrayList);
                return arrayList;
            case 1:
                yq3 yq3Var2 = rb3Var.m;
                yq3Var2.s0();
                return Boolean.valueOf(g85.h((mx0) yq3Var2.u.getValue(), rb3Var.n));
            default:
                ai3 ai3Var = rb3Var.p;
                yz2[] yz2VarArr = rb3.r;
                boolean zBooleanValue = ((Boolean) c48.a(ai3Var, yz2VarArr[1])).booleanValue();
                c62 c62Var2 = rb3Var.n;
                yq3 yq3Var3 = rb3Var.m;
                if (zBooleanValue) {
                    return tm3.b;
                }
                List list = (List) c48.a(rb3Var.o, yz2VarArr[0]);
                ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ie4) it.next()).J());
                }
                return kc8.a("package view scope for " + c62Var2 + " in " + yq3Var3.getName(), is0.U0(arrayList2, new j16(yq3Var3, c62Var2)));
        }
    }
}
