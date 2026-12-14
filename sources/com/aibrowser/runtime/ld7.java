package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ld7 extends s67 implements md7 {
    public static md7 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
        return iInterfaceQueryLocalInterface instanceof md7 ? (md7) iInterfaceQueryLocalInterface : new kd7(iBinder);
    }

    @Override // com.aibrowser.runtime.s67
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            gi2 gi2VarG = y14.g(parcel.readStrongBinder());
            l77.a(parcel);
            IInterface iInterfaceNewTextRecognizer = newTextRecognizer(gi2VarG);
            parcel2.writeNoException();
            if (iInterfaceNewTextRecognizer == null) {
                parcel2.writeStrongBinder(null);
                return true;
            }
            parcel2.writeStrongBinder(((s67) iInterfaceNewTextRecognizer).asBinder());
            return true;
        }
        if (i != 2) {
            return false;
        }
        gi2 gi2VarG2 = y14.g(parcel.readStrongBinder());
        Parcelable.Creator<rd7> creator = rd7.CREATOR;
        int i2 = l77.a;
        rd7 rd7VarCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
        l77.a(parcel);
        IInterface iInterfaceNewTextRecognizerWithOptions = newTextRecognizerWithOptions(gi2VarG2, rd7VarCreateFromParcel);
        parcel2.writeNoException();
        if (iInterfaceNewTextRecognizerWithOptions == null) {
            parcel2.writeStrongBinder(null);
            return true;
        }
        parcel2.writeStrongBinder(((s67) iInterfaceNewTextRecognizerWithOptions).asBinder());
        return true;
    }
}
