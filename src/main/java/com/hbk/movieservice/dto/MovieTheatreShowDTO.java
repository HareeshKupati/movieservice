package com.hbk.movieservice.dto;

import com.hbk.corefw.dto.CoreIdDTO;

import java.util.Calendar;
import java.util.List;

public class MovieTheatreShowDTO extends CoreIdDTO {
    private Long theatreId;
    private ShowTimeDTO show;
    private Calendar showDate;

    public Long getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(Long theatreId) {
        this.theatreId = theatreId;
    }

    public ShowTimeDTO getShow() {
        return show;
    }

    public void setShow(ShowTimeDTO show) {
        this.show = show;
    }

    public Calendar getShowDate() {
        return showDate;
    }

    public void setShowDate(Calendar showDate) {
        this.showDate = showDate;
    }

}
