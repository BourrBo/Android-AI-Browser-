package com.aibrowser.runtime;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t88 extends rz6 implements IInterface {
    public final int d;

    public t88(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 1);
        if (bArr.length == 25) {
            this.d = Arrays.hashCode(bArr);
        } else {
            zu3.m();
            throw null;
        }
    }

    public static byte[] g(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof t88)) {
            try {
                t88 t88Var = (t88) obj;
                if (t88Var.d == this.d) {
                    return Arrays.equals(h(), (byte[]) y14.h(new y14(t88Var.h())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.rz6
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            y14 y14Var = new y14(h());
            parcel2.writeNoException();
            do7.c(parcel2, y14Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.d);
        return true;
    }

    public abstract byte[] h();

    public final int hashCode() {
        return this.d;
    }
}
