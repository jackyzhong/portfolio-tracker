
# CPSC 210 Personal Project: Investment Portfolio Tracking System


### What will the application do?

- The **Personal Investment Portfolio Tracking System** will record and ledger investment purchases and sales, as well as encode transaction metadata (time, date, fees, etc.) with each entry. The application will provide easy data for users when calculating the gains and losses of their investment portfolio by providing dollar-cost averaging and  adjusted cost basis calculations.

### Who will use it?

- Individuals that currently have a difficult time keeping track of their Investment Portfolios. Users with investments across multiple brokerages and places who need a single central record.

### Why is this project of interest to me?

- I would like to use the software construction skills learned in the class to solve problems in the financial world. This project is an ideal exercise of financial knowledge while being relevant to course requirements.

## User Stories  

- I'd like to add a purchase or sale of an investment to my record

- I'd like to see a list of all the investments on my record and their total costs basis, total fees, etc.

- I'd like to see a specific transaction detail for a given investment (time, date, amount, etc.)

- I'd like to see the total gain/loss of my portfolio, calculated from the purchases and sales of investments.

- I want to be able to save my portfolio to file (if I so choose)

- I want to be able to be able to load my portfolio from file (if I so choose)

# Instructions for End User

- You can view the panel that displays the transactions that have already been added to each asset in the portfolio by clicking "Asset Summary"

- You can view overall performance and portfolio statistics on the Home Screen when the app is initialized.

- You can add or remove an asset by clicking "Add Asset" or "Remove Asset" in the Asset Summary.

- You can view all transactions related to an asset by clicking "View Asset" with an asset selected on the Asset Summary screen.

- You can add, edit, or remove transactions of an asset by clicking the mentioned buttons in the Asset Detail screen.

- You can locate my visual component by opening the app. It is the splash screen that is displayed.

- You can save the state of my application by clicking Save Data on the Home Screen.

- You can reload the state of my application by clicking "Load Data" on the Home Screen.


## Sample Event Log

```
Event Log:

Fri Mar 27 01:17:39 PDT 2026
User opened removal dialog for asset
Fri Mar 27 01:17:40 PDT 2026
Screen SUMMARY_SCREEN shown.
Fri Mar 27 01:17:40 PDT 2026
Asset summary data refreshed.
Fri Mar 27 01:17:43 PDT 2026
Asset summary data refreshed.
Fri Mar 27 01:17:45 PDT 2026
Updated asset summary for asset
Fri Mar 27 01:17:45 PDT 2026
Refreshed data for asset
Fri Mar 27 01:17:45 PDT 2026
Screen DETAILS_SCREEN shown.
Fri Mar 27 01:17:46 PDT 2026
User editing transaction data for asset
Fri Mar 27 01:17:46 PDT 2026
User saved transaction dialog for asset
Fri Mar 27 01:17:46 PDT 2026
User opened transaction dialog for asset
Fri Mar 27 01:17:48 PDT 2026
User editing transaction data for asset
Fri Mar 27 01:17:48 PDT 2026
User saved transaction dialog for asset
Fri Mar 27 01:17:48 PDT 2026
User opened transaction dialog for asset
Fri Mar 27 01:17:53 PDT 2026
Updated asset summary for asset
Fri Mar 27 01:17:53 PDT 2026
Refreshed data for asset
Fri Mar 27 01:17:54 PDT 2026
Screen SUMMARY_SCREEN shown.
Fri Mar 27 01:17:54 PDT 2026
Asset summary data refreshed.
Fri Mar 27 01:17:55 PDT 2026
Screen HOME_SCREEN shown.
```


## Proposed Improvements
If I had more time to work on the project, I would refactor the application to introduce a dedicated Portfolio class rather than managing the portfolio as a standard list inside the MainFrame. Currently, portfolio-wide calculations—such as total capital deployed, net cash flow, and duplicate asset validation—are handled directly within the GUI components (HomeView and SummaryView). By creating a Portfolio class to encapsulate the list, I could extract this business logic out of the presentation layer. This adheres better to the Single Responsibility Principle, making the GUI classes responsible only for rendering data and capturing user input.