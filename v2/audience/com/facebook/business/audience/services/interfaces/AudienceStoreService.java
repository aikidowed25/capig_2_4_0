/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.services.interfaces;

import com.facebook.business.audience.vos.AudienceStoreVO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H&J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "", "createStore", "Lcom/facebook/business/audience/vos/AudienceStoreVO;", "tenantId", "", "destinationId", "name", "retention", "", "deleteStoreById", "", "storeId", "getStoreById", "getStoresByTenantId", "", "updateStore", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceStoreService {
    @NotNull
    public AudienceStoreVO createStore(@NotNull String var1, @NotNull String var2, @NotNull String var3, long var4);

    @NotNull
    public List<AudienceStoreVO> getStoresByTenantId(@NotNull String var1);

    @Nullable
    public AudienceStoreVO getStoreById(@NotNull String var1);

    public void updateStore(@NotNull String var1, @Nullable String var2, @Nullable Long var3);

    public void deleteStoreById(@NotNull String var1);
}

