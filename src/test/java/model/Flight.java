package model;

import java.math.BigDecimal;

/** One row of the search results. rowIndex identifies which row to select. */
public record Flight(int rowIndex, String airline, String number, BigDecimal price) {
    @Override
    public String toString() {
        return airline + " flight " + number + " at $" + price;
    }
}
