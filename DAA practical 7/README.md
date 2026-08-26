The Making Change Problem is a Dynamic Programming problem used to find the minimum number of coins required to make a given amount.

In this method, we divide the problem into smaller amounts and store their results in a DP array so that the same calculations are not repeated. The DP array is initialized with a large value, and dp[0] = 0 because zero coins are needed to make amount 0.

For every amount, we check each available coin. If the coin can be used, we calculate:

dp[amount] = min(dp[amount], dp[amount - coin] + 1)

After filling the DP array, dp[target] gives the minimum number of coins needed to make the target amount
