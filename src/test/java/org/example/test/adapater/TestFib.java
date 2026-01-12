package org.example.test.adapater;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class TestFib {

    @Test
    void testFib() {
        System.out.println(fib(4));
        System.out.println(stairstep(5));

        Assertions.assertEquals(3, coinChange(new int[]{1, 2, 5}, 11));
    }

    public int coinChange(int[] coins, int amount) {
        // 1. 準備筆記本，大小為 amount + 1
        int[] dp = new int[amount + 1];

        // 2. 初始化：因為要找最小值，所以先填一個「最大值」
        // 使用 amount + 1 代表「不可能達到的最大硬幣數」
        Arrays.fill(dp, amount + 1);

        // 3. Base case: 湊 0 元需要 0 枚硬幣
        dp[0] = 0;

        // 4. 開始填表
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0) {
                    // 核心：要在「目前的選擇」與「拿了這枚硬幣後的結果」中選小的
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // 5. 如果最後格子的數字還是初始的最大值，代表湊不出來
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public long stairstep(int n) {
        if (n <= 2) return n;
        long step1 = 1;
        long step2 = 2;
        long step3 = 4;
        long count = 0;
        for (int i = 3; i <= n; i++) {
            count = step1 + step2 + step3;
            step1 = step2;
            step2 = step3;
            step3 = count;
        }
        return count;
    }

    public long fib(int n) {
        if (n <= 1) return n;

        // 1. 準備筆記本 (這就是空間換時間)
        int[] dp = new int[n + 1];

        // 2. 初始化基礎狀態 (Base Case)

        long prev1 = 0;
        long prev2 = 1;
        long result = 0;
        // 3. 狀態轉移：後面的答案由前面的推導出來
        for (long i = 2; i <= n; i++) {
//            dp[i] = dp[i - 1] + dp[i - 2]; // 這裡就是 O(1) 的加法而已
            result = prev2 + prev1;// 這裡就是 O(1) 的加法而已
            prev1 = prev2;
            prev2 = result;
        }

        return result;
    }
}
