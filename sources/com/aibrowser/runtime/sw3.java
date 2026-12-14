package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sw3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ uy5 l;

    public /* synthetic */ sw3(uy5 uy5Var, byte b) {
        this.k = b;
        this.l = uy5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        uy5 uy5Var = this.l;
        switch (b) {
            case 0:
                List list = (List) uy5Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (qp2.o(((pv3) obj).l.k, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                c34 c34Var = (c34) uy5Var.getValue();
                long j = c34Var.a;
                return c34Var;
            default:
                qm qmVar = ol5.a;
                c34 c34Var2 = (c34) uy5Var.getValue();
                long j2 = c34Var2.a;
                return c34Var2;
        }
    }
}
