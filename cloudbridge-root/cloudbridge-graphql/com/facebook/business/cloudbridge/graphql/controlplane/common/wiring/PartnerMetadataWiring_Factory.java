/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.PartnerDisplayNameQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.common.wiring.PartnerMetadataWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.PartnerDisplayNameQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PartnerMetadataWiring_Factory
implements Factory<PartnerMetadataWiring> {
    private final Provider<PartnerDisplayNameQuery> partnerDisplayNameQueryProvider;

    public PartnerMetadataWiring_Factory(Provider<PartnerDisplayNameQuery> partnerDisplayNameQueryProvider) {
        this.partnerDisplayNameQueryProvider = partnerDisplayNameQueryProvider;
    }

    public PartnerMetadataWiring get() {
        return PartnerMetadataWiring_Factory.newInstance((PartnerDisplayNameQuery)this.partnerDisplayNameQueryProvider.get());
    }

    public static PartnerMetadataWiring_Factory create(Provider<PartnerDisplayNameQuery> partnerDisplayNameQueryProvider) {
        return new PartnerMetadataWiring_Factory(partnerDisplayNameQueryProvider);
    }

    public static PartnerMetadataWiring newInstance(PartnerDisplayNameQuery partnerDisplayNameQuery) {
        return new PartnerMetadataWiring(partnerDisplayNameQuery);
    }
}

