# Test Strategy

## Project Structure Overview

- The tests evaluate utility modules for an E-Commerce System: `Calculator.java`, `UserValidator.java`, `StringUtil.java`, `Cart.java`

## Functional Areas Identified

- **Math operations:** Basic integer math operations ensuring edge and exception safety.
- **Input Validation:** Ensuring strict bounds on ages and alphanumeric constraints on names.
- **String Manipulation:** Checking palindromes precisely with whitespace truncation and casing normalization.
- **Object state management:** Validating order cart insertions, sums, and negative pricing.

## Risk Zones

- **Division Arithmetic:** Handled `divide by zero` explicitly with custom exceptions.
- **Boundary Age Logic:** Age `18` and `120` respectively must be accepted while `17` or `121` rejected.
- **Null Pointer Exception:** String formatting routines or item assertions must handle null without JVM crash.

## Edge Cases Evaluated

- Passing completely blank whitespace strings.
- Creating items with an exact double value of `0.0`.
- Over-populating carts vs clearing them out sequentially.
- Zero arithmetic multiplier vs Large large bounds resulting in overflows.
