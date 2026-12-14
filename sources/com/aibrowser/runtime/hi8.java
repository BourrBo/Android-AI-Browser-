package com.aibrowser.runtime;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi8 implements ai8 {
    public final ArrayList a;

    public hi8(Context context, vh8 vh8Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        vh8Var.getClass();
        arrayList.add(new gj8(context, vh8Var));
    }

    @Override // com.aibrowser.runtime.ai8
    public final void a(wx6 wx6Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ai8) it.next()).a(wx6Var);
        }
    }
}
