package com.kimich.banck_account.exceptions;

import java.time.Instant;

public record ErrorApiResponse(
    String message ,
    int statusCode,
    Instant timestamp
) {

}
