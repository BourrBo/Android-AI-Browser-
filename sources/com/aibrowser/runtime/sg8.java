package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sg8 {
    public static final long a(long j, long j2) {
        int iE;
        int iG = zb6.g(j);
        int iF = zb6.f(j);
        if ((zb6.g(j2) < zb6.f(j)) && (zb6.g(j) < zb6.f(j2))) {
            if (zb6.a(j2, j)) {
                iG = zb6.g(j2);
                iF = iG;
            } else {
                if (zb6.a(j, j2)) {
                    iE = zb6.e(j2);
                } else {
                    int iG2 = zb6.g(j2);
                    if (iG >= zb6.f(j2) || iG2 > iG) {
                        iF = zb6.g(j2);
                    } else {
                        iG = zb6.g(j2);
                        iE = zb6.e(j2);
                    }
                }
                iF -= iE;
            }
        } else if (iF > zb6.g(j2)) {
            iG -= zb6.e(j2);
            iE = zb6.e(j2);
            iF -= iE;
        }
        return fo2.d(iG, iF);
    }
}
