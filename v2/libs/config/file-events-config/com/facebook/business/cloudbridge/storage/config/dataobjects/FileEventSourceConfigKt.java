/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000*\n\u0010\u0004\"\u00020\u00052\u00020\u0005\u00a8\u0006\u0006"}, d2={"FILE_EVENT_ROOT", "", "FILE_EVENT_SECRET_KEY", "FILE_EVENT_SECRET_POSTFIX", "StorageProvider", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "signals.cloudbridge.v2.libs.config.file-events-config.jar-java17"})
public final class FileEventSourceConfigKt {
    @NotNull
    public static final String FILE_EVENT_SECRET_POSTFIX = "-file-event-secret";
    @NotNull
    public static final String FILE_EVENT_SECRET_KEY = "file-key";
    @NotNull
    public static final String FILE_EVENT_ROOT = "/automatic/upload/";
}

