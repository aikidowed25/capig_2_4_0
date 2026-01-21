/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.interfaces;

import com.facebook.business.audience.dos.AudienceTableMetadataDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H&J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H&\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/daos/interfaces/AudienceTableMetadataDao;", "", "createTableMetadata", "Lcom/facebook/business/audience/dos/AudienceTableMetadataDO;", "name", "", "version", "", "deleteTableMetadata", "", "getTableMetadataByName", "listTableMetadata", "", "tableMetadataExists", "updateTableMetadata", "tableDO", "updateTableVersion", "newVersion", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceTableMetadataDao {
    @NotNull
    public AudienceTableMetadataDO createTableMetadata(@NotNull String var1, int var2);

    @Nullable
    public AudienceTableMetadataDO getTableMetadataByName(@NotNull String var1);

    @NotNull
    public List<AudienceTableMetadataDO> listTableMetadata();

    @NotNull
    public AudienceTableMetadataDO updateTableMetadata(@NotNull AudienceTableMetadataDO var1);

    public boolean deleteTableMetadata(@NotNull String var1);

    public boolean tableMetadataExists(@NotNull String var1);

    @Nullable
    public AudienceTableMetadataDO updateTableVersion(@NotNull String var1, int var2);
}

