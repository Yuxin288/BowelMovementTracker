
# BowelMovementTracker

## Description

BowelMovementTracker is a Java component that records daily bowel
movements. Users can add, remove, update, and view daily records.

## Features

- Add and remove records.
- Get and update the count for a date.
- Check if a date has a record.
- Calculate the total and average count.

## Implementation

The component uses Map and Map1L to store dates and counts.
It follows the OSU component structure.

## Use Cases

- `DailyTracker.java`: Records and updates daily data.
- `WeeklyReport.java`: Shows the total and average count for a week.

## Testing

The component has 37 JUnit tests. All 37 tests passed.

## Setup

Add the following libraries to the `lib` folder:

- [components.jar](https://cse22x1.engineering.osu.edu/common/components.jar)
- junit-4.13.2.jar
- hamcrest-core-1.3.jar

Open the project in VS Code to run the programs and tests.

## Limitations

Dates are stored as strings. Records are not saved after the
program ends.

## Author

Yuxin Chen
