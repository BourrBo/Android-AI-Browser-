package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i92 {
    public final /* synthetic */ byte a = 1;
    public final String b;
    public final ArrayList c;

    public i92(String str) {
        str.getClass();
        this.b = str;
        this.c = new ArrayList(0);
        qo3.a.getClass();
        List listA = po3.a();
        new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((qo3) it.next()).getClass();
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public i92(String str, ArrayList arrayList) {
        this.c = arrayList;
        this.b = str;
    }
}
