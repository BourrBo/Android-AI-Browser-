package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tu1 extends zr5 {
    public final zi6 l;
    public final ru1 m;
    public final vu1 n;
    public final List o;
    public final boolean p;
    public final String[] q;
    public final String r;

    public tu1(zi6 zi6Var, ru1 ru1Var, vu1 vu1Var, List list, boolean z, String... strArr) {
        vu1Var.getClass();
        list.getClass();
        this.l = zi6Var;
        this.m = ru1Var;
        this.n = vu1Var;
        this.o = list;
        this.p = z;
        this.q = strArr;
        String str = vu1Var.k;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.r = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // com.aibrowser.runtime.s43
    public final um3 J() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.s43
    public final boolean p0() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.zr5, com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        String[] strArr = this.q;
        return new tu1(this.l, this.m, this.n, this.o, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
