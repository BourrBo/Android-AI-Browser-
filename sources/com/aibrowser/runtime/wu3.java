package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wu3 {
    public final AtomicReference a = new AtomicReference(null);
    public final bv3 b = new bv3();

    public final void a(tu3 tu3Var) {
        AtomicReference atomicReference;
        tu3 tu3Var2;
        do {
            atomicReference = this.a;
            tu3Var2 = (tu3) atomicReference.get();
            if (tu3Var2 != null && !tu3Var.a(tu3Var2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!gt2.v(atomicReference, tu3Var2, tu3Var));
        if (tu3Var2 != null) {
            tu3Var2.b();
        }
    }
}
