package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ml3 extends g0 {
    public final /* synthetic */ nl3 k;

    public ml3(nl3 nl3Var) {
        this.k = nl3Var;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.a.groupCount() + 1;
    }

    public final jl3 b(int i) {
        Matcher matcher = this.k.a;
        yn2 yn2VarR = et2.R(matcher.start(i), matcher.end(i));
        if (yn2VarR.k < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new jl3(strGroup, yn2VarR);
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof jl3) {
            return super.contains((jl3) obj);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new eg6(new os0(qp2.P(this), (byte) 0), new rm1(this, (byte) 10)).iterator();
    }
}
