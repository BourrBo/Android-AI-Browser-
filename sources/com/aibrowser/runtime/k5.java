package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k5 {
    public final rd3 a;
    public final ArrayList b = new ArrayList();

    public k5(rd3 rd3Var) {
        this.a = rd3Var;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.a.f((ld3) it.next());
        }
        arrayList.clear();
    }
}
