package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bw implements ha2 {
    public volatile z41 k;
    public final Object l = new Object();
    public final d45 m;

    public bw(d45 d45Var) {
        this.m = d45Var;
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        if (this.k == null) {
            synchronized (this.l) {
                try {
                    if (this.k == null) {
                        this.k = new z41(new cw((Context) this.m.l, (char) 0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.k;
    }
}
