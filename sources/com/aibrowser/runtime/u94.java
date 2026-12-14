package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u94 extends de4 {
    public final List g() {
        th0 th0VarL0 = this.m.l0(ci0.f5);
        if (!(th0VarL0 instanceof li0)) {
            return th0VarL0 instanceof rh0 ? sh0.a((rh0) th0VarL0) : Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(((li0) th0VarL0).f0());
        return arrayList;
    }
}
