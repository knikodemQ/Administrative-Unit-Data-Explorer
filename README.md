# Administrative Unit Data Explorer

 Java application for processing and analyzing Polish administrative unit data.

## Features

- **CSV Data Processing**: Efficient reading and parsing of administrative unit data
- **Geographic Calculations**: Distance calculations using Haversine formula
- **Neighbor Detection**: Find neighboring administrative units within specified radius
- **Multiple Sorting**: Various sorting strategies (name, population, area)
- **Flexible Search**: Find units by name with regex support
- **Design Patterns**: Factory, Builder, Strategy, Observer, Command implementations
- **Comprehensive Testing**: Multiple test classes with clean structure
- **Clean Architecture**: Separated concerns and responsibilities

## Quick Start

### Requirements
- Java 8 or higher
- Windows/Linux/macOS

### Building and Running

**For Windows:**

**Compile using build.bat :**
```cmd
# First compile the project 

cd project
.\build.bat
```

**Method 2, Manual compilation powershell :**
```cmd
# Clean and create build folder
if (Test-Path build) { Remove-Item -Recurse -Force build }
New-Item -ItemType Directory -Name build

# Compile source code
javac -d build src/*.java src/model/*.java src/data/*.java src/service/*.java src/patterns/strategy/*.java src/patterns/command/*.java src/patterns/builder/*.java src/patterns/observer/*.java

# Compile tests
javac -d build -cp build Tests/*.java
```

**Running the application:**
```cmd
# Run main application
java -cp build Main
```

**Running tests:**
```cmd
# Run all tests
java -cp build TestRunner

# Run individual tests
java -cp build BasicFunctionalityTest
java -cp build CSVReadingTest
java -cp build SearchAndFilterTest
java -cp build NeighborDetectionTest
java -cp build SortingTest
java -cp build DesignPatternTest
java -cp build EdgeCaseTest
```

## Project Structure

```
project/
├── src/                           # Source code
│   ├── Main.java                  # Application entry point
│   │
│   ├── model/                     # Data models
│   │   ├── AdminUnit.java         # Administrative unit model
│   │   ├── AdminUnitList.java     # Collection with operations
│   │   └── BoundingBox.java       # Geographic bounding box
│   │
│   ├── service/                   # Business logic
│   │   └── AdminUnitQuery.java    # Query operations
│   │
│   ├── data/                      # Data access layer
│   │   ├── CSVReader.java         # CSV file reader
│   │   └── CSVReaderFactory.java  # Factory for CSV readers
│   │
│   └── patterns/                  # Design Pattern implementations
│       ├── strategy/              # Strategy pattern implementations
│       │   ├── SortingStrategy.java
│       │   ├── NameSortingStrategy.java
│       │   ├── PopulationSortingStrategy.java
│       │   └── AreaSortingStrategy.java
│       │
│       ├── command/               # Command pattern implementations
│       │   ├── AdminUnitCommand.java
│       │   ├── FindByNameCommand.java
│       │   ├── StatisticsCommand.java
│       │   ├── FindNeighborsCommand.java
│       │   └── CommandExecutor.java
│       │
│       ├── builder/               # Builder pattern implementation
│       │   └── AdminUnitListBuilder.java
│       │
│       └── observer/              # Observer pattern implementation
│           └── AdminUnitObserver.java
│
├── Tests/                         # Comprehensive test suite
│   ├── BaseTest.java             # Base test class
│   ├── BasicFunctionalityTest.java
│   ├── CSVReadingTest.java
│   ├── DesignPatternTest.java
│   ├── EdgeCaseTest.java
│   ├── NeighborDetectionTest.java
│   ├── SearchAndFilterTest.java
│   ├── SortingTest.java
│   └── TestRunner.java           # Test runner utility
│
├── csv_files/                     # Data files
│   ├── admin-units.csv           # Main dataset (15,265 units)
│   ├── accelerator.csv
│   ├── elec.csv
│   ├── missing-values.csv
│   ├── no-header.csv
│   ├── titanic-part.csv
│   └── with-header.csv
│
└── README.md                     # This file
```

## Testing

The system has comprehensive test coverage organized into multiple test classes:

**Test Coverage:**
- **BasicFunctionalityTest** - Core functionality, data loading, validation
- **CSVReadingTest** - File handling, CSV parsing, error management  
- **SearchAndFilterTest** - Search operations, filtering, regex queries
- **NeighborDetectionTest** - Neighbor detection algorithms, distance calculations
- **SortingTest** - Different sorting strategies and performance
- **DesignPatternTest** - All design pattern implementations
- **EdgeCaseTest** - Edge cases, null inputs, large datasets

**Pattern Details:**
- **Strategy Pattern**: `NameSortingStrategy`, `PopulationSortingStrategy`, `AreaSortingStrategy`
- **Command Pattern**: `FindByNameCommand`, `StatisticsCommand`, `FindNeighborsCommand`
- **Builder Pattern**: Fluent API for creating configured `AdminUnitList` instances
- **Observer Pattern**: Event-driven monitoring of list operations

## Performance and Statistics

- **Data Loading**: ~500ms for 15,265 units
- **Neighbor Search**: <50ms for typical queries  
- **Sorting**: <100ms for full dataset
- **Memory Usage**: ~50MB for full dataset

**Dataset:**
- Total administrative units: 15,265

## License

This project is licensed under the MIT License - see the LICENSE file for details.

