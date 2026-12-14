package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oz6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ oz6(byte b) {
        this.a = b;
    }

    public static final s35 b(long j, long j2, long j3, long j4, long j5, o00 o00Var, float[] fArr) {
        qz3 qz3VarO = t60.O(o00Var, 2);
        i63 i63VarQ = t60.Q(o00Var);
        boolean zJ = i63VarQ.J();
        jz3 jz3Var = i63VarQ.P;
        if (!zJ) {
            return null;
        }
        if (jz3Var.d == qz3VarO) {
            return new s35(j, j2, j3, j4, j5, o00Var, fArr);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
        long j6 = qz3VarO.m;
        qz3 qz3Var = jz3Var.d;
        qz3Var.getClass();
        long jQ0 = pj6.q0(qz3Var.f(qz3VarO, jFloatToRawIntBits));
        return new s35(jQ0, (4294967295L & ((long) (((int) (jQ0 & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jQ0 >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, o00Var, fArr);
    }

    public fo a(Context context, Looper looper, lc lcVar, Object obj, lc2 lc2Var, mc2 mc2Var) {
        byte b = this.a;
        switch (b) {
            case 0:
                Object obj2 = lcVar.o;
                Integer num = (Integer) lcVar.p;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new jr5(context, looper, lcVar, bundle, lc2Var, mc2Var);
            case 1:
                throw l8.g(obj);
            default:
                uz6 uz6Var = (uz6) lc2Var;
                uz6 uz6Var2 = (uz6) mc2Var;
                switch (b) {
                    case 2:
                        return new w07(context, looper, lcVar, (u56) obj, uz6Var, uz6Var2);
                    case 3:
                        return new b17(context, looper, 308, lcVar, uz6Var, uz6Var2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
        }
    }
}
