package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class as4 {
    public final gj6 a;
    public final List b;
    public final String c;
    public final as4 d;

    public as4(gj6 gj6Var, List list, String str) {
        list.getClass();
        this.a = gj6Var;
        this.b = list;
        this.c = str;
        as4 as4Var = null;
        if (str != null) {
            gj6 gj6VarA = gj6Var != null ? gj6Var.a() : null;
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gj6 gj6Var2 = (gj6) it.next();
                arrayList.add(gj6Var2 != null ? gj6Var2.a() : null);
            }
            as4Var = new as4(gj6VarA, arrayList, null);
        }
        this.d = as4Var;
    }
}
