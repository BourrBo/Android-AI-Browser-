package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hu5 extends i1 {
    public static final hu5 l = new hu5(new Object[0]);
    public final Object[] k;

    public hu5(Object[] objArr) {
        this.k = objArr;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.length;
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 b(int i, Object obj) {
        Object[] objArr = this.k;
        vp2.e(i, objArr.length);
        if (i == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            ix.A0(objArr, objArr2, 0, i, 6);
            ix.y0(objArr, objArr2, i + 1, i, objArr.length);
            objArr2[i] = obj;
            return new hu5(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        ix.y0(objArr, objArrCopyOf, i + 1, i, objArr.length - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new lm4(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 c(Object obj) {
        Object[] objArr = this.k;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new hu5(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new lm4(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 e(Collection collection) {
        Object[] objArr = this.k;
        if (collection.size() + objArr.length > 32) {
            mm4 mm4VarF = f();
            mm4VarF.addAll(collection);
            return mm4VarF.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new hu5(objArrCopyOf);
    }

    @Override // com.aibrowser.runtime.i1
    public final mm4 f() {
        return new mm4(this, null, this.k, 0);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 g(h1 h1Var) {
        Object[] objArr = this.k;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) h1Var.A(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? l : new hu5(ix.C0(objArrCopyOf, 0, length));
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.k;
        vp2.c(i, objArr.length);
        return objArr[i];
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 h(int i) {
        Object[] objArr = this.k;
        vp2.c(i, objArr.length);
        if (objArr.length == 1) {
            return l;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        ix.y0(objArr, objArrCopyOf, i, i + 1, objArr.length);
        return new hu5(objArrCopyOf);
    }

    @Override // com.aibrowser.runtime.i1
    public final i1 i(int i, Object obj) {
        Object[] objArr = this.k;
        vp2.c(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new hu5(objArrCopyOf);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final int indexOf(Object obj) {
        return ix.P0(obj, this.k);
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.k;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.k;
        vp2.e(i, objArr.length);
        return new jd0(objArr, i, objArr.length);
    }
}
