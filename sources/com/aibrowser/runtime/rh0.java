package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh0 extends th0 implements Iterable {
    public final ArrayList k = new ArrayList();

    public final void f0(th0 th0Var) {
        this.k.add(th0Var);
    }

    public final th0 g0(int i) {
        return (th0) this.k.get(i);
    }

    public final int h0(int i, int i2) {
        ArrayList arrayList = this.k;
        if (i < arrayList.size()) {
            Object obj = arrayList.get(i);
            if (obj instanceof ei0) {
                return ((ei0) obj).h0();
            }
        }
        return i2;
    }

    public final String i0(int i, String str) {
        ArrayList arrayList = this.k;
        if (i < arrayList.size()) {
            Object obj = arrayList.get(i);
            if (obj instanceof ci0) {
                return ((ci0) obj).k;
            }
        }
        return str;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.k.iterator();
    }

    public final th0 j0(int i) {
        th0 th0Var = (th0) this.k.get(i);
        if (th0Var instanceof fi0) {
            th0Var = ((fi0) th0Var).k;
        }
        if (th0Var instanceof di0) {
            return null;
        }
        return th0Var;
    }

    public final th0 k0(int i) {
        return (th0) this.k.remove(i);
    }

    public final boolean l0(th0 th0Var) {
        return this.k.remove(th0Var);
    }

    public final void m0(int i, th0 th0Var) {
        this.k.set(i, th0Var);
    }

    public final float[] n0() {
        int size = this.k.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            th0 th0VarJ0 = j0(i);
            fArr[i] = th0VarJ0 instanceof ei0 ? ((ei0) th0VarJ0).f0() : 0.0f;
        }
        return fArr;
    }

    public final int size() {
        return this.k.size();
    }

    public final String toString() {
        return "COSArray{" + this.k + "}";
    }
}
