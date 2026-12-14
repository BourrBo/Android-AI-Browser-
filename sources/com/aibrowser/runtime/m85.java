package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m85 {
    public final int a;
    public final String b;
    public final String c;

    public m85(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(va5 va5Var) {
        va5Var.getClass();
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `lastVisitedAt` INTEGER NOT NULL, `visitCount` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_history_url` ON `history` (`url`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_history_lastVisitedAt` ON `history` (`lastVisitedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `bookmarks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_bookmarks_url` ON `bookmarks` (`url`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_bookmarks_createdAt` ON `bookmarks` (`createdAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `tabs` (`id` TEXT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `position` INTEGER NOT NULL, `groupId` TEXT, `isPinned` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `lastAccessedAt` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`groupId`) REFERENCES `tab_groups`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL )");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_tabs_groupId` ON `tabs` (`groupId`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_tabs_position` ON `tabs` (`position`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_tabs_lastAccessedAt` ON `tabs` (`lastAccessedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `tab_groups` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `colorArgb` INTEGER NOT NULL, `position` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_tab_groups_position` ON `tab_groups` (`position`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `recently_closed_tabs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `groupName` TEXT, `closedAt` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_recently_closed_tabs_closedAt` ON `recently_closed_tabs` (`closedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `downloads` (`systemId` INTEGER NOT NULL, `url` TEXT NOT NULL, `fileName` TEXT NOT NULL, `mimeType` TEXT, `status` TEXT NOT NULL, `bytesDownloaded` INTEGER NOT NULL, `totalBytes` INTEGER NOT NULL, `localUri` TEXT, `failureReason` INTEGER, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`systemId`))");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_downloads_createdAt` ON `downloads` (`createdAt`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_downloads_status` ON `downloads` (`status`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `passwords` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `origin` TEXT NOT NULL, `username` TEXT NOT NULL, `ciphertext` BLOB NOT NULL, `initializationVector` BLOB NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_passwords_origin_username` ON `passwords` (`origin`, `username`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_passwords_origin` ON `passwords` (`origin`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `query` TEXT NOT NULL, `searchedAt` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_search_history_query` ON `search_history` (`query`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_history_searchedAt` ON `search_history` (`searchedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `ai_conversations` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `provider` TEXT NOT NULL, `sourceUrl` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_conversations_updatedAt` ON `ai_conversations` (`updatedAt`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_conversations_sourceUrl` ON `ai_conversations` (`sourceUrl`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `ai_messages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `conversationId` TEXT NOT NULL, `role` TEXT NOT NULL, `content` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, FOREIGN KEY(`conversationId`) REFERENCES `ai_conversations`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_ai_messages_conversationId_createdAt` ON `ai_messages` (`conversationId`, `createdAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `offline_pages` (`id` TEXT NOT NULL, `url` TEXT NOT NULL, `title` TEXT NOT NULL, `archivePath` TEXT NOT NULL, `sizeBytes` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_offline_pages_createdAt` ON `offline_pages` (`createdAt`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_offline_pages_url` ON `offline_pages` (`url`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_workspaces` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `query` TEXT NOT NULL, `category` TEXT NOT NULL, `timeRange` TEXT NOT NULL, `language` TEXT NOT NULL, `domain` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_workspaces_updatedAt` ON `search_workspaces` (`updatedAt`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_workspaces_name` ON `search_workspaces` (`name`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_health_samples` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `operation` TEXT NOT NULL, `successful` INTEGER NOT NULL, `latencyMillis` INTEGER NOT NULL, `resultCount` INTEGER NOT NULL, `unavailableEngineCount` INTEGER NOT NULL, `recordedAt` INTEGER NOT NULL)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_health_samples_recordedAt` ON `search_health_samples` (`recordedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `search_connectors` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `baseUrl` TEXT NOT NULL, `categories` TEXT NOT NULL, `certificatePins` TEXT NOT NULL DEFAULT '', `authenticated` INTEGER NOT NULL DEFAULT 0, `enabled` INTEGER NOT NULL, `consentedAt` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_search_connectors_baseUrl` ON `search_connectors` (`baseUrl`)");
        ir7.h(va5Var, "CREATE INDEX IF NOT EXISTS `index_search_connectors_updatedAt` ON `search_connectors` (`updatedAt`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS `web_apps` (`id` TEXT NOT NULL, `manifestUrl` TEXT NOT NULL, `startUrl` TEXT NOT NULL, `scopeUrl` TEXT NOT NULL, `name` TEXT NOT NULL, `shortName` TEXT NOT NULL, `displayMode` TEXT NOT NULL, `themeColorArgb` INTEGER, `installedAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        ir7.h(va5Var, "CREATE UNIQUE INDEX IF NOT EXISTS `index_web_apps_manifestUrl` ON `web_apps` (`manifestUrl`)");
        ir7.h(va5Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        ir7.h(va5Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1baa7cc372d3dc05614751da0dc572bf')");
    }

    public void b(va5 va5Var) {
        va5Var.getClass();
        ir7.h(va5Var, "DROP TABLE IF EXISTS `history`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `bookmarks`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `tabs`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `tab_groups`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `recently_closed_tabs`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `downloads`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `passwords`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `search_history`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `ai_conversations`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `ai_messages`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `offline_pages`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `search_workspaces`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `search_health_samples`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `search_connectors`");
        ir7.h(va5Var, "DROP TABLE IF EXISTS `web_apps`");
    }

    public void c(va5 va5Var) {
        va5Var.getClass();
    }

    public void d(va5 va5Var) {
        va5Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public void e(va5 va5Var) {
        va5Var.getClass();
    }

    public void f(va5 va5Var) {
        va5Var.getClass();
        ke8.a(va5Var);
    }

    public l85 g(va5 va5Var) {
        va5Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap.put("lastVisitedAt", new i46("lastVisitedAt", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("visitCount", new i46("visitCount", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new k46("index_history_url", true, qp2.V("url"), qp2.V("ASC")));
        linkedHashSet2.add(new k46("index_history_lastVisitedAt", false, qp2.V("lastVisitedAt"), qp2.V("ASC")));
        l46 l46Var = new l46("history", linkedHashMap, linkedHashSet, linkedHashSet2);
        l46 l46VarB = d58.b(va5Var, "history");
        if (!l46Var.equals(l46VarB)) {
            return new l85(false, "history(com.aibrowser.core.database.entity.HistoryEntity).\n Expected:\n" + l46Var + "\n Found:\n" + l46VarB);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap2.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new k46("index_bookmarks_url", true, qp2.V("url"), qp2.V("ASC")));
        linkedHashSet4.add(new k46("index_bookmarks_createdAt", false, qp2.V("createdAt"), qp2.V("ASC")));
        l46 l46Var2 = new l46("bookmarks", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        l46 l46VarB2 = d58.b(va5Var, "bookmarks");
        if (!l46Var2.equals(l46VarB2)) {
            return new l85(false, "bookmarks(com.aibrowser.core.database.entity.BookmarkEntity).\n Expected:\n" + l46Var2 + "\n Found:\n" + l46VarB2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap3.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap3.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap3.put("position", new i46("position", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("groupId", new i46("groupId", "TEXT", false, 0, null, 1));
        linkedHashMap3.put("isPinned", new i46("isPinned", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("isActive", new i46("isActive", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("lastAccessedAt", new i46("lastAccessedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new j46("tab_groups", "SET NULL", "NO ACTION", qp2.V("groupId"), qp2.V("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new k46("index_tabs_groupId", false, qp2.V("groupId"), qp2.V("ASC")));
        linkedHashSet6.add(new k46("index_tabs_position", false, qp2.V("position"), qp2.V("ASC")));
        linkedHashSet6.add(new k46("index_tabs_lastAccessedAt", false, qp2.V("lastAccessedAt"), qp2.V("ASC")));
        l46 l46Var3 = new l46("tabs", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        l46 l46VarB3 = d58.b(va5Var, "tabs");
        if (!l46Var3.equals(l46VarB3)) {
            return new l85(false, "tabs(com.aibrowser.core.database.entity.TabEntity).\n Expected:\n" + l46Var3 + "\n Found:\n" + l46VarB3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap4.put("name", new i46("name", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("colorArgb", new i46("colorArgb", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("position", new i46("position", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new k46("index_tab_groups_position", false, qp2.V("position"), qp2.V("ASC")));
        l46 l46Var4 = new l46("tab_groups", linkedHashMap4, linkedHashSet7, linkedHashSet8);
        l46 l46VarB4 = d58.b(va5Var, "tab_groups");
        if (!l46Var4.equals(l46VarB4)) {
            return new l85(false, "tab_groups(com.aibrowser.core.database.entity.TabGroupEntity).\n Expected:\n" + l46Var4 + "\n Found:\n" + l46VarB4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap5.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap5.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap5.put("groupName", new i46("groupName", "TEXT", false, 0, null, 1));
        linkedHashMap5.put("closedAt", new i46("closedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new k46("index_recently_closed_tabs_closedAt", false, qp2.V("closedAt"), qp2.V("ASC")));
        l46 l46Var5 = new l46("recently_closed_tabs", linkedHashMap5, linkedHashSet9, linkedHashSet10);
        l46 l46VarB5 = d58.b(va5Var, "recently_closed_tabs");
        if (!l46Var5.equals(l46VarB5)) {
            return new l85(false, "recently_closed_tabs(com.aibrowser.core.database.entity.RecentlyClosedTabEntity).\n Expected:\n" + l46Var5 + "\n Found:\n" + l46VarB5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("systemId", new i46("systemId", "INTEGER", true, 1, null, 1));
        linkedHashMap6.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap6.put("fileName", new i46("fileName", "TEXT", true, 0, null, 1));
        linkedHashMap6.put("mimeType", new i46("mimeType", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("status", new i46("status", "TEXT", true, 0, null, 1));
        linkedHashMap6.put("bytesDownloaded", new i46("bytesDownloaded", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("totalBytes", new i46("totalBytes", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("localUri", new i46("localUri", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("failureReason", new i46("failureReason", "INTEGER", false, 0, null, 1));
        linkedHashMap6.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet11 = new LinkedHashSet();
        LinkedHashSet linkedHashSet12 = new LinkedHashSet();
        linkedHashSet12.add(new k46("index_downloads_createdAt", false, qp2.V("createdAt"), qp2.V("ASC")));
        linkedHashSet12.add(new k46("index_downloads_status", false, qp2.V("status"), qp2.V("ASC")));
        l46 l46Var6 = new l46("downloads", linkedHashMap6, linkedHashSet11, linkedHashSet12);
        l46 l46VarB6 = d58.b(va5Var, "downloads");
        if (!l46Var6.equals(l46VarB6)) {
            return new l85(false, "downloads(com.aibrowser.core.database.entity.DownloadEntity).\n Expected:\n" + l46Var6 + "\n Found:\n" + l46VarB6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap7.put("origin", new i46("origin", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("username", new i46("username", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("ciphertext", new i46("ciphertext", "BLOB", true, 0, null, 1));
        linkedHashMap7.put("initializationVector", new i46("initializationVector", "BLOB", true, 0, null, 1));
        linkedHashMap7.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap7.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet13 = new LinkedHashSet();
        LinkedHashSet linkedHashSet14 = new LinkedHashSet();
        linkedHashSet14.add(new k46("index_passwords_origin_username", true, qp2.W("origin", "username"), qp2.W("ASC", "ASC")));
        linkedHashSet14.add(new k46("index_passwords_origin", false, qp2.V("origin"), qp2.V("ASC")));
        l46 l46Var7 = new l46("passwords", linkedHashMap7, linkedHashSet13, linkedHashSet14);
        l46 l46VarB7 = d58.b(va5Var, "passwords");
        if (!l46Var7.equals(l46VarB7)) {
            return new l85(false, "passwords(com.aibrowser.core.database.entity.PasswordEntity).\n Expected:\n" + l46Var7 + "\n Found:\n" + l46VarB7);
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap8.put("query", new i46("query", "TEXT", true, 0, null, 1));
        linkedHashMap8.put("searchedAt", new i46("searchedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet15 = new LinkedHashSet();
        LinkedHashSet linkedHashSet16 = new LinkedHashSet();
        linkedHashSet16.add(new k46("index_search_history_query", true, qp2.V("query"), qp2.V("ASC")));
        linkedHashSet16.add(new k46("index_search_history_searchedAt", false, qp2.V("searchedAt"), qp2.V("ASC")));
        l46 l46Var8 = new l46("search_history", linkedHashMap8, linkedHashSet15, linkedHashSet16);
        l46 l46VarB8 = d58.b(va5Var, "search_history");
        if (!l46Var8.equals(l46VarB8)) {
            return new l85(false, "search_history(com.aibrowser.core.database.entity.SearchHistoryEntity).\n Expected:\n" + l46Var8 + "\n Found:\n" + l46VarB8);
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap9.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("provider", new i46("provider", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("sourceUrl", new i46("sourceUrl", "TEXT", false, 0, null, 1));
        linkedHashMap9.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap9.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet17 = new LinkedHashSet();
        LinkedHashSet linkedHashSet18 = new LinkedHashSet();
        linkedHashSet18.add(new k46("index_ai_conversations_updatedAt", false, qp2.V("updatedAt"), qp2.V("ASC")));
        linkedHashSet18.add(new k46("index_ai_conversations_sourceUrl", false, qp2.V("sourceUrl"), qp2.V("ASC")));
        l46 l46Var9 = new l46("ai_conversations", linkedHashMap9, linkedHashSet17, linkedHashSet18);
        l46 l46VarB9 = d58.b(va5Var, "ai_conversations");
        if (!l46Var9.equals(l46VarB9)) {
            return new l85(false, "ai_conversations(com.aibrowser.core.database.entity.AiConversationEntity).\n Expected:\n" + l46Var9 + "\n Found:\n" + l46VarB9);
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap10.put("conversationId", new i46("conversationId", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("role", new i46("role", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("content", new i46("content", "TEXT", true, 0, null, 1));
        linkedHashMap10.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet19 = new LinkedHashSet();
        linkedHashSet19.add(new j46("ai_conversations", "CASCADE", "NO ACTION", qp2.V("conversationId"), qp2.V("id")));
        LinkedHashSet linkedHashSet20 = new LinkedHashSet();
        linkedHashSet20.add(new k46("index_ai_messages_conversationId_createdAt", false, qp2.W("conversationId", "createdAt"), qp2.W("ASC", "ASC")));
        l46 l46Var10 = new l46("ai_messages", linkedHashMap10, linkedHashSet19, linkedHashSet20);
        l46 l46VarB10 = d58.b(va5Var, "ai_messages");
        if (!l46Var10.equals(l46VarB10)) {
            return new l85(false, "ai_messages(com.aibrowser.core.database.entity.AiMessageEntity).\n Expected:\n" + l46Var10 + "\n Found:\n" + l46VarB10);
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap11.put("url", new i46("url", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("title", new i46("title", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("archivePath", new i46("archivePath", "TEXT", true, 0, null, 1));
        linkedHashMap11.put("sizeBytes", new i46("sizeBytes", "INTEGER", true, 0, null, 1));
        linkedHashMap11.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet21 = new LinkedHashSet();
        LinkedHashSet linkedHashSet22 = new LinkedHashSet();
        linkedHashSet22.add(new k46("index_offline_pages_createdAt", false, qp2.V("createdAt"), qp2.V("ASC")));
        linkedHashSet22.add(new k46("index_offline_pages_url", false, qp2.V("url"), qp2.V("ASC")));
        l46 l46Var11 = new l46("offline_pages", linkedHashMap11, linkedHashSet21, linkedHashSet22);
        l46 l46VarB11 = d58.b(va5Var, "offline_pages");
        if (!l46Var11.equals(l46VarB11)) {
            return new l85(false, "offline_pages(com.aibrowser.core.database.entity.OfflinePageEntity).\n Expected:\n" + l46Var11 + "\n Found:\n" + l46VarB11);
        }
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap12.put("name", new i46("name", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("query", new i46("query", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("category", new i46("category", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("timeRange", new i46("timeRange", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("language", new i46("language", "TEXT", true, 0, null, 1));
        linkedHashMap12.put("domain", new i46("domain", "TEXT", false, 0, null, 1));
        linkedHashMap12.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap12.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet23 = new LinkedHashSet();
        LinkedHashSet linkedHashSet24 = new LinkedHashSet();
        linkedHashSet24.add(new k46("index_search_workspaces_updatedAt", false, qp2.V("updatedAt"), qp2.V("ASC")));
        linkedHashSet24.add(new k46("index_search_workspaces_name", false, qp2.V("name"), qp2.V("ASC")));
        l46 l46Var12 = new l46("search_workspaces", linkedHashMap12, linkedHashSet23, linkedHashSet24);
        l46 l46VarB12 = d58.b(va5Var, "search_workspaces");
        if (!l46Var12.equals(l46VarB12)) {
            return new l85(false, "search_workspaces(com.aibrowser.core.database.entity.SearchWorkspaceEntity).\n Expected:\n" + l46Var12 + "\n Found:\n" + l46VarB12);
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("id", new i46("id", "INTEGER", true, 1, null, 1));
        linkedHashMap13.put("operation", new i46("operation", "TEXT", true, 0, null, 1));
        linkedHashMap13.put("successful", new i46("successful", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("latencyMillis", new i46("latencyMillis", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("resultCount", new i46("resultCount", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("unavailableEngineCount", new i46("unavailableEngineCount", "INTEGER", true, 0, null, 1));
        linkedHashMap13.put("recordedAt", new i46("recordedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet25 = new LinkedHashSet();
        LinkedHashSet linkedHashSet26 = new LinkedHashSet();
        linkedHashSet26.add(new k46("index_search_health_samples_recordedAt", false, qp2.V("recordedAt"), qp2.V("ASC")));
        l46 l46Var13 = new l46("search_health_samples", linkedHashMap13, linkedHashSet25, linkedHashSet26);
        l46 l46VarB13 = d58.b(va5Var, "search_health_samples");
        if (!l46Var13.equals(l46VarB13)) {
            return new l85(false, "search_health_samples(com.aibrowser.core.database.entity.SearchHealthSampleEntity).\n Expected:\n" + l46Var13 + "\n Found:\n" + l46VarB13);
        }
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap14.put("name", new i46("name", "TEXT", true, 0, null, 1));
        linkedHashMap14.put("baseUrl", new i46("baseUrl", "TEXT", true, 0, null, 1));
        linkedHashMap14.put("categories", new i46("categories", "TEXT", true, 0, null, 1));
        linkedHashMap14.put("certificatePins", new i46("certificatePins", "TEXT", true, 0, "''", 1));
        linkedHashMap14.put("authenticated", new i46("authenticated", "INTEGER", true, 0, sb4.R0, 1));
        linkedHashMap14.put("enabled", new i46("enabled", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("consentedAt", new i46("consentedAt", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("createdAt", new i46("createdAt", "INTEGER", true, 0, null, 1));
        linkedHashMap14.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet27 = new LinkedHashSet();
        LinkedHashSet linkedHashSet28 = new LinkedHashSet();
        linkedHashSet28.add(new k46("index_search_connectors_baseUrl", true, qp2.V("baseUrl"), qp2.V("ASC")));
        linkedHashSet28.add(new k46("index_search_connectors_updatedAt", false, qp2.V("updatedAt"), qp2.V("ASC")));
        l46 l46Var14 = new l46("search_connectors", linkedHashMap14, linkedHashSet27, linkedHashSet28);
        l46 l46VarB14 = d58.b(va5Var, "search_connectors");
        if (!l46Var14.equals(l46VarB14)) {
            return new l85(false, "search_connectors(com.aibrowser.core.database.entity.SearchConnectorEntity).\n Expected:\n" + l46Var14 + "\n Found:\n" + l46VarB14);
        }
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("id", new i46("id", "TEXT", true, 1, null, 1));
        linkedHashMap15.put("manifestUrl", new i46("manifestUrl", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("startUrl", new i46("startUrl", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("scopeUrl", new i46("scopeUrl", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("name", new i46("name", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("shortName", new i46("shortName", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("displayMode", new i46("displayMode", "TEXT", true, 0, null, 1));
        linkedHashMap15.put("themeColorArgb", new i46("themeColorArgb", "INTEGER", false, 0, null, 1));
        linkedHashMap15.put("installedAt", new i46("installedAt", "INTEGER", true, 0, null, 1));
        linkedHashMap15.put("updatedAt", new i46("updatedAt", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet29 = new LinkedHashSet();
        LinkedHashSet linkedHashSet30 = new LinkedHashSet();
        linkedHashSet30.add(new k46("index_web_apps_manifestUrl", true, qp2.V("manifestUrl"), qp2.V("ASC")));
        l46 l46Var15 = new l46("web_apps", linkedHashMap15, linkedHashSet29, linkedHashSet30);
        l46 l46VarB15 = d58.b(va5Var, "web_apps");
        if (l46Var15.equals(l46VarB15)) {
            return new l85(true, (String) null);
        }
        return new l85(false, "web_apps(com.aibrowser.core.database.entity.WebAppEntity).\n Expected:\n" + l46Var15 + "\n Found:\n" + l46VarB15);
    }
}
