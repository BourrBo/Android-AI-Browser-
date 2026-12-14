package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class st3 implements List, cz2 {
    public final /* synthetic */ byte k;
    public final List l;
    public final int m;
    public int n;

    public /* synthetic */ st3(List list, int i, int i2, byte b) {
        this.k = b;
        this.l = list;
        this.m = i;
        this.n = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.k;
        int i2 = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                list.add(i + i2, obj);
                this.n++;
                break;
            default:
                list.add(i + i2, obj);
                this.n++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.k;
        int i2 = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.n = collection.size() + this.n;
                return collection.size() > 0;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.n += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.k;
        List list = this.l;
        int i = this.m;
        switch (b) {
            case 0:
                int i2 = this.n - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.n = i;
                break;
            default:
                int i3 = this.n - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.n = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.k;
        List list = this.l;
        int i = this.m;
        switch (b) {
            case 0:
                int i2 = this.n;
                while (i < i2) {
                    if (qp2.o(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.n;
                while (i < i3) {
                    if (qp2.o(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.k) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.k;
        int i2 = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                v14.a(i, this);
                break;
            default:
                ou3.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.k;
        List list = this.l;
        int i = this.m;
        switch (b) {
            case 0:
                int i2 = this.n;
                for (int i3 = i; i3 < i2; i3++) {
                    if (qp2.o(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.n;
                for (int i5 = i; i5 < i4; i5++) {
                    if (qp2.o(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.k) {
            case 0:
                return this.n == this.m;
            default:
                return this.n == this.m;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.k) {
            case 0:
                return new qt3(this, 0, (byte) 0);
            default:
                return new qt3(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.k;
        List list = this.l;
        int i = this.m;
        switch (b) {
            case 0:
                int i2 = this.n - 1;
                if (i > i2) {
                    return -1;
                }
                while (!qp2.o(list.get(i2), obj)) {
                    if (i2 == i) {
                        return -1;
                    }
                    i2--;
                }
                return i2 - i;
            default:
                int i3 = this.n - 1;
                if (i > i3) {
                    return -1;
                }
                while (!qp2.o(list.get(i3), obj)) {
                    if (i3 == i) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.k) {
            case 0:
                return new qt3(this, 0, (byte) 0);
            default:
                return new qt3(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.k;
        int i = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                int i2 = this.n;
                while (i < i2) {
                    if (qp2.o(list.get(i), obj)) {
                        list.remove(i);
                        this.n--;
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.n;
                while (i < i3) {
                    if (qp2.o(list.get(i), obj)) {
                        list.remove(i);
                        this.n--;
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.k) {
            case 0:
                collection.getClass();
                int i = this.n;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.n;
            default:
                int i2 = this.n;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.n;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.k;
        int i = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.n;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.n--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                return i2 != this.n;
            default:
                int i4 = this.n;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.n--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                return i4 != this.n;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.k;
        int i2 = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                v14.a(i, this);
                break;
            default:
                ou3.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.k) {
            case 0:
                i = this.n;
                i2 = this.m;
                break;
            default:
                i = this.n;
                i2 = this.m;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.k) {
            case 0:
                v14.b(i, i2, this);
                return new st3(this, i, i2, (byte) 0);
            default:
                ou3.b(i, i2, this);
                return new st3(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.k) {
            case 0:
                objArr.getClass();
                break;
        }
        return rl3.Z(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.k) {
            case 0:
                break;
        }
        return rl3.Y(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.k) {
            case 0:
                return new qt3(this, i, (byte) 0);
            default:
                return new qt3(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                int i = this.n;
                this.n = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.n;
                this.n = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.n, collection);
                this.n = collection.size() + this.n;
                return collection.size() > 0;
            default:
                list.addAll(this.n, collection);
                int size = collection.size();
                this.n += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.k;
        int i2 = this.m;
        List list = this.l;
        switch (b) {
            case 0:
                v14.a(i, this);
                Object objRemove = list.remove(i + i2);
                this.n--;
                return objRemove;
            default:
                ou3.a(i, this);
                Object objRemove2 = list.remove(i + i2);
                this.n--;
                return objRemove2;
        }
    }
}
