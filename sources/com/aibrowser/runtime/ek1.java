package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek1 extends ds3 {
    public final /* synthetic */ byte s;

    public /* synthetic */ ek1(byte b) {
        this.s = b;
    }

    @Override // com.aibrowser.runtime.ds3
    public final String K() {
        switch (this.s) {
            case 0:
                return "UPDATE `downloads` SET `systemId` = ?,`url` = ?,`fileName` = ?,`mimeType` = ?,`status` = ?,`bytesDownloaded` = ?,`totalBytes` = ?,`localUri` = ?,`failureReason` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `systemId` = ?";
            case 1:
                return "UPDATE OR ABORT `history` SET `id` = ?,`url` = ?,`title` = ?,`lastVisitedAt` = ?,`visitCount` = ? WHERE `id` = ?";
            case 2:
                return "UPDATE `offline_pages` SET `id` = ?,`url` = ?,`title` = ?,`archivePath` = ?,`sizeBytes` = ?,`createdAt` = ? WHERE `id` = ?";
            case 3:
                return "UPDATE `passwords` SET `id` = ?,`origin` = ?,`username` = ?,`ciphertext` = ?,`initializationVector` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
            case 4:
                return "UPDATE `search_connectors` SET `id` = ?,`name` = ?,`baseUrl` = ?,`categories` = ?,`certificatePins` = ?,`authenticated` = ?,`enabled` = ?,`consentedAt` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "UPDATE `search_workspaces` SET `id` = ?,`name` = ?,`query` = ?,`category` = ?,`timeRange` = ?,`language` = ?,`domain` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
            default:
                return "UPDATE OR ABORT `tabs` SET `id` = ?,`url` = ?,`title` = ?,`position` = ?,`groupId` = ?,`isPinned` = ?,`isActive` = ?,`createdAt` = ?,`lastAccessedAt` = ? WHERE `id` = ?";
        }
    }

    @Override // com.aibrowser.runtime.ds3
    public final void z(ab5 ab5Var, Object obj) {
        switch (this.s) {
            case 0:
                gk1 gk1Var = (gk1) obj;
                ab5Var.getClass();
                gk1Var.getClass();
                long j = gk1Var.a;
                ab5Var.c(j, 1);
                ab5Var.u(2, gk1Var.b);
                ab5Var.u(3, gk1Var.c);
                String str = gk1Var.d;
                if (str == null) {
                    ab5Var.g(4);
                } else {
                    ab5Var.u(4, str);
                }
                ab5Var.u(5, gk1Var.e);
                ab5Var.c(gk1Var.f, 6);
                ab5Var.c(gk1Var.g, 7);
                String str2 = gk1Var.h;
                if (str2 == null) {
                    ab5Var.g(8);
                } else {
                    ab5Var.u(8, str2);
                }
                Integer num = gk1Var.i;
                if (num == null) {
                    ab5Var.g(9);
                } else {
                    ab5Var.c(num.intValue(), 9);
                }
                ab5Var.c(gk1Var.j, 10);
                ab5Var.c(gk1Var.k, 11);
                ab5Var.c(j, 12);
                break;
            case 1:
                ze2 ze2Var = (ze2) obj;
                ab5Var.getClass();
                ze2Var.getClass();
                long j2 = ze2Var.a;
                ab5Var.c(j2, 1);
                ab5Var.u(2, ze2Var.b);
                ab5Var.u(3, ze2Var.c);
                ab5Var.c(ze2Var.d, 4);
                ab5Var.c(ze2Var.e, 5);
                ab5Var.c(j2, 6);
                break;
            case 2:
                q24 q24Var = (q24) obj;
                ab5Var.getClass();
                q24Var.getClass();
                String str3 = q24Var.a;
                ab5Var.u(1, str3);
                ab5Var.u(2, q24Var.b);
                ab5Var.u(3, q24Var.c);
                ab5Var.u(4, q24Var.d);
                ab5Var.c(q24Var.e, 5);
                ab5Var.c(q24Var.f, 6);
                ab5Var.u(7, str3);
                break;
            case 3:
                dj4 dj4Var = (dj4) obj;
                ab5Var.getClass();
                dj4Var.getClass();
                long j3 = dj4Var.a;
                ab5Var.c(j3, 1);
                ab5Var.u(2, dj4Var.b);
                ab5Var.u(3, dj4Var.c);
                ab5Var.f(4, dj4Var.d);
                ab5Var.f(5, dj4Var.e);
                ab5Var.c(dj4Var.f, 6);
                ab5Var.c(dj4Var.g, 7);
                ab5Var.c(j3, 8);
                break;
            case 4:
                cg5 cg5Var = (cg5) obj;
                ab5Var.getClass();
                cg5Var.getClass();
                String str4 = cg5Var.a;
                ab5Var.u(1, str4);
                ab5Var.u(2, cg5Var.b);
                ab5Var.u(3, cg5Var.c);
                ab5Var.u(4, cg5Var.d);
                ab5Var.u(5, cg5Var.e);
                ab5Var.c(cg5Var.f ? 1L : 0L, 6);
                ab5Var.c(cg5Var.g ? 1L : 0L, 7);
                ab5Var.c(cg5Var.h, 8);
                ab5Var.c(cg5Var.i, 9);
                ab5Var.c(cg5Var.j, 10);
                ab5Var.u(11, str4);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ej5 ej5Var = (ej5) obj;
                ab5Var.getClass();
                ej5Var.getClass();
                String str5 = ej5Var.a;
                ab5Var.u(1, str5);
                ab5Var.u(2, ej5Var.b);
                ab5Var.u(3, ej5Var.c);
                ab5Var.u(4, ej5Var.d);
                ab5Var.u(5, ej5Var.e);
                ab5Var.u(6, ej5Var.f);
                String str6 = ej5Var.g;
                if (str6 == null) {
                    ab5Var.g(7);
                } else {
                    ab5Var.u(7, str6);
                }
                ab5Var.c(ej5Var.h, 8);
                ab5Var.c(ej5Var.i, 9);
                ab5Var.u(10, str5);
                break;
            default:
                f46 f46Var = (f46) obj;
                ab5Var.getClass();
                f46Var.getClass();
                String str7 = f46Var.a;
                ab5Var.u(1, str7);
                ab5Var.u(2, f46Var.b);
                ab5Var.u(3, f46Var.c);
                ab5Var.c(f46Var.d, 4);
                String str8 = f46Var.e;
                if (str8 == null) {
                    ab5Var.g(5);
                } else {
                    ab5Var.u(5, str8);
                }
                ab5Var.c(f46Var.f ? 1L : 0L, 6);
                ab5Var.c(f46Var.g ? 1L : 0L, 7);
                ab5Var.c(f46Var.h, 8);
                ab5Var.c(f46Var.i, 9);
                ab5Var.u(10, str7);
                break;
        }
    }
}
