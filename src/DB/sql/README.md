# sql

This directory contains ANSI SQL scripts to create and maintain the database for the `common` package. It mirrors the NoSQL structure in [`src/DB/nosql/`](../nosql/README.md).

## Database

The database `history_tracers` stores deduplicated source records used across History Tracers projects.

## Tables

### `sources`

Stores source entries without duplicates. Each field maps to `HTSourceElement` defined in [`src/go/data-type.go`](../../go/data-type.go#L32-L38):

| Column             | Type         | Description                     | Go field      |
|--------------------|--------------|---------------------------------|---------------|
| `src_id`           | `BINARY(16)` | Unique identifier (primary key) | `ID`          |
| `sfo_id`           | `BINARY(16)` | UUID of citation format         | `SfoID`       |
| `src_citation`     | `TEXT`       | Source citation text            | `Citation`    |
| `src_date`         | `TEXT`       | Date associated with the source | `Date`        |
| `src_publish_date` | `TEXT`       | Publication date of the source  | `PublishDate` |
| `src_url`          | `TEXT`       | Source URL                      | `URL`         |

Indexed on `src_citation` for faster search lookups, and on `src_url` with a unique index for non-empty values.

### `source_format`

Defines citation formats referenced by `sources`:

| Column            | Type         | Description                     |
|-------------------|--------------|---------------------------------|
| `sfo_id`          | `BINARY(16)` | Unique identifier (primary key) |
| `sfo_name`        | `TEXT`       | Format name                     |
| `sfo_description` | `TEXT`       | Format description              |

### `files`

Stores file entries. Each file has a unique binary identifier and a description:

| Column     | Type         | Description                     |
|------------|--------------|---------------------------------|
| `fil_id`   | `BINARY(16)` | Unique identifier (primary key) |
| `fil_desc` | `TEXT`       | File description                |

### `citation`

Defines an N-to-M relationship between `files` and `source` with a type qualifier:

| Column     | Type         | Description                                                        |
|------------|--------------|--------------------------------------------------------------------|
| `fil_id`   | `BINARY(16)` | Reference to `files` entry                                         |
| `src_id`   | `BINARY(16)` | Reference to `source` entry                                        |
| `cit_type` | `TINYINT`    | Type of citation (0=Primary, 1=References, 2=Holy, 3=Social Media) |

The three columns together form the composite primary key. Indexed on `fil_id` for faster lookups. A `CHECK` constraint limits `cit_type` to values 0–3.

## Files

| File                            | Description                                                         |
|---------------------------------|---------------------------------------------------------------------|
| `00-create-database.sql`        | Creates the `history_tracers` database                              |
| `01-create-source-format.sql`   | Creates the `source_format` table                                   |
| `02-create-sources.sql`         | Creates the `sources` table                                         |
| `03-index-sources-citation.sql` | Adds indexes on `src_citation` and on `src_url` (unique, non-empty) |
| `04-create-files.sql`           | Creates the `files` table                                           |
| `05-create-citation.sql`        | Creates the `citation` table                                        |
