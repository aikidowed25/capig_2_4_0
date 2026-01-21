/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  org.hibernate.SessionFactory
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import org.hibernate.SessionFactory;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideSessionFactoryFactory
implements Factory<SessionFactory> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideSessionFactoryFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public SessionFactory get() {
        return CloudbridgeAppSupportModule_ProvideSessionFactoryFactory.provideSessionFactory(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideSessionFactoryFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideSessionFactoryFactory(module);
    }

    public static SessionFactory provideSessionFactory(CloudbridgeAppSupportModule instance) {
        return (SessionFactory)Preconditions.checkNotNullFromProvides((Object)instance.provideSessionFactory());
    }
}

