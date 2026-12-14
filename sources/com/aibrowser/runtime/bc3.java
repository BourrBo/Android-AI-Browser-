package com.aibrowser.runtime;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc3 extends AbstractList implements RandomAccess, cc3 {
    public static final wm6 l = new wm6(new bc3());
    public final ArrayList k;

    public bc3(cc3 cc3Var) {
        this.k = new ArrayList(cc3Var.size());
        addAll(cc3Var);
    }

    @Override // com.aibrowser.runtime.cc3
    public final wf0 L(int i) {
        wf0 eg3Var;
        ArrayList arrayList = this.k;
        Object obj = arrayList.get(i);
        if (obj instanceof wf0) {
            eg3Var = (wf0) obj;
        } else if (obj instanceof String) {
            try {
                eg3Var = new eg3(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                zu3.l("UTF-8 not supported?", e);
                return null;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            eg3Var = new eg3(bArr2);
        }
        if (eg3Var != obj) {
            arrayList.set(i, eg3Var);
        }
        return eg3Var;
    }

    @Override // com.aibrowser.runtime.cc3
    public final wm6 T() {
        return new wm6(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.k.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection instanceof cc3) {
            collection = ((cc3) collection).d();
        }
        boolean zAddAll = this.k.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.k.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.aibrowser.runtime.cc3
    public final List d() {
        return Collections.unmodifiableList(this.k);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.k;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof wf0) {
            wf0 wf0Var = (wf0) obj;
            String strO = wf0Var.o();
            if (wf0Var.h()) {
                arrayList.set(i, strO);
            }
            return strO;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = to2.a;
        try {
            String str = new String(bArr, "UTF-8");
            if (ha8.c(bArr, 0, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            zu3.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.k.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof wf0) {
            return ((wf0) objRemove).o();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = to2.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            zu3.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Object obj2 = this.k.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof wf0) {
            return ((wf0) obj2).o();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = to2.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            zu3.l("UTF-8 not supported?", e);
            return null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k.size();
    }

    @Override // com.aibrowser.runtime.cc3
    public final void x(eg3 eg3Var) {
        this.k.add(eg3Var);
        ((AbstractList) this).modCount++;
    }

    public bc3() {
        this.k = new ArrayList();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.k.size(), collection);
    }
}
