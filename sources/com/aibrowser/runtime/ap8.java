package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.net.URI;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ap8 {
    public static String a(String str) {
        Object a65Var;
        try {
            byte[] bArrDecode = Base64.getUrlDecoder().decode(str);
            bArrDecode.getClass();
            a65Var = q06.S(bArrDecode);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        String str2 = (String) a65Var;
        if (str2 == null || str2.length() > 4096) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01d1 A[LOOP:2: B:93:0x01cb->B:95:0x01d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee  */
    public static f53 b(String str) {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Iterator it;
        Object a65Var;
        URI uri = new URI(j06.K0(str).toString());
        boolean z = qp2.o(uri.getScheme(), "aibrowser-search") && qp2.o(uri.getHost(), "pair");
        boolean z2 = uri.getUserInfo() == null && uri.getPort() == -1;
        if (!z || !z2) {
            uri = null;
        }
        if (uri != null) {
            String rawPath = uri.getRawPath();
            if (rawPath == null) {
                rawPath = "";
            }
            if (q06.c0(rawPath, "/v2/", false)) {
                try {
                    if (uri.getRawQuery() != null || uri.getRawFragment() != null) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String rawPath2 = uri.getRawPath();
                    rawPath2.getClass();
                    String strW0 = j06.w0("/v2/", rawPath2);
                    if (strW0.length() <= 0 || strW0.length() > 3072) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bArrDecode = Base64.getUrlDecoder().decode(strW0);
                    if (bArrDecode.length > 2048) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    DataInputStream dataInputStream = new DataInputStream(new InflaterInputStream(new ByteArrayInputStream(bArrDecode)));
                    byte[] bArr = new byte[dataInputStream.readUnsignedByte()];
                    dataInputStream.readFully(bArr);
                    byte[] bArr2 = new byte[32];
                    dataInputStream.readFully(bArr2);
                    byte[] bArr3 = new byte[32];
                    dataInputStream.readFully(bArr3);
                    int unsignedShort = dataInputStream.readUnsignedShort();
                    if (1 > unsignedShort || unsignedShort >= 2049) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byte[] bArr4 = new byte[unsignedShort];
                    dataInputStream.readFully(bArr4);
                    if (dataInputStream.read() != -1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strS = q06.S(bArr);
                    String str2 = "sha256/" + Base64.getEncoder().encodeToString(bArr2);
                    String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr3);
                    strEncodeToString.getClass();
                    String strEncodeToString2 = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr4);
                    strEncodeToString2.getClass();
                    a65Var = c(new e53(strS, str2, strEncodeToString, strEncodeToString2));
                    if (a65Var != null) {
                        return (f53) (a65Var instanceof a65 ? null : a65Var);
                    }
                    throw new IllegalArgumentException("Required value was null.");
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
            } else {
                Set setF1 = ix.f1(new String[]{"", "/"});
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                if (setF1.contains(path)) {
                    Set set = f53.e;
                    String rawQuery = uri.getRawQuery();
                    List listA0 = j06.A0(rawQuery != null ? rawQuery : "", new char[]{'&'}, 6);
                    ArrayList<List> arrayList2 = new ArrayList(js0.p0(listA0, 10));
                    Iterator it2 = listA0.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(j06.A0((String) it2.next(), new char[]{'='}, 2));
                    }
                    if (arrayList2.size() != f53.e.size()) {
                        arrayList2 = null;
                    } else if (arrayList2.isEmpty()) {
                        arrayList = new ArrayList(js0.p0(arrayList2, 10));
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) is0.D0((List) it.next()));
                        }
                        if (!is0.n1(arrayList).equals(f53.e)) {
                            arrayList2 = null;
                        }
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                arrayList = new ArrayList(js0.p0(arrayList2, 10));
                                it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((String) is0.D0((List) it.next()));
                                }
                                if (!is0.n1(arrayList).equals(f53.e)) {
                                }
                            } else if (((List) it3.next()).size() == 2) {
                            }
                            arrayList2 = null;
                        }
                    }
                    if (arrayList2 != null) {
                        int iT = il3.T(js0.p0(arrayList2, 10));
                        if (iT < 16) {
                            iT = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iT);
                        for (List list : arrayList2) {
                            linkedHashMap.put(list.get(0), list.get(1));
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    if (linkedHashMap == null || !qp2.o(linkedHashMap.get("v"), "1")) {
                        linkedHashMap = null;
                    }
                    if (linkedHashMap != null) {
                        String strA = a((String) il3.S("e", linkedHashMap));
                        String strA2 = a((String) il3.S("p", linkedHashMap));
                        String strA3 = a((String) il3.S("c", linkedHashMap));
                        String strA4 = a((String) il3.S("t", linkedHashMap));
                        e53 e53Var = (strA == null || strA2 == null || strA3 == null || strA4 == null) ? null : new e53(strA, strA2, strA3, strA4);
                        if (e53Var != null) {
                            return c(e53Var);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x0145  */
    public static f53 c(e53 e53Var) throws CertificateNotYetValidException, CertificateExpiredException {
        zh2 zh2VarB;
        Object a65Var;
        boolean z;
        Object a65Var2;
        boolean z2;
        int i;
        int iIntValue;
        String str = e53Var.a;
        String str2 = e53Var.c;
        String str3 = e53Var.d;
        String strA = et7.a(str);
        f53 f53Var = null;
        if (strA != null) {
            yh2 yh2Var = new yh2();
            yh2Var.d(null, strA);
            zh2VarB = yh2Var.b();
        } else {
            zh2VarB = null;
        }
        Set setN = bt7.N(e53Var.b);
        try {
            Object objGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.getUrlDecoder().decode(str3)));
            objGenerateCertificate.getClass();
            a65Var = (X509Certificate) objGenerateCertificate;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        X509Certificate x509Certificate = (X509Certificate) a65Var;
        if (x509Certificate != null) {
            x509Certificate.checkValidity();
        } else {
            x509Certificate = null;
        }
        if (zh2VarB != null) {
            List listA0 = j06.A0(zh2VarB.d, new char[]{'.'}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                Integer numD0 = q06.d0((String) it.next());
                if (numD0 != null) {
                    arrayList.add(numD0);
                }
            }
            if (arrayList.size() != 4) {
                z = false;
            } else if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        int iIntValue2 = ((Number) it2.next()).intValue();
                        if (iIntValue2 < 0 || iIntValue2 >= 256) {
                        }
                    } else {
                        z = ((Number) arrayList.get(0)).intValue() == 10 ? true : true;
                    }
                    z = false;
                }
            } else if ((((Number) arrayList.get(0)).intValue() == 10 && ((((Number) arrayList.get(0)).intValue() != 172 || 16 > (iIntValue = ((Number) arrayList.get(1)).intValue()) || iIntValue >= 32) && (((Number) arrayList.get(0)).intValue() != 192 || ((Number) arrayList.get(1)).intValue() != 168))) || 1024 > (i = zh2VarB.e) || i >= 65536) {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z3 = setN != null && setN.size() == 1;
        try {
            a65Var2 = Base64.getUrlDecoder().decode(str2);
        } catch (Throwable th2) {
            a65Var2 = new a65(th2);
        }
        if (a65Var2 instanceof a65) {
            a65Var2 = null;
        }
        byte[] bArr = (byte[]) a65Var2;
        boolean z4 = bArr != null && bArr.length == 32;
        sq1 sq1Var = sq1.k;
        if (x509Certificate == null) {
            z2 = false;
        } else {
            Set set = setN == null ? sq1Var : setN;
            ym0 ym0Var = ym0.c;
            if (set.contains(hc8.a(x509Certificate))) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean z5 = strA != null && z;
        boolean z6 = z3 && z4 && z2;
        if (z5 && z6) {
            if (setN == null) {
                setN = sq1Var;
            }
            f53Var = new f53(strA, (String) is0.Y0(setN), str2, str3);
        }
        return f53Var;
    }
}
