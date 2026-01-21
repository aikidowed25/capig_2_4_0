/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Value
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.Value;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000f\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0002\u0010\u000fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaValue;", "Lcom/facebook/business/audience/infra/db/Value;", "valueType", "", "value", "(Ljava/lang/String;Ljava/lang/String;)V", "isNull", "", "()Z", "getValueType", "()Ljava/lang/String;", "getDatetime", "Ljava/time/Instant;", "getLong", "", "()Ljava/lang/Long;", "getString", "toInstant", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAthenaValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AthenaValue.kt\ncom/facebook/business/audience/infra/db/impl/AthenaValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class AthenaValue
implements Value {
    @NotNull
    private final String valueType;
    @Nullable
    private final String value;

    public AthenaValue(@NotNull String valueType, @Nullable String value) {
        Intrinsics.checkNotNullParameter((Object)valueType, (String)"valueType");
        this.valueType = valueType;
        this.value = value;
    }

    @NotNull
    public String getValueType() {
        return this.valueType;
    }

    public boolean isNull() {
        return this.value == null;
    }

    @Nullable
    public String getString() {
        return this.value;
    }

    @Nullable
    public Long getLong() {
        String string = this.getString();
        return string != null ? Long.valueOf(Long.parseLong(string)) : null;
    }

    @Nullable
    public Instant getDatetime() {
        Instant instant;
        String string = this.getString();
        if (string != null) {
            String it = string;
            boolean bl = false;
            instant = this.toInstant(it);
        } else {
            instant = null;
        }
        return instant;
    }

    private final Instant toInstant(String value) {
        Instant instant;
        try {
            instant = Instant.parse(value);
        }
        catch (DateTimeParseException e) {
            Instant instant2;
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
                ZonedDateTime zdt = ZonedDateTime.parse(value, formatter.withZone(ZoneId.of("UTC")));
                instant2 = zdt.toInstant();
            }
            catch (DateTimeParseException e2) {
                instant2 = null;
            }
            instant = instant2;
        }
        return instant;
    }
}

