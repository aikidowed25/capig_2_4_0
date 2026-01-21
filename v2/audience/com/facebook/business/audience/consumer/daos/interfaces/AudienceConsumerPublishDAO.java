/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.daos.interfaces;

import com.facebook.business.audience.consumer.dos.AudienceConsumerPublishStatusDO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;", "", "getById", "Lcom/facebook/business/audience/consumer/dos/AudienceConsumerPublishStatusDO;", "ruleId", "", "consumerId", "remove", "", "saveOrUpdate", "audienceConsumerPublishStatusDO", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConsumerPublishDAO {
    @NotNull
    public AudienceConsumerPublishStatusDO saveOrUpdate(@NotNull AudienceConsumerPublishStatusDO var1);

    @Nullable
    public AudienceConsumerPublishStatusDO getById(@NotNull String var1, @NotNull String var2);

    public void remove(@NotNull String var1, @NotNull String var2);
}

