package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class a46 {
    public final boolean a;
    public final boolean b;

    public a46(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public ci6 a(y36 y36Var) {
        return new ci6(y36Var);
    }

    public ci6 b(y36 y36Var) throws IOException {
        b46 ec2Var;
        ci6 ci6VarA = a(y36Var);
        ci6VarA.T(y36Var.m());
        int iJ = y36Var.J();
        y36Var.J();
        y36Var.J();
        y36Var.J();
        byte b = 0;
        for (int i = 0; i < iJ; i++) {
            String strD = y36Var.D(4, io0.a);
            if (strD.equals("cmap")) {
                ec2Var = new vr0(ci6VarA);
            } else if (strD.equals("glyf")) {
                fc2 fc2Var = new fc2(ci6VarA);
                fc2Var.j = 0;
                fc2Var.k = null;
                ec2Var = fc2Var;
            } else if (strD.equals("head")) {
                ec2Var = new ee2(ci6VarA);
            } else if (strD.equals("hhea")) {
                ec2Var = new gg2(ci6VarA);
            } else if (strD.equals("hmtx")) {
                ec2Var = new hg2(ci6VarA);
            } else if (strD.equals("loca")) {
                ec2Var = new gk2(ci6VarA);
            } else if (strD.equals("maxp")) {
                ec2Var = new ul3(ci6VarA);
            } else if (strD.equals("name")) {
                kv3 kv3Var = new kv3(ci6VarA);
                kv3Var.h = null;
                ec2Var = kv3Var;
            } else if (strD.equals("OS/2")) {
                p14 p14Var = new p14(ci6VarA);
                p14Var.j = new byte[10];
                p14Var.n = 0L;
                p14Var.o = 0L;
                ec2Var = p14Var;
            } else if (strD.equals("post")) {
                or4 or4Var = new or4(ci6VarA);
                or4Var.i = null;
                ec2Var = or4Var;
            } else if (strD.equals("DSIG")) {
                ec2Var = new th1(ci6VarA);
            } else if (strD.equals("kern")) {
                ec2Var = new l03(ci6VarA, b);
            } else if (strD.equals("vhea")) {
                ec2Var = new ir6(ci6VarA);
            } else if (strD.equals("vmtx")) {
                ec2Var = new jr6(ci6VarA);
            } else if (strD.equals("VORG")) {
                ec2Var = new l03(ci6VarA, (byte) 1);
            } else {
                ec2Var = strD.equals("GSUB") ? new ec2(ci6VarA) : e(ci6VarA, strD);
            }
            ec2Var.a = strD;
            y36Var.H();
            ec2Var.b = y36Var.H();
            long jH = y36Var.H();
            ec2Var.c = jH;
            b46 b46Var = (jH != 0 || strD.equals("glyf")) ? ec2Var : null;
            if (b46Var != null) {
                if (b46Var.b + b46Var.c > ci6VarA.n.d()) {
                    Log.w("PdfBox-Android", "Skip table '" + b46Var.a + "' which goes past the file size; offset: " + b46Var.b + ", size: " + b46Var.c + ", font size: " + ci6VarA.n.d());
                } else {
                    ci6VarA.m.put(b46Var.a, b46Var);
                }
            }
        }
        if (!this.b) {
            for (b46 b46Var2 : ci6VarA.m.values()) {
                if (!b46Var2.d) {
                    ci6VarA.S(b46Var2);
                }
            }
            boolean zContainsKey = ci6VarA.m.containsKey("CFF ");
            if ((this instanceof q14) && zContainsKey) {
                b = 1;
            }
            if (ci6VarA.b() == null) {
                lw.u("'head' table is mandatory");
                return null;
            }
            if (((gg2) ci6VarA.D("hhea")) == null) {
                lw.u("'hhea' table is mandatory");
                return null;
            }
            if (((ul3) ci6VarA.D("maxp")) == null) {
                lw.u("'maxp' table is mandatory");
                return null;
            }
            if (((or4) ci6VarA.D("post")) == null && !this.a) {
                lw.u("'post' table is mandatory");
                return null;
            }
            if (b == 0) {
                String str = zContainsKey ? "; this an OpenType CFF font, but we expected a TrueType font here" : "";
                if (((gk2) ci6VarA.D("loca")) == null) {
                    lw.u("'loca' table is mandatory".concat(str));
                    return null;
                }
                if (ci6VarA.a() == null) {
                    lw.u("'glyf' table is mandatory".concat(str));
                    return null;
                }
            }
            if (((kv3) ci6VarA.D("name")) == null && !this.a) {
                lw.u("'name' table is mandatory");
                return null;
            }
            if (((hg2) ci6VarA.D("hmtx")) == null) {
                lw.u("'hmtx' table is mandatory");
                return null;
            }
            if (!this.a && ((vr0) ci6VarA.D("cmap")) == null) {
                lw.u("'cmap' table is mandatory");
                return null;
            }
        }
        return ci6VarA;
    }

    public ci6 c(File file) throws IOException {
        ky4 ky4Var = new ky4(file);
        try {
            return b(ky4Var);
        } catch (IOException e) {
            ky4Var.close();
            throw e;
        }
    }

    public ci6 d(InputStream inputStream) throws IOException {
        bn3 bn3Var = new bn3();
        bn3Var.k = null;
        bn3Var.l = 0;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    bn3Var.k = byteArrayOutputStream.toByteArray();
                    return b(bn3Var);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
            inputStream.close();
        }
    }

    public b46 e(ci6 ci6Var, String str) {
        return new b46(ci6Var);
    }
}
