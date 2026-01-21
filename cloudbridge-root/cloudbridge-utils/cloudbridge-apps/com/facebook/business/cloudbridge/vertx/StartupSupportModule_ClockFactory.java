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

import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class StartupSupportModule_ClockFactory
implements Factory<Clock> {
    private final StartupSupportModule module;

    public StartupSupportModule_ClockFactory(StartupSupportModule module) {
        this.module = module;
    }

    public Clock get() {
        return StartupSupportModule_ClockFactory.clock(this.module);
    }

    public static StartupSupportModule_ClockFactory create(StartupSupportModule module) {
        return new StartupSupportModule_ClockFactory(module);
    }

    public static Clock clock(StartupSupportModule instance) {
        return (Clock)Preconditions.checkNotNullFromProvides((Object)instance.clock());
    }
}

