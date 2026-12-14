package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bt8 extends nz6 implements dt8 {
    public final at8 g(y14 y14Var) {
        at8 at8Var;
        Parcel parcelD = d();
        int i = eo7.a;
        parcelD.writeStrongBinder(y14Var);
        Parcel parcelE = e(parcelD, 1);
        IBinder strongBinder = parcelE.readStrongBinder();
        if (strongBinder == null) {
            at8Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            at8Var = iInterfaceQueryLocalInterface instanceof at8 ? (at8) iInterfaceQueryLocalInterface : new at8(strongBinder);
        }
        parcelE.recycle();
        return at8Var;
    }

    public final at8 h(y14 y14Var, lt8 lt8Var) {
        at8 at8Var;
        Parcel parcelD = d();
        int i = eo7.a;
        parcelD.writeStrongBinder(y14Var);
        parcelD.writeInt(1);
        lt8Var.writeToParcel(parcelD, 0);
        Parcel parcelE = e(parcelD, 2);
        IBinder strongBinder = parcelE.readStrongBinder();
        if (strongBinder == null) {
            at8Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            at8Var = iInterfaceQueryLocalInterface instanceof at8 ? (at8) iInterfaceQueryLocalInterface : new at8(strongBinder);
        }
        parcelE.recycle();
        return at8Var;
    }
}
