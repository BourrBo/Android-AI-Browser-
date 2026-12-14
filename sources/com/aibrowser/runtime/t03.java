package com.aibrowser.runtime;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t03 extends kq3 implements s03 {
    public k82 y;
    public k82 z;

    @Override // com.aibrowser.runtime.s03
    public final boolean F(KeyEvent keyEvent) {
        k82 k82Var = this.y;
        if (k82Var != null) {
            return ((Boolean) k82Var.A(o03.a(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean l(KeyEvent keyEvent) {
        k82 k82Var = this.z;
        if (k82Var != null) {
            return ((Boolean) k82Var.A(o03.a(keyEvent))).booleanValue();
        }
        return false;
    }
}
