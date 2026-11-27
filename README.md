# Booking Importer

A Java command-line application that reads booking records from a UTF-8 text file, validates each record, and writes a summary report.

## Requirements

- JDK 27 (the version configured in `pom.xml`)
- Maven

## Input format

The input file uses semicolons as separators. The first line is a header; each following non-blank line must contain a name, a booking date, and a number of places:

```text
ім'я;дата;місця
Захарченко;2025-03-10;8
Мороз;2025-11-08;4
```

Validation rules:

- A record must contain exactly three fields.
- The name must not be empty.
- The date must be valid and use the `yyyy-MM-dd` format.
- Places must be an integer from 1 to 10.

Invalid records are reported with their line numbers. The importer continues processing the remaining records. Blank lines and the header are skipped.

## Build

Run this command from the project directory:

```bash
mvn package
```

## Run

Pass the input and report paths as the two command-line arguments:

```bash
java -cp target/classes org.example.Main <input-file> <output-file>
```

For example:

```bash
java -cp target/classes org.example.Main v4_correct.txt report.txt
```

The program prints each valid booking and any row validation errors to the console. The summary is written to the output file in UTF-8. The output file is created if it does not exist and overwritten if it already exists.

Example report:

```text
Кількість бронювань: 20
Загальна кількість місць: 104
```

If the input file cannot be read, the program displays an error and stops without writing the report.

## Sample input files

- `v4_correct.txt` — valid booking records
- `v4_damaged.txt` — records with invalid or missing data
- `v4_large.txt` — a large input file for checking line-by-line processing

Use any of these as the first command-line argument and choose an output filename as the second argument.
