package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ju5 extends AbstractMap {
    public static final /* synthetic */ int p = 0;
    public List k;
    public Map l;
    public boolean m;
    public volatile ww n;
    public Map o;

    public static ju5 f() {
        ju5 ju5Var = new ju5();
        ju5Var.k = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        ju5Var.l = map;
        ju5Var.o = map;
        return ju5Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.k.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((mu5) this.k.get(i3)).a());
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((mu5) this.k.get(i4)).a());
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((mu5) this.k.get(i3)).a());
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.m) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.k.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.k.isEmpty()) {
            this.k.clear();
        }
        if (this.l.isEmpty()) {
            return;
        }
        this.l.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.l.containsKey(comparable);
    }

    public final Set d() {
        return this.l.isEmpty() ? Collections.EMPTY_SET : this.l.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.l.isEmpty() && !(this.l instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.l = treeMap;
            this.o = treeMap.descendingMap();
        }
        return (SortedMap) this.l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.n == null) {
            this.n = new ww(this, 0);
        }
        return this.n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju5)) {
            return super.equals(obj);
        }
        ju5 ju5Var = (ju5) obj;
        int size = size();
        if (size == ju5Var.size()) {
            int size2 = this.k.size();
            if (size2 != ju5Var.k.size()) {
                return ((AbstractSet) entrySet()).equals(ju5Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(ju5Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.l.equals(ju5Var.l);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((mu5) this.k.get(iA)).setValue(obj);
        }
        b();
        if (this.k.isEmpty() && !(this.k instanceof ArrayList)) {
            this.k = new ArrayList(16);
        }
        int i = -(iA + 1);
        if (i >= 16) {
            return e().put(comparable, obj);
        }
        if (this.k.size() == 16) {
            mu5 mu5Var = (mu5) this.k.remove(15);
            e().put(mu5Var.a(), mu5Var.getValue());
        }
        this.k.add(i, new mu5(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((mu5) this.k.get(iA)).getValue() : this.l.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object value = ((mu5) this.k.remove(i)).getValue();
        if (!this.l.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            this.k.add(new mu5(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.k.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((mu5) this.k.get(i)).hashCode();
        }
        return this.l.size() > 0 ? this.l.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.l.isEmpty()) {
            return null;
        }
        return this.l.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.l.size() + this.k.size();
    }
}
