package com.aibrowser.runtime;

import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSEnvelopedData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyTransRecipientId;
import org.bouncycastle.cms.RecipientInformation;
import org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xx4 extends ij5 {
    public xx4(wx4 wx4Var) {
        throw null;
    }

    public static void i(StringBuilder sb, KeyTransRecipientId keyTransRecipientId, X509Certificate x509Certificate, X509CertificateHolder x509CertificateHolder) {
        BigInteger serialNumber = keyTransRecipientId.getSerialNumber();
        if (serialNumber != null) {
            BigInteger serialNumber2 = x509Certificate.getSerialNumber();
            String string = serialNumber2 != null ? serialNumber2.toString(16) : "unknown";
            sb.append("serial-#: rid ");
            sb.append(serialNumber.toString(16));
            sb.append(" vs. cert ");
            sb.append(string);
            sb.append(" issuer: rid '");
            sb.append(keyTransRecipientId.getIssuer());
            sb.append("' vs. cert '");
            sb.append(x509CertificateHolder == null ? "null" : x509CertificateHolder.getIssuer());
            sb.append("' ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    @Override // com.aibrowser.runtime.ij5
    public final void h(v84 v84Var, rh0 rh0Var, cf8 cf8Var) throws IOException {
        byte[] bArrDigest;
        vx4 vx4Var;
        rh0 rh0Var2;
        if (!(cf8Var instanceof vx4)) {
            lw.u("Provided decryption material is not compatible with the document - did you pass a null keyStore?");
            return;
        }
        v84Var.getClass();
        j94 j94VarG = v84Var.g(ci0.a1);
        byte[] content = null;
        if (j94VarG != null) {
            vh0 vh0Var = j94VarG.l;
            ci0 ci0Var = ci0.M2;
            if (vh0Var.r0(ci0Var, null, 40) != 0) {
                this.a = (short) vh0Var.r0(ci0Var, null, 40);
                th0 th0VarL0 = vh0Var.l0(ci0.z1);
                this.d = th0VarL0 instanceof uh0 ? ((uh0) th0VarL0).k : true;
            } else if (v84Var.l() != 0) {
                this.a = (short) v84Var.l();
                this.d = v84Var.p();
            }
        } else if (v84Var.l() != 0) {
            this.a = (short) v84Var.l();
            this.d = v84Var.p();
        }
        vx4 vx4Var2 = (vx4) cf8Var;
        try {
            X509Certificate x509CertificateA = vx4Var2.a();
            X509CertificateHolder x509CertificateHolder = x509CertificateA != null ? new X509CertificateHolder(x509CertificateA.getEncoded()) : null;
            vh0 vh0Var2 = v84Var.l;
            ci0 ci0Var2 = ci0.h4;
            rh0 rh0VarH0 = vh0Var2.h0(ci0Var2);
            if (rh0VarH0 == null && j94VarG != null) {
                rh0VarH0 = j94VarG.l.h0(ci0Var2);
            }
            if (rh0VarH0 == null) {
                throw new IOException("/Recipients entry is missing in encryption dictionary");
            }
            ArrayList arrayList = rh0VarH0.k;
            int size = arrayList.size();
            byte[][] bArr = new byte[size][];
            StringBuilder sb = new StringBuilder();
            int i = 0;
            boolean z = false;
            int length = 0;
            while (i < arrayList.size()) {
                byte[] bArr2 = ((li0) rh0VarH0.j0(i)).k;
                Iterator it = new CMSEnvelopedData(bArr2).getRecipientInfos().getRecipients().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        vx4Var = vx4Var2;
                        break;
                    }
                    RecipientInformation recipientInformation = (RecipientInformation) it.next();
                    vx4Var = vx4Var2;
                    KeyTransRecipientId rid = recipientInformation.getRID();
                    if (!z && rid.match(x509CertificateHolder)) {
                        z = true;
                        content = recipientInformation.getContent(new JceKeyTransEnvelopedRecipient((PrivateKey) vx4Var.b()));
                        break;
                    }
                    int i3 = i2 + 1;
                    if (x509CertificateA != null) {
                        rh0Var2 = rh0VarH0;
                        sb.append('\n');
                        sb.append(i3);
                        sb.append(": ");
                        if (rid instanceof KeyTransRecipientId) {
                            i(sb, rid, x509CertificateA, x509CertificateHolder);
                        }
                    } else {
                        rh0Var2 = rh0VarH0;
                    }
                    rh0VarH0 = rh0Var2;
                    vx4Var2 = vx4Var;
                    i2 = i3;
                }
                rh0 rh0Var3 = rh0VarH0;
                bArr[i] = bArr2;
                length += bArr2.length;
                i++;
                rh0VarH0 = rh0Var3;
                vx4Var2 = vx4Var;
            }
            if (!z || content == null) {
                throw new IOException("The certificate matches none of " + arrayList.size() + " recipient entries" + sb.toString());
            }
            if (content.length != 24) {
                throw new IOException("The enveloped data does not contain 24 bytes");
            }
            byte[] bArr3 = new byte[4];
            int length2 = 20;
            System.arraycopy(content, 20, bArr3, 0, 4);
            vv1 vv1Var = new vv1(bArr3);
            boolean z2 = true;
            vv1Var.b = true;
            this.g = vv1Var;
            int i4 = length + 20;
            byte[] bArr4 = new byte[i4];
            int i5 = 0;
            System.arraycopy(content, 0, bArr4, 0, 20);
            int i6 = 0;
            while (i6 < size) {
                byte[] bArr5 = bArr[i6];
                System.arraycopy(bArr5, i5, bArr4, length2, bArr5.length);
                length2 += bArr5.length;
                i6++;
                i5 = 0;
            }
            if (v84Var.o() == 4 || v84Var.o() == 5) {
                if (!this.d) {
                    int i7 = length + 24;
                    byte[] bArr6 = new byte[i7];
                    System.arraycopy(bArr4, 0, bArr6, 0, Math.min(i4, i7));
                    System.arraycopy(new byte[]{-1, -1, -1, -1}, 0, bArr6, i4, 4);
                    bArr4 = bArr6;
                }
                if (v84Var.o() == 4) {
                    try {
                        bArrDigest = MessageDigest.getInstance("SHA-1").digest(bArr4);
                    } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    try {
                        bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr4);
                    } catch (NoSuchAlgorithmException e2) {
                        throw new RuntimeException(e2);
                    }
                }
                if (j94VarG != null) {
                    ci0 ci0Var3 = (ci0) j94VarG.l.l0(ci0.t0);
                    if (!ci0.s.equals(ci0Var3) && !ci0.t.equals(ci0Var3)) {
                        z2 = false;
                    }
                    this.f = z2;
                }
            } else {
                try {
                    bArrDigest = MessageDigest.getInstance("SHA-1").digest(bArr4);
                } catch (NoSuchAlgorithmException e3) {
                    throw new RuntimeException(e3);
                }
            }
            short s = this.a;
            byte[] bArr7 = new byte[s / 8];
            this.b = bArr7;
            System.arraycopy(bArrDigest, 0, bArr7, 0, s / 8);
        } catch (CertificateEncodingException e4) {
            throw new IOException(e4);
        } catch (CMSException e5) {
            throw new IOException((Throwable) e5);
        } catch (KeyStoreException e6) {
            throw new IOException(e6);
        }
    }

    public xx4() {
    }
}
