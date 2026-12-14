package com.aibrowser.runtime;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gi1 implements Closeable {
    public final String k;
    public final long l;
    public final ArrayList m;
    public final /* synthetic */ li1 n;

    public gi1(li1 li1Var, String str, long j, ArrayList arrayList, long[] jArr) {
        str.getClass();
        jArr.getClass();
        this.n = li1Var;
        this.k = str;
        this.l = j;
        this.m = arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            kz6.c((ow5) it.next());
        }
    }
}
