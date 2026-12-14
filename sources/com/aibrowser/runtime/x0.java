package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class x0 implements Iterator, az2 {
    public final /* synthetic */ byte k;
    public int l;
    public final Object m;

    public x0(Object[] objArr) {
        this.k = (byte) 1;
        objArr.getClass();
        this.m = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                return this.l < ((a1) obj).a();
            case 1:
                return this.l < ((Object[]) obj).length;
            case 2:
                return ((Iterator) obj).hasNext();
            default:
                return this.l < ((ax5) obj).e();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    zu3.r();
                    return null;
                }
                int i = this.l;
                this.l = i + 1;
                return ((a1) obj).get(i);
            case 1:
                try {
                    int i2 = this.l;
                    this.l = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.l--;
                    zu3.n(e.getMessage());
                    return null;
                }
            case 2:
                int i3 = this.l;
                this.l = i3 + 1;
                if (i3 >= 0) {
                    return new jk2(i3, ((Iterator) obj).next());
                }
                qp2.l0();
                throw null;
            default:
                int i4 = this.l;
                this.l = i4 + 1;
                return ((ax5) obj).f(i4);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ x0(Object obj, byte b) {
        this.k = b;
        this.m = obj;
    }

    public x0(Iterator it) {
        this.k = (byte) 2;
        it.getClass();
        this.m = it;
    }
}
