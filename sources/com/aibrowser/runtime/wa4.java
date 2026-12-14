package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wa4 implements Iterator {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;

    public wa4(v84 v84Var) {
        this.k = (byte) 0;
        this.l = new ArrayDeque();
        this.m = Collections.newSetFromMap(new IdentityHashMap());
        Iterator it = v84Var.i().iterator();
        while (it.hasNext()) {
            a((va4) it.next());
        }
    }

    public void a(va4 va4Var) {
        ((ArrayDeque) this.l).add(va4Var);
        Set set = (Set) this.m;
        set.add(va4Var.m);
        if (va4Var instanceof dc4) {
            dc4 dc4Var = (dc4) va4Var;
            ArrayList<va4> arrayList = new ArrayList();
            vh0 vh0Var = dc4Var.m;
            rh0 rh0VarH0 = vh0Var.h0(ci0.F2);
            if (rh0VarH0 != null) {
                for (int i = 0; i < rh0VarH0.k.size(); i++) {
                    th0 th0VarJ0 = rh0VarH0.j0(i);
                    if (th0VarJ0 instanceof vh0) {
                        if (th0VarJ0 == vh0Var) {
                            Log.w("PdfBox-Android", "Child field is same object as parent");
                        } else {
                            va4 va4VarB = uy2.b(dc4Var.k, (vh0) th0VarJ0, dc4Var);
                            if (va4VarB != null) {
                                arrayList.add(va4VarB);
                            }
                        }
                    }
                }
            }
            for (va4 va4Var2 : arrayList) {
                if (set.contains(va4Var2.m)) {
                    Log.e("PdfBox-Android", "Child of field '" + va4Var.c() + "' already exists elsewhere, ignored to avoid recursion");
                } else {
                    a(va4Var2);
                }
            }
        }
    }

    public eg3 b() {
        Stack stack = (Stack) this.l;
        eg3 eg3Var = (eg3) this.m;
        eg3 eg3Var2 = null;
        if (eg3Var == null) {
            zu3.r();
            return null;
        }
        while (!stack.isEmpty()) {
            wf0 wf0Var = ((x95) stack.pop()).n;
            while (wf0Var instanceof x95) {
                x95 x95Var = (x95) wf0Var;
                stack.push(x95Var);
                wf0Var = x95Var.m;
            }
            eg3 eg3Var3 = (eg3) wf0Var;
            if (eg3Var3.l.length != 0) {
                eg3Var2 = eg3Var3;
                break;
            }
        }
        this.m = eg3Var2;
        return eg3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
            case 0:
                return !((ArrayDeque) this.l).isEmpty();
            case 1:
                return ((eg3) this.m) != null;
            default:
                return ((Iterator) this.m).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.k) {
            case 0:
                if (hasNext()) {
                    return (va4) ((ArrayDeque) this.l).poll();
                }
                zu3.r();
                return null;
            case 1:
                return b();
            default:
                Map.Entry entry = (Map.Entry) ((Iterator) this.m).next();
                this.l = entry;
                return entry.getKey();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                Map.Entry entry = (Map.Entry) this.l;
                if (!(entry != null)) {
                    lw.r("no calls to next() since the last call to remove()");
                    return;
                }
                Collection collection = (Collection) entry.getValue();
                ((Iterator) this.m).remove();
                collection.size();
                collection.clear();
                this.l = null;
                return;
        }
    }

    public wa4(ij7 ij7Var, Iterator it) {
        this.k = (byte) 2;
        this.m = it;
    }

    public wa4(wf0 wf0Var) {
        this.k = (byte) 1;
        this.l = new Stack();
        while (wf0Var instanceof x95) {
            x95 x95Var = (x95) wf0Var;
            ((Stack) this.l).push(x95Var);
            wf0Var = x95Var.m;
        }
        this.m = (eg3) wf0Var;
    }
}
