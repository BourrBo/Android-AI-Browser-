package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gh7 {
    public static final gh7 c = new gh7();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xg7 a = new xg7();

    /* JADX WARN: Code duplicated, block: B:140:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:201:0x0414  */
    /* JADX WARN: Code duplicated, block: B:204:0x041e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0431  */
    public final jh7 a(Class cls) {
        jh7 eh7Var;
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        Object[] objArr;
        int i14;
        int i15;
        int i16;
        int i17;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        Field fieldD;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldD2;
        int i28;
        Object obj2;
        Field fieldD3;
        int i29;
        char cCharAt10;
        int i30;
        int i31;
        char cCharAt11;
        int i32;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        Charset charset = rg7.a;
        if (cls == null) {
            zu3.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        jh7 jh7Var = (jh7) concurrentHashMap.get(cls);
        if (jh7Var != null) {
            return jh7Var;
        }
        nr5 nr5Var = kh7.a;
        kg7.class.isAssignableFrom(cls);
        ih7 ih7VarA = this.a.a.a(cls);
        int i35 = 0;
        if ((ih7VarA.d & 2) == 2) {
            nr5 nr5Var2 = kh7.a;
            pw5 pw5Var = zf7.a;
            eh7Var = new eh7(nr5Var2, ih7VarA.a);
        } else {
            int i36 = fh7.a;
            int i37 = vg7.a;
            nr5 nr5Var3 = kh7.a;
            pw5 pw5Var2 = ih7VarA.a() + (-1) != 1 ? zf7.a : null;
            int i38 = ah7.a;
            int[] iArr2 = dh7.l;
            if (!(ih7VarA instanceof ih7)) {
                zu3.c();
                return null;
            }
            String str = ih7VarA.b;
            int length = str.length();
            if (str.charAt(0) >= 55296) {
                int i39 = 1;
                while (true) {
                    i = i39 + 1;
                    if (str.charAt(i39) < 55296) {
                        break;
                    }
                    i39 = i;
                }
            } else {
                i = 1;
            }
            int i40 = i + 1;
            int iCharAt4 = str.charAt(i);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i34 = i40 + 1;
                    cCharAt13 = str.charAt(i40);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt13 & 8191) << i42;
                    i42 += 13;
                    i40 = i34;
                }
                iCharAt4 = i41 | (cCharAt13 << i42);
                i40 = i34;
            }
            if (iCharAt4 == 0) {
                i4 = 0;
                iCharAt = 0;
                iCharAt2 = 0;
                iCharAt3 = 0;
                i5 = 0;
                iArr = dh7.l;
                i3 = 0;
            } else {
                int i43 = i40 + 1;
                int iCharAt5 = str.charAt(i40);
                if (iCharAt5 >= 55296) {
                    int i44 = iCharAt5 & 8191;
                    int i45 = 13;
                    while (true) {
                        i13 = i43 + 1;
                        cCharAt8 = str.charAt(i43);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i44 |= (cCharAt8 & 8191) << i45;
                        i45 += 13;
                        i43 = i13;
                    }
                    iCharAt5 = i44 | (cCharAt8 << i45);
                    i43 = i13;
                }
                int i46 = i43 + 1;
                int iCharAt6 = str.charAt(i43);
                if (iCharAt6 >= 55296) {
                    int i47 = iCharAt6 & 8191;
                    int i48 = 13;
                    while (true) {
                        i12 = i46 + 1;
                        cCharAt7 = str.charAt(i46);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i47 |= (cCharAt7 & 8191) << i48;
                        i48 += 13;
                        i46 = i12;
                    }
                    iCharAt6 = i47 | (cCharAt7 << i48);
                    i46 = i12;
                }
                int i49 = i46 + 1;
                iCharAt = str.charAt(i46);
                if (iCharAt >= 55296) {
                    int i50 = iCharAt & 8191;
                    int i51 = 13;
                    while (true) {
                        i11 = i49 + 1;
                        cCharAt6 = str.charAt(i49);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt6 & 8191) << i51;
                        i51 += 13;
                        i49 = i11;
                    }
                    iCharAt = i50 | (cCharAt6 << i51);
                    i49 = i11;
                }
                int i52 = i49 + 1;
                iCharAt2 = str.charAt(i49);
                if (iCharAt2 >= 55296) {
                    int i53 = iCharAt2 & 8191;
                    int i54 = 13;
                    while (true) {
                        i10 = i52 + 1;
                        cCharAt5 = str.charAt(i52);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i53 |= (cCharAt5 & 8191) << i54;
                        i54 += 13;
                        i52 = i10;
                    }
                    iCharAt2 = i53 | (cCharAt5 << i54);
                    i52 = i10;
                }
                int i55 = i52 + 1;
                iCharAt3 = str.charAt(i52);
                if (iCharAt3 >= 55296) {
                    int i56 = iCharAt3 & 8191;
                    int i57 = 13;
                    while (true) {
                        i9 = i55 + 1;
                        cCharAt4 = str.charAt(i55);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i56 |= (cCharAt4 & 8191) << i57;
                        i57 += 13;
                        i55 = i9;
                    }
                    iCharAt3 = i56 | (cCharAt4 << i57);
                    i55 = i9;
                }
                int i58 = i55 + 1;
                int iCharAt7 = str.charAt(i55);
                if (iCharAt7 >= 55296) {
                    int i59 = iCharAt7 & 8191;
                    int i60 = 13;
                    while (true) {
                        i8 = i58 + 1;
                        cCharAt3 = str.charAt(i58);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i59 |= (cCharAt3 & 8191) << i60;
                        i60 += 13;
                        i58 = i8;
                    }
                    iCharAt7 = i59 | (cCharAt3 << i60);
                    i58 = i8;
                }
                int i61 = i58 + 1;
                int iCharAt8 = str.charAt(i58);
                if (iCharAt8 >= 55296) {
                    int i62 = iCharAt8 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i7 = i63 + 1;
                        cCharAt2 = str.charAt(i63);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i62 |= (cCharAt2 & 8191) << i64;
                        i64 += 13;
                        i63 = i7;
                    }
                    iCharAt8 = i62 | (cCharAt2 << i64);
                    i2 = i7;
                } else {
                    i2 = i61;
                }
                int i65 = i2 + 1;
                int iCharAt9 = str.charAt(i2);
                if (iCharAt9 >= 55296) {
                    int i66 = iCharAt9 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i6 = i67 + 1;
                        cCharAt = str.charAt(i67);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i66 |= (cCharAt & 8191) << i68;
                        i68 += 13;
                        i67 = i6;
                    }
                    iCharAt9 = i66 | (cCharAt << i68);
                    i65 = i6;
                }
                int i69 = iCharAt9 + iCharAt7 + iCharAt8;
                int i70 = iCharAt5 + iCharAt5 + iCharAt6;
                int[] iArr3 = new int[i69];
                int i71 = iCharAt7;
                iArr = iArr3;
                i3 = i71;
                i4 = i70;
                i5 = iCharAt9;
                i35 = iCharAt5;
                i40 = i65;
            }
            Unsafe unsafe = dh7.m;
            Object[] objArr2 = ih7VarA.c;
            int i72 = i40;
            Class<?> cls2 = ih7VarA.a.getClass();
            int i73 = i3 + i5;
            int i74 = i35;
            int i75 = iCharAt3 + iCharAt3;
            int[] iArr4 = new int[iCharAt3 * 3];
            Object[] objArr3 = new Object[i75];
            int i76 = i4;
            int i77 = i72;
            int i78 = i73;
            int i79 = i5;
            int i80 = 0;
            int i81 = 0;
            while (i77 < length) {
                int i82 = i77 + 1;
                int iCharAt10 = str.charAt(i77);
                int i83 = length;
                if (iCharAt10 >= 55296) {
                    int i84 = iCharAt10 & 8191;
                    int i85 = i82;
                    int i86 = 13;
                    while (true) {
                        i33 = i85 + 1;
                        cCharAt12 = str.charAt(i85);
                        objArr = objArr3;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i84 |= (cCharAt12 & 8191) << i86;
                        i86 += 13;
                        i85 = i33;
                        objArr3 = objArr;
                    }
                    iCharAt10 = i84 | (cCharAt12 << i86);
                    i14 = i33;
                } else {
                    objArr = objArr3;
                    i14 = i82;
                }
                int i87 = i14 + 1;
                int iCharAt11 = str.charAt(i14);
                if (iCharAt11 >= 55296) {
                    int i88 = iCharAt11 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i31 = i89 + 1;
                        cCharAt11 = str.charAt(i89);
                        i32 = i88;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i88 = i32 | ((cCharAt11 & 8191) << i90);
                        i90 += 13;
                        i89 = i31;
                    }
                    iCharAt11 = i32 | (cCharAt11 << i90);
                    i15 = i31;
                } else {
                    i15 = i87;
                }
                Object[] objArr4 = objArr2;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i80] = i81;
                    i80++;
                }
                int i91 = iCharAt11 & 255;
                int i92 = i73;
                int i93 = iCharAt11 & 2048;
                if (i91 >= 51) {
                    int i94 = i15 + 1;
                    int iCharAt12 = str.charAt(i15);
                    if (iCharAt12 >= 55296) {
                        int i95 = iCharAt12 & 8191;
                        int i96 = i94;
                        int i97 = 13;
                        while (true) {
                            i29 = i96 + 1;
                            cCharAt10 = str.charAt(i96);
                            i30 = i95;
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i95 = i30 | ((cCharAt10 & 8191) << i97);
                            i97 += 13;
                            i96 = i29;
                        }
                        iCharAt12 = i30 | (cCharAt10 << i97);
                        i24 = i29;
                    } else {
                        i24 = i94;
                    }
                    int i98 = iCharAt12;
                    int i99 = i91 - 51;
                    int i100 = i24;
                    if (i99 == 9 || i99 == 17) {
                        i25 = i76 + 1;
                        int i101 = i81 / 3;
                        objArr[i101 + i101 + 1] = objArr4[i76];
                    } else {
                        if (i99 != 12) {
                            i26 = i93;
                        } else if (ih7VarA.a() == 1 || i93 != 0) {
                            i25 = i76 + 1;
                            int i102 = i81 / 3;
                            objArr[i102 + i102 + 1] = objArr4[i76];
                        } else {
                            i26 = 0;
                        }
                        i27 = i98 + i98;
                        obj = objArr4[i27];
                        i22 = i26;
                        if (obj instanceof Field) {
                            fieldD2 = (Field) obj;
                        } else {
                            fieldD2 = dh7.D(cls2, (String) obj);
                            objArr4[i27] = fieldD2;
                        }
                        i16 = iCharAt10;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD2);
                        i28 = i27 + 1;
                        obj2 = objArr4[i28];
                        if (obj2 instanceof Field) {
                            fieldD3 = (Field) obj2;
                        } else {
                            fieldD3 = dh7.D(cls2, (String) obj2);
                            objArr4[i28] = fieldD3;
                        }
                        int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldD3);
                        iCharAt = iCharAt;
                        iCharAt2 = iCharAt2;
                        i77 = i100;
                        i20 = 0;
                        iObjectFieldOffset2 = iObjectFieldOffset4;
                        i21 = iObjectFieldOffset3;
                    }
                    i76 = i25;
                    i26 = i93;
                    i27 = i98 + i98;
                    obj = objArr4[i27];
                    i22 = i26;
                    if (obj instanceof Field) {
                        fieldD2 = (Field) obj;
                    } else {
                        fieldD2 = dh7.D(cls2, (String) obj);
                        objArr4[i27] = fieldD2;
                    }
                    i16 = iCharAt10;
                    int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldD2);
                    i28 = i27 + 1;
                    obj2 = objArr4[i28];
                    if (obj2 instanceof Field) {
                        fieldD3 = (Field) obj2;
                    } else {
                        fieldD3 = dh7.D(cls2, (String) obj2);
                        objArr4[i28] = fieldD3;
                    }
                    int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldD3);
                    iCharAt = iCharAt;
                    iCharAt2 = iCharAt2;
                    i77 = i100;
                    i20 = 0;
                    iObjectFieldOffset2 = iObjectFieldOffset6;
                    i21 = iObjectFieldOffset5;
                } else {
                    i16 = iCharAt10;
                    int i103 = i76 + 1;
                    Field fieldD4 = dh7.D(cls2, (String) objArr4[i76]);
                    if (i91 == 9 || i91 == 17) {
                        int i104 = i81 / 3;
                        objArr[i104 + i104 + 1] = fieldD4.getType();
                    } else {
                        if (i91 != 27) {
                            if (i91 == 49) {
                                i76 += 2;
                                i23 = 1;
                            } else if (i91 == 12 || i91 == 30 || i91 == 44) {
                                iCharAt = iCharAt;
                                if (ih7VarA.a() == 1 || i93 != 0) {
                                    i76 += 2;
                                    int i105 = i81 / 3;
                                    objArr[i105 + i105 + 1] = objArr4[i103];
                                    iCharAt2 = iCharAt2;
                                    i17 = i93;
                                } else {
                                    iCharAt2 = iCharAt2;
                                    i76 = i103;
                                    i17 = 0;
                                }
                            } else if (i91 == 50) {
                                int i106 = i76 + 2;
                                i79++;
                                iArr[i79] = i81;
                                int i107 = i81 / 3;
                                int i108 = i107 + i107;
                                objArr[i108] = objArr4[i103];
                                if (i93 != 0) {
                                    i76 += 3;
                                    objArr[i108 + 1] = objArr4[i106];
                                    i17 = i93;
                                } else {
                                    i76 = i106;
                                    i17 = 0;
                                }
                                iCharAt = iCharAt;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD4);
                            iObjectFieldOffset2 = 1048575;
                            if ((iCharAt11 & 4096) != 0 || i91 > 17) {
                                i18 = i15;
                                i19 = 0;
                            } else {
                                int i109 = i15 + 1;
                                int iCharAt13 = str.charAt(i15);
                                if (iCharAt13 >= 55296) {
                                    int i110 = iCharAt13 & 8191;
                                    int i111 = 13;
                                    while (true) {
                                        i18 = i109 + 1;
                                        cCharAt9 = str.charAt(i109);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i110 |= (cCharAt9 & 8191) << i111;
                                        i111 += 13;
                                        i109 = i18;
                                    }
                                    iCharAt13 = i110 | (cCharAt9 << i111);
                                } else {
                                    i18 = i109;
                                }
                                int i112 = (iCharAt13 / 32) + i74 + i74;
                                Object obj3 = objArr4[i112];
                                if (obj3 instanceof Field) {
                                    fieldD = (Field) obj3;
                                } else {
                                    fieldD = dh7.D(cls2, (String) obj3);
                                    objArr4[i112] = fieldD;
                                }
                                i19 = iCharAt13 % 32;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD);
                            }
                            if (i91 >= 18 || i91 > 49) {
                                int i113 = i17;
                                i20 = i19;
                                i21 = iObjectFieldOffset;
                                i77 = i18;
                                i22 = i113;
                            } else {
                                int i114 = i78 + 1;
                                iArr[i78] = iObjectFieldOffset;
                                int i115 = i17;
                                i20 = i19;
                                i21 = iObjectFieldOffset;
                                i77 = i18;
                                i22 = i115;
                                i78 = i114;
                            }
                        } else {
                            i23 = 1;
                            i76 += 2;
                        }
                        int i116 = i81 / 3;
                        objArr[i116 + i116 + i23] = objArr4[i103];
                        iCharAt2 = iCharAt2;
                        i17 = i93;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0) {
                            i18 = i15;
                            i19 = 0;
                        } else {
                            i18 = i15;
                            i19 = 0;
                        }
                        if (i91 >= 18) {
                            int i117 = i17;
                            i20 = i19;
                            i21 = iObjectFieldOffset;
                            i77 = i18;
                            i22 = i117;
                        } else {
                            int i118 = i17;
                            i20 = i19;
                            i21 = iObjectFieldOffset;
                            i77 = i18;
                            i22 = i118;
                        }
                    }
                    iCharAt2 = iCharAt2;
                    i17 = i93;
                    i76 = i103;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i18 = i15;
                        i19 = 0;
                    } else {
                        i18 = i15;
                        i19 = 0;
                    }
                    if (i91 >= 18) {
                        int i119 = i17;
                        i20 = i19;
                        i21 = iObjectFieldOffset;
                        i77 = i18;
                        i22 = i119;
                    } else {
                        int i1110 = i17;
                        i20 = i19;
                        i21 = iObjectFieldOffset;
                        i77 = i18;
                        i22 = i1110;
                    }
                }
                int i120 = i81 + 1;
                iArr4[i81] = i16;
                int i121 = i81 + 2;
                String str2 = str;
                iArr4[i120] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i91 << 20) | i21;
                i81 += 3;
                iArr4[i121] = (i20 << 20) | iObjectFieldOffset2;
                iCharAt2 = iCharAt2;
                objArr2 = objArr4;
                length = i83;
                i73 = i92;
                objArr3 = objArr;
                iCharAt = iCharAt;
                str = str2;
            }
            eh7Var = new dh7(iArr4, objArr3, iCharAt, iCharAt2, ih7VarA.a, iArr, i5, i73, nr5Var3, pw5Var2);
        }
        Charset charset2 = rg7.a;
        jh7 jh7Var2 = (jh7) concurrentHashMap.putIfAbsent(cls, eh7Var);
        return jh7Var2 == null ? eh7Var : jh7Var2;
    }
}
