package com.moviebooking.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record SeatSelectionRequest(
        @NotEmpty List<Long> seatIds
) {}
