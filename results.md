# Expected Application Output Results

Welcome to the PL Administrative Data Explorer.

Setting up data loader with progress tracking...

Reading CSV file...
Loaded 15265 administrative units
Calculating missing values...
Building administrative hierarchy...
Applying default sorting: sorting by name (A to Z)
All done, your data is ready to use.

Results, options, and demonstrations:

Quick Statistics:
Total units: 15265
   Cities (level 8): 12321
   Communes (level 7): 2228
   Other levels: 716

Try different sorting methods.
Now sorting by population (largest first)...
Top result: województwo mazowieckie
Now sorting by area (largest first)...
Top result: województwo mazowieckie

Using Command Pattern for operations...

Executing: Find places by name: Kraków
Searching for places with 'Kraków'...
Found 4 places!
      - Kraków
      - Krakówki-Dąbki
      - Krakówki-Włodki
      - Krakówki-Zdzichy
 Command completed successfully!

Executing: Find neighbors of: Nowy Targ
Looking for neighbors of 'Nowy Targ'...
Found: gmina Nowy Targ
Found 12 neighbors:
  - gmina Bukowina Tatrzańska
  - gmina Czarny Dunajec
  - gmina Czorsztyn
  - gmina Kamienica
  - gmina Mszana Dolna
  - gmina Niedźwiedź
  - gmina Ochotnica Dolna
  - gmina Raba Wyżna
  - gmina Rabka-Zdrój
  - gmina Szaflary
 Command completed successfully!

Looking for some specific places...
Found 4 places with 'Kraków' in the name.
For example: Kraków
Found 6 places with 'Warszaw' in the name!

Saving a sample to file...
Sample saved to 'output/sample_output_01.txt'

---

## Test Results Output

Running EdgeCaseTest...

Edge Cases Tests
------------------
  Testing handles null inputs appropriately... PASS
  Testing handles empty collections gracefully... PASS
  Testing handles boundary values correctly... PASS
  Testing maintains performance with large dataset... PASS
  Testing memory usage is reasonable... PASS

Edge Cases Results: 5/5 passed
All tests passed!

EdgeCaseTest completed successfully.

Overall Test Results
All 7 test classes passed!
Your Administrative Unit System is working.