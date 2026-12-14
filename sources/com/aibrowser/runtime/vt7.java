package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vt7 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ com.google.android.gms.common.internal.a b;

    public vt7(com.google.android.gms.common.internal.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b;
        int i;
        com.google.android.gms.common.internal.a aVar = this.b;
        if (iBinder == null) {
            synchronized (aVar.f) {
                b = aVar.m;
            }
            if (b == 3) {
                aVar.t = true;
                i = 5;
            } else {
                i = 4;
            }
            tl7 tl7Var = aVar.e;
            tl7Var.sendMessage(tl7Var.obtainMessage(i, aVar.v.get(), 16));
            return;
        }
        synchronized (aVar.g) {
            try {
                com.google.android.gms.common.internal.a aVar2 = this.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.aibrowser.runtime.oj7");
                aVar2.h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof oj7)) ? new oj7(iBinder) : (oj7) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.common.internal.a aVar3 = this.b;
        int i2 = this.a;
        vz7 vz7Var = new vz7(aVar3, 0);
        tl7 tl7Var2 = aVar3.e;
        tl7Var2.sendMessage(tl7Var2.obtainMessage(7, i2, -1, vz7Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.a aVar;
        synchronized (this.b.g) {
            aVar = this.b;
            aVar.h = null;
        }
        int i = this.a;
        tl7 tl7Var = aVar.e;
        tl7Var.sendMessage(tl7Var.obtainMessage(6, i, 1));
    }
}
