/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.versioning;

import java.lang.module.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "", "versionNumber", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getVersionNumber", "()Ljava/lang/String;", "Beta", "V1_0", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class ApiVersions
extends Enum<ApiVersions> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String versionNumber;
    public static final /* enum */ ApiVersions Beta;
    public static final /* enum */ ApiVersions V1_0;
    private static final /* synthetic */ ApiVersions[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ApiVersions(String versionNumber) {
        this.versionNumber = versionNumber;
    }

    @NotNull
    public final String getVersionNumber() {
        return this.versionNumber;
    }

    public static ApiVersions[] values() {
        return (ApiVersions[])$VALUES.clone();
    }

    public static ApiVersions valueOf(String value) {
        return Enum.valueOf(ApiVersions.class, value);
    }

    @NotNull
    public static EnumEntries<ApiVersions> getEntries() {
        return $ENTRIES;
    }

    static {
        Beta = new ApiVersions("v0.0");
        V1_0 = new ApiVersions("v1.0");
        $VALUES = apiVersionsArray = new ApiVersions[]{ApiVersions.Beta, ApiVersions.V1_0};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/versioning/ApiVersions$Companion;", "", "()V", "compareVersions", "", "version1", "", "version2", "getCurrentVersion", "Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nApiVersions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiVersions.kt\ncom/facebook/business/cloudbridge/versioning/ApiVersions$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ApiVersions getCurrentVersion() {
            return V1_0;
        }

        public final int compareVersions(@Nullable String version1, @Nullable String version2) throws IllegalArgumentException {
            String string;
            String v1;
            block9: {
                block8: {
                    String it;
                    block7: {
                        String string2;
                        block6: {
                            String string3;
                            string2 = version1;
                            if (string2 == null) break block6;
                            it = string3 = string2;
                            boolean bl = false;
                            string2 = !StringsKt.isBlank((CharSequence)it) ? string3 : null;
                            if (string2 != null) break block7;
                        }
                        string2 = v1 = Beta.getVersionNumber();
                    }
                    if ((string = version2) == null) break block8;
                    String it2 = it = string;
                    boolean bl = false;
                    string = !StringsKt.isBlank((CharSequence)it2) ? it : null;
                    if (string != null) break block9;
                }
                string = Beta.getVersionNumber();
            }
            String v2 = string;
            String string4 = v1.substring(1);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            ModuleDescriptor.Version parsedVersion1 = ModuleDescriptor.Version.parse(string4);
            String string5 = v2.substring(1);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
            ModuleDescriptor.Version parsedVersion2 = ModuleDescriptor.Version.parse(string5);
            return parsedVersion1.compareTo(parsedVersion2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

