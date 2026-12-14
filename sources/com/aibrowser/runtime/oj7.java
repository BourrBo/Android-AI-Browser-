package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oj7 implements IInterface {
    public final IBinder c;

    public oj7(IBinder iBinder) {
        this.c = iBinder;
    }

    public final void a(uq7 uq7Var, fb2 fb2Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.aibrowser.runtime.oj7");
            parcelObtain.writeStrongBinder(uq7Var);
            parcelObtain.writeInt(1);
            gj7.a(fb2Var, parcelObtain, 0);
            this.c.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.c;
    }
}
