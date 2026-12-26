# dcit201-assignment1-java-22487509
### Answers

**Why there is no `setBalance()`:** the balance should only change through `deposit()`, `withdraw()` and `transfer()`, because these methods check the rules. A `setBalance()` method would let other code skip the PIN check, the balance check and the daily limit, and the change would not be counted as a transaction.

**Why there is no `getPin()`:** the PIN is a secret. The wallet only needs to compare the PIN entered with the one it has stored, so no other class needs to see it. If `getPin()` existed, any code could read the PIN and use it to withdraw money.

**What could go wrong if `balance` were public:** any class could change it directly, for example `ama.balance = 1000000;` or `ama.balance = -500;`. No PIN would be needed, no rule would be checked and no transaction would be recorded, so the balance could not be trusted.