package com.aibrowser.runtime;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m40 implements mj2 {
    public Object b = null;
    public Object c = null;
    public Object d = null;
    public int a = 0;

    @Override // com.aibrowser.runtime.mj2
    public int a() {
        k76 k76Var = (k76) this.c;
        return k76Var != null ? k76Var.l.length() : ((bg6) this.b).d().m.length();
    }

    @Override // com.aibrowser.runtime.mj2
    public long b(long j) {
        bg6 bg6Var = (bg6) this.b;
        return bg6Var.c != null ? bg6Var.e(j) : j;
    }

    @Override // com.aibrowser.runtime.mj2
    public long c(long j) {
        bg6 bg6Var = (bg6) this.b;
        return bg6Var.c != null ? bg6Var.f(j) : j;
    }

    public m40 d() {
        String strValueOf;
        if (TextUtils.isEmpty((String) this.b)) {
            lw.n("Title must be set and non-empty.");
            return null;
        }
        if (!z88.b(this.a)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            int i = this.a;
            if (i == 15) {
                strValueOf = "BIOMETRIC_STRONG";
            } else if (i == 255) {
                strValueOf = "BIOMETRIC_WEAK";
            } else if (i == 32768) {
                strValueOf = "DEVICE_CREDENTIAL";
            } else if (i != 32783) {
                strValueOf = i != 33023 ? String.valueOf(i) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
            } else {
                strValueOf = "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
            }
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        int i2 = this.a;
        boolean zA = i2 != 0 ? z88.a(i2) : false;
        if (TextUtils.isEmpty((String) this.d) && !zA) {
            lw.n("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty((String) this.d) && zA) {
            lw.n("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = (String) this.b;
        String str2 = (String) this.c;
        String str3 = (String) this.d;
        int i3 = this.a;
        m40 m40Var = new m40();
        m40Var.b = str;
        m40Var.c = str2;
        m40Var.d = str3;
        m40Var.a = i3;
        return m40Var;
    }

    public boolean e() {
        bg6 bg6Var = (bg6) this.b;
        nu3 nu3Var = (nu3) this.d;
        int i = this.a - 1;
        this.a = i;
        if (i == 0 && nu3Var.m != 0) {
            yt0 yt0Var = bg6Var.a;
            o oVar = bg6Var.b;
            ((k76) yt0Var.c).a().y();
            k76 k76Var = (k76) yt0Var.c;
            if (bg6Var.c == null) {
                this.c = k76Var;
            }
            Object[] objArr = nu3Var.k;
            int i2 = nu3Var.m;
            for (int i3 = 0; i3 < i2; i3++) {
                ((k82) objArr[i3]).A(k76Var);
            }
            bg6Var.l(k76Var);
            yt0Var.b(oVar, false, i86.k);
            yt0Var.i(true);
            yt0Var.h(((k76) yt0Var.c).n);
            nu3Var.g();
        }
        return this.a > 0;
    }
}
