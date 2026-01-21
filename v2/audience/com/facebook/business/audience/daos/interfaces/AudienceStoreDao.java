/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.interfaces;

import com.facebook.business.audience.dos.AudienceStoreDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH&\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;", "", "exists", "", "storeId", "", "findAllByTenantId", "", "Lcom/facebook/business/audience/dos/AudienceStoreDO;", "tenantId", "findById", "remove", "", "saveOrUpdate", "audienceStoreDO", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceStoreDao {
    @NotNull
    public AudienceStoreDO saveOrUpdate(@NotNull AudienceStoreDO var1);

    @NotNull
    public List<AudienceStoreDO> findAllByTenantId(@NotNull String var1);

    @Nullable
    public AudienceStoreDO findById(@NotNull String var1);

    public boolean exists(@NotNull String var1);

    public void remove(@NotNull String var1);
}

