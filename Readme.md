# NumToText — Number to Text Converter

- **Presentation:** https://drive.google.com/file/d/19P8r8EVMQv3s2EHf9YgkjqTEKBcnlUwo/view?usp=sharing
- **Video Walkthrough:** [Вставь ссылку на 20-минутное видео]

## Overview

A Java console program (`NumToText`) that converts integer numbers from `0` to `1,000,000` into their written form in the Kyrgyz language. By default, it reads input lines from `tests/input_10.txt` and writes formatted results to `output.txt` (or uses custom file paths passed via command-line arguments).

### Architecture & Functions

The program is divided into **10 functions**:
1. `main` — sets input/output file paths (`tests/input_10.txt` and `output.txt` by default, or `args[0]` and `args[1]`), runs the pipeline, and prints a completion message.
2. `readLinesFromFile` — reads lines from the input file using `Scanner` and handles `FileNotFoundException`.
3. `writeLinesToFile` — writes processed lines to the output file using `PrintWriter`.
4. `processLines` — trims each line, skips empty lines, and converts non-empty lines.
5. `convertSingleInput` — parses an integer string, checks whether it is in range (`0..1000000`), and formats valid outputs or error messages (`ката: ...`).
6. `isInRange` — checks that the number satisfies `0 <= number <= 1_000_000`.
7. `convertToKyrgyz` — handles `"нөл"` (`0`) and `"бир миллион"` (`1000000`), and splits remaining numbers into thousands and remainder (`0..999`).
8. `convertThousands` — converts the thousands part (`1..999`) and appends `"миң"`.
9. `convertHundredsPart` — converts hundreds (`1..9` + `"жүз"`) and delegates two-digit remainders.
10. `convertTwoDigits` — converts numbers from `1` to `99` using the `tens` and `ones` arrays.

### Challenges & Improvements

- **Challenges:**
    - Handling non-numeric strings (`NumberFormatException`) and out-of-range numbers (`< 0` or `> 1,000,000`) cleanly with clear error messages.
    - Preserving UTF-8 encoding for Kyrgyz letters (`ү`, `ө`, `ң`) when reading/writing files and viewing output.
- **Improvements:**
    - Support running all 10 test pairs (`input_01.txt` .. `input_10.txt`) in a single batch and comparing outputs automatically.
    - Add explicit `StandardCharsets.UTF_8` to file readers/writers for cross-platform consistency.

## Algorithms & Data Structures

- **Data Structures:**
    - Static `String[]` lookup arrays `ones` (`бир`..`тогуз`) and `tens` (`он`..`токсон`).
    - `List<String>` (`ArrayList<String>`) to hold lines read from the input file and formatted result lines before writing to the output file.
- **Algorithm:**
    - Uses integer division (`/`) and remainder (`%`) by `1000`, `100`, and `10` to break a number in `0..1,000,000` into place-value parts (`миллион`, `миң`, `жүз`, tens, and units) and join them in order.
- **Complexity:**
    - Converting a single number up to `1,000,000` takes $O(1)$ time and $O(1)$ extra space; processing a file with $N$ lines takes $O(N)$ time.

## Test Files

Separate input and expected output files are stored in `tests/` (`input_01.txt` .. `input_10.txt` and matching `output_01.txt` .. `output_10.txt`), covering normal numbers, boundary values (`0` and `1000000`), out-of-range values, and invalid text inputs.

## Screenshots

### IntelliJ IDEA Code & Run Configuration
![Code and Run Configuration](Screenshots/1st.png)

### Input File & Generated Output File
![Input and Output Files](Screenshots/2nd.png)

### Console & Test Verification
![Console Output](Screenshots/3rd.png)