package com.aibrowser.runtime;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a17 extends t1 {
    public static final Parcelable.Creator<a17> CREATOR = new w4((byte) 22);
    public final int k;
    public final IBinder l;
    public final uy0 m;
    public final boolean n;
    public final boolean o;

    public a17(int i, IBinder iBinder, uy0 uy0Var, boolean z, boolean z2) {
        this.k = i;
        this.l = iBinder;
        this.m = uy0Var;
        this.n = z;
        this.o = z2;
    }

    public final boolean equals(Object obj) {
        Object qt8Var;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof a17)) {
                return false;
            }
            a17 a17Var = (a17) obj;
            if (!this.m.equals(a17Var.m)) {
                return false;
            }
            Object qt8Var2 = null;
            IBinder iBinder = this.l;
            if (iBinder == null) {
                qt8Var = null;
            } else {
                int i = w3.d;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.aibrowser.runtime.ci2");
                qt8Var = iInterfaceQueryLocalInterface instanceof ci2 ? (ci2) iInterfaceQueryLocalInterface : new qt8(iBinder, "com.aibrowser.runtime.ci2", (byte) 1);
            }
            IBinder iBinder2 = a17Var.l;
            if (iBinder2 != null) {
                int i2 = w3.d;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.aibrowser.runtime.ci2");
                qt8Var2 = iInterfaceQueryLocalInterface2 instanceof ci2 ? (ci2) iInterfaceQueryLocalInterface2 : new qt8(iBinder2, "com.aibrowser.runtime.ci2", (byte) 1);
            }
            if (!es8.a(qt8Var, qt8Var2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        IBinder iBinder = this.l;
        if (iBinder != null) {
            int iE2 = xr7.e(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            xr7.f(parcel, iE2);
        }
        xr7.a(parcel, 3, this.m, i);
        xr7.g(parcel, 4, 4);
        parcel.writeInt(this.n ? 1 : 0);
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.o ? 1 : 0);
        xr7.f(parcel, iE);
    }
}
