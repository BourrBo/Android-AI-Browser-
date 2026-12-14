package com.aibrowser.runtime;

import android.text.ShowSecretsSetting;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yn4 extends ao4 {
    @Override // com.aibrowser.runtime.ao4
    public final Runnable b(f8 f8Var) {
        return ShowSecretsSetting.registerCallback(this.a, new aj(f8Var, (byte) 3));
    }

    @Override // com.aibrowser.runtime.ao4
    public final boolean c() {
        return ShowSecretsSetting.shouldShowPhysicalInput(this.a);
    }

    @Override // com.aibrowser.runtime.ao4
    public final boolean d() {
        return ShowSecretsSetting.shouldShowTouchInput(this.a);
    }
}
