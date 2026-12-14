package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mu0 {
    public final Set a;
    public final Set b;
    public final boolean c;
    public final dv0 d;
    public final Set e;

    /* JADX WARN: Multi-variable type inference failed */
    public mu0(HashSet hashSet, HashSet hashSet2, int i, dv0 dv0Var, HashSet hashSet3) {
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = i;
        this.d = dv0Var;
        this.e = Collections.unmodifiableSet(hashSet3);
    }

    public static wo0 a(Class cls) {
        Class[] clsArr = new Class[0];
        wo0 wo0Var = new wo0();
        HashSet hashSet = new HashSet();
        wo0Var.b = hashSet;
        wo0Var.c = new HashSet();
        wo0Var.a = false;
        wo0Var.e = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            vp2.d("Null interface", cls2);
        }
        Collections.addAll((HashSet) wo0Var.b, clsArr);
        return wo0Var;
    }

    public static mu0 b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            vp2.d("Null interface", cls2);
        }
        Collections.addAll(hashSet, clsArr);
        return new mu0(new HashSet(hashSet), new HashSet(hashSet2), 0, new d45(obj, (byte) 10), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{0, type=" + (this.c ? 1 : 0) + ", deps=" + Arrays.toString(this.b.toArray()) + "}";
    }
}
