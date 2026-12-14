package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z62 implements x62 {
    public final /* synthetic */ a72 a;

    public z62(a72 a72Var) {
        this.a = a72Var;
    }

    @Override // com.aibrowser.runtime.x62
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean zS;
        a72 a72Var = this.a;
        ArrayList arrayList3 = a72Var.n;
        if (a72.J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + a72Var.a);
        }
        if (a72Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zS = false;
        } else {
            e10 e10Var = (e10) ps4.e(1, a72Var.d);
            a72Var.h = e10Var;
            Iterator it = e10Var.a.iterator();
            while (it.hasNext()) {
                l62 l62Var = ((k72) it.next()).b;
                if (l62Var != null) {
                    l62Var.w = true;
                }
            }
            zS = a72Var.S(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(a72.E((e10) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    zu3.c();
                    return false;
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return zS;
    }
}
