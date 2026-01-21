/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.automaticbackup;

import java.io.InputStream;
import java.time.LocalDateTime;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "", "getObjectData", "Ljava/io/InputStream;", "key", "", "getObjectModifiedTime", "Ljava/time/LocalDateTime;", "objectExist", "", "save", "", "data", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public interface BackupStorageProvider {
    public void save(@NotNull String var1, @NotNull String var2);

    @NotNull
    public LocalDateTime getObjectModifiedTime(@NotNull String var1);

    public boolean objectExist(@NotNull String var1);

    @NotNull
    public InputStream getObjectData(@NotNull String var1);
}

