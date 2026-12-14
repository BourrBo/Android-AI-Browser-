package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.google.ai.edge.litertlm.Engine;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sk extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sk(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new sk((byte) 0, g11Var, (gu6) obj2);
            case 1:
                return new sk((byte) 1, g11Var, (up5) obj2);
            case 2:
                return new sk((byte) 2, g11Var, (ff6) obj2);
            case 3:
                return new sk((byte) 3, g11Var, (mi1) obj2);
            case 4:
                return new sk((byte) 4, g11Var, (gq2) obj2);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new sk((byte) 5, g11Var, (ku3) obj2);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new sk((byte) 6, g11Var, (ss3) obj2);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new sk((byte) 7, g11Var, (Engine) obj2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new sk((byte) 8, g11Var, (fo4) obj2);
            case lo8.a /* 9 */:
                return new sk((byte) 9, g11Var, (z72) obj2);
            default:
                return new sk((byte) 10, g11Var, (zs6) obj2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 2:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 3:
                return ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                ((sk) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((sk) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            default:
                ((sk) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        String str;
        switch (this.k) {
            case 0:
                et2.M(obj);
                gu6 gu6Var = (gu6) this.l;
                Set set = vk.a;
                try {
                    String str2 = gu6Var.b;
                    String str3 = gu6Var.c;
                    URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
                    uRLConnectionOpenConnection.getClass();
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(15000);
                        httpURLConnection.setRequestProperty("Accept", "application/manifest+json, application/json");
                        if (!j06.o0(str3)) {
                            httpURLConnection.setRequestProperty("User-Agent", str3);
                        }
                        String str4 = gu6Var.d;
                        if (str4 != null) {
                            if (j06.o0(str4)) {
                                str4 = null;
                            }
                            if (str4 != null) {
                                httpURLConnection.setRequestProperty("Cookie", str4);
                            }
                        }
                        if (httpURLConnection.getResponseCode() == 200 && httpURLConnection.getContentLengthLong() <= 131072) {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                inputStream.getClass();
                                int i = 131073;
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(131073, 8192));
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
                                if (byteArray.length <= 131072) {
                                    a65Var = vk.b(gu6Var, q06.S(byteArray));
                                    httpURLConnection.disconnect();
                                    return (bd0) (a65Var instanceof a65 ? null : a65Var);
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    t60.r(inputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        httpURLConnection.disconnect();
                        return null;
                    } catch (Throwable th3) {
                        httpURLConnection.disconnect();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a65Var = new a65(th4);
                }
                break;
            case 1:
                et2.M(obj);
                ((up5) this.l).h.H();
                return nm6.a;
            case 2:
                et2.M(obj);
                ((ff6) this.l).a();
                return nm6.a;
            case 3:
                et2.M(obj);
                mi1 mi1Var = (mi1) this.l;
                synchronized (mi1Var.r) {
                    if (!mi1Var.w || mi1Var.x) {
                        return nm6.a;
                    }
                    try {
                        mi1Var.G();
                        break;
                    } catch (IOException unused) {
                        mi1Var.y = true;
                    }
                    try {
                        if (mi1Var.t >= 2000) {
                            mi1Var.J();
                        }
                        break;
                    } catch (IOException unused2) {
                        mi1Var.z = true;
                        mi1Var.u = new nz4(new d50());
                    }
                    return nm6.a;
                }
            case 4:
                et2.M(obj);
                ((gq2) this.l).e.incrementAndGet();
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                et2.M(obj);
                rh3 rh3VarA = rh3.a(((lv) ((ku3) this.l).getValue()).a.h.k);
                kp kpVar = mp.k;
                Objects.requireNonNull(rh3VarA);
                if (Build.VERSION.SDK_INT < 33) {
                    if (!rh3VarA.equals(mp.m)) {
                        synchronized (mp.r) {
                            mp.m = rh3VarA;
                            mp.a();
                        }
                    }
                    break;
                } else {
                    Object objB = mp.b();
                    if (objB != null) {
                        g3.f(objB, LocaleList.forLanguageTags(rh3VarA.a.a.toLanguageTags()));
                    }
                }
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                et2.M(obj);
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                et2.M(obj);
                ((Engine) this.l).initialize();
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                et2.M(obj);
                fo4 fo4Var = (fo4) this.l;
                Context context = fo4Var.b;
                ok5 ok5Var = fo4Var.c;
                TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
                int iOrdinal = ok5Var.ordinal();
                if (iOrdinal == 0) {
                    str = "edittext";
                } else {
                    if (iOrdinal != 1) {
                        bv1.p();
                        return null;
                    }
                    str = "textview";
                }
                TextClassifier textClassifierCreateTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
                fo4Var.f = textClassifierCreateTextClassificationSession;
                return textClassifierCreateTextClassificationSession;
            case lo8.a /* 9 */:
                et2.M(obj);
                ((z72) this.l).a();
                return nm6.a;
            default:
                et2.M(obj);
                zs6 zs6Var = (zs6) this.l;
                ys6 ys6Var = zs6Var.m;
                if (ys6Var != null) {
                    rd3 rd3Var = ys6Var.n;
                    ys6Var.o.a(null);
                    bb2 bb2Var = ys6Var.m;
                    if (bb2Var != null && rd3Var != null) {
                        rd3Var.f(bb2Var);
                    }
                    if (rd3Var != null) {
                        rd3Var.f(ys6Var);
                    }
                }
                zs6Var.m = null;
                return nm6.a;
        }
    }
}
