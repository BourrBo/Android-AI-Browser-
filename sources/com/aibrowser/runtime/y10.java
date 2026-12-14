package com.aibrowser.runtime;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y10 extends gc8 {
    public final p30 a;

    public y10(p30 p30Var) {
        p30Var.getClass();
        this.a = p30Var;
    }

    public static boolean h(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i) {
        if (!qp2.o(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.aibrowser.runtime.gc8
    public final List b(String str, List list) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        list.getClass();
        str.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        objRemoveFirst.getClass();
        arrayList.add(objRemoveFirst);
        int i = 0;
        boolean z = false;
        while (i < 9) {
            Object obj = arrayList.get(arrayList.size() - 1);
            obj.getClass();
            X509Certificate x509Certificate2 = (X509Certificate) obj;
            p30 p30Var = this.a;
            p30Var.getClass();
            Set set = (Set) p30Var.a.get(x509Certificate2.getIssuerX500Principal());
            X509Certificate x509Certificate3 = null;
            Object obj2 = null;
            if (set != null) {
                for (Object obj3 : set) {
                    try {
                        x509Certificate2.verify(((X509Certificate) obj3).getPublicKey());
                        obj2 = obj3;
                        break;
                    } catch (Exception unused) {
                    }
                }
                x509Certificate3 = (X509Certificate) obj2;
            }
            if (x509Certificate3 != null) {
                if (arrayList.size() > 1 || !x509Certificate2.equals(x509Certificate3)) {
                    arrayList.add(x509Certificate3);
                }
                if (h(x509Certificate3, x509Certificate3, arrayList.size() - 2)) {
                    return arrayList;
                }
                z = true;
                i++;
                z = z;
            } else {
                Iterator it = arrayDeque.iterator();
                it.getClass();
                do {
                    if (!it.hasNext()) {
                        if (!z) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    next.getClass();
                    x509Certificate = (X509Certificate) next;
                } while (!h(x509Certificate2, x509Certificate, arrayList.size() - 1));
                it.remove();
                arrayList.add(x509Certificate);
                i++;
                z = z;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof y10) && qp2.o(((y10) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
