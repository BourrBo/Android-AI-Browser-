package com.aibrowser.runtime;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fb2 extends t1 {
    public static final Parcelable.Creator<fb2> CREATOR = new gj7((byte) 9);
    public static final Scope[] y = new Scope[0];
    public static final tx1[] z = new tx1[0];
    public final int k;
    public final int l;
    public final int m;
    public String n;
    public IBinder o;
    public Scope[] p;
    public Bundle q;
    public Account r;
    public tx1[] s;
    public tx1[] t;
    public final boolean u;
    public final int v;
    public boolean w;
    public final String x;

    public fb2(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, tx1[] tx1VarArr, tx1[] tx1VarArr2, boolean z2, int i4, boolean z3, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? y : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        tx1[] tx1VarArr3 = z;
        tx1[] tx1VarArr4 = tx1VarArr == null ? tx1VarArr3 : tx1VarArr;
        tx1VarArr3 = tx1VarArr2 != null ? tx1VarArr2 : tx1VarArr3;
        this.k = i;
        this.l = i2;
        this.m = i3;
        if ("com.google.android.gms".equals(str)) {
            this.n = "com.google.android.gms";
        } else {
            this.n = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = w3.d;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.aibrowser.runtime.ci2");
                ci2 qt8Var = iInterfaceQueryLocalInterface instanceof ci2 ? (ci2) iInterfaceQueryLocalInterface : new qt8(iBinder, "com.aibrowser.runtime.ci2", (byte) 1);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        qt8 qt8Var2 = (qt8) qt8Var;
                        Parcel parcelC = qt8Var2.c(qt8Var2.d(), 2);
                        Account account3 = (Account) do7.a(parcelC, Account.CREATOR);
                        parcelC.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.o = iBinder;
            account2 = account;
        }
        this.r = account2;
        this.p = scopeArr2;
        this.q = bundle2;
        this.s = tx1VarArr4;
        this.t = tx1VarArr3;
        this.u = z2;
        this.v = i4;
        this.w = z3;
        this.x = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        gj7.a(this, parcel, i);
    }
}
