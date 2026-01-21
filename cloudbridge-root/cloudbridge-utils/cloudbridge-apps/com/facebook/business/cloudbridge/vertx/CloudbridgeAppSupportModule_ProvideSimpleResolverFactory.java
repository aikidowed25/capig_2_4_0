/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  org.xbill.DNS.SimpleResolver
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import org.xbill.DNS.SimpleResolver;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideSimpleResolverFactory
implements Factory<SimpleResolver> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideSimpleResolverFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public SimpleResolver get() {
        return CloudbridgeAppSupportModule_ProvideSimpleResolverFactory.provideSimpleResolver(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideSimpleResolverFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideSimpleResolverFactory(module);
    }

    public static SimpleResolver provideSimpleResolver(CloudbridgeAppSupportModule instance) {
        return (SimpleResolver)Preconditions.checkNotNullFromProvides((Object)instance.provideSimpleResolver());
    }
}

