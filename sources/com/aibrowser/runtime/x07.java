package com.aibrowser.runtime;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x07 extends rz6 implements IInterface {
    public final /* synthetic */ byte d;
    public final /* synthetic */ l56 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x07(l56 l56Var, byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 0);
        this.d = b;
        this.e = l56Var;
    }

    @Override // com.aibrowser.runtime.rz6
    public final boolean e(int i, Parcel parcel, Parcel parcel2) {
        l56 l56Var = this.e;
        byte b = this.d;
        if (i == 1) {
            Status status = (Status) a07.a(parcel, Status.CREATOR);
            tq3 tq3Var = (tq3) a07.a(parcel, tq3.CREATOR);
            a07.b(parcel);
            switch (b) {
                case 0:
                    p58.a(status, tq3Var, l56Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 2) {
            Status status2 = (Status) a07.a(parcel, Status.CREATOR);
            ar3 ar3Var = (ar3) a07.a(parcel, ar3.CREATOR);
            a07.b(parcel);
            switch (b) {
                case 1:
                    p58.a(status2, ar3Var, l56Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 3) {
            a07.b(parcel);
            throw new UnsupportedOperationException();
        }
        if (i != 4) {
            return false;
        }
        a07.b(parcel);
        throw new UnsupportedOperationException();
    }
}
