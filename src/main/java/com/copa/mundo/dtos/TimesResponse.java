package com.copa.mundo.dtos;

import java.util.Date;

public record TimesResponse(
    Long id,
    String national,
    String trainer,
    Date date,
    String fisic
) { 

}
