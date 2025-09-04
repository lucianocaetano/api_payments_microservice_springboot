package com.microservice.payments.dtos;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public final class Payload {

   private final String message;
   private final String[] errors;
   private final Object data;
}
