package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f14 implements k14, co1 {
    public final /* synthetic */ byte k;
    public final int l;

    public /* synthetic */ f14(int i, byte b) {
        this.k = b;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.co1
    public int a(Context context, String str, boolean z) {
        return 0;
    }

    @Override // com.aibrowser.runtime.co1
    public int b(Context context, String str) {
        return this.l;
    }

    @Override // com.aibrowser.runtime.k14
    public String d() {
        switch (this.k) {
            case 1:
                return gt2.k(new StringBuilder("expected at least "), this.l, " digits");
            default:
                return gt2.k(new StringBuilder("expected at most "), this.l, " digits");
        }
    }
}
