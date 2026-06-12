# PinRuPus Automation Testing

Katalon Studio project for the PinRuPus / Library Booking App SQA automation evidence.

## Scope

Automation scenarios focus on the admin modules used in the SQA report:

- Admin CRUD Ruangan
- Admin CRUD Booking

## Included Tests

Current recorded automation cases include room management scenarios `KR-ROM-001` through `KR-ROM-009` and booking scenario `KR-BKG-001`.

## Sanitized Data

This repository is sanitized for public GitHub storage. Real local credentials and machine-specific paths have been replaced with placeholders:

- `<ADMIN_EMAIL>`
- `<ADMIN_PASSWORD_ENCRYPTED>`
- `C:/path/to/room-test.png`

Before running the tests locally, replace those placeholders in Katalon with valid local test credentials and a valid image fixture path.

## Notes

Generated runtime folders such as `Reports`, `bin`, and `Libs` are ignored because they are local execution artifacts.
