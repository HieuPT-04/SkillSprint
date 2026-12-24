package com.skillsprint.dto.request.payment;

import com.skillsprint.enums.plan.ServicePlanType;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateSepayPaymentRequest {

    UUID planId;

    ServicePlanType planType;
}
