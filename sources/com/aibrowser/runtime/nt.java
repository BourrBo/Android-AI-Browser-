package com.aibrowser.runtime;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nt {
    public final SecureRandom a = new SecureRandom();

    public final ts a(char[] cArr) {
        cArr.getClass();
        byte[] bArr = new byte[32];
        try {
            if (!d88.b(cArr)) {
                throw new IllegalArgumentException("Password does not meet policy");
            }
            this.a.nextBytes(bArr);
            byte[] bArrF0 = zs8.f0(cArr, bArr, 600000);
            try {
                String strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                strEncodeToString.getClass();
                String strEncodeToString2 = Base64.getEncoder().encodeToString(bArrF0);
                strEncodeToString2.getClass();
                ts tsVar = new ts(System.currentTimeMillis(), strEncodeToString, strEncodeToString2);
                Arrays.fill(bArrF0, 0, bArrF0.length, (byte) 0);
                Arrays.fill(bArr, 0, 32, (byte) 0);
                return tsVar;
            } catch (Throwable th) {
                Arrays.fill(bArrF0, 0, bArrF0.length, (byte) 0);
                throw th;
            }
        } catch (Throwable th2) {
            Arrays.fill(bArr, 0, 32, (byte) 0);
            throw th2;
        }
    }
}
