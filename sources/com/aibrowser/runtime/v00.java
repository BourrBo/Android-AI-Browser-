package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v00 extends z34 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v00(Object obj, byte b) {
        super(false);
        this.d = b;
        this.e = obj;
    }

    @Override // com.aibrowser.runtime.z34
    public void a() {
        switch (this.d) {
            case 1:
                a72 a72Var = (a72) this.e;
                if (a72.J(3)) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + a72Var);
                }
                a72Var.d();
                break;
        }
    }

    @Override // com.aibrowser.runtime.z34
    public final void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((w00) obj).a();
                return;
            case 1:
                a72 a72Var = (a72) obj;
                if (a72.J(3)) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + a72Var);
                }
                v00 v00Var = a72Var.j;
                ArrayList arrayList = a72Var.n;
                a72Var.i = true;
                a72Var.A(true);
                a72Var.i = false;
                if (a72Var.h == null) {
                    if (v00Var.b) {
                        if (a72.J(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        a72Var.Q();
                        return;
                    } else {
                        if (a72.J(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        a72Var.g.b().a();
                        return;
                    }
                }
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(a72.E(a72Var.h));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ps4.w(it.next());
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            throw null;
                        }
                    }
                }
                Iterator it3 = a72Var.h.a.iterator();
                while (it3.hasNext()) {
                    l62 l62Var = ((k72) it3.next()).b;
                    if (l62Var != null) {
                        l62Var.w = false;
                    }
                }
                Iterator it4 = a72Var.g(new ArrayList(Collections.singletonList(a72Var.h)), 0, 1).iterator();
                while (it4.hasNext()) {
                    ((lb1) it4.next()).b();
                }
                Iterator it5 = a72Var.h.a.iterator();
                while (it5.hasNext()) {
                    l62 l62Var2 = ((k72) it5.next()).b;
                    if (l62Var2 != null && l62Var2.P == null) {
                        a72Var.h(l62Var2).k();
                    }
                }
                a72Var.h = null;
                a72Var.f0();
                if (a72.J(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + v00Var.b + " for  FragmentManager " + a72Var);
                    return;
                }
                return;
            default:
                ((lw3) obj).b();
                return;
        }
    }

    @Override // com.aibrowser.runtime.z34
    public void c(t00 t00Var) {
        switch (this.d) {
            case 0:
                return;
            case 1:
                a72 a72Var = (a72) this.e;
                if (a72.J(2)) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + a72Var);
                }
                if (a72Var.h != null) {
                    Iterator it = a72Var.g(new ArrayList(Collections.singletonList(a72Var.h)), 0, 1).iterator();
                    while (it.hasNext()) {
                        ((lb1) it.next()).i(t00Var);
                    }
                    Iterator it2 = a72Var.n.iterator();
                    if (it2.hasNext()) {
                        ps4.w(it2.next());
                        throw null;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.aibrowser.runtime.z34
    public void d(t00 t00Var) {
        switch (this.d) {
            case 1:
                a72 a72Var = (a72) this.e;
                if (a72.J(3)) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + a72Var);
                }
                a72Var.x();
                a72Var.y(new z62(a72Var), false);
                break;
        }
    }

    private final void g() {
    }

    private final void h(t00 t00Var) {
    }

    private final void i(t00 t00Var) {
    }
}
