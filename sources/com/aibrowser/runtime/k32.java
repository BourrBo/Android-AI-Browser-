package com.aibrowser.runtime;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class k32 implements h32 {
    public final sd a;
    public final sd b;
    public final f32 d;
    public mt3 f;
    public w32 h;
    public final w32 c = new w32(2, null, 14);
    public final j32 e = new j32(this);
    public final tt3 g = new tt3(1);

    public k32(sd sdVar, sd sdVar2) {
        this.a = sdVar;
        this.b = sdVar2;
        this.d = new f32(this, sdVar2);
    }

    public final boolean a(boolean z) {
        jz3 jz3Var;
        if (f() != null) {
            w32 w32VarF = f();
            i(null);
            if (w32VarF != null) {
                s32 s32Var = s32.k;
                s32 s32Var2 = s32.m;
                w32VarF.f1(s32Var, s32Var2);
                if (!w32VarF.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var = w32VarF.k.o;
                i63 i63VarQ = t60.Q(w32VarF);
                while (i63VarQ != null) {
                    if ((i63VarQ.P.f.n & 1024) != 0) {
                        while (kq3Var != null) {
                            if ((kq3Var.m & 1024) != 0) {
                                kq3 kq3VarM = kq3Var;
                                nu3 nu3Var = null;
                                while (kq3VarM != null) {
                                    if (kq3VarM instanceof w32) {
                                        ((w32) kq3VarM).f1(s32.l, s32Var2);
                                    } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                        int i = 0;
                                        for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                            if ((kq3Var2.m & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    kq3VarM = kq3Var2;
                                                } else {
                                                    if (nu3Var == null) {
                                                        nu3Var = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM != null) {
                                                        nu3Var.b(kq3VarM);
                                                        kq3VarM = null;
                                                    }
                                                    nu3Var.b(kq3Var2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    kq3VarM = t60.M(nu3Var);
                                }
                            }
                            kq3Var = kq3Var.o;
                        }
                    }
                    i63VarQ = i63VarQ.u();
                    kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
                }
            }
        }
        return true;
    }

    public final boolean b(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = mj8.a(this.c, i).ordinal()) == 0) {
            a(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                lw.q();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            c();
        }
        return z3;
    }

    public final void c() {
        sd sdVar = this.a;
        if (sdVar.isFocused() || sdVar.hasFocus()) {
            sdVar.clearFocus();
        } else if (sdVar.hasFocus()) {
            View viewFindFocus = sdVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            sdVar.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012f A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0135  */
    /* JADX WARN: Code duplicated, block: B:104:0x0139 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x013e A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0144 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0182 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0190 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0195  */
    /* JADX WARN: Code duplicated, block: B:330:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0189 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0174 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7 A[ADDED_TO_REGION, LOOP:12: B:53:0x00a7->B:81:0x00f3, LOOP_START, PHI: r5
  0x00a7: PHI (r5v29 com.aibrowser.runtime.kq3) = (r5v24 com.aibrowser.runtime.kq3), (r5v30 com.aibrowser.runtime.kq3) binds: [B:52:0x00a5, B:81:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x010a A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0110 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0116 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0123 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:10:0x0029, B:12:0x002d, B:13:0x0035, B:26:0x0055, B:29:0x0060, B:31:0x0066, B:32:0x006b, B:34:0x0073, B:36:0x0078, B:38:0x007e, B:42:0x0084, B:140:0x0198, B:142:0x019e, B:143:0x01a1, B:145:0x01ac, B:148:0x01b8, B:152:0x01c2, B:155:0x01c8, B:156:0x01cd, B:159:0x01d5, B:161:0x01db, B:163:0x01df, B:165:0x01e7, B:167:0x01ed, B:171:0x01f5, B:173:0x01fe, B:174:0x0202, B:175:0x0205, B:178:0x020b, B:179:0x0210, B:180:0x0213, B:182:0x0219, B:184:0x021d, B:187:0x0224, B:189:0x022c, B:196:0x0243, B:198:0x0248, B:200:0x024c, B:223:0x028e, B:204:0x0258, B:206:0x025e, B:208:0x0262, B:210:0x026a, B:212:0x0270, B:216:0x0278, B:218:0x0281, B:219:0x0285, B:220:0x0288, B:224:0x0293, B:228:0x02a3, B:230:0x02a8, B:232:0x02ac, B:255:0x02ee, B:236:0x02b8, B:238:0x02be, B:240:0x02c2, B:242:0x02ca, B:244:0x02d0, B:248:0x02d8, B:250:0x02e1, B:251:0x02e5, B:252:0x02e8, B:257:0x02f5, B:259:0x02fc, B:46:0x008c, B:48:0x0092, B:49:0x0095, B:51:0x009d, B:54:0x00a9, B:58:0x00b3, B:89:0x0106, B:91:0x010a, B:61:0x00b8, B:63:0x00be, B:65:0x00c2, B:67:0x00ca, B:69:0x00d0, B:73:0x00d8, B:75:0x00e1, B:76:0x00e5, B:77:0x00e8, B:80:0x00ee, B:81:0x00f3, B:82:0x00f6, B:84:0x00fc, B:86:0x0100, B:92:0x0110, B:94:0x0116, B:95:0x0119, B:97:0x0123, B:100:0x012f, B:104:0x0139, B:135:0x018c, B:137:0x0190, B:107:0x013e, B:109:0x0144, B:111:0x0148, B:113:0x0150, B:115:0x0156, B:119:0x015e, B:121:0x0167, B:122:0x016b, B:123:0x016e, B:126:0x0174, B:127:0x0179, B:128:0x017c, B:130:0x0182, B:132:0x0186, B:14:0x0039, B:16:0x003f, B:18:0x0043, B:20:0x0049, B:22:0x004d), top: B:269:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[ADDED_TO_REGION, LOOP:16: B:99:0x012d->B:127:0x0179, LOOP_START, PHI: r12
  0x012d: PHI (r12v13 com.aibrowser.runtime.kq3) = (r12v8 com.aibrowser.runtime.kq3), (r12v14 com.aibrowser.runtime.kq3) binds: [B:98:0x012b, B:127:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v23, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v24, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v28, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v29, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v33, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v42, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v39 */
    public final boolean d(KeyEvent keyEvent, z72 z72Var) {
        kq3 kq3Var;
        i63 i63VarQ;
        Object obj;
        Object obj2;
        kq3 kq3Var2;
        jz3 jz3Var;
        kq3 kq3VarM;
        nu3 nu3Var;
        kq3 kq3Var3;
        i63 i63VarQ2;
        Object obj3;
        Object obj4;
        jz3 jz3Var2;
        nu3 nu3Var2;
        kq3 kq3VarM2;
        int size;
        jz3 jz3Var3;
        boolean z;
        w32 w32Var = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            long jA = ko8.a(keyEvent);
            int iB = ko8.b(keyEvent);
            if (jo8.a(iB, 2)) {
                mt3 mt3Var = this.f;
                if (mt3Var == null) {
                    mt3Var = new mt3(3);
                    this.f = mt3Var;
                }
                mt3Var.d(jA);
            } else if (jo8.a(iB, 1)) {
                mt3 mt3Var2 = this.f;
                if (mt3Var2 == null || !mt3Var2.a(jA)) {
                    Trace.endSection();
                    return false;
                }
                mt3 mt3Var3 = this.f;
                if (mt3Var3 != null) {
                    mt3Var3.e(jA);
                }
            }
            w32 w32VarB = oj8.b(w32Var);
            if (w32VarB != null) {
                if (!w32VarB.k.x) {
                    rl2.b("visitLocalDescendants called on an unattached node");
                }
                kq3 kq3Var4 = w32VarB.k;
                if ((kq3Var4.n & 9216) != 0) {
                    kq3Var2 = null;
                    for (kq3 kq3Var5 = kq3Var4.p; kq3Var5 != null; kq3Var5 = kq3Var5.p) {
                        int i = kq3Var5.m;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            kq3Var2 = kq3Var5;
                        }
                    }
                } else {
                    kq3Var2 = null;
                }
                if (kq3Var2 == null) {
                    if (w32VarB == null) {
                        if (!w32Var.k.x) {
                            rl2.b("visitAncestors called on an unattached node");
                        }
                        kq3Var = w32Var.k.o;
                        i63VarQ = t60.Q(w32Var);
                        loop15: while (true) {
                            if (i63VarQ != null) {
                                obj = null;
                                break;
                            }
                            if ((i63VarQ.P.f.n & 8192) != 0) {
                                while (kq3Var != null) {
                                    if ((kq3Var.m & 8192) != 0) {
                                        kq3VarM = kq3Var;
                                        nu3Var = null;
                                        while (kq3VarM != null) {
                                            if (kq3VarM instanceof s03) {
                                                obj = kq3VarM;
                                                break loop15;
                                            }
                                            if ((kq3VarM.m & 8192) == 0) {
                                            }
                                            kq3VarM = t60.M(nu3Var);
                                        }
                                    }
                                    kq3Var = kq3Var.o;
                                }
                            }
                            i63VarQ = i63VarQ.u();
                            if (i63VarQ != null) {
                            }
                        }
                        obj2 = (s03) obj;
                        if (obj2 != null) {
                            kq3Var2 = ((kq3) obj2).k;
                        } else {
                            kq3Var2 = null;
                        }
                    } else {
                        if (!w32VarB.k.x) {
                            rl2.b("visitAncestors called on an unattached node");
                        }
                        kq3Var3 = w32VarB.k;
                        i63VarQ2 = t60.Q(w32VarB);
                        loop11: while (true) {
                            if (i63VarQ2 != null) {
                                obj3 = null;
                                break;
                            }
                            if ((i63VarQ2.P.f.n & 8192) != 0) {
                                while (kq3Var3 != null) {
                                    if ((kq3Var3.m & 8192) != 0) {
                                        nu3Var2 = null;
                                        kq3VarM2 = kq3Var3;
                                        while (kq3VarM2 != null) {
                                            if (kq3VarM2 instanceof s03) {
                                                obj3 = kq3VarM2;
                                                break loop11;
                                            }
                                            if ((kq3VarM2.m & 8192) == 0) {
                                            }
                                            kq3VarM2 = t60.M(nu3Var2);
                                        }
                                    }
                                    kq3Var3 = kq3Var3.o;
                                }
                            }
                            i63VarQ2 = i63VarQ2.u();
                            if (i63VarQ2 != null) {
                            }
                        }
                        obj4 = (s03) obj3;
                        if (obj4 != null) {
                            kq3Var2 = ((kq3) obj4).k;
                        } else {
                            if (!w32Var.k.x) {
                                rl2.b("visitAncestors called on an unattached node");
                            }
                            kq3Var = w32Var.k.o;
                            i63VarQ = t60.Q(w32Var);
                            loop15: while (true) {
                                if (i63VarQ != null) {
                                    obj = null;
                                    break;
                                }
                                if ((i63VarQ.P.f.n & 8192) != 0) {
                                    while (kq3Var != null) {
                                        if ((kq3Var.m & 8192) != 0) {
                                            kq3VarM = kq3Var;
                                            nu3Var = null;
                                            while (kq3VarM != null) {
                                                if (kq3VarM instanceof s03) {
                                                    obj = kq3VarM;
                                                    break loop15;
                                                }
                                                if ((kq3VarM.m & 8192) == 0) {
                                                }
                                                kq3VarM = t60.M(nu3Var);
                                            }
                                        }
                                        kq3Var = kq3Var.o;
                                    }
                                }
                                i63VarQ = i63VarQ.u();
                                if (i63VarQ != null) {
                                }
                            }
                            obj2 = (s03) obj;
                            if (obj2 != null) {
                                kq3Var2 = ((kq3) obj2).k;
                            } else {
                                kq3Var2 = null;
                            }
                        }
                    }
                }
            } else if (w32VarB == null) {
                if (!w32Var.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3Var = w32Var.k.o;
                i63VarQ = t60.Q(w32Var);
                loop15: while (true) {
                    if (i63VarQ != null) {
                        obj = null;
                        break;
                    }
                    if ((i63VarQ.P.f.n & 8192) != 0) {
                        while (kq3Var != null) {
                            if ((kq3Var.m & 8192) != 0) {
                                kq3VarM = kq3Var;
                                nu3Var = null;
                                while (kq3VarM != null) {
                                    if (kq3VarM instanceof s03) {
                                        obj = kq3VarM;
                                        break loop15;
                                    }
                                    if ((kq3VarM.m & 8192) == 0 && (kq3VarM instanceof ic1)) {
                                        kq3 kq3Var6 = ((ic1) kq3VarM).z;
                                        int i2 = 0;
                                        while (kq3Var6 != null) {
                                            if ((kq3Var6.m & 8192) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    kq3VarM = kq3VarM;
                                                    nu3Var = nu3Var;
                                                    nu3Var = nu3Var;
                                                    kq3VarM = kq3Var6;
                                                } else {
                                                    if (nu3Var == null) {
                                                        nu3Var = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM != null) {
                                                        nu3Var.b(kq3VarM);
                                                        kq3VarM = null;
                                                    }
                                                    nu3Var.b(kq3Var6);
                                                }
                                            } else {
                                                kq3VarM = kq3VarM;
                                                nu3Var = nu3Var;
                                            }
                                            kq3Var6 = kq3Var6.p;
                                            kq3VarM = kq3VarM;
                                            nu3Var = nu3Var;
                                        }
                                        if (i2 == 1) {
                                            kq3VarM = kq3VarM;
                                            nu3Var = nu3Var;
                                        } else {
                                            kq3VarM = kq3VarM;
                                            nu3Var = nu3Var;
                                        }
                                    }
                                    kq3VarM = t60.M(nu3Var);
                                }
                            }
                            kq3Var = kq3Var.o;
                        }
                    }
                    i63VarQ = i63VarQ.u();
                    kq3Var = (i63VarQ != null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
                }
                obj2 = (s03) obj;
                if (obj2 != null) {
                    kq3Var2 = ((kq3) obj2).k;
                } else {
                    kq3Var2 = null;
                }
            } else {
                if (!w32VarB.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3Var3 = w32VarB.k;
                i63VarQ2 = t60.Q(w32VarB);
                loop11: while (true) {
                    if (i63VarQ2 != null) {
                        obj3 = null;
                        break;
                    }
                    if ((i63VarQ2.P.f.n & 8192) != 0) {
                        while (kq3Var3 != null) {
                            if ((kq3Var3.m & 8192) != 0) {
                                nu3Var2 = null;
                                kq3VarM2 = kq3Var3;
                                while (kq3VarM2 != null) {
                                    if (kq3VarM2 instanceof s03) {
                                        obj3 = kq3VarM2;
                                        break loop11;
                                    }
                                    if ((kq3VarM2.m & 8192) == 0 && (kq3VarM2 instanceof ic1)) {
                                        kq3 kq3Var7 = ((ic1) kq3VarM2).z;
                                        int i3 = 0;
                                        while (kq3Var7 != null) {
                                            if ((kq3Var7.m & 8192) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    kq3VarM2 = kq3VarM2;
                                                    nu3Var2 = nu3Var2;
                                                    nu3Var2 = nu3Var2;
                                                    kq3VarM2 = kq3Var7;
                                                } else {
                                                    if (nu3Var2 == null) {
                                                        nu3Var2 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM2 != null) {
                                                        nu3Var2.b(kq3VarM2);
                                                        kq3VarM2 = null;
                                                    }
                                                    nu3Var2.b(kq3Var7);
                                                }
                                            } else {
                                                kq3VarM2 = kq3VarM2;
                                                nu3Var2 = nu3Var2;
                                            }
                                            kq3Var7 = kq3Var7.p;
                                            kq3VarM2 = kq3VarM2;
                                            nu3Var2 = nu3Var2;
                                        }
                                        if (i3 == 1) {
                                            kq3VarM2 = kq3VarM2;
                                            nu3Var2 = nu3Var2;
                                        } else {
                                            kq3VarM2 = kq3VarM2;
                                            nu3Var2 = nu3Var2;
                                        }
                                    }
                                    kq3VarM2 = t60.M(nu3Var2);
                                }
                            }
                            kq3Var3 = kq3Var3.o;
                        }
                    }
                    i63VarQ2 = i63VarQ2.u();
                    kq3Var3 = (i63VarQ2 != null || (jz3Var2 = i63VarQ2.P) == null) ? null : jz3Var2.e;
                }
                obj4 = (s03) obj3;
                if (obj4 != null) {
                    kq3Var2 = ((kq3) obj4).k;
                } else {
                    if (!w32Var.k.x) {
                        rl2.b("visitAncestors called on an unattached node");
                    }
                    kq3Var = w32Var.k.o;
                    i63VarQ = t60.Q(w32Var);
                    loop15: while (true) {
                        if (i63VarQ != null) {
                            obj = null;
                            break;
                        }
                        if ((i63VarQ.P.f.n & 8192) != 0) {
                            while (kq3Var != null) {
                                if ((kq3Var.m & 8192) != 0) {
                                    kq3VarM = kq3Var;
                                    nu3Var = null;
                                    while (kq3VarM != null) {
                                        if (kq3VarM instanceof s03) {
                                            obj = kq3VarM;
                                            break loop15;
                                        }
                                        if ((kq3VarM.m & 8192) == 0) {
                                        }
                                        kq3VarM = t60.M(nu3Var);
                                    }
                                }
                                kq3Var = kq3Var.o;
                            }
                        }
                        i63VarQ = i63VarQ.u();
                        if (i63VarQ != null) {
                        }
                    }
                    obj2 = (s03) obj;
                    if (obj2 != null) {
                        kq3Var2 = ((kq3) obj2).k;
                    } else {
                        kq3Var2 = null;
                    }
                }
            }
            if (kq3Var2 != null) {
                if (!kq3Var2.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var8 = kq3Var2.k.o;
                i63 i63VarQ3 = t60.Q(kq3Var2);
                ArrayList arrayList = null;
                while (i63VarQ3 != null) {
                    if ((i63VarQ3.P.f.n & 8192) != 0) {
                        while (kq3Var8 != null) {
                            if ((kq3Var8.m & 8192) != 0) {
                                kq3 kq3VarM3 = kq3Var8;
                                nu3 nu3Var3 = null;
                                while (kq3VarM3 != null) {
                                    if (kq3VarM3 instanceof s03) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(kq3VarM3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (kq3VarM3.m & 8192) != 0 && (kq3VarM3 instanceof ic1)) {
                                        int i4 = 0;
                                        for (kq3 kq3Var9 = ((ic1) kq3VarM3).z; kq3Var9 != null; kq3Var9 = kq3Var9.p) {
                                            if ((kq3Var9.m & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    kq3VarM3 = kq3Var9;
                                                } else {
                                                    if (nu3Var3 == null) {
                                                        nu3Var3 = new nu3(0, new kq3[16]);
                                                    }
                                                    if (kq3VarM3 != null) {
                                                        nu3Var3.b(kq3VarM3);
                                                        kq3VarM3 = null;
                                                    }
                                                    nu3Var3.b(kq3Var9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    kq3VarM3 = t60.M(nu3Var3);
                                }
                            }
                            kq3Var8 = kq3Var8.o;
                        }
                    }
                    i63VarQ3 = i63VarQ3.u();
                    kq3Var8 = (i63VarQ3 == null || (jz3Var3 = i63VarQ3.P) == null) ? null : jz3Var3.e;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (((s03) arrayList.get(size)).l(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size = i5;
                    }
                }
                ?? M = kq3Var2.k;
                ?? nu3Var4 = 0;
                while (M != 0) {
                    if (M instanceof s03) {
                        if (((s03) M).l(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M.m & 8192) != 0 && (M instanceof ic1)) {
                        kq3 kq3Var10 = ((ic1) M).z;
                        int i6 = 0;
                        while (kq3Var10 != null) {
                            if ((kq3Var10.m & 8192) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    nu3Var4 = nu3Var4;
                                    M = M;
                                    nu3Var4 = nu3Var4;
                                    M = kq3Var10;
                                } else {
                                    if (nu3Var4 == 0) {
                                        nu3Var4 = new nu3(0, new kq3[16]);
                                    }
                                    if (M != 0) {
                                        nu3Var4.b(M);
                                        M = 0;
                                    }
                                    nu3Var4.b(kq3Var10);
                                }
                            } else {
                                nu3Var4 = nu3Var4;
                                M = M;
                            }
                            kq3Var10 = kq3Var10.p;
                            nu3Var4 = nu3Var4;
                            M = M;
                        }
                        if (i6 == 1) {
                            nu3Var4 = nu3Var4;
                            M = M;
                        } else {
                            nu3Var4 = nu3Var4;
                            M = M;
                        }
                    }
                    M = t60.M(nu3Var4);
                }
                if (((Boolean) z72Var.a()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? M2 = kq3Var2.k;
                ?? nu3Var5 = 0;
                while (M2 != 0) {
                    if (M2 instanceof s03) {
                        if (((s03) M2).F(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((M2.m & 8192) != 0 && (M2 instanceof ic1)) {
                        kq3 kq3Var11 = ((ic1) M2).z;
                        int i7 = 0;
                        while (kq3Var11 != null) {
                            if ((kq3Var11.m & 8192) != 0) {
                                i7++;
                                if (i7 == 1) {
                                    M2 = M2;
                                    nu3Var5 = nu3Var5;
                                    nu3Var5 = nu3Var5;
                                    M2 = kq3Var11;
                                } else {
                                    if (nu3Var5 == 0) {
                                        nu3Var5 = new nu3(0, new kq3[16]);
                                    }
                                    if (M2 != 0) {
                                        nu3Var5.b(M2);
                                        M2 = 0;
                                    }
                                    nu3Var5.b(kq3Var11);
                                }
                            } else {
                                M2 = M2;
                                nu3Var5 = nu3Var5;
                            }
                            kq3Var11 = kq3Var11.p;
                            M2 = M2;
                            nu3Var5 = nu3Var5;
                        }
                        if (i7 == 1) {
                            M2 = M2;
                            nu3Var5 = nu3Var5;
                        } else {
                            M2 = M2;
                            nu3Var5 = nu3Var5;
                        }
                    }
                    M2 = t60.M(nu3Var5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((s03) arrayList.get(i8)).F(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean e(int i, c15 c15Var, k82 k82Var) {
        w32 w32Var = this.c;
        w32 w32VarB = oj8.b(w32Var);
        sd sdVar = this.b;
        if (w32VarB != null) {
            o32 o32VarA = oj8.a(w32VarB, i, sdVar.getLayoutDirection());
            o32 o32Var = o32.c;
            if (!qp2.o(o32VarA, o32Var)) {
                if (qp2.o(o32VarA, o32.d)) {
                    w32 w32VarB2 = oj8.b(w32Var);
                    if (w32VarB2 != null) {
                        return (Boolean) k82Var.A(w32VarB2);
                    }
                } else {
                    o32 o32Var2 = o32.b;
                    if (!qp2.o(o32VarA, o32Var2)) {
                        if (o32VarA == o32Var2) {
                            lw.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (o32VarA == o32Var) {
                            lw.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        nu3 nu3Var = o32VarA.a;
                        int i2 = nu3Var.m;
                        boolean z = false;
                        if (i2 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = nu3Var.k;
                            boolean z2 = false;
                            for (int i3 = 0; i3 < i2; i3++) {
                                Object obj = (q32) objArr[i3];
                                if (!((kq3) obj).k.x) {
                                    rl2.b("visitChildren called on an unattached node");
                                }
                                nu3 nu3Var2 = new nu3(0, new kq3[16]);
                                kq3 kq3Var = ((kq3) obj).k;
                                kq3 kq3Var2 = kq3Var.p;
                                if (kq3Var2 == null) {
                                    t60.i(nu3Var2, kq3Var);
                                } else {
                                    nu3Var2.b(kq3Var2);
                                }
                                while (true) {
                                    int i4 = nu3Var2.m;
                                    if (i4 == 0) {
                                        break;
                                    }
                                    kq3 kq3VarM = (kq3) nu3Var2.k(i4 - 1);
                                    if ((kq3VarM.n & 1024) == 0) {
                                        t60.i(nu3Var2, kq3VarM);
                                    } else {
                                        while (kq3VarM != null) {
                                            if ((kq3VarM.m & 1024) != 0) {
                                                nu3 nu3Var3 = null;
                                                while (kq3VarM != null) {
                                                    if (kq3VarM instanceof w32) {
                                                        if (((Boolean) k82Var.A((w32) kq3VarM)).booleanValue()) {
                                                            z2 = true;
                                                            break;
                                                        }
                                                    } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                                        int i5 = 0;
                                                        for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                                            if ((kq3Var3.m & 1024) != 0) {
                                                                i5++;
                                                                if (i5 == 1) {
                                                                    kq3VarM = kq3Var3;
                                                                } else {
                                                                    if (nu3Var3 == null) {
                                                                        nu3Var3 = new nu3(0, new kq3[16]);
                                                                    }
                                                                    if (kq3VarM != null) {
                                                                        nu3Var3.b(kq3VarM);
                                                                        kq3VarM = null;
                                                                    }
                                                                    nu3Var3.b(kq3Var3);
                                                                }
                                                            }
                                                        }
                                                        if (i5 == 1) {
                                                        }
                                                    }
                                                    kq3VarM = t60.M(nu3Var3);
                                                }
                                                break;
                                            }
                                            kq3VarM = kq3VarM.p;
                                        }
                                    }
                                }
                            }
                            z = z2;
                        }
                        return Boolean.valueOf(z);
                    }
                }
            }
            return null;
        }
        w32VarB = null;
        return oj8.d(w32Var, i, sdVar.getLayoutDirection(), c15Var, new p6(w32VarB, this, k82Var, (byte) 18));
    }

    public final w32 f() {
        w32 w32Var = this.h;
        if (w32Var == null || !w32Var.x) {
            return null;
        }
        return w32Var;
    }

    public final boolean g(int i, boolean z) {
        w32 w32VarF = f();
        sd sdVar = this.a;
        if (w32VarF == null || !w32VarF.y || !sdVar.t(i)) {
            m15 m15Var = new m15();
            m15Var.k = Boolean.FALSE;
            w32 w32VarF2 = f();
            Boolean boolE = e(i, sdVar.getEmbeddedViewFocusRect(), new i32(m15Var, i, (byte) 0));
            if (!qp2.o(boolE, Boolean.TRUE) || w32VarF2 == f()) {
                if (boolE != null && m15Var.k != null) {
                    if (!boolE.booleanValue() || !((Boolean) m15Var.k).booleanValue()) {
                        if (jj8.a(i) && z && b(i, false, false)) {
                            Boolean boolE2 = e(i, null, new fd(i, (byte) 3));
                            if (boolE2 != null ? boolE2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean h(int i) {
        if (!b(i, false, false)) {
            return false;
        }
        Boolean boolE = e(i, null, new fd(i, (byte) 2));
        boolean zBooleanValue = boolE != null ? boolE.booleanValue() : false;
        if (!zBooleanValue) {
            c();
        }
        return zBooleanValue;
    }

    public final void i(w32 w32Var) {
        w32 w32Var2 = this.h;
        this.h = w32Var;
        tt3 tt3Var = this.g;
        Object[] objArr = tt3Var.a;
        int i = tt3Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((g32) objArr[i2]).a(w32Var2, w32Var);
        }
    }
}
