package com.aibrowser.runtime;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x55 extends y75 {
    public final Set Y;
    public final Set Z;
    public final Set a0;
    public final Set b0;
    public final y75 c0;

    /* JADX WARN: Multi-variable type inference failed */
    public x55(mu0 mu0Var, y75 y75Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<bd1> set = mu0Var.b;
        Set set2 = mu0Var.e;
        for (bd1 bd1Var : set) {
            boolean z = bd1Var.c;
            byte b = bd1Var.b;
            Class cls = bd1Var.a;
            if (z == 0) {
                if (b == 2) {
                    hashSet4.add(cls);
                } else {
                    hashSet.add(cls);
                }
            } else if (z == 2) {
                hashSet3.add(cls);
            } else if (b == 2) {
                hashSet5.add(cls);
            } else {
                hashSet2.add(cls);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(zx4.class);
        }
        this.Y = Collections.unmodifiableSet(hashSet);
        this.Z = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.a0 = Collections.unmodifiableSet(hashSet4);
        this.b0 = Collections.unmodifiableSet(hashSet5);
        this.c0 = y75Var;
    }

    @Override // com.aibrowser.runtime.y75
    public final ux4 C(Class cls) {
        if (this.Z.contains(cls)) {
            return this.c0.C(cls);
        }
        b35.d("Attempting to request an undeclared dependency Provider<", cls, ">.");
        return null;
    }

    @Override // com.aibrowser.runtime.y75
    public final Set N(Class cls) {
        if (this.a0.contains(cls)) {
            return this.c0.N(cls);
        }
        b35.d("Attempting to request an undeclared dependency Set<", cls, ">.");
        return null;
    }

    @Override // com.aibrowser.runtime.y75
    public final ux4 O(Class cls) {
        if (this.b0.contains(cls)) {
            return this.c0.O(cls);
        }
        b35.d("Attempting to request an undeclared dependency Provider<Set<", cls, ">>.");
        return null;
    }

    @Override // com.aibrowser.runtime.y75
    public final Object y(Class cls) {
        if (!this.Y.contains(cls)) {
            b35.d("Attempting to request an undeclared dependency ", cls, ".");
            return null;
        }
        Object objY = this.c0.y(cls);
        if (!cls.equals(zx4.class)) {
            return objY;
        }
        return new w55();
    }
}
