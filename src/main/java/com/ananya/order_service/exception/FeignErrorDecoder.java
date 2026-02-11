package com.ananya.order_service.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {

        if (response.status() == 404) {
            return new OrderException("Downstream resource not found");
        }
        if (response.status() == 400) {
            return new OrderException("Invalid request to downstream service");
        }
        if (response.status() >= 500) {
            return new OrderException("Downstream service failure");
        }
        return new OrderException("Feign client error");
    }
}
