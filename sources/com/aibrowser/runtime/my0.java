package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class my0 implements bs4 {
    public final ArrayList a;

    public my0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.aibrowser.runtime.bs4
    public final boolean test(Object obj) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((bs4) it.next()).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
