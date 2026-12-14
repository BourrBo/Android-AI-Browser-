package com.aibrowser.runtime;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qt3 implements ListIterator, az2 {
    public final /* synthetic */ byte k;
    public final List l;
    public int m;

    public qt3(List list, int i, byte b) {
        this.k = b;
        switch (b) {
            case 1:
                this.l = list;
                this.m = i;
                break;
            default:
                this.l = list;
                this.m = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                int i = this.m + 1;
                this.m = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.m, obj);
                this.m++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                return this.m < list.size() - 1;
            default:
                return this.m < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.k) {
            case 0:
                return this.m >= 0;
            default:
                return this.m > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                int i = this.m + 1;
                this.m = i;
                return list.get(i);
            default:
                int i2 = this.m;
                this.m = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.k) {
            case 0:
                return this.m + 1;
            default:
                return this.m;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                int i = this.m;
                this.m = i - 1;
                return list.get(i);
            default:
                int i2 = this.m - 1;
                this.m = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.k) {
            case 0:
                return this.m;
            default:
                return this.m - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                list.remove(this.m);
                this.m--;
                break;
            default:
                int i = this.m - 1;
                this.m = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                list.set(this.m, obj);
                break;
            default:
                list.set(this.m, obj);
                break;
        }
    }
}
