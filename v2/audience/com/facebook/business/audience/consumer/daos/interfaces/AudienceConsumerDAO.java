/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.daos.interfaces;

import com.facebook.business.audience.consumer.dos.AudienceConsumerDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u000e\u001a\u00020\bH&\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;", "", "createOrUpdate", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerDO;", "audienceConsumerDO", "delete", "", "consumerId", "", "exist", "", "getById", "getByTenantId", "", "tenantId", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConsumerDAO {
    @NotNull
    public AudienceConsumerDO createOrUpdate(@NotNull AudienceConsumerDO var1);

    public void delete(@NotNull String var1);

    @Nullable
    public AudienceConsumerDO getById(@NotNull String var1);

    @NotNull
    public List<AudienceConsumerDO> getByTenantId(@NotNull String var1);

    public boolean exist(@NotNull String var1);
}

