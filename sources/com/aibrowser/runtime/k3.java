package com.aibrowser.runtime;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 {
    public final Object a;

    public /* synthetic */ k3(Object obj) {
        this.a = obj;
    }

    public static k3 a(float f, float f2) {
        return new k3(AccessibilityNodeInfo.RangeInfo.obtain(1, 0.0f, f, f2));
    }
}
