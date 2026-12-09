# OOP-Market-Analysis-Tool

A menu-driven Java application built using Object-Oriented Programming (OOP) principles to analyze historical stock market data stored in CSV files, compare tickers, manage a personal watchlist, filter datasets, and generate AI-powered stock insights via the Groq API.

---

## Table of Contents
- [Overview & How to Use](#overview--how-to-use)
- [Setup & Requirements](#setup--requirements)
- [Running the Application](#running-the-application)
- [Example Output](#example-output)
- [Project Structure](#project-structure)
- [Features Implemented](#features-implemented)
- [UML Class Diagram](#uml-class-diagram)
- [Development Efforts](#development-efforts)

---

## Overview & How to Use
The **OOP Market Analysis Tool** processes historical stock market CSV files and computes key financial and statistical metrics across a user-selected date range.

1. **Select a Stock Ticker:** Pick any available stock ticker from the Market Data folder and enter it using the exact filename syntax (e.g., `AAPL`).
2. **Choose a Date Range:** Enter a start date and an end date in `YYYY-MM-DD` format using dates within the file's available range.
3. **Automatic Input & Data Validation:**
   - **`Validation.java`** verifies numeric types, ticker syntax, and `YYYY-MM-DD` date formatting, prompting the user to re-enter invalid inputs instead of crashing.
   - **`ReadFile.java`** confirms data availability and verifies that the start date precedes the end date.
   - **`Filter.java`** narrows datasets based on user-defined thresholds (such as minimum closing price or trading volume), superseding the earlier `CleanUp.java` implementation.
   - **`Watchlist.java`** manages and persists the user's personal stock watchlist.
   - **`AI.java`** sends summarized historical stock metrics to Groq's LLM API and displays a structured performance analysis.
4. **Review Results:** The Market Assistant outputs key metrics including highest closing price, lowest closing price, average closing price, percentage return over the period, average trading volume, best trading day (% increase), and worst trading day (% decrease).

Splitting responsibilities across dedicated classes promotes modularity, readability, **high cohesion**, and **low coupling**.

---

## Setup & Requirements
- **Java Development Kit (JDK):** JDK 17 or higher (uses Java text blocks and `java.net.http.HttpClient`).
- **Market Data Folder:** Ensure the stock CSV files are placed in the project's Market Data directory with filenames matching each ticker symbol (e.g., `AAPL.csv`).
- **Groq API Key (Required for Option 7 – AI Stock Analyst):**
  Set an environment variable named `GROQ_API_KEY` with your Groq API key before running the program:
  - **macOS / Linux:**
    ```bash
    export GROQ_API_KEY="your_api_key_here"
    ```
  - **Windows (PowerShell):**
    ```powershell
    $env:GROQ_API_KEY="your_api_key_here"
    ```
  - **IntelliJ IDEA:** Open **Run > Edit Configurations...**, select your `Main` configuration, add `GROQ_API_KEY` under **Environment variables**, paste your key, and click **Apply**.

---

## Running the Application
1. Clone the repository:
   ```bash
   git clone https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool.git
   cd OOP-Market-Analysis-Tool
   ```
2. Compile the Java source files:
   ```bash
   javac -d out src/*.java
   ```
3. Run the application:
   ```bash
   java -cp out Main
   ```
4. Follow the interactive menu options:
   ```text
   Menu Options:
    1. Search Historical Data
    2. Add Stock to Watchlist
    3. Remove Stock from Watchlist
    4. Display all Stocks in Watchlist
    5. Compare Stocks
    6. Filter Stocks
    7. AI Stock Analyst
    0. Exit Program
   ```

---

## Example Output
![Historical Data Search Output](https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool/blob/main/Screenshot%202026-10-14%20115611.png)
![Watchlist Management Output](https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool/blob/main/Screenshot%202026-11-25%20221206.png)
![Stock Comparison Output](https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool/blob/main/Screenshot%202026-11-25%20221244.png)
![Filtered Stocks Output](https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool/blob/main/Screenshot%202026-11-25%20221312.png)
![[AI Stock Output](https://github.com/Cwm-fjord-bank-glyphs-vext-quiz/OOP-Market-Analysis-Tool/blob/main/Screenshot%202026-12-08%20191152.png)

---

## Project Structure

### `Main.java`
Acts as the entry point of the application and manages the menu-driven user interface.

**Responsibilities:**
- Display menu options
- Process user selections
- Coordinate communication between classes
- Manage program execution flow
- Handle application startup and shutdown
- Maintain the main application loop

---

### `PriceRecord.java`
Represents a single trading day of stock market data.

**Attributes:**
- `date` — Trading date (`YYYY-MM-DD`)
- `open` — Opening price
- `high` — Intraday high price
- `low` — Intraday low price
- `close` — Closing price
- `volume` — Trading volume

**Methods:**
```java
getDate()
getOpen()
getHigh()
getLow()
getClose()
getVolume()
```

---

### `ReadFile.java`
Responsible for reading stock market CSV files and converting each row into `PriceRecord` objects.

**Responsibilities:**
- Open stock CSV data files
- Parse CSV records into structured objects
- Retrieve historical records for a given date range
- Validate whether a ticker file exists
- Determine the earliest and latest available dates for a stock

**Methods:**
```java
read()
tickerExists()
getEarliestDate()
getLatestDate()
```

---

### `Validation.java`
Provides reusable input validation methods used throughout the application to prevent runtime crashes.

**Responsibilities:**
- Validate integer, double, and long user inputs
- Validate ticker symbols against available files
- Validate `YYYY-MM-DD` date formatting and chronological order

**Methods:**
```java
getValidTicker()
getValidInt()
getValidDouble()
getValidLong()
validDate()
```

---

### `Watchlist.java`
Manages the user's personal watchlist and persistent watchlist storage.

**Responsibilities:**
- Add stocks to the watchlist
- Remove stocks from the watchlist
- Check if a stock is already in the watchlist
- Check if the watchlist is empty
- Retrieve and persist watchlist contents

**Methods:**
```java
addStock()
removeStock()
stockExists()
isEmpty()
getStocks()
```

---

### `Filter.java`
Provides methods for filtering collections of `PriceRecord` objects based on user-defined criteria.

**Responsibilities:**
- Filter stock records by minimum closing price
- Filter stock records by minimum trading volume
- Return filtered collections for reporting and analysis

**Methods:**
```java
filterByPrice()
filterByVolume()
```

---

### `Calculations.java`
Performs all statistical analysis and financial performance calculations on collections of `PriceRecord` objects.

**Responsibilities:**
- Calculate highest closing price
- Calculate lowest closing price
- Calculate average closing price
- Retrieve latest available closing price
- Calculate overall percentage return across a period
- Calculate average trading volume
- Identify the largest single-day percentage increase (best trading day)
- Identify the largest single-day percentage decrease (worst trading day)

**Methods:**
```java
highestClose()
lowestClose()
averageClose()
latestClose()
percentChange()
averageTradingVolume()
percentageIncrease()
percentageDecrease()
```

---

### `Formatter.java`
Handles all console output formatting, report presentation, and AI prompt construction.

**Responsibilities:**
- Format and display historical stock analysis reports
- Format and display multi-stock comparison tables
- Format and display watchlist contents
- Format and display filtered market datasets
- Construct structured prompts for the AI Stock Analyst

**Methods:**
```java
DisplayWatchList()
CompareTickers()
displayFilteredData()
formatAI()
```

---

### `AI.java`
Connects to the Groq LLM API over HTTPS to generate an automated qualitative analysis of a stock's historical metrics.

**Responsibilities:**
- Retrieve `GROQ_API_KEY` from system environment variables
- Escape prompt strings and construct the JSON request payload
- Send an HTTPS `POST` request to `https://api.groq.com/openai/v1/chat/completions`
- Parse the JSON response and extract the assistant's formatted text reply

**Methods:**
```java
Analyze()
extractContent()
```

---

## Features Implemented

### Historical Stock Analysis
- Highest Closing Price
- Lowest Closing Price
- Average Closing Price
- Percentage Return
- Average Trading Volume
- Best Trading Day (% Increase)
- Worst Trading Day (% Decrease)

### Watchlist Management
- Add Stocks to Watchlist
- Remove Stocks from Watchlist
- View Saved Watchlist

### Stock Comparison
- Side-by-side comparison of Period Return, Average Price, Highest Price, Lowest Price, and Average Volume

### Data Filtering
- Filter by Minimum Closing Price
- Filter by Minimum Trading Volume
- Filter by Date Range

### AI Stock Analyst
- Summarizes full historical stock metrics into a structured prompt
- Queries Groq's LLM API (`openai/gpt-oss-20b`) to return a brief performance summary, strengths and weaknesses, notable trends, and a simple investment outlook

### Input Validation
- Ticker Symbol Validation
- Date Format & Range Validation (`YYYY-MM-DD`)
- Integer, Double, and Long Input Validation

---

## UML Class Diagram
<img width="555" height="484" alt="image" src="https://github.com/user-attachments/assets/ea323a61-5f4a-4c13-bc11-462ca8de9d46" />



---

## Development Efforts

### Sandra
- **Milestone 1:** Developed `Calculations.java` and `Formatter.java`, created the initial UML diagram, assisted with error handling, and contributed to debugging and testing.
- **Milestones 2 & 3:** Updated `README.md` and created the updated UML Class Diagram reflecting newly added classes and relationships.

### Francisco
- **Milestone 1:** Developed `Main.java`, `ReadFile.java`, and `CleanUp.java`, created the initial `README.md`, and contributed to final integration testing.
- **Milestone 2:** Developed `Validation.java`, `Filter.java`, and `Watchlist.java`, and refactored classes to improve cohesion and reduce coupling.
- **Milestone 3:** Created `AI.java` and updated `Formatter.java` and `Main.java` to integrate AI-driven stock analysis using Groq's API.
