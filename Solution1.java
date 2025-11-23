import java.util.HashMap;
import java.util.Map;

class Solution1 {
    /**
     * 将分数转换为小数字符串表示
     * 关键算法思路：使用长除法模拟，通过哈希表检测循环节
     * 时间复杂度：O(n) 空间复杂度：O(n)
     *
     * @param numerator 分子
     * @param denominator 分母
     * @return 小数字符串，循环小数用括号标注
     * @throws IllegalArgumentException 当分母为0时抛出异常
     */
    public String fractionToDecimal(int numerator, int denominator) {
        // 边界情况处理：分母为0，数学上未定义
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        // 边界情况处理：分子为0，直接返回"0"
        if (numerator == 0) {
            return "0";
        }

        // 转换为long类型，防止整数溢出（特别是Integer.MIN_VALUE的情况）
        long numeratorLong = numerator;
        long denominatorLong = denominator;

        // 如果能整除，直接返回整数结果
        if (numeratorLong % denominatorLong == 0) {
            return String.valueOf(numeratorLong / denominatorLong);
        }

        // 使用StringBuilder构建结果字符串，提高性能
        StringBuilder sb = new StringBuilder();

        // 处理符号：使用异或运算判断结果是否为负
        // 两个数符号不同时结果为负
        if ((numeratorLong < 0) ^ (denominatorLong < 0)) {
            sb.append('-');
        }

        // 取绝对值进行后续计算，避免负号干扰
        // 注意：先转long再取abs，防止Integer.MIN_VALUE溢出
        numeratorLong = Math.abs(numeratorLong);
        denominatorLong = Math.abs(denominatorLong);

        // 计算整数部分
        long integerPart = numeratorLong / denominatorLong;
        sb.append(integerPart);
        sb.append('.');  // 添加小数点

        // 小数部分计算
        StringBuilder fractionPart = new StringBuilder();
        // 使用哈希表记录余数出现的位置，用于检测循环节
        Map<Long, Integer> remainderIndexMap = new HashMap<>();
        long remainder = numeratorLong % denominatorLong;  // 初始余数
        int index = 0;  // 小数位的索引

        // 长除法模拟：当余数不为0且未出现循环时继续
        while (remainder != 0 && !remainderIndexMap.containsKey(remainder)) {
            // 记录当前余数出现的位置
            remainderIndexMap.put(remainder, index);
            // 余数乘10，进行下一位小数计算
            remainder *= 10;
            // 计算当前小数位
            fractionPart.append(remainder / denominatorLong);
            // 更新余数
            remainder %= denominatorLong;
            index++;
        }

        // 处理循环小数情况
        if (remainder != 0) {
            // 获取循环开始位置
            int insertIndex = remainderIndexMap.get(remainder);
            // 在循环开始处插入左括号，末尾添加右括号
            fractionPart.insert(insertIndex, '(');
            fractionPart.append(')');
        }

        // 拼接整数部分和小数部分
        sb.append(fractionPart.toString());
        return sb.toString();
    }
}