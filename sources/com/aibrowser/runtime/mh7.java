package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mh7 extends AbstractMap {
    public static final /* synthetic */ int q = 0;
    public Object[] k;
    public int l;
    public Map m;
    public boolean n;
    public volatile ww o;
    public Map p;

    public mh7() {
        Map map = Collections.EMPTY_MAP;
        this.m = map;
        this.p = map;
    }

    public final Set a() {
        return this.m.isEmpty() ? Collections.EMPTY_SET : this.m.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int iD = d(comparable);
        if (iD >= 0) {
            return ((nh7) this.k[iD]).setValue(obj);
        }
        g();
        Object[] objArr = this.k;
        if (objArr == null) {
            objArr = new Object[16];
            this.k = objArr;
        }
        int i = -(iD + 1);
        if (i >= 16) {
            return f().put(comparable, obj);
        }
        if (this.l == 16) {
            nh7 nh7Var = (nh7) objArr[15];
            this.l = 15;
            f().put(nh7Var.k, nh7Var.l);
        }
        Object[] objArr2 = this.k;
        int length = objArr2.length;
        System.arraycopy(objArr2, i, objArr2, i + 1, 15 - i);
        this.k[i] = new nh7(this, comparable, obj);
        this.l++;
        return null;
    }

    public final nh7 c(int i) {
        if (i < this.l) {
            return (nh7) this.k[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.l != 0) {
            this.k = null;
            this.l = 0;
        }
        if (this.m.isEmpty()) {
            return;
        }
        this.m.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return d(comparable) >= 0 || this.m.containsKey(comparable);
    }

    public final int d(Comparable comparable) {
        int i = this.l;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((nh7) this.k[i2]).k);
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((nh7) this.k[i4]).k);
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final Object e(int i) {
        g();
        Object[] objArr = this.k;
        Object obj = ((nh7) objArr[i]).l;
        System.arraycopy(objArr, i + 1, objArr, i, (this.l - i) - 1);
        this.l--;
        if (!this.m.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            Object[] objArr2 = this.k;
            int i2 = this.l;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new nh7(this, (Comparable) entry.getKey(), entry.getValue());
            this.l++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.o == null) {
            this.o = new ww((Map) this, (byte) 3);
        }
        return this.o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mh7)) {
            return super.equals(obj);
        }
        mh7 mh7Var = (mh7) obj;
        int size = size();
        if (size == mh7Var.size()) {
            int i = this.l;
            if (i != mh7Var.l) {
                return entrySet().equals(mh7Var.entrySet());
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (c(i2).equals(mh7Var.c(i2))) {
                }
            }
            if (i != size) {
                return this.m.equals(mh7Var.m);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        g();
        if (this.m.isEmpty() && !(this.m instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.m = treeMap;
            this.p = treeMap.descendingMap();
        }
        return (SortedMap) this.m;
    }

    public final void g() {
        if (this.n) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iD = d(comparable);
        return iD >= 0 ? ((nh7) this.k[iD]).l : this.m.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.l;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.k[i2].hashCode();
        }
        return this.m.size() > 0 ? this.m.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iD = d(comparable);
        if (iD >= 0) {
            return e(iD);
        }
        if (this.m.isEmpty()) {
            return null;
        }
        return this.m.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.m.size() + this.l;
    }
}
