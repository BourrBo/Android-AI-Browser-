package com.aibrowser.runtime;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte k = 1;
    public final Object l;

    public p40(q40 q40Var) {
        this.l = new WeakReference(q40Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((q40) weakReference.get()).f(true);
                }
                break;
            default:
                ((kz1) obj).A0.f(true);
                break;
        }
    }

    public p40(kz1 kz1Var) {
        this.l = kz1Var;
    }
}
