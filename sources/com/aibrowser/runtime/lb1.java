package com.aibrowser.runtime;

import android.util.Log;
import android.view.ViewGroup;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lb1 {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    public lb1(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static final lb1 f(ViewGroup viewGroup, a72 a72Var) {
        viewGroup.getClass();
        a72Var.H().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof lb1) {
            return (lb1) tag;
        }
        lb1 lb1Var = new lb1(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, lb1Var);
        return lb1Var;
    }

    public static final lb1 g(ViewGroup viewGroup, es3 es3Var) {
        viewGroup.getClass();
        es3Var.getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof lb1) {
            return (lb1) tag;
        }
        lb1 lb1Var = new lb1(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, lb1Var);
        return lb1Var;
    }

    public final void a(ArrayList arrayList, boolean z) {
        if (a72.J(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        if (listIterator.hasPrevious()) {
            throw null;
        }
        if (a72.J(2)) {
            Log.v("FragmentManager", "Executing operations from null to null");
        }
        new ArrayList();
        new ArrayList();
        throw null;
    }

    public final void b() {
        if (a72.J(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        ArrayList arrayList = this.c;
        j(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dx5) it.next()).getClass();
            ns0.s0(arrayList2, null);
        }
        List listJ1 = is0.j1(is0.n1(arrayList2));
        int size = listJ1.size();
        for (int i = 0; i < size; i++) {
            ((cx5) listJ1.get(i)).a(this.a);
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((dx5) arrayList.get(i2)).getClass();
        }
        List listJ2 = is0.j1(arrayList);
        if (listJ2.size() <= 0) {
            return;
        }
        ((dx5) listJ2.get(0)).getClass();
        throw null;
    }

    public final void c() {
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            d();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList<dx5> arrayList = new ArrayList(this.c);
                this.c.clear();
                for (dx5 dx5Var : arrayList) {
                    if (!this.b.isEmpty()) {
                        throw null;
                    }
                    dx5Var.getClass();
                }
                for (dx5 dx5Var2 : arrayList) {
                    if (this.d) {
                        if (a72.J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + dx5Var2);
                        }
                        dx5Var2.b();
                        throw null;
                    }
                    if (a72.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dx5Var2);
                    }
                    dx5Var2.a(this.a);
                    this.d = false;
                    this.c.add(dx5Var2);
                }
                if (this.b.isEmpty()) {
                    return;
                }
                k();
                ArrayList arrayList2 = new ArrayList(this.b);
                if (arrayList2.isEmpty()) {
                    return;
                }
                this.b.clear();
                this.c.addAll(arrayList2);
                if (a72.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                a(arrayList2, this.e);
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (a72.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                k();
                j(this.b);
                ArrayList<dx5> arrayList = new ArrayList(this.c);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((dx5) it.next()).getClass();
                }
                for (dx5 dx5Var : arrayList) {
                    if (a72.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + dx5Var);
                    }
                    dx5Var.a(this.a);
                }
                ArrayList<dx5> arrayList2 = new ArrayList(this.b);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((dx5) it2.next()).getClass();
                }
                for (dx5 dx5Var2 : arrayList2) {
                    if (a72.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + dx5Var2);
                    }
                    dx5Var2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (this.f) {
            if (a72.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f = false;
            c();
        }
    }

    public final void h() {
        synchronized (this.b) {
            k();
            ArrayList arrayList = this.b;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            if (listIterator.hasPrevious()) {
                throw null;
            }
            this.f = false;
        }
    }

    public final void i(t00 t00Var) {
        if (a72.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + t00Var.c);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((dx5) it.next()).getClass();
            ns0.s0(arrayList, null);
        }
        List listJ1 = is0.j1(is0.n1(arrayList));
        int size = listJ1.size();
        for (int i = 0; i < size; i++) {
            ((cx5) listJ1.get(i)).b(t00Var, this.a);
        }
    }

    public final void j(ArrayList arrayList) {
        if (arrayList.size() > 0) {
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((dx5) it.next()).getClass();
            ns0.s0(arrayList2, null);
        }
        List listJ1 = is0.j1(is0.n1(arrayList2));
        int size = listJ1.size();
        for (int i = 0; i < size; i++) {
            cx5 cx5Var = (cx5) listJ1.get(i);
            cx5Var.getClass();
            ViewGroup viewGroup = this.a;
            viewGroup.getClass();
            if (!cx5Var.a) {
                cx5Var.c(viewGroup);
            }
            cx5Var.a = true;
        }
    }

    public final void k() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((dx5) it.next()).getClass();
        }
    }

    public final void l(boolean z) {
        this.e = z;
    }
}
