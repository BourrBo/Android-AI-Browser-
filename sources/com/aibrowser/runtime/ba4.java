package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ba4 extends n94 {
    public ba4() {
    }

    public List<String> p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = G().k.entrySet().iterator();
        while (it.hasNext()) {
            ci0 ci0Var = (ci0) ((Map.Entry) it.next()).getKey();
            if (!ci0.s3.equals(ci0Var)) {
                arrayList.add(ci0Var.k);
            }
        }
        return arrayList;
    }

    public th0 q(String str) {
        return G().n0(str);
    }

    public th0 r(String str, th0 th0Var) {
        th0 th0VarN0 = G().n0(str);
        return th0VarN0 == null ? th0Var : th0VarN0;
    }

    public void s(String str, th0 th0Var) {
        th0 th0VarQ = q(str);
        G().z0(ci0.f0(str), th0Var);
        l(th0VarQ, th0Var);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", attributes={");
        Iterator<String> it = p().iterator();
        while (it.hasNext()) {
            String next = it.next();
            sb.append(next);
            sb.append('=');
            sb.append(q(next));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ba4(vh0 vh0Var) {
        super(vh0Var);
    }
}
