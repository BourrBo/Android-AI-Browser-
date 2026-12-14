package com.aibrowser.runtime;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tp1 implements rp1, k14 {
    public final String k;

    public /* synthetic */ tp1(String str) {
        this.k = str;
    }

    @Override // com.aibrowser.runtime.rp1
    public boolean a(CharSequence charSequence, int i, int i2, rk6 rk6Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.k)) {
            return true;
        }
        rk6Var.c = (rk6Var.c & 3) | 4;
        return false;
    }

    @Override // com.aibrowser.runtime.k14
    public String d() {
        return l8.j(new StringBuilder("expected '"), this.k, '\'');
    }

    @Override // com.aibrowser.runtime.rp1
    public Object c() {
        return this;
    }
}
