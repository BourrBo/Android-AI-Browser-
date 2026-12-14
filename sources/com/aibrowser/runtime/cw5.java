package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cw5 implements Parcelable, bz5, List, RandomAccess, cz2 {
    public static final Parcelable.Creator<cw5> CREATOR = new bw5();
    public az5 k;

    public cw5(i1 i1Var) {
        jv5 jv5VarH = sv5.h();
        az5 az5Var = new az5(jv5VarH.g(), i1Var);
        if (!(jv5VarH instanceof lb2)) {
            az5Var.b = new az5(1L, i1Var);
        }
        this.k = az5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.k;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarC = i1Var.c(obj);
            if (i1VarC.equals(i1Var)) {
                return false;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i, i1VarC, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarE = i1Var.e(collection);
            if (qp2.o(i1VarE, i1Var)) {
                return false;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i, i1VarE, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return true;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        dz5Var.b = this.k;
        this.k = (az5) dz5Var;
    }

    public final void c(int i, int i2) {
        int i3;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i3 = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            mm4 mm4VarF = i1Var.f();
            mm4VarF.subList(i, i2).clear();
            i1 i1VarC = mm4VarF.c();
            if (qp2.o(i1VarC, i1Var)) {
                return;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i3, i1VarC, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        jv5 jv5VarH;
        az5 az5Var = this.k;
        az5Var.getClass();
        synchronized (sv5.c) {
            jv5VarH = sv5.h();
            az5 az5Var2 = (az5) sv5.w(az5Var, this, jv5VarH);
            synchronized (t60.J) {
                az5Var2.c = hu5.l;
                az5Var2.d++;
                az5Var2.e++;
            }
        }
        sv5.l(jv5VarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return t60.B(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return t60.B(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return t60.B(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return t60.B(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return t60.B(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return t60.B(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new zy5(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            int iIndexOf = i1Var.indexOf(obj);
            i1 i1VarH = iIndexOf != -1 ? i1Var.h(iIndexOf) : i1Var;
            if (i1VarH.equals(i1Var)) {
                return false;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i, i1VarH, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarG = i1Var.g(new h1(collection, (byte) 0));
            if (qp2.o(i1VarG, i1Var)) {
                return false;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i, i1VarG, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return t60.I(this, new h1(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        Object obj2 = get(i);
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i2 = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarI = i1Var.i(i, obj);
            if (i1VarI.equals(i1Var)) {
                break;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i2, i1VarI, false);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return t60.B(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            ur4.a("fromIndex or toIndex are out of bounds");
        }
        return new y06(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return rl3.Y(this);
    }

    public final String toString() {
        az5 az5Var = this.k;
        az5Var.getClass();
        return "SnapshotStateList(value=" + ((az5) sv5.f(az5Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        i1 i1Var = t60.B(this).c;
        int iA = i1Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(i1Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return rl3.Z(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new zy5(this, i);
    }

    public cw5() {
        this(hu5.l);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i2 = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarB = i1Var.b(i, obj);
            if (i1VarB.equals(i1Var)) {
                return;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i2, i1VarB, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return t60.I(this, new i32(i, collection));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        i1 i1Var;
        jv5 jv5VarH;
        boolean zL;
        Object obj = get(i);
        do {
            synchronized (t60.J) {
                az5 az5Var = this.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i2 = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            i1 i1VarH = i1Var.h(i);
            if (i1VarH.equals(i1Var)) {
                break;
            }
            az5 az5Var3 = this.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = t60.l((az5) sv5.w(az5Var3, this, jv5VarH), i2, i1VarH, true);
            }
            sv5.l(jv5VarH, this);
        } while (!zL);
        return obj;
    }
}
