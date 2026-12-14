package com.aibrowser.runtime;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class td implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zd l;

    public /* synthetic */ td(zd zdVar, byte b) {
        this.k = b;
        this.l = zdVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        zd zdVar = this.l;
        switch (b) {
            case 0:
                View view = zdVar.n;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                ie5 ie5Var = (ie5) obj;
                if (ie5Var.z()) {
                    s84 snapshotObserver = zdVar.n.getSnapshotObserver();
                    snapshotObserver.a.d(ie5Var, zdVar.W, new f8(ie5Var, zdVar, (byte) 3));
                }
                return nm6.a;
        }
    }
}
