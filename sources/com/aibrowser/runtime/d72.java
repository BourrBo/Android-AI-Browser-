package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d72 extends gs6 {
    public static final c72 h = new c72();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public d72(boolean z) {
        this.e = z;
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        if (a72.J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void e(l62 l62Var, boolean z) {
        if (a72.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + l62Var);
        }
        g(l62Var.o, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d72.class != obj.getClass()) {
            return false;
        }
        d72 d72Var = (d72) obj;
        return this.b.equals(d72Var.b) && this.c.equals(d72Var.c) && this.d.equals(d72Var.d);
    }

    public final void f(String str, boolean z) {
        if (a72.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        g(str, z);
    }

    public final void g(String str, boolean z) {
        HashMap map = this.c;
        d72 d72Var = (d72) map.get(str);
        if (d72Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(d72Var.c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d72Var.f((String) it.next(), true);
                }
            }
            d72Var.d();
            map.remove(str);
        }
        HashMap map2 = this.d;
        ms6 ms6Var = (ms6) map2.get(str);
        if (ms6Var != null) {
            ms6Var.a();
            map2.remove(str);
        }
    }

    public final void h(l62 l62Var) {
        if (this.g) {
            if (a72.J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(l62Var.o) == null || !a72.J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + l62Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
