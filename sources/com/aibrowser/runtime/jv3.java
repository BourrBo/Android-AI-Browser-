package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jv3 implements cy1 {
    public final hn6 a;
    public final List b;
    public final String c;

    public jv3(hn6 hn6Var, List list, String str) {
        hn6Var.getClass();
        this.a = hn6Var;
        this.b = list;
        this.c = str;
        int size = list.size();
        int i = (hn6Var.c - (hn6Var.b ? 1 : 0)) + 1;
        if (size == i) {
            return;
        }
        throw new IllegalArgumentException(("The number of values (" + list.size() + ") in " + list + " does not match the range of the field (" + i + ')').toString());
    }

    @Override // com.aibrowser.runtime.cy1
    public final ey0 a() {
        return new ey0();
    }

    @Override // com.aibrowser.runtime.cy1
    public final qi4 b() {
        fr2 fr2Var = new fr2((Object) this, (byte) 8);
        StringBuilder sb = new StringBuilder("one of ");
        List list = this.b;
        sb.append(list);
        sb.append(" for ");
        sb.append(this.c);
        return new qi4(qp2.V(new g06(list, fr2Var, sb.toString())), lq1.k);
    }

    @Override // com.aibrowser.runtime.cy1
    public final /* bridge */ /* synthetic */ q0 c() {
        return this.a;
    }
}
