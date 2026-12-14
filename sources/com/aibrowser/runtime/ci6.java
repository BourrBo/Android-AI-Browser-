package com.aibrowser.runtime;

import android.graphics.Path;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ci6 implements e42, Closeable {
    public final y36 n;
    public HashMap o;
    public int k = -1;
    public int l = -1;
    public final HashMap m = new HashMap();
    public final ArrayList p = new ArrayList();

    public ci6(y36 y36Var) {
        this.n = y36Var;
    }

    public final synchronized b46 D(String str) {
        b46 b46Var;
        b46Var = (b46) this.m.get(str);
        if (b46Var != null && !b46Var.d) {
            S(b46Var);
        }
        return b46Var;
    }

    public final synchronized byte[] G(b46 b46Var) {
        byte[] bArrJ;
        long jA = this.n.a();
        this.n.seek(b46Var.b);
        bArrJ = this.n.j((int) b46Var.c);
        this.n.seek(jA);
        return bArrJ;
    }

    public final ur0 H(boolean z) throws IOException {
        vr0 vr0Var = (vr0) D("cmap");
        if (vr0Var == null) {
            if (!z) {
                return null;
            }
            throw new IOException("The TrueType font " + getName() + " does not contain a 'cmap' table");
        }
        ur0 ur0VarB = vr0Var.b(0, 4);
        if (ur0VarB == null) {
            ur0VarB = vr0Var.b(3, 10);
        }
        if (ur0VarB == null) {
            ur0VarB = vr0Var.b(0, 3);
        }
        if (ur0VarB == null) {
            ur0VarB = vr0Var.b(3, 1);
        }
        if (ur0VarB == null) {
            ur0VarB = vr0Var.b(3, 0);
        }
        if (ur0VarB == null) {
            if (z) {
                lw.u("The TrueType font does not contain a Unicode cmap");
                return null;
            }
            ur0[] ur0VarArr = vr0Var.f;
            if (ur0VarArr.length > 0) {
                return ur0VarArr[0];
            }
        }
        return ur0VarB;
    }

    public final sr0 J(boolean z) throws IOException {
        ec2 ec2Var;
        ur0 ur0VarH = H(z);
        ArrayList arrayList = this.p;
        return (arrayList.isEmpty() || (ec2Var = (ec2) D("GSUB")) == null) ? ur0VarH : new os5(ur0VarH, ec2Var, Collections.unmodifiableList(arrayList));
    }

    public final int L() {
        int i = this.l;
        if (i != -1) {
            return i;
        }
        ee2 ee2VarB = b();
        if (ee2VarB == null) {
            this.l = 0;
            return 0;
        }
        int i2 = ee2VarB.f;
        this.l = i2;
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    public final int P(String str) {
        int iCodePointAt;
        Integer num;
        synchronized (this) {
            try {
                if (this.o == null && ((or4) D("post")) != null) {
                    String[] strArr = ((or4) D("post")).i;
                    if (strArr != null) {
                        this.o = new HashMap(strArr.length);
                        for (int i = 0; i < strArr.length; i++) {
                            this.o.put(strArr[i], Integer.valueOf(i));
                        }
                    } else {
                        this.o = new HashMap();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap map = this.o;
        if (map != null && (num = (Integer) map.get(str)) != null && num.intValue() > 0 && num.intValue() < ((ul3) D("maxp")).f) {
            return num.intValue();
        }
        if (str.startsWith("uni") && str.length() == 7) {
            int length = str.length();
            StringBuilder sb = new StringBuilder();
            int i2 = 3;
            while (true) {
                int i3 = i2 + 4;
                if (i3 > length) {
                    break;
                }
                try {
                    int i4 = Integer.parseInt(str.substring(i2, i3), 16);
                    if (i4 <= 55295 || i4 >= 57344) {
                        sb.append((char) i4);
                    }
                    i2 = i3;
                } catch (NumberFormatException unused) {
                }
                iCodePointAt = -1;
            }
            String string = sb.toString();
            if (string.length() == 0) {
                iCodePointAt = -1;
            } else {
                iCodePointAt = string.codePointAt(0);
            }
        } else {
            iCodePointAt = -1;
        }
        if (iCodePointAt > -1) {
            return J(false).b(iCodePointAt);
        }
        return 0;
    }

    public final void S(b46 b46Var) {
        synchronized (this.n) {
            long jA = this.n.a();
            this.n.seek(b46Var.b);
            b46Var.a(this, this.n);
            this.n.seek(jA);
        }
    }

    public fc2 a() {
        return (fc2) D("glyf");
    }

    public final ee2 b() {
        return (ee2) D("head");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.n.close();
    }

    @Override // com.aibrowser.runtime.e42
    public final List d() {
        float fL = (1000.0f / L()) * 0.001f;
        return Arrays.asList(Float.valueOf(fL), 0, 0, Float.valueOf(fL), 0, 0);
    }

    public final void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.aibrowser.runtime.e42
    public final String getName() {
        kv3 kv3Var = (kv3) D("name");
        if (kv3Var != null) {
            return kv3Var.h;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.e42
    public final y60 j() {
        ee2 ee2VarB = b();
        short s = ee2VarB.g;
        short s2 = ee2VarB.i;
        short s3 = ee2VarB.h;
        short s4 = ee2VarB.j;
        float fL = 1000.0f / L();
        return new y60(s * fL, s3 * fL, s2 * fL, s4 * fL);
    }

    @Override // com.aibrowser.runtime.e42
    public final boolean m(String str) {
        return P(str) != 0;
    }

    @Override // com.aibrowser.runtime.e42
    public final float t(String str) {
        int iP = P(str);
        hg2 hg2Var = (hg2) D("hmtx");
        return hg2Var != null ? hg2Var.b(iP) : 250;
    }

    public final String toString() {
        try {
            kv3 kv3Var = (kv3) D("name");
            return kv3Var != null ? kv3Var.h : "(null)";
        } catch (IOException e) {
            return "(null - " + e.getMessage() + ")";
        }
    }

    @Override // com.aibrowser.runtime.e42
    public Path w(String str) {
        ub2 ub2VarB = a().b(P(str));
        return ub2VarB == null ? new Path() : ub2VarB.a();
    }

    public final int x() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        ul3 ul3Var = (ul3) D("maxp");
        if (ul3Var == null) {
            this.k = 0;
            return 0;
        }
        int i2 = ul3Var.f;
        this.k = i2;
        return i2;
    }

    public void T(float f) {
    }
}
