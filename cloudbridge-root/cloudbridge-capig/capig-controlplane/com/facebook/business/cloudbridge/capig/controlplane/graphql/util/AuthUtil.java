/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerVO
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.audience.vos.AudienceRuleVO
 *  com.facebook.business.audience.vos.AudienceStoreVO
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.util;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.consumer.vos.AudienceConsumerVO;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.AudienceStoreVO;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0007J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0007\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/util/AuthUtil;", "", "()V", "validateByRuleId", "", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceStoreService", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "ruleId", "", "tenantId", "validateConsumerTenantId", "", "consumerId", "audienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "targetTenantId", "validatePermissionOnAudienceObject", "storeId", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AuthUtil {
    @NotNull
    public static final AuthUtil INSTANCE = new AuthUtil();

    private AuthUtil() {
    }

    @JvmStatic
    public static final void validatePermissionOnAudienceObject(@NotNull AudienceStoreService audienceStoreService, @NotNull String storeId, @NotNull String targetTenantId) throws BadRequestSGException {
        Intrinsics.checkNotNullParameter((Object)audienceStoreService, (String)"audienceStoreService");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)targetTenantId, (String)"targetTenantId");
        AudienceStoreVO audienceStoreVO = audienceStoreService.getStoreById(storeId);
        String string = audienceStoreVO != null ? audienceStoreVO.getTenantId() : null;
        Intrinsics.checkNotNull((Object)string);
        String tenantId = string;
        if (!Intrinsics.areEqual((Object)tenantId, (Object)targetTenantId)) {
            throw new BadRequestSGException("Input tenant " + targetTenantId + " does not match tenant " + tenantId + " associated with Audience", null, 2, null);
        }
    }

    @JvmStatic
    public static final void validateByRuleId(@NotNull AudienceService audienceService, @NotNull AudienceStoreService audienceStoreService, @NotNull String ruleId, @NotNull String tenantId) {
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        Intrinsics.checkNotNullParameter((Object)audienceStoreService, (String)"audienceStoreService");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        AudienceRuleVO audienceRuleVO = audienceService.getRuleById(ruleId);
        String string = audienceRuleVO != null ? audienceRuleVO.getStoreId() : null;
        Intrinsics.checkNotNull((Object)string);
        String storeId = string;
        AuthUtil.validatePermissionOnAudienceObject(audienceStoreService, storeId, tenantId);
    }

    @JvmStatic
    public static final boolean validateConsumerTenantId(@NotNull String consumerId, @NotNull AudienceConsumerService audienceConsumerService, @NotNull String targetTenantId) {
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerService, (String)"audienceConsumerService");
        Intrinsics.checkNotNullParameter((Object)targetTenantId, (String)"targetTenantId");
        AudienceConsumerVO audienceConsumerVO = audienceConsumerService.getConsumerById(consumerId);
        return Intrinsics.areEqual((Object)(audienceConsumerVO != null ? audienceConsumerVO.getTenantId() : null), (Object)targetTenantId);
    }
}

