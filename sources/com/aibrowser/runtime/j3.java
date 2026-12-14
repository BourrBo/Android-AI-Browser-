package com.aibrowser.runtime;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 implements e12, k14 {
    public Object k;

    public /* synthetic */ j3(Object obj) {
        this.k = obj;
    }

    public static j3 a(int i, int i2, boolean z) {
        return new j3(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, 1, i2, 1, false, z));
    }

    @Override // com.aibrowser.runtime.k14
    public String d() {
        return "attempted to overwrite the existing value '" + this.k + '\'';
    }

    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        Object objD = f12Var.d(this.k, g11Var);
        return objD == e31.k ? objD : nm6.a;
    }
}
