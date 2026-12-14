package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nu5 implements Iterator {
    public final /* synthetic */ byte k;
    public int l = -1;
    public boolean m;
    public Iterator n;
    public final /* synthetic */ AbstractMap o;

    public /* synthetic */ nu5(AbstractMap abstractMap, byte b) {
        this.k = b;
        this.o = abstractMap;
    }

    public Iterator a() {
        byte b = this.k;
        AbstractMap abstractMap = this.o;
        switch (b) {
            case 0:
                Iterator it = this.n;
                if (it != null) {
                    return it;
                }
                Iterator it2 = ((iu5) abstractMap).m.entrySet().iterator();
                this.n = it2;
                return it2;
            default:
                Iterator it3 = this.n;
                if (it3 != null) {
                    return it3;
                }
                Iterator it4 = ((ju5) abstractMap).l.entrySet().iterator();
                this.n = it4;
                return it4;
        }
    }

    public Iterator b() {
        Iterator it = this.n;
        if (it != null) {
            return it;
        }
        Iterator it2 = ((mh7) this.o).m.entrySet().iterator();
        this.n = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        AbstractMap abstractMap = this.o;
        switch (b) {
            case 0:
                return this.l + 1 < ((iu5) abstractMap).l.size() || a().hasNext();
            case 1:
                ju5 ju5Var = (ju5) abstractMap;
                if (this.l + 1 >= ju5Var.k.size()) {
                    return !ju5Var.l.isEmpty() && a().hasNext();
                }
                return true;
            default:
                mh7 mh7Var = (mh7) abstractMap;
                if (this.l + 1 >= mh7Var.l) {
                    return !mh7Var.m.isEmpty() && b().hasNext();
                }
                return true;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        AbstractMap abstractMap = this.o;
        switch (b) {
            case 0:
                this.m = true;
                int i = this.l + 1;
                this.l = i;
                iu5 iu5Var = (iu5) abstractMap;
                return i < iu5Var.l.size() ? (Map.Entry) iu5Var.l.get(this.l) : (Map.Entry) a().next();
            case 1:
                this.m = true;
                int i2 = this.l + 1;
                this.l = i2;
                ju5 ju5Var = (ju5) abstractMap;
                return i2 < ju5Var.k.size() ? (Map.Entry) ju5Var.k.get(this.l) : (Map.Entry) a().next();
            default:
                this.m = true;
                int i3 = this.l + 1;
                this.l = i3;
                mh7 mh7Var = (mh7) abstractMap;
                return i3 < mh7Var.l ? (nh7) mh7Var.k[i3] : (Map.Entry) b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.k;
        AbstractMap abstractMap = this.o;
        switch (b) {
            case 0:
                iu5 iu5Var = (iu5) abstractMap;
                if (!this.m) {
                    lw.r("remove() was called before next()");
                } else {
                    this.m = false;
                    int i = iu5.p;
                    iu5Var.b();
                    if (this.l >= iu5Var.l.size()) {
                        a().remove();
                    } else {
                        int i2 = this.l;
                        this.l = i2 - 1;
                        iu5Var.f(i2);
                    }
                }
                break;
            case 1:
                ju5 ju5Var = (ju5) abstractMap;
                if (!this.m) {
                    lw.r("remove() was called before next()");
                } else {
                    this.m = false;
                    int i3 = ju5.p;
                    ju5Var.b();
                    if (this.l >= ju5Var.k.size()) {
                        a().remove();
                    } else {
                        int i4 = this.l;
                        this.l = i4 - 1;
                        ju5Var.h(i4);
                    }
                }
                break;
            default:
                mh7 mh7Var = (mh7) abstractMap;
                if (!this.m) {
                    lw.r("remove() was called before next()");
                } else {
                    this.m = false;
                    int i5 = mh7.q;
                    mh7Var.g();
                    int i6 = this.l;
                    if (i6 >= mh7Var.l) {
                        b().remove();
                    } else {
                        this.l = i6 - 1;
                        mh7Var.e(i6);
                    }
                }
                break;
        }
    }
}
