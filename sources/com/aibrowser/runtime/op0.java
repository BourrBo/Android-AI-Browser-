package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class op0 {
    public static final sr8 b = new sr8(18);
    public static final j31 c = new j31(10);
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final op0 e;
    public static final op0 f;
    public static final op0 g;
    public static final op0 h;
    public static final op0 i;
    public static final op0 j;
    public static final op0 k;
    public static final op0 l;
    public static final op0 m;
    public static final op0 n;
    public static final op0 o;
    public static final op0 p;
    public static final op0 q;
    public static final op0 r;
    public static final op0 s;
    public static final op0 t;
    public final String a;

    static {
        sr8.r("SSL_RSA_WITH_NULL_MD5");
        sr8.r("SSL_RSA_WITH_NULL_SHA");
        sr8.r("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        sr8.r("SSL_RSA_WITH_RC4_128_MD5");
        sr8.r("SSL_RSA_WITH_RC4_128_SHA");
        sr8.r("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        sr8.r("SSL_RSA_WITH_DES_CBC_SHA");
        e = sr8.r("SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        sr8.r("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        sr8.r("SSL_DHE_DSS_WITH_DES_CBC_SHA");
        sr8.r("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        sr8.r("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        sr8.r("SSL_DHE_RSA_WITH_DES_CBC_SHA");
        sr8.r("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        sr8.r("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        sr8.r("SSL_DH_anon_WITH_RC4_128_MD5");
        sr8.r("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        sr8.r("SSL_DH_anon_WITH_DES_CBC_SHA");
        sr8.r("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_KRB5_WITH_DES_CBC_SHA");
        sr8.r("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_KRB5_WITH_RC4_128_SHA");
        sr8.r("TLS_KRB5_WITH_DES_CBC_MD5");
        sr8.r("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        sr8.r("TLS_KRB5_WITH_RC4_128_MD5");
        sr8.r("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        sr8.r("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        sr8.r("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        sr8.r("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f = sr8.r("TLS_RSA_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_DH_anon_WITH_AES_128_CBC_SHA");
        g = sr8.r("TLS_RSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_DH_anon_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_RSA_WITH_NULL_SHA256");
        sr8.r("TLS_RSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_RSA_WITH_AES_256_CBC_SHA256");
        sr8.r("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        sr8.r("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        sr8.r("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        sr8.r("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        sr8.r("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        sr8.r("TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        sr8.r("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        sr8.r("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        sr8.r("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        sr8.r("TLS_PSK_WITH_RC4_128_SHA");
        sr8.r("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_PSK_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_PSK_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_RSA_WITH_SEED_CBC_SHA");
        h = sr8.r("TLS_RSA_WITH_AES_128_GCM_SHA256");
        i = sr8.r("TLS_RSA_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        sr8.r("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        sr8.r("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        sr8.r("TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        sr8.r("TLS_FALLBACK_SCSV");
        sr8.r("TLS_ECDH_ECDSA_WITH_NULL_SHA");
        sr8.r("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        sr8.r("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_ECDH_RSA_WITH_NULL_SHA");
        sr8.r("TLS_ECDH_RSA_WITH_RC4_128_SHA");
        sr8.r("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_ECDHE_RSA_WITH_NULL_SHA");
        sr8.r("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        sr8.r("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        j = sr8.r("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        k = sr8.r("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_ECDH_anon_WITH_NULL_SHA");
        sr8.r("TLS_ECDH_anon_WITH_RC4_128_SHA");
        sr8.r("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        sr8.r("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        sr8.r("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        sr8.r("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        sr8.r("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        sr8.r("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        l = sr8.r("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        m = sr8.r("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        sr8.r("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        n = sr8.r("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        o = sr8.r("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        sr8.r("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        sr8.r("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        sr8.r("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        p = sr8.r("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        q = sr8.r("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
        sr8.r("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        sr8.r("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
        r = sr8.r("TLS_AES_128_GCM_SHA256");
        s = sr8.r("TLS_AES_256_GCM_SHA384");
        t = sr8.r("TLS_CHACHA20_POLY1305_SHA256");
        sr8.r("TLS_AES_128_CCM_SHA256");
        sr8.r("TLS_AES_128_CCM_8_SHA256");
    }

    public op0(String str) {
        this.a = str;
    }

    public final String toString() {
        return this.a;
    }
}
