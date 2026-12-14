package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uq7 extends rz6 {
    public com.google.android.gms.common.internal.a d;
    public final int e;

    public uq7(com.google.android.gms.common.internal.a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 1);
        this.d = aVar;
        this.e = i;
    }

    @Override // com.aibrowser.runtime.rz6
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) do7.a(parcel, Bundle.CREATOR);
            do7.b(parcel);
            ip2.j("onPostInitComplete can be called only once per call to getRemoteService", this.d);
            com.google.android.gms.common.internal.a aVar = this.d;
            int i3 = this.e;
            aVar.getClass();
            sw7 sw7Var = new sw7(aVar, i2, strongBinder, bundle);
            tl7 tl7Var = aVar.e;
            tl7Var.sendMessage(tl7Var.obtainMessage(1, i3, -1, sw7Var));
            this.d = null;
        } else if (i == 2) {
            parcel.readInt();
            do7.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            ub8 ub8Var = (ub8) do7.a(parcel, ub8.CREATOR);
            do7.b(parcel);
            com.google.android.gms.common.internal.a aVar2 = this.d;
            ip2.j("onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService", aVar2);
            ip2.i(ub8Var);
            aVar2.u = ub8Var;
            if (aVar2 instanceof b17) {
                yy0 yy0Var = ub8Var.n;
                u95 u95VarT = u95.T();
                v95 v95Var = yy0Var == null ? null : yy0Var.k;
                synchronized (u95VarT) {
                    try {
                        if (v95Var == null) {
                            v95Var = u95.n;
                        } else {
                            v95 v95Var2 = (v95) u95VarT.l;
                            if (v95Var2 == null || v95Var2.k < v95Var.k) {
                            }
                        }
                        u95VarT.l = v95Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = ub8Var.k;
            ip2.j("onPostInitComplete can be called only once per call to getRemoteService", this.d);
            com.google.android.gms.common.internal.a aVar3 = this.d;
            int i5 = this.e;
            aVar3.getClass();
            sw7 sw7Var2 = new sw7(aVar3, i4, strongBinder2, bundle2);
            tl7 tl7Var2 = aVar3.e;
            tl7Var2.sendMessage(tl7Var2.obtainMessage(1, i5, -1, sw7Var2));
            this.d = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
