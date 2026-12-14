package com.aibrowser.runtime;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Debug;
import com.aibrowser.app.AiBrowserApplication;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hn7 {
    public static final wq3 a = new wq3("KotlinTypeRefiner", (byte) 0);

    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aibrowser.runtime.a65] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.Collection, java.util.LinkedHashSet] */
    public static void a(AiBrowserApplication aiBrowserApplication) {
        ?? a65Var;
        Object a65Var2;
        int iIntValue;
        Integer numD0;
        List listAsList;
        List listAsList2;
        Object obj = null;
        try {
            SigningInfo signingInfo = (Build.VERSION.SDK_INT >= 33 ? aiBrowserApplication.getPackageManager().getPackageInfo(aiBrowserApplication.getPackageName(), PackageManager.PackageInfoFlags.of(134217728L)) : aiBrowserApplication.getPackageManager().getPackageInfo(aiBrowserApplication.getPackageName(), 134217728)).signingInfo;
            if (signingInfo == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            df3 df3VarF = qp2.F();
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            if (apkContentsSigners != null) {
                listAsList = Arrays.asList(apkContentsSigners);
                listAsList.getClass();
            } else {
                listAsList = null;
            }
            List list = lq1.k;
            if (listAsList == null) {
                listAsList = list;
            }
            df3VarF.addAll(listAsList);
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            if (signingCertificateHistory != null) {
                listAsList2 = Arrays.asList(signingCertificateHistory);
                listAsList2.getClass();
            } else {
                listAsList2 = null;
            }
            if (listAsList2 != null) {
                list = listAsList2;
            }
            df3VarF.addAll(list);
            df3 df3VarT = qp2.t(df3VarF);
            a65Var = new LinkedHashSet();
            ListIterator listIterator = df3VarT.listIterator(0);
            while (true) {
                ef2 ef2Var = (ef2) listIterator;
                if (!ef2Var.hasNext()) {
                    break;
                }
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(((Signature) ef2Var.next()).toByteArray());
                bArrDigest.getClass();
                a65Var.add(ix.R0(bArrDigest, "", new ov3((byte) 24), 30));
            }
            boolean z = a65Var instanceof a65;
            ?? r3 = a65Var;
            if (z) {
                r3 = sq1.k;
            }
            Set set = (Set) r3;
            boolean z2 = (aiBrowserApplication.getApplicationInfo().flags & 2) != 0;
            boolean z3 = Debug.isDebuggerConnected() || Debug.waitingForDebugger();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/self/status")), ho0.a), 8192);
                try {
                    for (Object obj2 : new sz0(new lx(bufferedReader, (byte) 1))) {
                        if (q06.c0((String) obj2, "TracerPid:", false)) {
                            obj = obj2;
                            break;
                        }
                    }
                    String strSubstring = (String) obj;
                    if (strSubstring == null) {
                        iIntValue = 0;
                    } else {
                        int iL0 = j06.l0(strSubstring, ':', 0, 6);
                        if (iL0 != -1) {
                            strSubstring = strSubstring.substring(iL0 + 1, strSubstring.length());
                        }
                        String string = j06.K0(strSubstring).toString();
                        if (string == null || (numD0 = q06.d0(string)) == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = numD0.intValue();
                        }
                    }
                    bufferedReader.close();
                    a65Var2 = Integer.valueOf(iIntValue);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        t60.r(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                a65Var2 = new a65(th3);
            }
            if (a65Var2 instanceof a65) {
                a65Var2 = 0;
            }
            int iIntValue2 = ((Number) a65Var2).intValue();
            String upperCase = "A99F7059F448587C46E49EEC6DB4F19C1E57AE4E7CFF53E3719FB92847D2321E".toUpperCase(Locale.ROOT);
            upperCase.getClass();
            Pattern patternCompile = Pattern.compile("[0-9A-F]{64}");
            patternCompile.getClass();
            if (patternCompile.matcher(upperCase).matches() && set.contains(upperCase) && !z2 && !z3 && iIntValue2 == 0) {
                return;
            }
            lw.r("Application integrity verification failed.");
        } catch (Throwable th4) {
            a65Var = new a65(th4);
        }
    }
}
