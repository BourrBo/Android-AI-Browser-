package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class te implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ long l;

    public /* synthetic */ te(long j, byte b) {
        this.k = b;
        this.l = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Exception {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        long j = this.l;
        switch (b) {
            case 0:
                xi0 xi0Var = (xi0) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (xi0Var.k.h() >> 32)) / 2.0f;
                return xi0Var.b(new ue(fIntBitsToFloat, f78.e(xi0Var, fIntBitsToFloat), new g50(j, 5), (byte) 0));
            case 1:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("DELETE FROM bookmarks WHERE id = ?");
                try {
                    ab5VarD0.c(j, 1);
                    ab5VarD0.Y();
                    return nm6Var;
                } finally {
                    ab5VarD0.close();
                }
            case 2:
                ((um5) obj).a(ll5.a, new kl5(kd2.k, this.l, jl5.l, true));
                return nm6Var;
            case 3:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ab5 ab5VarD1 = va5Var2.d0("DELETE FROM downloads WHERE systemId = ?");
                try {
                    ab5VarD1.c(j, 1);
                    ab5VarD1.Y();
                    return nm6Var;
                } finally {
                    ab5VarD1.close();
                }
            case 4:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ab5 ab5VarD2 = va5Var3.d0("SELECT * FROM downloads WHERE systemId = ? LIMIT 1");
                try {
                    ab5VarD2.c(j, 1);
                    int iA = or7.a(ab5VarD2, "systemId");
                    int iA2 = or7.a(ab5VarD2, "url");
                    int iA3 = or7.a(ab5VarD2, "fileName");
                    int iA4 = or7.a(ab5VarD2, "mimeType");
                    int iA5 = or7.a(ab5VarD2, "status");
                    int iA6 = or7.a(ab5VarD2, "bytesDownloaded");
                    int iA7 = or7.a(ab5VarD2, "totalBytes");
                    int iA8 = or7.a(ab5VarD2, "localUri");
                    int iA9 = or7.a(ab5VarD2, "failureReason");
                    int iA10 = or7.a(ab5VarD2, "createdAt");
                    int iA11 = or7.a(ab5VarD2, "updatedAt");
                    Object gk1Var = null;
                    if (ab5VarD2.Y()) {
                        gk1Var = new gk1(ab5VarD2.getLong(iA), ab5VarD2.F(iA2), ab5VarD2.F(iA3), ab5VarD2.isNull(iA4) ? null : ab5VarD2.F(iA4), ab5VarD2.F(iA5), ab5VarD2.getLong(iA6), ab5VarD2.getLong(iA7), ab5VarD2.isNull(iA8) ? null : ab5VarD2.F(iA8), ab5VarD2.isNull(iA9) ? null : Integer.valueOf((int) ab5VarD2.getLong(iA9)), ab5VarD2.getLong(iA10), ab5VarD2.getLong(iA11));
                    }
                    return gk1Var;
                } finally {
                    ab5VarD2.close();
                }
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ab5 ab5VarD3 = va5Var4.d0("DELETE FROM history WHERE id = ?");
                try {
                    ab5VarD3.c(j, 1);
                    ab5VarD3.Y();
                    return nm6Var;
                } finally {
                    ab5VarD3.close();
                }
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ab5 ab5VarD4 = va5Var5.d0("DELETE FROM passwords WHERE id = ?");
                try {
                    ab5VarD4.c(j, 1);
                    ab5VarD4.Y();
                    return nm6Var;
                } finally {
                    ab5VarD4.close();
                }
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                zm1 zm1Var = (zm1) obj;
                float fMin = Math.min(zm1Var.m0(4.0f), Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)));
                float fM0 = zm1Var.m0(6.0f);
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) - fMin) / 2.0f;
                if (fIntBitsToFloat2 <= fM0) {
                    fM0 = fIntBitsToFloat2;
                }
                if (zm1Var.getLayoutDirection() == p53.l) {
                    long jC0 = zm1Var.C0();
                    kr krVarR0 = zm1Var.r0();
                    long jZ = krVarR0.z();
                    krVarR0.v().e();
                    try {
                        ((d45) krVarR0.l).s(-1.0f, 1.0f, jC0);
                        ip2.m(zm1Var, j, fMin, fM0);
                    } finally {
                        ps4.u(krVarR0, jZ);
                    }
                } else {
                    ip2.m(zm1Var, j, fMin, fM0);
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                ab5 ab5VarD5 = va5Var6.d0("DELETE FROM recently_closed_tabs WHERE id = ?");
                try {
                    ab5VarD5.c(j, 1);
                    ab5VarD5.Y();
                    return nm6Var;
                } finally {
                    ab5VarD5.close();
                }
            default:
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                ab5 ab5VarD6 = va5Var7.d0("DELETE FROM search_health_samples WHERE recordedAt < ?");
                try {
                    ab5VarD6.c(j, 1);
                    ab5VarD6.Y();
                    return nm6Var;
                } finally {
                    ab5VarD6.close();
                }
        }
    }
}
