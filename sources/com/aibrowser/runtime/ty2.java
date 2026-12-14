package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ty2 extends xu4 {
    public static final ty2 r = new ty2(uy2.class, "superclasses", "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;", 1);

    @Override // com.aibrowser.runtime.xu4, com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        gy2 gy2Var = (gy2) obj;
        gy2Var.getClass();
        List listD = gy2Var.d();
        ArrayList arrayList = new ArrayList();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            vy2 vy2VarJ = ((a03) it.next()).J();
            gy2 gy2Var2 = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : null;
            if (gy2Var2 != null) {
                arrayList.add(gy2Var2);
            }
        }
        return arrayList;
    }
}
