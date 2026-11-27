package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        if (args.length != 2){
            System.out.println(
                    "Usage: java Main <input-file> <output-file>"
            );
            return;
        }

        Path inputFile = Path.of(args[0]);
        Path outputFile = Path.of(args[1]);

        int validBookings = 0;
        int totalPlaces = 0;

        try (BufferedReader reader =
                     Files.newBufferedReader(inputFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (lineNumber == 1 || line.isBlank()) {
                    continue;
                }

                try {
                    Booking booking = Booking.fromLine(line);

                    validBookings++;
                    totalPlaces += booking.getPlaces();

                    System.out.println(
                            "Ім'я: " + booking.getName()
                                    + ", дата: " + booking.getDate()
                                    + ", місця: " + booking.getPlaces()
                    );
                } catch (InvalidBookingException e) {
                    System.out.println("Рядок " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        catch (IOException e) {
            System.out.println("Cannot read input file: " + inputFile);
            return;
        }

        try (BufferedWriter writer =
                Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8)) {
            writer.write("Кількість бронювань: " + validBookings);
            writer.newLine();
            writer.write("Загальна кількість місць: " + totalPlaces);
        } catch (IOException e) {
            System.out.println("Не вдалося записати звіт: " + outputFile);
        }
    }
}
