package com.aibrowser.runtime;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ds6 extends j92 implements k82 {
    public static final ds6 r = new ds6(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        ViewParent viewParent = (ViewParent) obj;
        viewParent.getClass();
        return viewParent.getParent();
    }
}
