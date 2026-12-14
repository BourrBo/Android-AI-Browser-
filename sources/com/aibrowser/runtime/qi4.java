package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qi4 {
    public final List a;
    public final List b;

    public qi4(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(is0.L0(this.a, ", ", null, null, null, 62));
        sb.append('(');
        return l8.j(sb, is0.L0(this.b, ";", null, null, null, 62), ')');
    }
}
