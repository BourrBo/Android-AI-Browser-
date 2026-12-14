package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sw7 extends ej7 {
    public final IBinder g;
    public final /* synthetic */ com.google.android.gms.common.internal.a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw7(com.google.android.gms.common.internal.a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // com.aibrowser.runtime.ej7
    public final void a(uy0 uy0Var) {
        ev6 ev6Var = this.h.o;
        if (ev6Var != null) {
            ((mc2) ev6Var.k).a(uy0Var);
        }
        System.currentTimeMillis();
    }

    @Override // com.aibrowser.runtime.ej7
    public final boolean b() {
        IBinder iBinder = this.g;
        try {
            ip2.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.a aVar = this.h;
            if (!aVar.r().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + aVar.r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceM = aVar.m(iBinder);
            if (iInterfaceM == null || !(com.google.android.gms.common.internal.a.u(aVar, 2, 4, iInterfaceM) || com.google.android.gms.common.internal.a.u(aVar, 3, 4, iInterfaceM))) {
                return false;
            }
            aVar.s = null;
            ln3 ln3Var = aVar.n;
            if (ln3Var == null) {
                return true;
            }
            ((lc2) ln3Var.l).d();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
