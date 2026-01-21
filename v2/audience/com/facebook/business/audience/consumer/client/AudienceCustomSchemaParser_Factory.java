/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.client;

import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.cloudbridge.jinja.Jinja;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceCustomSchemaParser_Factory
implements Factory<AudienceCustomSchemaParser> {
    private final Provider<Jinja> jinjaProvider;

    public AudienceCustomSchemaParser_Factory(Provider<Jinja> jinjaProvider) {
        this.jinjaProvider = jinjaProvider;
    }

    public AudienceCustomSchemaParser get() {
        return AudienceCustomSchemaParser_Factory.newInstance((Jinja)this.jinjaProvider.get());
    }

    public static AudienceCustomSchemaParser_Factory create(Provider<Jinja> jinjaProvider) {
        return new AudienceCustomSchemaParser_Factory(jinjaProvider);
    }

    public static AudienceCustomSchemaParser newInstance(Jinja jinja) {
        return new AudienceCustomSchemaParser(jinja);
    }
}

