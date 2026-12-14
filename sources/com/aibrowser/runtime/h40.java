package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.ai.edge.litertlm.R;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class h40 extends l62 {
    public final Handler i0 = new Handler(Looper.getMainLooper());
    public q40 j0;

    @Override // com.aibrowser.runtime.l62
    public final void F(int i, int i2, Intent intent) {
        super.F(i, i2, intent);
        if (i == 1) {
            this.j0.k = false;
            if (i2 == -1) {
                h0(new l40(null, 1));
            } else {
                g0(10, v(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // com.aibrowser.runtime.l62
    public final void H(Bundle bundle) {
        super.H(bundle);
        if (i() == null) {
            return;
        }
        o62 o62VarI = i();
        o62VarI.getClass();
        ms6 ms6VarF = o62VarI.f();
        ks6 ks6VarZ = hq2.z(o62VarI);
        o31 o31VarY = hq2.y(o62VarI);
        ks6VarZ.getClass();
        o31VarY.getClass();
        u51 u51Var = new u51(ms6VarF, ks6VarZ, o31VarY);
        gy2 gy2VarB = f35.a.b(q40.class);
        String strQ = gy2VarB.q();
        if (strQ == null) {
            lw.n("Local and anonymous classes can not be ViewModels");
            return;
        }
        q40 q40Var = (q40) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
        this.j0 = q40Var;
        it3 it3Var = q40Var.n;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var.n = it3Var;
        }
        byte b = 0;
        it3Var.d(this, new b40(this, b));
        q40 q40Var2 = this.j0;
        it3 it3Var2 = q40Var2.o;
        if (it3Var2 == null) {
            it3Var2 = new it3();
            q40Var2.o = it3Var2;
        }
        it3Var2.d(this, new c40(this, b));
        q40 q40Var3 = this.j0;
        it3 it3Var3 = q40Var3.p;
        if (it3Var3 == null) {
            it3Var3 = new it3();
            q40Var3.p = it3Var3;
        }
        byte b2 = 1;
        it3Var3.d(this, new b40(this, b2));
        q40 q40Var4 = this.j0;
        it3 it3Var4 = q40Var4.q;
        if (it3Var4 == null) {
            it3Var4 = new it3();
            q40Var4.q = it3Var4;
        }
        it3Var4.d(this, new c40(this, b2));
        q40 q40Var5 = this.j0;
        it3 it3Var5 = q40Var5.r;
        if (it3Var5 == null) {
            it3Var5 = new it3();
            q40Var5.r = it3Var5;
        }
        byte b3 = 2;
        it3Var5.d(this, new b40(this, b3));
        q40 q40Var6 = this.j0;
        it3 it3Var6 = q40Var6.s;
        if (it3Var6 == null) {
            it3Var6 = new it3();
            q40Var6.s = it3Var6;
        }
        it3Var6.d(this, new c40(this, b3));
    }

    @Override // com.aibrowser.runtime.l62
    public final void P() {
        int i;
        this.O = true;
        if (Build.VERSION.SDK_INT == 29) {
            q40 q40Var = this.j0;
            m40 m40Var = q40Var.d;
            if (m40Var != null) {
                o oVar = q40Var.e;
                i = m40Var.a;
                if (i == 0) {
                    i = oVar != null ? 15 : 255;
                }
            } else {
                i = 0;
            }
            if (z88.a(i)) {
                q40 q40Var2 = this.j0;
                q40Var2.m = true;
                this.i0.postDelayed(new g40(q40Var2, (byte) 2), 250L);
            }
        }
    }

    public final void d0(int i) {
        if (i == 3 || !this.j0.m) {
            f0();
            q40 q40Var = this.j0;
            sj3 sj3Var = q40Var.g;
            if (sj3Var == null) {
                sj3Var = new sj3((byte) 9, false);
                q40Var.g = sj3Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) sj3Var.l;
            if (cancellationSignal != null) {
                try {
                    ll0.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                sj3Var.l = null;
            }
        }
    }

    public final void e0() {
        q40 q40Var = this.j0;
        q40Var.i = false;
        q40Var.i = false;
        if (z()) {
            a72 a72VarR = r();
            kz1 kz1Var = (kz1) a72VarR.D("com.aibrowser.runtime.kz1");
            if (kz1Var != null) {
                if (kz1Var.z()) {
                    kz1Var.d0(false);
                } else {
                    e10 e10Var = new e10(a72VarR);
                    e10Var.o(kz1Var);
                    e10Var.g(true, true);
                }
            }
        }
        if (!this.j0.k && z()) {
            e10 e10Var2 = new e10(r());
            e10Var2.o(this);
            e10Var2.g(true, true);
        }
        Context contextL = l();
        if (contextL != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : contextL.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        q40 q40Var2 = this.j0;
                        q40Var2.l = true;
                        this.i0.postDelayed(new g40(q40Var2, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void f0() {
        if (i() == null || this.j0.e == null) {
            return;
        }
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
    }

    public final void g0(int i, CharSequence charSequence) {
        q40 q40Var = this.j0;
        if (q40Var.k) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (q40Var.j) {
            q40Var.j = false;
            Executor rgVar = q40Var.b;
            if (rgVar == null) {
                rgVar = new rg((byte) 2);
            }
            rgVar.execute(new vq(this, i, charSequence));
        } else {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        }
        e0();
    }

    public final void h0(l40 l40Var) {
        q40 q40Var = this.j0;
        if (q40Var.j) {
            q40Var.j = false;
            Executor rgVar = q40Var.b;
            if (rgVar == null) {
                rgVar = new rg((byte) 2);
            }
            rgVar.execute(new j4(this, l40Var, (byte) 1));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        e0();
    }

    public final void i0() {
        int i;
        if (this.j0.i) {
            return;
        }
        if (l() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        q40 q40Var = this.j0;
        q40Var.i = true;
        q40Var.j = true;
        f0();
        BiometricPrompt.Builder builderD = d40.d(a0().getApplicationContext());
        q40 q40Var2 = this.j0;
        m40 m40Var = q40Var2.d;
        CharSequence charSequence = null;
        CharSequence charSequence2 = m40Var != null ? (CharSequence) m40Var.b : null;
        CharSequence charSequence3 = m40Var != null ? (CharSequence) m40Var.c : null;
        q40Var2.getClass();
        if (charSequence2 != null) {
            d40.g(builderD, charSequence2);
        }
        if (charSequence3 != null) {
            d40.f(builderD, charSequence3);
        }
        m40 m40Var2 = this.j0.d;
        if (m40Var2 != null && (charSequence = (CharSequence) m40Var2.d) == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(charSequence)) {
            Executor rgVar = this.j0.b;
            if (rgVar == null) {
                rgVar = new rg((byte) 2);
            }
            q40 q40Var3 = this.j0;
            p40 p40Var = q40Var3.h;
            if (p40Var == null) {
                p40Var = new p40(q40Var3);
                q40Var3.h = p40Var;
            }
            d40.e(builderD, charSequence, rgVar, p40Var);
        }
        m40 m40Var3 = this.j0.d;
        e40.a(builderD, true);
        q40 q40Var4 = this.j0;
        m40 m40Var4 = q40Var4.d;
        boolean z = false;
        if (m40Var4 != null) {
            o oVar = q40Var4.e;
            i = m40Var4.a;
            if (i == 0) {
                i = oVar != null ? 15 : 255;
            }
        } else {
            i = 0;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            f40.a(builderD, i);
        } else {
            e40.b(builderD, z88.a(i));
        }
        BiometricPrompt biometricPromptC = d40.c(builderD);
        Context contextL = l();
        BiometricPrompt.CryptoObject cryptoObjectB = ee8.b(this.j0.e);
        q40 q40Var5 = this.j0;
        sj3 sj3Var = q40Var5.g;
        if (sj3Var == null) {
            sj3Var = new sj3((byte) 9, z);
            q40Var5.g = sj3Var;
        }
        CancellationSignal cancellationSignalB = (CancellationSignal) sj3Var.l;
        if (cancellationSignalB == null) {
            cancellationSignalB = ll0.b();
            sj3Var.l = cancellationSignalB;
        }
        rg rgVar2 = new rg((byte) 1);
        q40 q40Var6 = this.j0;
        eh0 eh0Var = q40Var6.f;
        if (eh0Var == null) {
            eh0Var = new eh0(new o40(q40Var6));
            q40Var6.f = eh0Var;
        }
        BiometricPrompt.AuthenticationCallback authenticationCallbackA = (BiometricPrompt.AuthenticationCallback) eh0Var.l;
        if (authenticationCallbackA == null) {
            authenticationCallbackA = fz.a((o40) eh0Var.m);
            eh0Var.l = authenticationCallbackA;
        }
        try {
            if (cryptoObjectB == null) {
                d40.b(biometricPromptC, cancellationSignalB, rgVar2, authenticationCallbackA);
            } else {
                d40.a(biometricPromptC, cryptoObjectB, cancellationSignalB, rgVar2, authenticationCallbackA);
            }
        } catch (NullPointerException e) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
            g0(1, contextL != null ? contextL.getString(R.string.default_error_msg) : "");
        }
    }
}
