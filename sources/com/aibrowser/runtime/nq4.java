package com.aibrowser.runtime;

import java.io.EOFException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nq4 implements z72 {
    public final /* synthetic */ byte k;

    public /* synthetic */ nq4(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, EOFException {
        String str;
        gh4 gh4Var;
        switch (this.k) {
            case 0:
                return new vw(kq4.a, (byte) 0);
            case 1:
                return new vw(sq4.a, (byte) 0);
            case 2:
                return new vw(hr4.a, (byte) 0);
            case 3:
                return new vw(er4.a, (byte) 0);
            case 4:
                return new vw(yq4.a, (byte) 0);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new vw(br4.a, (byte) 0);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new vw(kr4.a, (byte) 0);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return vv.Companion.serializer();
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ue6.Companion.serializer();
            case lo8.a /* 9 */:
                return mr.Companion.serializer();
            case lo8.b /* 10 */:
                return new vw(e06.a, (byte) 2);
            case 11:
                return p11.Companion.serializer();
            case lo8.c /* 12 */:
                List listD1 = is0.d1((List) bo5.a.getValue(), new j31((byte) 19));
                ArrayList arrayList = new ArrayList();
                int size = listD1.size();
                for (int i = 0; i < size; i++) {
                    ((s34) listD1.get(i)).getClass();
                    arrayList.add(new gh4(new ly3(new si2((byte) 21), null, 14), f35.a.b(vn6.class)));
                }
                return arrayList;
            case 13:
                List listD2 = is0.d1((List) bo5.b.getValue(), new j31((byte) 20));
                ArrayList arrayList2 = new ArrayList();
                if (listD2.size() <= 0) {
                    return arrayList2;
                }
                listD2.get(0).getClass();
                zu3.c();
                return null;
            case 14:
                return null;
            case xb8.e /* 15 */:
                return new le5(0);
            case 16:
                return ip2.A(Boolean.FALSE);
            case 17:
                return ip2.A(Boolean.FALSE);
            case 18:
                return ip2.A(Boolean.FALSE);
            case 19:
                return new cm5(1L);
            case 20:
                return new em5();
            case 21:
                try {
                    return gd8.a(hn5.Q(hn5.G(Arrays.asList(new s34()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case 22:
                try {
                    return gd8.a(hn5.Q(hn5.G(Arrays.asList(new u91[0]).iterator())));
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            case 23:
                nn5[] nn5VarArr = new nn5[0];
                if (j06.o0("kotlinx.datetime.TimeBased")) {
                    lw.n("Blank serial names are prohibited");
                    return null;
                }
                hq0 hq0Var = new hq0("kotlinx.datetime.TimeBased");
                yi3 yi3Var = yi3.a;
                hq0Var.a("nanoseconds", yi3.b);
                return new pn5("kotlinx.datetime.TimeBased", s06.b, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
            case 24:
                ArrayList<String> arrayList3 = new ArrayList();
                arrayList3.add("localhost");
                arrayList3.add("localhost.localdomain");
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
                keyPairGenerator.initialize(256, new SecureRandom());
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                keyPairGenerateKeyPair.getClass();
                b20 b20Var = wm0.f;
                xf0 xf0Var = xf0.n;
                byte[] encoded = keyPairGenerateKeyPair.getPublic().getEncoded();
                encoded.getClass();
                xf0 xf0VarM = pc2.m(encoded);
                b20Var.getClass();
                id0 id0Var = new id0();
                id0Var.k0(xf0VarM);
                i16 i16Var = (i16) b20Var.e(new kd1(id0Var));
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(qp2.V(new ly("2.5.4.3", "localhost")));
                za zaVar = keyPairGenerateKeyPair.getPrivate() instanceof RSAPrivateKey ? new za("1.2.840.113549.1.1.11", null) : new za("1.2.840.10045.4.3.2", xf0.n);
                BigInteger bigInteger = BigInteger.ONE;
                bigInteger.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                jp6 jp6Var = new jp6(jCurrentTimeMillis, 86400000 + jCurrentTimeMillis);
                ArrayList arrayList5 = new ArrayList();
                if (!arrayList3.isEmpty()) {
                    ArrayList arrayList6 = new ArrayList(js0.p0(arrayList3, 10));
                    for (String str2 : arrayList3) {
                        m35 m35Var = iz6.a;
                        str2.getClass();
                        if (iz6.a.d(str2)) {
                            b20 b20Var2 = wm0.c;
                            xf0 xf0Var2 = xf0.n;
                            byte[] address = InetAddress.getByName(str2).getAddress();
                            address.getClass();
                            gh4Var = new gh4(b20Var2, pc2.m(address));
                        } else {
                            gh4Var = new gh4(wm0.b, str2);
                        }
                        arrayList6.add(gh4Var);
                    }
                    arrayList5.add(new jw1("2.5.29.17", true, arrayList6));
                }
                s56 s56Var = new s56(2L, bigInteger, zaVar, arrayList4, jp6Var, arrayList4, i16Var, null, null, arrayList5);
                String str3 = zaVar.a;
                if (str3.equals("1.2.840.113549.1.1.11")) {
                    str = "SHA256WithRSA";
                } else {
                    if (!str3.equals("1.2.840.10045.4.3.2")) {
                        throw new IllegalStateException("unexpected signature algorithm: ".concat(str3).toString());
                    }
                    str = "SHA256withECDSA";
                }
                Signature signature = Signature.getInstance(str);
                signature.initSign(keyPairGenerateKeyPair.getPrivate());
                b20 b20Var3 = wm0.g;
                b20Var3.getClass();
                id0 id0Var2 = new id0();
                b20Var3.c(new ld1(id0Var2), s56Var);
                signature.update(id0Var2.P(id0Var2.l).r());
                xf0 xf0Var3 = xf0.n;
                byte[] bArrSign = signature.sign();
                bArrSign.getClass();
                um0 um0Var = new um0(s56Var, zaVar, new t40(pc2.m(bArrSign), 0));
                b20 b20Var4 = wm0.h;
                b20Var4.getClass();
                id0 id0Var3 = new id0();
                b20Var4.c(new ld1(id0Var3), um0Var);
                xf0 xf0VarP = id0Var3.P(id0Var3.l);
                try {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    id0 id0Var4 = new id0();
                    id0Var4.k0(xf0VarP);
                    Collection<? extends Certificate> collectionGenerateCertificates = certificateFactory.generateCertificates(new hd0(id0Var4, (byte) 0));
                    collectionGenerateCertificates.getClass();
                    Object objY0 = is0.Y0(collectionGenerateCertificates);
                    objY0.getClass();
                    X509Certificate x509Certificate = (X509Certificate) objY0;
                    le2 le2Var = new le2(keyPairGenerateKeyPair, x509Certificate);
                    o oVar = new o((byte) 11);
                    oVar.l = le2Var;
                    oVar.n = (X509Certificate[]) Arrays.copyOf(new X509Certificate[0], 0);
                    ((ArrayList) oVar.m).add(x509Certificate);
                    return oVar.o();
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("failed to decode certificate", e);
                } catch (GeneralSecurityException e2) {
                    throw new IllegalArgumentException("failed to decode certificate", e2);
                } catch (NoSuchElementException e3) {
                    throw new IllegalArgumentException("failed to decode certificate", e3);
                }
            case 25:
                ue6[] ue6VarArrValues = ue6.values();
                ue6VarArrValues.getClass();
                return new au1("com.aibrowser.core.security.ToolbarPlacement", ue6VarArrValues);
            case 26:
                go6 go6Var = new go6(new zv((byte) 0));
                se8.a(go6Var, new k82[]{new ak6((byte) 3)}, new ak6((byte) 4));
                return new ho6(go6Var.build());
            case 27:
                go6 go6Var2 = new go6(new zv((byte) 0));
                se8.a(go6Var2, new k82[]{new ak6((byte) 5)}, new ak6((byte) 6));
                return new ho6(go6Var2.build());
            case 28:
                zv zvVar = new zv((byte) 0);
                pe4 pe4Var = pe4.l;
                zvVar.a(new rr5(new c20(new po6(pe4Var))));
                zvVar.a(new c20(new mo6(pe4Var)));
                return new ho6(new fj0(zvVar.a));
            default:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffsetId().toFormatter();
        }
    }
}
