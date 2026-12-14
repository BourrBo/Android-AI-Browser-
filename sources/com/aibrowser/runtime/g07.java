package com.aibrowser.runtime;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g07 extends rz6 implements lc2, mc2 {
    public static final oz6 k = i07.a;
    public final Context d;
    public final Handler e;
    public final oz6 f;
    public final Set g;
    public final lc h;
    public jr5 i;
    public wz6 j;

    public g07(Context context, z07 z07Var, lc lcVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 0);
        this.d = context;
        this.e = z07Var;
        this.h = lcVar;
        this.g = (Set) lcVar.k;
        this.f = k;
    }

    @Override // com.aibrowser.runtime.mc2
    public final void a(uy0 uy0Var) {
        this.j.a(uy0Var);
    }

    @Override // com.aibrowser.runtime.lc2
    public final void c(int i) {
        wz6 wz6Var = this.j;
        uz6 uz6Var = (uz6) wz6Var.p.j.get(wz6Var.l);
        if (uz6Var != null) {
            if (uz6Var.k) {
                uz6Var.p(new uy0(17));
            } else {
                uz6Var.c(i);
            }
        }
    }

    @Override // com.aibrowser.runtime.lc2
    public final void d() {
        GoogleSignInAccount googleSignInAccountA;
        jr5 jr5Var = this.i;
        jr5Var.getClass();
        try {
            jr5Var.z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = jr5Var.c;
                ReentrantLock reentrantLock = sz5.c;
                ip2.i(context);
                ReentrantLock reentrantLock2 = sz5.c;
                reentrantLock2.lock();
                try {
                    sz5 sz5Var = sz5.d;
                    if (sz5Var == null) {
                        sz5Var = new sz5(context.getApplicationContext());
                        sz5.d = sz5Var;
                    }
                    reentrantLock2.unlock();
                    String strA = sz5Var.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = sz5Var.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountA = GoogleSignInAccount.a(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountA = null;
                            }
                        }
                    }
                    googleSignInAccountA = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountA = null;
            }
            Integer num = jr5Var.B;
            ip2.i(num);
            y07 y07Var = new y07(2, account, num.intValue(), googleSignInAccountA);
            l07 l07Var = (l07) jr5Var.q();
            s07 s07Var = new s07(1, y07Var);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(l07Var.e);
            a07.c(parcelObtain, s07Var);
            parcelObtain.writeStrongBinder(this);
            l07Var.a(parcelObtain, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.e.post(new j4(this, new t07(1, new uy0(8, null), null), (byte) 10));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
