package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nj1 implements fn5 {
    public final /* synthetic */ byte a;
    public final fn5 b;
    public final Object c;

    public nj1(fn5 fn5Var, o82 o82Var) {
        this.a = (byte) 3;
        fn5Var.getClass();
        this.b = fn5Var;
        this.c = o82Var;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.c;
        fn5 fn5Var = this.b;
        switch (b) {
            case 0:
                return new mj1(new ez1((fz1) fn5Var), (uc5) obj);
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = fn5Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                ms0.r0(arrayList, (Comparator) obj);
                return arrayList.iterator();
            case 2:
                return new ez1(this);
            default:
                return new wt3(this);
        }
    }

    public /* synthetic */ nj1(fn5 fn5Var, Object obj, byte b) {
        this.a = b;
        this.b = fn5Var;
        this.c = obj;
    }

    public nj1(fn5 fn5Var, k82 k82Var) {
        this.a = (byte) 2;
        fn5Var.getClass();
        this.b = fn5Var;
        this.c = k82Var;
    }
}
