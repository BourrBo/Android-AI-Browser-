package com.aibrowser.runtime;

import android.content.Context;
import com.google.ai.edge.litertlm.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.IDN;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lf6 {
    public final AtomicReference a;

    public lf6(Context context) throws IOException {
        String string = context.getString(R.string.privacy_filter_public_key);
        string.getClass();
        String string2 = j06.K0(string).toString();
        mf6 mf6VarB = null;
        if (!j06.o0(string2)) {
            File file = new File(context.getNoBackupFilesDir(), "privacy-filters");
            File file2 = new File(file, "current.txt");
            file2 = file2.isFile() ? file2 : null;
            if (file2 != null) {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    long length = file2.length();
                    if (length > 2147483647L) {
                        throw new OutOfMemoryError("File " + file2 + " is too big (" + length + " bytes) to fit in memory.");
                    }
                    int i = (int) length;
                    byte[] bArrCopyOf = new byte[i];
                    int i2 = i;
                    int i3 = 0;
                    while (i2 > 0) {
                        int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                        if (i4 < 0) {
                            break;
                        }
                        i2 -= i4;
                        i3 += i4;
                    }
                    if (i2 > 0) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                    } else {
                        int i5 = fileInputStream.read();
                        if (i5 != -1) {
                            iw1 iw1Var = new iw1(8193);
                            iw1Var.write(i5);
                            sa8.a(fileInputStream, iw1Var, 8192);
                            int size = iw1Var.size() + i;
                            if (size < 0) {
                                throw new OutOfMemoryError("File " + file2 + " is too big to fit in memory.");
                            }
                            byte[] bArrA = iw1Var.a();
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                            ix.u0(i, 0, iw1Var.size(), bArrA, bArrCopyOf);
                        }
                    }
                    fileInputStream.close();
                    File file3 = new File(file, "current.sig");
                    file3 = file3.isFile() ? file3 : null;
                    if (file3 != null) {
                        Charset charset = ho0.a;
                        charset.getClass();
                        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file3), charset);
                        try {
                            StringWriter stringWriter = new StringWriter();
                            char[] cArr = new char[8192];
                            for (int i6 = inputStreamReader.read(cArr); i6 >= 0; i6 = inputStreamReader.read(cArr)) {
                                stringWriter.write(cArr, 0, i6);
                            }
                            String string3 = stringWriter.toString();
                            string3.getClass();
                            inputStreamReader.close();
                            String string4 = j06.K0(string3).toString();
                            if (string4 != null && bArrCopyOf.length <= 4194304 && bm7.a(bArrCopyOf, string4, string2)) {
                                mf6 mf6VarB2 = o88.b(new lx(q06.S(bArrCopyOf), (byte) 4));
                                if (mf6VarB2.a() > 0) {
                                    mf6VarB = mf6VarB2;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                t60.r(inputStreamReader, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        t60.r(fileInputStream, th3);
                        throw th4;
                    }
                }
            }
        }
        if (mf6VarB == null) {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.privacy_filter_list);
            inputStreamOpenRawResource.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, ho0.a), 8192);
            try {
                mf6VarB = o88.b(new sz0(new lx(bufferedReader, (byte) 1)));
                bufferedReader.close();
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    t60.r(bufferedReader, th5);
                    throw th6;
                }
            }
        }
        this.a = new AtomicReference(mf6VarB);
    }

    public static String a(String str) {
        Object a65Var;
        try {
            String host = new URI(str).getHost();
            if (host != null) {
                String ascii = IDN.toASCII(host, 2);
                ascii.getClass();
                a65Var = ascii.toLowerCase(Locale.ROOT);
                a65Var.getClass();
            } else {
                a65Var = null;
            }
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        return (String) (a65Var instanceof a65 ? null : a65Var);
    }
}
