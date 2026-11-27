package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Booking {
    private final String name;
    private final LocalDate date;
    private final int places;

    public Booking(String name, LocalDate date, int places)
        throws InvalidBookingException {

        if (name == null || name.isBlank()) {
            throw new InvalidBookingException("Ім'я не можу бути порожнім");
        }
        if (date == null) {
            throw new InvalidBookingException("Дата не може бути порожньою");
        }

        if (places < 1 || places > 10) {
            throw new InvalidBookingException("Кількість місць має бути від 1 до 10");
        }

        this.name = name;
        this.date = date;
        this.places = places;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getPlaces() {
        return places;
    }

    public static Booking fromLine(String line) throws InvalidBookingException {
        String[] fields = line.split(";", -1);

        if (fields.length != 3) {
            throw new InvalidBookingException("Очікувалось 3 поля");
        }

        String name = fields[0].trim();
        String dateText = fields[1].trim();
        String placesText = fields[2].trim();

        LocalDate date;
        try {
            date = LocalDate.parse(dateText);
        }
        catch (DateTimeParseException e) {
            throw new InvalidBookingException(
                    "Некоректна дата, очікується формат yyyy-MM-dd: " + dateText, e);
        }

        int places;
        try {
            places = Integer.parseInt(placesText);
        }
        catch (NumberFormatException e) {
            throw new InvalidBookingException(
                    "Кількість місць має бути цілим числом: " + placesText, e);
        }

        return new Booking(name, date, places);
    }
}
