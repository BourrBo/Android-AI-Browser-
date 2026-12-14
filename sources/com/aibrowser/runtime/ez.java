package com.aibrowser.runtime;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ez extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ hz a;

    public ez(hz hzVar) {
        this.a = hzVar;
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        WeakReference weakReference = ((o40) this.a).a;
        if (weakReference.get() == null || ((q40) weakReference.get()).k || !((q40) weakReference.get()).j) {
            return;
        }
        q40 q40Var = (q40) weakReference.get();
        a40 a40Var = new a40(i, charSequence);
        it3 it3Var = q40Var.o;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var.o = it3Var;
        }
        q40.g(it3Var, a40Var);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationFailed() {
        WeakReference weakReference = ((o40) this.a).a;
        if (weakReference.get() == null || !((q40) weakReference.get()).j) {
            return;
        }
        q40 q40Var = (q40) weakReference.get();
        it3 it3Var = q40Var.q;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var.q = it3Var;
        }
        q40.g(it3Var, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        int iA;
        int i;
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential identityCredentialB;
        o oVar = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher cipherD = w31.d(cryptoObject);
            if (cipherD != null) {
                oVar = new o(cipherD);
            } else {
                Signature signatureF = w31.f(cryptoObject);
                if (signatureF != null) {
                    oVar = new o(signatureF);
                } else {
                    Mac macE = w31.e(cryptoObject);
                    if (macE != null) {
                        oVar = new o(macE);
                    } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = x31.b(cryptoObject)) != null) {
                        oVar = new o(identityCredentialB);
                    }
                }
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            if (authenticationResult != null) {
                iA = gz.a(authenticationResult);
            } else {
                iA = -1;
            }
        } else if (i2 == 29) {
            iA = -1;
        } else {
            iA = 2;
        }
        l40 l40Var = new l40(oVar, iA);
        WeakReference weakReference = ((o40) this.a).a;
        if (weakReference.get() == null || !((q40) weakReference.get()).j) {
            return;
        }
        if (iA == -1) {
            q40 q40Var = (q40) weakReference.get();
            m40 m40Var = q40Var.d;
            if (m40Var != null) {
                o oVar2 = q40Var.e;
                i = m40Var.a;
                if (i == 0) {
                    i = oVar2 != null ? 15 : 255;
                }
            } else {
                i = 0;
            }
            l40Var = new l40(oVar, ((i & 32767) == 0 || z88.a(i)) ? -1 : 2);
        }
        q40 q40Var2 = (q40) weakReference.get();
        it3 it3Var = q40Var2.n;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var2.n = it3Var;
        }
        q40.g(it3Var, l40Var);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
