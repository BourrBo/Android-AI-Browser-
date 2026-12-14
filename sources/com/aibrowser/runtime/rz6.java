package com.aibrowser.runtime;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rz6 extends Binder implements IInterface {
    public final /* synthetic */ byte c;

    public rz6(String str, byte b) {
        this.c = b;
        switch (b) {
            case 1:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        byte b = this.c;
        return this;
    }

    public boolean e(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                a07.b(parcel);
                break;
            case 4:
                a07.b(parcel);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            default:
                return false;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                a07.b(parcel);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                a07.b(parcel);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                t07 t07Var = (t07) a07.a(parcel, t07.CREATOR);
                a07.b(parcel);
                g07 g07Var = (g07) this;
                g07Var.e.post(new j4(g07Var, t07Var, (byte) 10));
                break;
            case lo8.a /* 9 */:
                a07.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    public boolean f(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.c) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return e(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return f(i, parcel, parcel2);
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
