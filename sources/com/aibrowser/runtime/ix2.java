package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ix2 {
    public final /* synthetic */ byte a;

    static {
        nw1 nw1Var = nw1.b;
    }

    public /* synthetic */ ix2(byte b) {
        this.a = b;
    }

    public final d1 a(ByteArrayInputStream byteArrayInputStream, nw1 nw1Var) throws zp2 {
        d1 d1Var;
        try {
            int i = byteArrayInputStream.read();
            if (i == -1) {
                d1Var = null;
            } else {
                if ((i & 128) != 0) {
                    i &= 127;
                    int i2 = 7;
                    while (true) {
                        if (i2 < 32) {
                            int i3 = byteArrayInputStream.read();
                            if (i3 == -1) {
                                throw zp2.a();
                            }
                            i |= (i3 & 127) << i2;
                            if ((i3 & 128) == 0) {
                                break;
                            }
                            i2 += 7;
                        } else {
                            while (true) {
                                if (i2 >= 64) {
                                    throw new zp2("CodedInputStream encountered a malformed varint.");
                                }
                                int i4 = byteArrayInputStream.read();
                                if (i4 == -1) {
                                    throw zp2.a();
                                }
                                if ((i4 & 128) == 0) {
                                    break;
                                }
                                i2 += 7;
                            }
                        }
                    }
                }
                yr0 yr0Var = new yr0(new c1(byteArrayInputStream, i));
                d1Var = (d1) b(yr0Var, nw1Var);
                try {
                    yr0Var.a(0);
                } catch (zp2 e) {
                    e.k = d1Var;
                    throw e;
                }
            }
            if (d1Var == null || d1Var.c()) {
                return d1Var;
            }
            zp2 zp2Var = new zp2(new lu0((byte) 11).getMessage());
            zp2Var.k = d1Var;
            throw zp2Var;
        } catch (IOException e2) {
            throw new zp2(e2.getMessage());
        }
    }

    public final Object b(yr0 yr0Var, nw1 nw1Var) {
        switch (this.a) {
            case 0:
                return new kx2(yr0Var);
            case 1:
                return new lx2(yr0Var);
            case 2:
                return new nx2(yr0Var, nw1Var);
            case 3:
                return new sx2(yr0Var, nw1Var);
            case 4:
                return new rx2(yr0Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new gv4(yr0Var, nw1Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ev4(yr0Var, nw1Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new dv4(yr0Var, nw1Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new jv4(yr0Var, nw1Var);
            case lo8.a /* 9 */:
                return new kv4(yr0Var);
            case lo8.b /* 10 */:
                return new mv4(yr0Var, nw1Var);
            case 11:
                return new ov4(yr0Var, nw1Var);
            case lo8.c /* 12 */:
                return new sv4(yr0Var, nw1Var);
            case 13:
                return new uv4(yr0Var, nw1Var);
            case 14:
                return new xv4(yr0Var, nw1Var);
            case xb8.e /* 15 */:
                return new zv4(yr0Var, nw1Var);
            case 16:
                return new dw4(yr0Var, nw1Var);
            case 17:
                return new ew4(yr0Var, nw1Var);
            case 18:
                return new gw4(yr0Var, nw1Var);
            case 19:
                return new kw4(yr0Var, nw1Var);
            case 20:
                return new jw4(yr0Var);
            case 21:
                return new mw4(yr0Var);
            case 22:
                return new rw4(yr0Var, nw1Var);
            case 23:
                return new pw4(yr0Var, nw1Var);
            case 24:
                return new tw4(yr0Var, nw1Var);
            case 25:
                return new ww4(yr0Var, nw1Var);
            case 26:
                return new xw4(yr0Var, nw1Var);
            case 27:
                return new zw4(yr0Var, nw1Var);
            case 28:
                return new dx4(yr0Var);
            default:
                return new ex4(yr0Var, nw1Var);
        }
    }
}
