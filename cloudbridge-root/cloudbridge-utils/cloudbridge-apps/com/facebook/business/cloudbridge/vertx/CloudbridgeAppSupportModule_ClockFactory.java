/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ClockFactory
implements Factory<Clock> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ClockFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public Clock get() {
        return CloudbridgeAppSupportModule_ClockFactory.clock(this.module);
    }

    public static CloudbridgeAppSupportModule_ClockFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ClockFactory(module);
    }

    public static Clock clock(CloudbridgeAppSupportModule instance) {
        return (Clock)Preconditions.checkNotNullFromProvides((Object)instance.clock());
    }
}

