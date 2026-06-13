package com.copa.mundo.mappers;


import com.copa.mundo.dtos.TimesRequest;
import com.copa.mundo.dtos.TimesResponse;
import com.copa.mundo.entities.Times;

public class TimesMapper {

    public static Times toEntity(TimesRequest request) {
        Times t = new Times();
        t.setNational(request.national());
        t.setTrainer(request.trainer());
        t.setDate(request.date());
        t.setFisic(request.fisic());
        return t;
    }

    public static TimesResponse toDTO(Times times) {
        return new TimesResponse(
            times.getId(),
            times.getNational(),
            times.getTrainer(),
            times.getDate(),
            times.getFisic()
        );
    }
}
