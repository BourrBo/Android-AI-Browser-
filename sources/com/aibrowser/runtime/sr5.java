package com.aibrowser.runtime;

import android.content.Context;
import com.google.ai.edge.litertlm.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sr5 {
    public final Context a;
    public final lf6 b;
    public final String c;
    public final String d;
    public final xy5 e;
    public final mz4 f;

    public sr5(Context context, lf6 lf6Var) {
        Object a65Var;
        lf6Var.getClass();
        this.a = context;
        this.b = lf6Var;
        String string = context.getString(R.string.privacy_filter_update_url);
        string.getClass();
        String string2 = j06.K0(string).toString();
        this.c = string2;
        String string3 = context.getString(R.string.privacy_filter_public_key);
        string3.getClass();
        this.d = j06.K0(string3).toString();
        string2.getClass();
        boolean z = false;
        try {
            URI uri = new URI(string2);
            a65Var = Boolean.valueOf(q06.V(uri.getScheme(), "https", true) && uri.getHost() != null && uri.getUserInfo() == null && uri.getFragment() == null);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (((Boolean) (a65Var instanceof a65 ? Boolean.FALSE : a65Var)).booleanValue() && !j06.o0(this.d)) {
            z = true;
        }
        int iA = ((mf6) this.b.a.get()).a();
        File file = new File(new File(this.a.getNoBackupFilesDir(), "privacy-filters"), "current.txt");
        file = file.isFile() ? file : null;
        xy5 xy5VarM = rl3.m(new rt4(z, iA, file != null ? Long.valueOf(file.lastModified()) : null, 18));
        this.e = xy5VarM;
        this.f = qp2.q(xy5VarM);
    }

    public final gh4 a() throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(this.c).openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setReadTimeout(20000);
            httpsURLConnection.setRequestProperty("Accept", "text/plain");
            if (httpsURLConnection.getResponseCode() != 200) {
                throw new IllegalArgumentException(("Filter server returned HTTP " + httpsURLConnection.getResponseCode() + ".").toString());
            }
            if (httpsURLConnection.getContentLengthLong() > 4194304) {
                throw new IllegalArgumentException("Filter package is too large.");
            }
            String headerField = httpsURLConnection.getHeaderField("X-AI-Browser-Signature");
            String string = headerField != null ? j06.K0(headerField).toString() : null;
            if (string == null) {
                string = "";
            }
            if (j06.o0(string)) {
                throw new IllegalArgumentException("Filter signature is missing.");
            }
            InputStream inputStream = httpsURLConnection.getInputStream();
            try {
                inputStream.getClass();
                int i = 4194305;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(4194305, 8192));
                byte[] bArr = new byte[8192];
                while (i > 0) {
                    int i2 = inputStream.read(bArr, 0, Math.min(8192, i));
                    if (i2 >= 0) {
                        if (i2 == 0) {
                            int i3 = inputStream.read();
                            if (i3 >= 0) {
                                byteArrayOutputStream.write(i3);
                                i--;
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i2);
                            i -= i2;
                        }
                    }
                    i = 0;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                inputStream.close();
                if (byteArray.length > 4194304) {
                    throw new IllegalArgumentException("Filter package is too large.");
                }
                gh4 gh4Var = new gh4(byteArray, string);
                httpsURLConnection.disconnect();
                return gh4Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    t60.r(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            httpsURLConnection.disconnect();
            throw th3;
        }
    }
}
