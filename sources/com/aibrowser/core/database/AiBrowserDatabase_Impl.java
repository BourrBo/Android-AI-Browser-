package com.aibrowser.core.database;

import com.aibrowser.core.database.AiBrowserDatabase_Impl;
import com.aibrowser.runtime.ag5;
import com.aibrowser.runtime.bu6;
import com.aibrowser.runtime.cj4;
import com.aibrowser.runtime.cj5;
import com.aibrowser.runtime.d7;
import com.aibrowser.runtime.e46;
import com.aibrowser.runtime.e7;
import com.aibrowser.runtime.f35;
import com.aibrowser.runtime.fk1;
import com.aibrowser.runtime.g35;
import com.aibrowser.runtime.g46;
import com.aibrowser.runtime.g7;
import com.aibrowser.runtime.gq2;
import com.aibrowser.runtime.gy2;
import com.aibrowser.runtime.h9;
import com.aibrowser.runtime.lq1;
import com.aibrowser.runtime.m24;
import com.aibrowser.runtime.m85;
import com.aibrowser.runtime.o36;
import com.aibrowser.runtime.og5;
import com.aibrowser.runtime.p05;
import com.aibrowser.runtime.r50;
import com.aibrowser.runtime.wg5;
import com.aibrowser.runtime.xe2;
import com.aibrowser.runtime.z72;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/core/database/AiBrowserDatabase_Impl;", "Lcom/aibrowser/core/database/AiBrowserDatabase;", "<init>", "()V", "database"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AiBrowserDatabase_Impl extends AiBrowserDatabase {
    public final o36 l;
    public final o36 m;
    public final o36 n;
    public final o36 o;
    public final o36 p;
    public final o36 q;
    public final o36 r;
    public final o36 s;
    public final o36 t;
    public final o36 u;
    public final o36 v;
    public final o36 w;
    public final o36 x;
    public final o36 y;

    public AiBrowserDatabase_Impl() {
        final byte b = 0;
        this.l = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b2) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b2 = 9;
        this.m = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b3) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b3 = 10;
        this.n = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b4 = b3;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b4) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b4 = 11;
        this.o = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b5 = b4;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b5) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b5 = 12;
        this.p = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b6 = b5;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b6) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b6 = 13;
        this.q = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b7 = b6;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b7) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b7 = 1;
        this.r = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b8 = b7;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b8) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b8 = 2;
        this.s = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b9 = b8;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b9) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b9 = 3;
        this.t = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b10 = b9;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b10) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b10 = 4;
        this.u = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b11 = b10;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b11) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b11 = 5;
        this.v = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b12 = b11;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b12) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b12 = 6;
        this.w = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b13 = b12;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b13) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b13 = 7;
        this.x = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b14 = b13;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b14) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
        final byte b14 = 8;
        this.y = new o36(new z72(this) { // from class: com.aibrowser.runtime.f7
            public final /* synthetic */ AiBrowserDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b15 = b14;
                AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.l;
                switch (b15) {
                    case 0:
                        return new xe2(aiBrowserDatabase_Impl);
                    case 1:
                        return new cj4(aiBrowserDatabase_Impl);
                    case 2:
                        return new wg5(aiBrowserDatabase_Impl);
                    case 3:
                        return new h9(aiBrowserDatabase_Impl);
                    case 4:
                        return new m24(aiBrowserDatabase_Impl);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        return new cj5(aiBrowserDatabase_Impl);
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new og5(aiBrowserDatabase_Impl);
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        return new ag5(aiBrowserDatabase_Impl);
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        return new bu6(aiBrowserDatabase_Impl);
                    case lo8.a /* 9 */:
                        return new r50(aiBrowserDatabase_Impl);
                    case lo8.b /* 10 */:
                        return new e46(aiBrowserDatabase_Impl);
                    case 11:
                        return new g46(aiBrowserDatabase_Impl);
                    case lo8.c /* 12 */:
                        return new p05(aiBrowserDatabase_Impl);
                    default:
                        return new fk1(aiBrowserDatabase_Impl);
                }
            }
        });
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final bu6 A() {
        return (bu6) this.y.getValue();
    }

    @Override // com.aibrowser.runtime.x75
    public final List b(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d7(1, 2, (byte) 0));
        arrayList.add(new d7(2, 3, (byte) 1));
        arrayList.add(new e7((byte) 0));
        arrayList.add(new e7((byte) 1));
        arrayList.add(new e7((byte) 2));
        arrayList.add(new e7((byte) 3));
        arrayList.add(new e7((byte) 4));
        return arrayList;
    }

    @Override // com.aibrowser.runtime.x75
    public final gq2 c() {
        return new gq2(this, new LinkedHashMap(), new LinkedHashMap(), "history", "bookmarks", "tabs", "tab_groups", "recently_closed_tabs", "downloads", "passwords", "search_history", "ai_conversations", "ai_messages", "offline_pages", "search_workspaces", "search_health_samples", "search_connectors", "web_apps");
    }

    @Override // com.aibrowser.runtime.x75
    public final m85 d() {
        return new g7(this);
    }

    @Override // com.aibrowser.runtime.x75
    public final Set h() {
        return new LinkedHashSet();
    }

    @Override // com.aibrowser.runtime.x75
    public final LinkedHashMap i() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g35 g35Var = f35.a;
        gy2 gy2VarB = g35Var.b(xe2.class);
        lq1 lq1Var = lq1.k;
        linkedHashMap.put(gy2VarB, lq1Var);
        linkedHashMap.put(g35Var.b(r50.class), lq1Var);
        linkedHashMap.put(g35Var.b(e46.class), lq1Var);
        linkedHashMap.put(g35Var.b(g46.class), lq1Var);
        linkedHashMap.put(g35Var.b(p05.class), lq1Var);
        linkedHashMap.put(g35Var.b(fk1.class), lq1Var);
        linkedHashMap.put(g35Var.b(cj4.class), lq1Var);
        linkedHashMap.put(g35Var.b(wg5.class), lq1Var);
        linkedHashMap.put(g35Var.b(h9.class), lq1Var);
        linkedHashMap.put(g35Var.b(m24.class), lq1Var);
        linkedHashMap.put(g35Var.b(cj5.class), lq1Var);
        linkedHashMap.put(g35Var.b(og5.class), lq1Var);
        linkedHashMap.put(g35Var.b(ag5.class), lq1Var);
        linkedHashMap.put(g35Var.b(bu6.class), lq1Var);
        return linkedHashMap;
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final h9 n() {
        return (h9) this.t.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final r50 o() {
        return (r50) this.m.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final fk1 p() {
        return (fk1) this.q.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final xe2 q() {
        return (xe2) this.l.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final m24 r() {
        return (m24) this.u.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final cj4 s() {
        return (cj4) this.r.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final p05 t() {
        return (p05) this.p.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final ag5 u() {
        return (ag5) this.x.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final og5 v() {
        return (og5) this.w.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final wg5 w() {
        return (wg5) this.s.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final cj5 x() {
        return (cj5) this.v.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final e46 y() {
        return (e46) this.n.getValue();
    }

    @Override // com.aibrowser.core.database.AiBrowserDatabase
    public final g46 z() {
        return (g46) this.o.getValue();
    }
}
