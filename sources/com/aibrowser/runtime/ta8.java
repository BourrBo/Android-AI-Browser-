package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ta8 {
    public static String a(zh2 zh2Var) {
        zh2Var.getClass();
        xf0 xf0Var = xf0.n;
        return pc2.h(zh2Var.i).c("MD5").e();
    }

    public static final void b(String str, Throwable th) {
        Log.e("ComposeInternal", str, th);
    }

    public static int c(oz4 oz4Var) throws IOException {
        try {
            id0 id0Var = oz4Var.l;
            oz4Var.J(1L);
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!oz4Var.I(j2)) {
                    break;
                }
                byte bX = id0Var.x(j);
                if ((bX >= 48 && bX <= 57) || (j == 0 && bX == 45)) {
                    j = j2;
                }
                if (j != 0) {
                    break;
                }
                rl3.u(16);
                String string = Integer.toString(bX, 16);
                string.getClass();
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            long jS = id0Var.S();
            String strH = oz4Var.H(Long.MAX_VALUE);
            if (jS >= 0 && jS <= 2147483647L && strH.length() <= 0) {
                return (int) jS;
            }
            throw new IOException("expected an int but was \"" + jS + strH + '\"');
        } catch (NumberFormatException e) {
            lw.u(e.getMessage());
            return 0;
        }
    }

    public static Set d(he2 he2Var) {
        int size = he2Var.size();
        TreeSet treeSet = null;
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(ki6.c(he2Var, i))) {
                String strE = ki6.e(he2Var, i);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = j06.A0(strE, new char[]{','}, 6).iterator();
                while (it.hasNext()) {
                    treeSet.add(j06.K0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? sq1.k : treeSet;
    }
}
