/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.partner;

import com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/config/access/partner/PartnerUsageValue;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSpecificConfigObject;", "partnerUsage", "Lcom/facebook/business/cloudbridge/datamodels/partner/PartnerUsage;", "(Lcom/facebook/business/cloudbridge/datamodels/partner/PartnerUsage;)V", "getPartnerUsage", "()Lcom/facebook/business/cloudbridge/datamodels/partner/PartnerUsage;", "setPartnerUsage", "getKey", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class PartnerUsageValue
extends PartnerSpecificConfigObject {
    @Nullable
    private PartnerUsage partnerUsage;

    public PartnerUsageValue(@Nullable PartnerUsage partnerUsage) {
        this.partnerUsage = partnerUsage;
    }

    public /* synthetic */ PartnerUsageValue(PartnerUsage partnerUsage, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            partnerUsage = null;
        }
        this(partnerUsage);
    }

    @JsonProperty(value="partnerUsage")
    @Nullable
    public final PartnerUsage getPartnerUsage() {
        return this.partnerUsage;
    }

    public final void setPartnerUsage(@Nullable PartnerUsage partnerUsage) {
        this.partnerUsage = partnerUsage;
    }

    @NotNull
    public String getKey() {
        return "PARTNER_USAGE";
    }

    public PartnerUsageValue() {
        this(null, 1, null);
    }
}

