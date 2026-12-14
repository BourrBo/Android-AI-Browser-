package com.aibrowser.runtime;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ps8 implements os8 {
    public final ArrayList a;

    public ps8(Context context, ns8 ns8Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ns8Var.getClass();
        arrayList.add(new xs8(context, ns8Var));
    }

    @Override // com.aibrowser.runtime.os8
    public final void a(xk xkVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((os8) it.next()).a(xkVar);
        }
    }
}
