package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y58 extends nz6 implements vb8 {
    public final x28 g(y14 y14Var, sn8 sn8Var) {
        x28 x28Var;
        Parcel parcelD = d();
        int i = eo7.a;
        parcelD.writeStrongBinder(y14Var);
        parcelD.writeInt(1);
        sn8Var.writeToParcel(parcelD, 0);
        Parcel parcelE = e(parcelD, 1);
        IBinder strongBinder = parcelE.readStrongBinder();
        if (strongBinder == null) {
            x28Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            x28Var = iInterfaceQueryLocalInterface instanceof x28 ? (x28) iInterfaceQueryLocalInterface : new x28(strongBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer", (byte) 2);
        }
        parcelE.recycle();
        return x28Var;
    }
}
