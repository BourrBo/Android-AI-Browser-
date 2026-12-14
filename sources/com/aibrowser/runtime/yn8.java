package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yn8 {
    public static final ArrayList a(ey2 ey2Var) {
        ey2Var.getClass();
        List listG = ey2Var.g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((rz2) obj).h() == qz2.n) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
